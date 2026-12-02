# Laboratorio 14: continuidad

## Alcance

Proyecto independiente para practicar widgets con Jetpack Glance. La guía del profesor es la referencia principal y el kit de laboratorios orienta el flujo y el informe. No se modifica la aplicación TuEmpuje.

## Orden

1. Crear el proyecto y desarrollar la parte guiada; registrar cada avance y marcar el final con `guiada`.
2. Añadir otra vista y un botón del widget que la abra.
3. Crear un widget personalizado inspirado en las oportunidades guardadas de TuEmpuje, con datos de demostración locales y sin afirmar que está conectado a la app real.
4. Compilar, comprobar en emulador y registrar capturas y videos; solicitar al alumno las capturas del código cuando el proyecto esté preparado.
5. Completar una copia de la guía original con evidencias y respuestas honestas. Dejar publicación y accesos externos pendientes de autorización.

## Estado

La parte guiada y la versión ampliada compilaron con `assembleDebug`. La parte guiada quedó marcada con el tag `guiada` y se guardó una APK local para sus evidencias. La última compilación de la versión ampliada terminó correctamente.

La versión ampliada incluye dos vistas y dos widgets. En el emulador Lab67_Check se comprobó la apertura de la vista principal y la segunda vista, y se corrigió una colisión entre las acciones. El widget final mostró una oportunidad de ejemplo local, abrió la lista y se actualizó al quitarla y volverla a guardar. Las capturas se guardaron en `evidencias/emulador/` y los tres videos en `videos/`.

Se recibieron todas las correcciones de capturas, incluidas las dos del widget con ColorProvider corregido. Se conservaron 20 imágenes del alumno y 30 del emulador; se seleccionaron 13 de código y 7 del emulador para el informe. `assembleDebug lintDebug` terminó correctamente: 0 errores y 8 advertencias; no aparece RestrictedApi. No se ejecutaron pruebas unitarias ni recorridos nuevos de emulador por el último ajuste.

## Cierre del laboratorio

Informe Word y PDF de 16 páginas completados sobre la guía original y revisados visualmente. Incluyen 20 capturas, reflexiones, uso honesto de IA y enlaces clicables a los tres videos. Se entregaron en el Escritorio y en `moviles/informes/Lab14/`. Grupo se dejó vacío porque no se proporcionó.

El usuario autorizó terminar también la publicación. Repositorio público: https://github.com/sebastianrosasq/laboratorio-14-widgets . Se publicó la rama codex/lab14 y el tag guiada, sin push a main. GitHub Pages se activó con estado built en https://sebastianrosasq.github.io/laboratorio-14-widgets/ . La conexión a Pages no respondió desde esta red; los tres enlaces de descarga raw respondieron HTTP 200 y están en el informe como respaldo. No afirmar reproducción en Pages comprobada localmente.

El widget final es una demostración local inspirada en TuEmpuje. La referencia de Figma no estuvo accesible; se conservó en la guía y se utilizó como apoyo la documentación oficial de diseño de widgets de Android. El proyecto real de TuEmpuje no fue modificado.
