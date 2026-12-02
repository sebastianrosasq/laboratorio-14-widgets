# Laboratorio 14: widgets con Jetpack Glance

Proyecto independiente para el laboratorio de Programación en Móviles. Incluye la parte guiada con un widget que abre la aplicación y otra vista, y un widget de oportunidades guardadas inspirado en TuEmpuje.

El ejemplo de oportunidades usa datos locales de demostración. No está conectado a una cuenta ni modifica la aplicación TuEmpuje.

## Componentes

- `SimpleWidget` y `SimpleWidgetContent`: receptor y contenido del widget guiado.
- `DetailsActivity`: destino adicional abierto desde el widget.
- `SavedOpportunitiesWidget` y `SavedActivity`: widget personalizado y pantalla con un ejemplo que puede guardarse o retirarse.
- `DemoSavedStore`: almacenamiento local del estado del ejemplo.

La versión guiada está identificada por el tag `guiada`. Los videos y las evidencias se añadirán después de comprobar el funcionamiento en el emulador.
