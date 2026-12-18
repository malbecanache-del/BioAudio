package com.example.biaudio

import android.app.*
import android.content.Intent
import android.os.*
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.media.session.MediaSession
import android.media.session.PlaybackState
import java.util.Locale

class AudioService : Service(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var ready = false
    private var index = 0
    private var speaking = false
    private var repeatAfterCurrent = false
    private var wakeLock: PowerManager.WakeLock? = null
    private lateinit var session: MediaSession

    override fun onCreate() {
        super.onCreate()
        val pm = getSystemService(POWER_SERVICE) as PowerManager
        wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "BioAudio:Speech")
        session = MediaSession(this, "BioAudioSession").apply {
            setCallback(object : MediaSession.Callback() {
                override fun onPlay() = playCurrent()
                override fun onPause() = pauseSpeech()
                override fun onSkipToNext() = nextItem()
                override fun onSkipToPrevious() = repeatCurrent()
            })
            isActive = true
        }
        tts = TextToSpeech(this, this)
        createChannel()
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts?.language = Locale("es", "AR")
            ready = true
            playCurrent()
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_START -> {
                startForeground(NOTIFICATION_ID, notification())
                if (ready) playCurrent()
            }
            ACTION_NEXT -> nextItem()
            ACTION_REPEAT -> repeatCurrent()
            ACTION_PAUSE -> pauseSpeech()
            ACTION_PLAY -> playCurrent()
        }
        return START_STICKY
    }

    private fun playCurrent() {
        if (!ready) return
        val item = StudyData.items[index]
        speaking = true
        if (wakeLock?.isHeld != true) wakeLock?.acquire(10 * 60 * 1000L)
        updatePlaybackState(PlaybackState.STATE_PLAYING)
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {}
            override fun onDone(utteranceId: String?) {
                if (utteranceId == "question") {
                    tts?.speak(item.answer, TextToSpeech.QUEUE_ADD, null, "answer")
                } else if (utteranceId == "answer") {
                    if (repeatAfterCurrent) {
                        repeatAfterCurrent = false
                        playCurrent()
                    } else {
                        speaking = false
                        wakeLock?.let { if (it.isHeld) it.release() }
                        updatePlaybackState(PlaybackState.STATE_PAUSED)
                    }
                }
            }
            @Deprecated("Deprecated by Android")
            override fun onError(utteranceId: String?) {
                speaking = false
                wakeLock?.let { if (it.isHeld) it.release() }
            }
        })
        tts?.stop()
        tts?.speak(item.question, TextToSpeech.QUEUE_FLUSH, null, "question")
    }

    private fun nextItem() {
        index = (index + 1) % StudyData.items.size
        repeatAfterCurrent = false
        playCurrent()
        updateNotification()
    }

    private fun repeatCurrent() {
        if (speaking) repeatAfterCurrent = true else playCurrent()
    }

    private fun pauseSpeech() {
        tts?.stop()
        speaking = false
        repeatAfterCurrent = false
        wakeLock?.let { if (it.isHeld) it.release() }
        updatePlaybackState(PlaybackState.STATE_PAUSED)
    }

    private fun updatePlaybackState(state: Int) {
        session.setPlaybackState(PlaybackState.Builder()
            .setActions(PlaybackState.ACTION_PLAY or PlaybackState.ACTION_PAUSE or PlaybackState.ACTION_SKIP_TO_NEXT or PlaybackState.ACTION_SKIP_TO_PREVIOUS)
            .setState(state, PlaybackState.PLAYBACK_POSITION_UNKNOWN, 1f).build())
    }

    private fun createChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            val channel = NotificationChannel(CHANNEL_ID, "BioAudio", NotificationManager.IMPORTANCE_LOW)
            getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
        }
    }

    private fun notification(): Notification {
        val open = PendingIntent.getActivity(this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)
        return Notification.Builder(this, CHANNEL_ID)
            .setContentTitle("BioAudio")
            .setContentText("Reproduciendo material de estudio")
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentIntent(open)
            .setOngoing(true)
            .addAction(android.R.drawable.ic_media_previous, "Repetir", servicePending(ACTION_REPEAT, 1))
            .addAction(android.R.drawable.ic_media_next, "Siguiente", servicePending(ACTION_NEXT, 2))
            .build()
    }

    private fun servicePending(action: String, request: Int) =
        PendingIntent.getService(this, request, Intent(this, AudioService::class.java).setAction(action), PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)

    private fun updateNotification() {
        val nm = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        nm.notify(NOTIFICATION_ID, notification())
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        wakeLock?.let { if (it.isHeld) it.release() }
        session.release()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?) = null

    companion object {
        const val ACTION_START = "com.example.biaudio.START"
        const val ACTION_NEXT = "com.example.biaudio.NEXT"
        const val ACTION_REPEAT = "com.example.biaudio.REPEAT"
        const val ACTION_PAUSE = "com.example.biaudio.PAUSE"
        const val ACTION_PLAY = "com.example.biaudio.PLAY"
        private const val CHANNEL_ID = "bioaudio_playback"
        private const val NOTIFICATION_ID = 31
    }
}
