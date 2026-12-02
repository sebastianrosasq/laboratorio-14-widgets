# Estado del laboratorio 14

## Corrección de colores y revisión de capturas

El alumno proporcionó las correcciones del manifest, el layout XML y SavedActivity; quedaron archivadas y aceptadas en `evidencias/codigo/`. La imagen del panel de problemas mostró el diagnóstico RestrictedApi de ColorProvider.

Se actualizó SavedOpportunitiesWidget para usar la sobrecarga pública de ColorProvider(day, night), conservando la paleta anterior. Se dividieron las expresiones extensas para facilitar la captura del código.

Comprobación: `assembleDebug lintDebug` finalizó con BUILD SUCCESSFUL; lint reportó 0 errores y 8 advertencias. El primer intento sin conexión no pudo resolver la herramienta lint; el segundo descargó esa dependencia y completó la revisión. No se ejecutaron pruebas unitarias ni regresiones en el emulador.

Pendientes: recibir una o dos capturas legibles del widget corregido, preparar el Word y PDF sobre la guía original, y resolver la publicación del repositorio y los videos con autorización del alumno. No se publicó nada remoto.
