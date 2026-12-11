# Taller práctico: Layouts en Android Studio

Proyecto que pone en práctica los principales layouts de Android: LinearLayout, RelativeLayout, ConstraintLayout, FrameLayout y GridLayout.

Desde la pantalla **Home** cada botón abre un ejercicio:

| Botón | Ejercicio | Layout |
|---|---|---|
| Ej 1 | Tarjeta de perfil | `ejercicio1.xml` (LinearLayout) |
| Ej 2 | Tarjeta de noticia | `ejercicio2.xml` (RelativeLayout) |
| Ej 3 | Pantalla de login | `ejercicio3.xml` (ConstraintLayout) |
| Ejercicio 4 | Ícono con insignia y banner | `ejercicio4.xml` (FrameLayout) |
| Ejercicio 5 | Calculadora básica | `ejercicio5.xml` (GridLayout) |

Las explicaciones de cada tarea están en comentarios dentro de los archivos XML (`app/src/main/res/layout/`).

## Capturas

_(Agregar aquí las capturas de cada ejercicio en el emulador.)_

## Preguntas de verificación

**1. ¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?**
Permite hacer pantallas complejas con una jerarquía plana, es decir, todas las vistas dentro de un solo layout y sin anidar. Cada vista se ubica con restricciones respecto a otras vistas o al padre. Así la interfaz se dibuja más rápido y se adapta mejor a distintos tamaños de pantalla. También trae herramientas como guidelines, chains y bias.

**2. ¿Para qué sirve usar 0dp junto con layout_weight?**
Con `0dp`, el ancho (o alto) no depende del contenido sino solo del peso, y el espacio se reparte en proporción a los pesos. Por ejemplo, dos botones con peso 1 quedan exactamente del mismo ancho. Además, Android mide menos veces, lo que mejora el rendimiento.

**3. ¿Cuál es la diferencia entre gravity y layout_gravity?**
- `gravity`: ubica el contenido dentro de la vista. Por ejemplo, el texto alineado a la derecha dentro de un TextView.
- `layout_gravity`: ubica la vista dentro de su padre. Por ejemplo, la insignia en la esquina de un FrameLayout.

**4. ¿Por qué se recomienda usar dp para medidas y sp para texto?**
- `dp` (píxeles independientes de la densidad) mantiene el mismo tamaño físico en pantallas con distinta densidad de píxeles.
- `sp` funciona igual que `dp`, pero además respeta el tamaño de letra que el usuario elige en la configuración del teléfono. Esto es importante para la accesibilidad.

**5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
Cada nivel de anidación obliga a Android a medir y dibujar más veces. Por eso la interfaz se vuelve más lenta (sobre todo en listas y teléfonos de gama baja) y el XML es más difícil de mantener. Se evita así:
- Usar ConstraintLayout para mantener la jerarquía plana.
- Quitar los layouts que no aportan nada.
- Usar `<merge>` e `<include>` para reutilizar partes del diseño.
- Revisar la jerarquía con el Layout Inspector de Android Studio.
