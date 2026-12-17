# T05 – Poder ver las tareas en el calendario

## 1. Descripción de la tarea

**Tarea:** T05 – Poder ver las tareas en el calendario.

**Estado actual:** Pendiente.

**Objetivo:** Permitir que, al acceder a la pestaña Calendario de Organizer, se puedan visualizar las tareas guardadas en la aplicación, organizadas según su fecha correspondiente.

## 2. Posibles fallos

Durante el desarrollo de esta funcionalidad pueden aparecer los siguientes problemas:

- Las tareas no aparecen al acceder al calendario.
- Las tareas aparecen en un día diferente al que tienen asignado.
- No se muestran todas las tareas guardadas.
- El calendario no se actualiza cuando se crea o modifica una tarea.
- Se muestran días sin tareas como si tuvieran contenido.
- Se producen errores al recuperar las tareas almacenadas en Room.

## 3. Procedimiento de comprobación

**Qué comprobar:**

Verificar que las tareas guardadas en Organizer aparecen correctamente en el calendario, asociadas a sus fechas.

**Cuándo comprobarlo:**

Una vez implementada la visualización de tareas en la pestaña Calendario.

**Cómo comprobarlo:**

1. Abrir la aplicación Organizer.
2. Crear varias tareas con fechas diferentes.
3. Acceder a la pestaña Calendario.
4. Comprobar que las tareas aparecen en sus respectivos días.
5. Cambiar de fecha y verificar que se muestran las tareas correspondientes.
6. Comprobar que los días sin tareas no muestran información incorrecta.

**Evidencias:**

- Captura de pantalla del calendario mostrando tareas.
- Captura de pantalla de las tareas creadas con sus respectivas fechas.

**Qué hacer si falla:**

- Revisar la recuperación de tareas desde Room.
- Comprobar la comunicación entre el ViewModel y la interfaz.
- Revisar la asignación de fechas.
- Comprobar que la interfaz se actualiza al cambiar los datos.

## 4. Justificación de las decisiones

- Se comprueba la aparición de tareas porque es el objetivo principal de T05.
- Se utilizan diferentes fechas para verificar que cada tarea aparece en el día correcto.
- Se comprueban los días vacíos para evitar mostrar información incorrecta.
- Se comprueba la actualización para garantizar que el calendario refleja los cambios realizados.
- Se revisa Room para asegurar que los datos recuperados coinciden con los almacenados.

## 5. Comprobación realizada

**Versión del proyecto:** Pendiente de indicar.

**Resultado:** Pendiente de ejecutar la comprobación.

**Incidencias:** Pendiente de comprobar.

**Evidencias:** Pendiente de adjuntar capturas de pantalla.

## 6. Seguimiento de la Issue

**Issue:** T05 – Poder ver las tareas en el calendario.

**Estado inicial:** Pendiente.

La Issue permanecerá abierta mientras la funcionalidad no esté implementada y comprobada.

Cuando se complete el desarrollo y se realicen las comprobaciones, se actualizará el resultado y el estado de la tarea en el tablero.
