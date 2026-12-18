# BioAudio Android 3.0

Aplicación Android nativa en Kotlin para escuchar preguntas y respuestas de estudio.

## Funciones
- Lee pregunta y respuesta en español (TextToSpeech).
- Mantiene la reproducción con la pantalla bloqueada mediante un servicio multimedia en primer plano.
- Volumen +: vuelve a reproducir la pregunta y la respuesta actual.
- Volumen −: avanza a la siguiente pregunta.
- Controles alternativos desde la notificación y desde la app.

## Generar el APK sin instalar Android Studio
1. Crea un repositorio nuevo en GitHub.
2. Sube **todo el contenido** de esta carpeta al repositorio (no subas la carpeta contenedora `BioAudio-Android`, sino sus archivos).
3. En GitHub, abre la pestaña **Actions** y ejecuta **Build BioAudio APK** (o espera a que termine el primer push).
4. En la ejecución terminada, baja el artefacto **BioAudio-debug-apk**. Dentro está `app-debug.apk`.
5. Pasa el APK al teléfono e instálalo. Android puede pedirte permitir la instalación desde esa fuente.

## Activar botones físicos
1. Abre BioAudio.
2. Toca **ACTIVAR CONTROLES FÍSICOS**.
3. En Ajustes > Accesibilidad, activa **Controles físicos de BioAudio**.
4. Vuelve a la app, inicia la reproducción y bloquea la pantalla.

## Limitaciones importantes
- Android y algunos fabricantes pueden reservar los botones de volumen para el control multimedia o del sistema. La captura mediante Accesibilidad depende del dispositivo y de la versión de Android; no se garantiza en todos los teléfonos.
- La primera compilación se realiza en GitHub Actions; este paquete es el código fuente preparado para compilar, no un APK ya compilado.
- El contenido de estudio se encuentra en `app/src/main/java/com/example/biaudio/StudyData.kt` y se puede editar.
