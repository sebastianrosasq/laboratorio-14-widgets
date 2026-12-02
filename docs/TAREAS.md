# Estado del laboratorio 14

## Corrección de colores y revisión de capturas

El alumno proporcionó las correcciones del manifest, el layout XML y SavedActivity; quedaron archivadas y aceptadas en `evidencias/codigo/`. La imagen del panel de problemas mostró el diagnóstico RestrictedApi de ColorProvider.

Se actualizó SavedOpportunitiesWidget para usar la sobrecarga pública de ColorProvider(day, night), conservando la paleta anterior. Se dividieron las expresiones extensas para facilitar la captura del código.

Comprobación: `assembleDebug lintDebug` finalizó con BUILD SUCCESSFUL; lint reportó 0 errores y 8 advertencias. El primer intento sin conexión no pudo resolver la herramienta lint; el segundo descargó esa dependencia y completó la revisión. No se ejecutaron pruebas unitarias ni regresiones en el emulador.

## Cierre y entrega

Se recibieron las dos capturas finales del widget corregido. El informe se completó sobre la guía original: 16 páginas, 20 capturas, los tres recuadros llenos, respuestas a las preguntas y enlaces clicables. Se exportó con Word y se revisaron visualmente todas las páginas del PDF. Se verificaron imágenes, enlaces en PDF, conservación de geometría y ejemplos originales. Word y PDF se copiaron al Escritorio y a moviles/informes/Lab14. El campo Grupo queda para el alumno.

Con la autorización final del usuario se creó el repositorio público sebastianrosasq/laboratorio-14-widgets y se publicaron codex/lab14 y el tag guiada; no se hizo push a main. GitHub Pages reporta built. La conexión a github.io no respondió desde esta red; las descargas directas de los tres MP4 respondieron HTTP 200 y quedaron como respaldo en el informe.

No se repitieron compilación ni pruebas por los cambios exclusivos de documentación. La última comprobación de código conserva 0 errores y 8 advertencias de lint. El widget usa datos locales de demostración y no modifica TuEmpuje. Figma no fue accesible; se citó la documentación oficial de Android para el criterio de diseño.
