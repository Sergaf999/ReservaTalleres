
# ReservaTalleres - Práctica 3

Proyecto grupal de Desarrollo de Aplicaciones Android.

## 1. Reparto del trabajo

Sergio:
- MainActivity.java
- activity_main.xml
- Creación del proyecto, GitHub e integración.

Ana:
- ReservaActivity.java
- activity_reserva.xml
- Configuración y validación de la reserva.

Nelson:
- ResumenActivity.java
- activity_resumen.xml
- Resumen, envío, pruebas y recopilación de la memoria.

## 2. Configuración del proyecto

- Lenguaje: Java.
- Diseño: XML con LinearLayout.
- Minimum SDK: API 24.
- Package: com.example.reservatalleres.
- Almacenamiento: SharedPreferences.

El código inicial de las actividades es el generado
por defecto por Android Studio. Cada integrante deberá
adaptar su código Java y XML.

No utilizar ConstraintLayout ni TableLayout.

## 3. SharedPreferences

Todos utilizaremos el mismo archivo de preferencias:

getSharedPreferences("ReservaTalleres", MODE_PRIVATE);

Las claves y los tipos serán los siguientes:

| Clave | Tipo | Responsable |
|---|---|---|
| nombre | String | Sergio |
| correo | String | Sergio |
| telefono | String | Sergio |
| notificaciones | boolean | Sergio |
| informacion | boolean | Sergio |
| taller | String | Ana |
| modalidad | String | Ana |
| material | boolean | Ana |
| certificado | boolean | Ana |
| plazas | int | Ana |
| fecha | String | Ana |
| hora | String | Ana |
| condiciones | boolean | Ana |

Nelson recuperará estos datos para mostrar el resumen.

Sergio y Ana también recuperarán sus propios datos
para conservar los formularios.

Formato de fecha: dd/MM/yyyy.
Formato de hora: HH:mm.
Modalidad: Presencial u Online.

No cambiar los nombres ni los tipos de las claves.

No utilizar clear() sobre todas las preferencias,
ya que eliminaría también los datos de otras pantallas.

## 4. Navegación

MainActivity -> ReservaActivity -> ResumenActivity

Para avanzar utilizaremos Intent.
Para retroceder utilizaremos finish().

Los datos deben conservarse al volver a las
pantallas anteriores y al cerrar la aplicación.

## 5. Diseño común

- LinearLayout principal vertical.
- ScrollView cuando sea necesario.
- Padding general de 16dp.
- Títulos principales de 24sp y negrita.
- Títulos secundarios de 18sp.
- Texto normal de 16sp.
- Separación entre elementos de 8dp o 12dp.
- Botones con el mismo estilo.
- Utilizar layout_weight en filas horizontales.
- Respetar los identificadores del enunciado.

## 6. Organización en GitHub

Ramas:
- main: proyecto principal.
- sergio: desarrollo de Sergio.
- ana: desarrollo de Ana.
- nelson: desarrollo de Nelson.

Cada persona trabajará únicamente en su rama
y modificará sus archivos asignados.

No modificar archivos comunes, Gradle,
dependencias o AndroidManifest sin avisar.

Antes de subir cambios, comprobar que el
proyecto compila correctamente.

Al terminar, crear un Pull Request hacia main.

## 7. Entrega individual

Cada integrante deberá aportar:

- Capturas de su código Java.
- Capturas de su código XML.
- Explicación del funcionamiento de su código.
- Capturas de su pantalla funcionando.
- Problemas encontrados y soluciones aplicadas.

Nelson recopilará las aportaciones para la memoria.

## 8. Objetivo

Completar todos los requisitos obligatorios antes
de realizar mejoras opcionales.
