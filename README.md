# Administrador de Colaboradores

Aplicación de consola en Java que administra los colaboradores de una empresa: permite ingresarlos, ver su ficha, desactivarlos y revisar el estado de la empresa.

> Proyecto académico desarrollado para el Examen Final del ramo Programación Orientada a Objetos (IF103), Instituto Profesional San Sebastián. Trabajo individual de Olga Mendez.

## Tecnologías

Java 21 (Eclipse Temurin), Maven, IntelliJ IDEA, Git y GitHub.

## Cómo ejecutar

Abrir el proyecto en IntelliJ con JDK 21. Ejecutar `app.Main` abre directamente el menú interactivo, con 6 colaboradores precargados (2 de ellos inactivos). Ejecutar `app.CasosDePrueba` muestra por consola los 39 casos de prueba.

## Pruebas automáticas

Las pruebas JUnit 5 están en `src/test/java`. Ejecútalas con clic derecho en `src/test/java` > **Run 'All Tests'**, o desde la terminal con `mvn test`.

## Menú

| Opción                  | Qué pide | Qué muestra o realiza |
|-------------------------|---|---|
| 1. Ingresar Colaborador | RUT, nombre(s), apellidos, género, fechas de nacimiento e ingreso, cargo, departamento y sueldo base. | Valida los datos, registra el colaborador y muestra su resumen. |
| 2. Ver Colaborador      | RUT del colaborador. | Muestra su ficha con datos personales, laborales, sueldo líquido y estado. |
| 3. Eliminar Colaborador | RUT del colaborador y confirmación de desactivación (S/N). | Desactiva al colaborador sin borrarlo; informa el total de colaboradores registrados. |
| 4. Estado de la Empresa | No pide datos. | Muestra por separado las listas de colaboradores activos e inactivos. |
| 5. Salir                | No pide datos. | Finaliza la aplicación. La aplicación solo termina con la opción 5. |

## Estructura del proyecto

```text
src/main/java/
├── app/
│   ├── Main.java                         # Inicia el menú interactivo.
│   ├── DatosDeEjemplo.java               # Crea la empresa con colaboradores de ejemplo.
│   ├── CasosDePrueba.java                # Ejecuta los 39 casos de prueba por consola.
│   ├── Menu.java                         # Implementa el menú interactivo de consola.
│   └── DemostracionErrores.java           # Expone ejemplos de errores y su manejo.
├── colaboradores/
│   ├── Persona.java                      # Define los datos y comportamientos comunes de una persona.
│   ├── Genero.java                       # Enumera los géneros disponibles y sus opciones.
│   ├── Colaborador.java                  # Modela al colaborador, sus validaciones y cálculos de sueldo.
│   ├── Empresa.java                      # Administra colaboradores, búsquedas y estados.
│   ├── ColaboradorInactivoException.java  # Representa operaciones sobre colaboradores inactivos.
│   ├── ColaboradorNoEncontradoException.java # Representa búsquedas sin coincidencia.
│   └── RutDuplicadoException.java         # Representa el intento de registrar un RUT existente.
└── excepciones/
    ├── ExcepcionNegocio.java              # Excepción base abstracta del dominio.
    ├── DatoInvalidoException.java          # Indica que un dato no cumple las reglas.
    ├── FechaInvalidaException.java         # Indica que una fecha no es válida.
    ├── RutInvalidoException.java            # Indica que el formato o verificador del RUT no es válido.
    ├── Validador.java                      # Centraliza validaciones y conversiones de datos.
    └── package-info.java                  # Documenta la librería reutilizable de excepciones.
```

## Reglas de negocio

- **RUT:** se ingresa sin puntos ni guion; se valida el dígito verificador con módulo 11; no puede comenzar con 0 y no se repite. Se muestra con formato `XX.XXX.XXX-X`.
- **Nombre y apellidos:** solo letras (incluidas tildes y ñ) y espacios, con un mínimo de 2 caracteres. El nombre completo se muestra en el orden indicado por la consigna: Nombre, Apellido_M, Apellido_P.
- **Fechas:** formato `DD-MM-YYYY` con guiones; deben existir en el calendario.
- **Edad:** entre 18 y 100 años; el colaborador debe tener al menos 18 años a la fecha de ingreso, y la fecha de ingreso no puede ser futura.
- **Sueldo líquido:** imponible = sueldo base + gratificación ($75.000); salud (7 %) y AFP (10 %) se descuentan del imponible, como en una liquidación de sueldo real; colación ($20.000) y locomoción ($35.000) son haberes no imponibles. Los porcentajes se redondean con `Math.round`. Ejemplo: base $500.000 → líquido $532.250.

## Conceptos de POO aplicados

| Concepto | Dónde se aplica |
|---|---|
| Clases, atributos y métodos | `Persona`, `Colaborador`, `Empresa` y las demás clases modelan entidades, datos y operaciones del sistema. |
| Getters y setters con validación | Las clases exponen métodos de acceso; los setters de datos modificables validan los nuevos valores antes de asignarlos. |
| Encapsulamiento | Los atributos son `private`; `Empresa` entrega copias de sus listas de colaboradores activos e inactivos. |
| Abstracción | `Persona` es abstracta porque el sistema administra personas como colaboradores, no personas genéricas. |
| Herencia | `Colaborador` extiende `Persona`; las excepciones de dominio heredan de `ExcepcionNegocio`. |
| Polimorfismo | `getResumen()` se declara en `Persona` y se implementa en `Colaborador`. |
| Modificadores `public`, `abstract` y `final` | `public` permite usar las clases y métodos desde otros componentes; `abstract` define la base incompleta `Persona` y la base de excepciones; `final` evita subclases donde no se requieren (por ejemplo, `Colaborador`) y protege utilidades como `Main` y `Validador` de ser extendidas. |
| Enum | `Genero` representa un conjunto fijo de opciones y convierte la selección numérica en su valor correspondiente. |
| Código reutilizable | El paquete `excepciones` reúne validaciones y excepciones reutilizadas en el modelo y el menú. |

## Manejo de excepciones

Jerarquía: `RuntimeException` ← `ExcepcionNegocio` (abstracta) ← `DatoInvalidoException`, `FechaInvalidaException`, `RutInvalidoException`, `ColaboradorInactivoException`, `ColaboradorNoEncontradoException` y `RutDuplicadoException`.

El menú usa `try/catch` con capturas específicas y `finally` cuando corresponde. No usa `catch (Exception e)`; ese tipo de captura aparece solo en `DemostracionErrores` con fines demostrativos. `DemostracionErrores` también distingue errores sintácticos, de tipos y lógicos.

El menú lee todos los datos con un único método genérico `leer(mensaje, validación)`, que recibe la validación como lambda y repite la pregunta mientras se lance una `ExcepcionNegocio`.

## Librería reutilizada

Se reutilizó la librería excepciones desarrollada en la Evaluación 3 (proyecto AppCuentaCorriente), tal como fue diseñada para ser reutilizada en otros proyectos. En el examen final se adaptó el formato de fecha a DD-MM-YYYY y se agregaron la validación y el formato del RUT chileno, `validarTextoAlfanumerico`, `parsearSiNo` y `formatearMonto`.

## Avance del proyecto

- [x] Etapa 0: proyecto base y librería reutilizada.
- [x] Etapa 1: librería adaptada, casos 1 a 13.
- [x] Etapa 2: modelo: `Persona`, `Genero`, `Colaborador` y sueldo líquido.
- [x] Etapa 3: `Empresa` y menú.
- [x] Etapa 4: demostraciones de errores.
- [x] Ajustes finales por pruebas manuales.
