package com.example.biaudio

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
        }
        val title = TextView(this).apply {
            text = "BioAudio"
            textSize = 30f
            gravity = Gravity.CENTER
        }
        val info = TextView(this).apply {
            text = "Pantalla bloqueada: la reproducción sigue en segundo plano.\n\nVolumen + = repetir pregunta y respuesta.\nVolumen − = siguiente pregunta.\n\nPara usar los botones físicos, activá el servicio de Accesibilidad de BioAudio en Ajustes."
            textSize = 16f
            setPadding(0, 24, 0, 24)
        }
        val start = Button(this).apply {
            text = "EMPEZAR A ESCUCHAR"
            setOnClickListener {
                startForegroundService(Intent(this@MainActivity, AudioService::class.java).setAction(AudioService.ACTION_START))
            }
        }
        val accessibility = Button(this).apply {
            text = "ACTIVAR CONTROLES FÍSICOS"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        }
        val next = Button(this).apply {
            text = "SIGUIENTE PREGUNTA"
            setOnClickListener { startService(Intent(this@MainActivity, AudioService::class.java).setAction(AudioService.ACTION_NEXT)) }
        }
        val repeat = Button(this).apply {
            text = "REPETIR ACTUAL"
            setOnClickListener { startService(Intent(this@MainActivity, AudioService::class.java).setAction(AudioService.ACTION_REPEAT)) }
        }
        val pause = Button(this).apply {
            text = "PAUSAR"
            setOnClickListener { startService(Intent(this@MainActivity, AudioService::class.java).setAction(AudioService.ACTION_PAUSE)) }
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(start)
        layout.addView(accessibility)
        layout.addView(next)
        layout.addView(repeat)
        layout.addView(pause)
        setContentView(layout)
    }
}
