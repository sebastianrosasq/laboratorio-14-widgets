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

Se recibieron y conservaron 13 capturas de código. La revisión está en `evidencias/REVISION-CAPTURAS.md`: siete utilizables, una duplicada y cuatro grupos por repetir o mejorar (manifest, XML del layout, widget personalizado y SavedActivity).

Se recibieron las correcciones del manifest, el layout XML y SavedActivity y son utilizables. Se sustituyó la sobrecarga restringida de ColorProvider por la API pública de colores de día/noche con los mismos valores. `assembleDebug lintDebug` terminó correctamente: 0 errores y 8 advertencias; no aparece RestrictedApi. No se ejecutaron pruebas unitarias ni recorridos nuevos de emulador por este ajuste. Falta repetir solo la captura de SavedOpportunitiesWidget; puede dividirse en dos para conservar legibilidad.

Pendiente: completar y revisar el informe y convertirlo a PDF. No se ha creado ni publicado un repositorio remoto ni se han activado enlaces públicos para los videos.
