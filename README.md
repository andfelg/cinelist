# cinelist
permite consultar información de películas mediante un servicio externo y organizar una biblioteca personal en la que los usuarios puedan guardar películas, clasificarlas según su estado de visualización y asignarles una calificación personal.

---

# Usage

### ApiKey

primero debes ingresar a la pagina de [OMDB](https://www.omdbapi.com/), resgistrate y obtener el apikey del servicio.

despues clona el proyecto y en la raiz del mismo crea un archivo llamado "secrets.properties".
En el se deben añadir las siguientes lineas

#### FILE: secrets.properties
```bash
OMDB_API_KEY=tu_api_key
OMDB_BASE_URL=https://www.omdbapi.com/
```

con esto el proyecto estará en condiciones de acceder al servicio de la api.

---

# Cómo probar la aplicación

Estos pasos recorren las funciones principales de Cinelist. No necesitas conocimientos técnicos.

### 1. Abrir la app

Abre Cinelist. Si aparece un aviso para permitir notificaciones, puedes aceptarlo. Si lo rechazas, la app seguirá funcionando normalmente y podrás activarlas después desde **Mi biblioteca**.

### 2. Buscar una película

En la pantalla **Inicio**, escribe el nombre de una película (por ejemplo, "Batman") y pulsa **Buscar**.

**Resultado esperado:** aparece una lista con el título, el año y el póster de las películas encontradas.

### 3. Abrir el detalle

Toca una película de la lista.

**Resultado esperado:** ves su información, sinopsis, reparto, detalles y los botones **Volver** y **Guardar**.

### 4. Guardar la película

Pulsa **Guardar**.

**Resultado esperado:** el botón cambia a **Guardado** y aparece la opción **Vista**. La película ya forma parte de tu biblioteca.

Si vuelves a abrir esa misma película, debe seguir apareciendo como **Guardado**, sin permitir guardarla dos veces.

### 5. Consultar la biblioteca

Pulsa **Biblioteca** en la parte superior.

**Resultado esperado:** aparece la película que guardaste.

### 6. Marcar una película como vista o pendiente

En la tarjeta de la película, activa o desactiva el interruptor **Vista**.

**Resultado esperado:** el estado cambia entre **"vista"** y **"por ver"**.

### 7. Calificar una película

Primero marca la película como **vista**. Después mueve el control de calificación.

**Resultado esperado:** se muestra una calificación entre 1 y 5, por ejemplo **"Calificación: 4.0 / 5"**.

Si desactivas **Vista**, el control de calificación desaparece y aparece un mensaje indicando que primero debes marcar la película como vista.

### 8. Quitar una película de la biblioteca

Pulsa **Quitar de guardados** en la tarjeta de la película.

**Resultado esperado:** la película desaparece de **Mi biblioteca**.

### 9. Comprobar que la biblioteca se conserva

1. Guarda una o más películas.
2. Cierra la app por completo (quítala de la lista de apps recientes).
3. Vuelve a abrir Cinelist y entra a **Biblioteca**.

**Resultado esperado:** las películas siguen ahí con su estado de vista y su calificación.

### 10. Comprobar el uso sin internet

1. Guarda una película y entra a **Biblioteca** al menos una vez.
2. Activa el modo avión o desactiva los datos y el Wi-Fi.
3. Abre nuevamente **Mi biblioteca**.

**Resultado esperado:** las películas guardadas y sus datos siguen visibles. Es posible que los pósters no carguen porque necesitan internet.

### 11. Comprobar los recordatorios

1. Deja al menos una película en estado **"por ver"** (no la marques como vista).
2. Si no aparece la notificación, entra a **Mi biblioteca** y pulsa **Activar notificaciones**.
3. Acepta el permiso de notificaciones.

**Resultado esperado:** la app muestra un recordatorio con el texto **"Tienes N películas pendientes por ver en tu biblioteca."**

El recordatorio se revisa automáticamente una vez al día. En la versión de prueba también se ejecuta al abrir la app. Si todas las películas están marcadas como vistas, no aparece ninguna notificación.

---

## Lista rápida de comprobación

- [ ] Puedo buscar películas por nombre.
- [ ] Puedo ver el detalle de una película.
- [ ] Puedo guardar una película en mi biblioteca.
- [ ] No puedo guardar dos veces la misma película.
- [ ] Puedo marcar una película como vista o pendiente.
- [ ] Puedo calificar una película vista.
- [ ] No puedo calificar una película que no está marcada como vista.
- [ ] Puedo quitar una película de mi biblioteca.
- [ ] Mi biblioteca se conserva al cerrar y volver a abrir la app.
- [ ] Puedo consultar mi biblioteca sin internet.
- [ ] Puedo activar las notificaciones desde Mi biblioteca.
- [ ] Recibo un recordatorio cuando tengo películas pendientes.

---

