# Lección 00 — Historia y ecosistema de Kotlin

## 1. ¿Quién lo creó y por qué?

Kotlin nació en **JetBrains**, la empresa que hace IntelliJ IDEA, PyCharm, Android Studio (base), etc.

Hacia **2010** JetBrains tenía millones de líneas de código en **Java** y sentía sus límites:

- **Verbosidad**: getters, setters, `equals`, `hashCode`, `toString`… código repetitivo en cada clase.
- **`NullPointerException`**: el error más común en Java. Tony Hoare, quien inventó la referencia nula en 1965, la llamó *"mi error de mil millones de dólares"*.
- **Evolución lenta** de Java en esos años (Java 7 tardó cinco años en salir; las lambdas llegaron hasta Java 8 en 2014).
- Las alternativas existentes no los convencían: **Scala** era potente pero compilaba lento y era complejo; **Groovy** era dinámico (errores en tiempo de ejecución).

Objetivo: un lenguaje **pragmático**, **conciso**, **seguro frente a nulos** y **100 % interoperable con Java**, que compilara tan rápido como Java.

## 2. El nombre

Igual que *Java* es una isla de Indonesia, **Kotlin es una isla** en el golfo de Finlandia, cerca de San Petersburgo (Rusia), donde estaba el equipo de desarrollo original.

## 3. Personas clave

| Persona | Rol |
|---|---|
| **Andrey Breslav** | Diseñador principal (2010–2020) |
| **Dmitry Jemerov** | Uno de los iniciadores del proyecto |
| **Roman Elizarov** | Líder del proyecto (2020–2023), creador de las coroutines |
| **Michail Zarečenskij** | Diseñador principal desde 2023 |

## 4. Línea de tiempo

| Año | Hito |
|---|---|
| **2010** | JetBrains empieza el "Project Kotlin" |
| **2011** | Se anuncia públicamente en el *JVM Language Summit* |
| **2012** | Se libera como código abierto (licencia Apache 2) |
| **2016** | **Kotlin 1.0**: primera versión estable, con compromiso de compatibilidad |
| **2017** | **Google I/O**: Android lo adopta como lenguaje oficial. Kotlin 1.1 trae Kotlin/JS y coroutines (experimentales) |
| **2018** | Kotlin 1.3: coroutines estables. Se crea la **Kotlin Foundation** (JetBrains + Google) |
| **2019** | Google declara Android **"Kotlin-first"**: las APIs y la documentación nuevas salen primero en Kotlin |
| **2021** | **Jetpack Compose** 1.0: interfaces de Android 100 % escritas en Kotlin |
| **2023** | **Kotlin Multiplatform (KMP)** estable |
| **2024** | **Kotlin 2.0** con el nuevo compilador **K2** (hasta ~2× más rápido) |
| **2025** | Compose Multiplatform para iOS estable |
| **Hoy** | Tenemos instalada la versión **2.5.0** |

## 5. ¿Dónde corre Kotlin? (los "targets")

Kotlin es **un lenguaje y varios destinos**:

```
                ┌──► Kotlin/JVM    → bytecode .class/.jar  (servidores, Android, escritorio)
código .kt ──►  ├──► Kotlin/JS     → JavaScript            (navegador, Node)
  kotlinc       ├──► Kotlin/Wasm   → WebAssembly           (navegador moderno)
                └──► Kotlin/Native → binario nativo (LLVM) (iOS, macOS, Linux, Windows)
```

**Kotlin Multiplatform** permite compartir la lógica (modelos, red, base de datos) entre Android, iOS, web y escritorio, y escribir solo lo específico de cada plataforma.

## 6. ¿Dónde se usa en la industria?

- **Android**: más del 95 % de las 1000 apps principales de Google Play usan Kotlin.
- **Backend**: Spring Boot (soporte de primera clase), **Ktor** (framework de JetBrains).
- **Multiplataforma**: Netflix, McDonald's, Cash App, Philips y otras comparten código con KMP.
- **Herramientas**: los scripts de build de **Gradle** (`build.gradle.kts`) se escriben en Kotlin.

## 7. Filosofía del lenguaje

1. **Pragmático**: resuelve problemas reales y no busca ser académico.
2. **Conciso**: menos código repetitivo.
3. **Seguro**: el sistema de tipos distingue `String` de `String?` (nulable).
4. **Interoperable**: llama a Java y Java lo llama a él, en el mismo proyecto.
5. **Buenas herramientas**: lo hace una empresa de IDEs, así que el soporte en IntelliJ es excelente.

## 8. Comparación rápida con Java

```java
// Java
public class Persona {
    private final String nombre;
    private final int edad;
    public Persona(String nombre, int edad) { this.nombre = nombre; this.edad = edad; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    // + equals(), hashCode(), toString() ... ~40 líneas más
}
```

```kotlin
// Kotlin: genera lo mismo, incluidos equals, hashCode, toString y copy
data class Persona(val nombre: String, val edad: Int)
```

## 9. Cómo se ejecuta un programa Kotlin (JVM)

```
HolaMundo.kt ──kotlinc──► HolaMundoKt.class ──(+ kotlin-stdlib)──► hola.jar ──java -jar──► JVM
```

- `kotlinc` es el compilador.
- `-include-runtime` mete la **librería estándar de Kotlin** dentro del `.jar`.
- La **JVM** (la misma de Java, en tu caso Java 17) ejecuta el bytecode.
- `fun main()` en un archivo `HolaMundo.kt` se convierte en la clase `HolaMundoKt` con un método `static main`. Así es como Java lo "ve".

## Ejercicio

Ver `ejercicios/00-primer-programa.md`.
