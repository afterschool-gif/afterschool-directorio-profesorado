# After School · Directorio de profesorado

Aplicación de escritorio para registrar y gestionar al profesorado de After School: quién es cada profe, cómo contactarle, qué materia da, con qué público trabaja y qué idiomas habla.

Evidencia **GA7-220501096-AA2-EV01** · María José Ordóñez Mendoza · Ficha 3186683 · ADSO, SENA.

## Tecnologías
Java 26 · Swing (JFrame Form de NetBeans) · JDBC con `PreparedStatement` · MySQL · Maven · Git.

## Estructura (MVC)
| Paquete | Clases | Para qué |
|---|---|---|
| `modelo` | `Profesor` | La entidad: atributos privados, constructores, get/set, toString |
| `vista` | `VProfesor` | La ventana: formulario, tabla y botones |
| `controlador` | `Conexion`, `CProfesor`, `ControladorPantallas` | Conexión a MySQL, CRUD y apertura de ventanas |

## CRUD
Registrar (INSERT) · Ver y buscar (SELECT) · Editar (UPDATE con WHERE) · Eliminar (DELETE con WHERE y confirmación).

## Cómo ejecutarlo
1. Crear la tabla `profesor` en la base `afterschool_db` (MySQL).
2. Copiar `db.properties.ejemplo` como `db.properties` y escribir la contraseña de MySQL.
3. Abrir en NetBeans y dar Run.

`db.properties` está en `.gitignore`: la contraseña nunca se sube al repositorio.