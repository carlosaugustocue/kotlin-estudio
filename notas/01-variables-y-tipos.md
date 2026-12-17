# Lección 01 — Variables y tipos básicos

Código de ejemplo: [`01-fundamentos/Variables.kt`](../01-fundamentos/Variables.kt)

## 1. Tres formas de declarar

| Palabra | Significado | ¿Se reasigna? | Cuándo se conoce el valor |
|---|---|---|---|
| `val` | *value*, de solo lectura | ❌ | En ejecución |
| `var` | *variable* | ✅ | En ejecución |
| `const val` | constante de compilación | ❌ | Al compilar (solo tipos básicos y `String`, en el nivel superior o dentro de un `object`) |

```kotlin
const val NOTA_MINIMA = 3.0   // fija para siempre, se "pega" en el bytecode
val nombre = "Carlos"         // se asigna una vez
var semestre = 5              // puede cambiar
semestre = 6                  // ✅
nombre = "Otro"               // ❌ Val cannot be reassigned
```

> **Regla de oro:** usa `val` por defecto y cambia a `var` solo cuando de verdad necesites reasignar. El código con menos estado mutable tiene menos errores. IntelliJ incluso te sugiere cambiar `var` por `val` cuando puede.

### `val` ≠ inmutable
`val` impide **reasignar la referencia**, pero el objeto al que apunta puede cambiar por dentro:
```kotlin
val lista = mutableListOf("Kotlin")
lista.add("Java")        // ✅ cambia el contenido
lista = mutableListOf()  // ❌ no se reasigna
```
Equivale al `final` de Java.

## 2. Inferencia de tipos

Kotlin es de **tipado estático** (los tipos se comprueban al compilar), pero casi nunca tienes que escribirlos:

```kotlin
val edad = 20              // Int (inferido)
val promedio: Double = 4.1 // explícito
val activo: Boolean        // sin valor inicial → el tipo es obligatorio
activo = true
```

El tipo de una `var` **no cambia** nunca:
```kotlin
var x = 5
x = "cinco"   // ❌ Type mismatch: inferred type is String but Int was expected
```

## 3. Tipos numéricos

| Tipo | Bits | Rango aprox. | Literal |
|---|---|---|---|
| `Byte` | 8 | -128 … 127 | `val b: Byte = 1` |
| `Short` | 16 | -32 768 … 32 767 | `val s: Short = 1` |
| **`Int`** | 32 | ±2 100 millones | `42` (por defecto) |
| `Long` | 64 | ±9 trillones | `42L` |
| `Float` | 32 | ~6-7 dígitos | `3.14f` |
| **`Double`** | 64 | ~15-16 dígitos | `3.14` (por defecto) |

Más literales: `1_000_000` (guiones bajos para leer mejor), `0xFF` (hexadecimal), `0b1010` (binario). **No hay literales octales.**

Si el número no cabe en `Int`, se infiere `Long` automáticamente: `val l = 9_000_000_000`.

### Sin signo
`UByte`, `UShort`, `UInt`, `ULong` con sufijo `u`: `val u = 4_000_000_000u`.

## 4. No hay conversiones implícitas (¡diferencia con Java!)

En Java `long l = unInt;` funciona. En Kotlin **no**:
```kotlin
val i: Int = 10
val l: Long = i            // ❌
val l: Long = i.toLong()   // ✅
```
Funciones: `toByte()`, `toShort()`, `toInt()`, `toLong()`, `toFloat()`, `toDouble()`, `toString()`.

Desde texto:
```kotlin
"42".toInt()           // 42
"abc".toInt()          // 💥 NumberFormatException
"abc".toIntOrNull()    // null, la forma segura
```

En una operación aritmética sí se mezclan tipos: `Int + Long` da `Long` e `Int + Double` da `Double`.

## 5. Trampas aritméticas

```kotlin
7 / 2          // 3   ← división entera si ambos son enteros
7 / 2.0        // 3.5
7 % 2          // 1   (residuo)
0.1 + 0.2      // 0.30000000000000004  ← imprecisión de coma flotante (IEEE 754)
Int.MAX_VALUE + 1  // -2147483648  ← desbordamiento silencioso
```
💡 Para dinero o cálculos exactos se usa `java.math.BigDecimal`.

## 6. `Boolean` y `Char`

```kotlin
val aprobado: Boolean = promedio >= 3.0
aprobado && activo   // Y lógico (cortocircuito)
aprobado || activo   // O lógico (cortocircuito)
!aprobado            // negación

val letra: Char = 'K'   // comillas SIMPLES; "K" sería String
letra.code              // 75 (Unicode)
letra + 1               // 'L'
letra.isDigit()         // false
```
`Char` **no es un número** en Kotlin (en Java sí): `val c: Char = 65` es un error.

## 7. Todo es un objeto… pero eficiente

En Kotlin no existen `int` e `Integer` por separado: solo `Int`. Por eso puedes escribir `5.toString()` o `3.14.toInt()`.
Al compilar, el compilador usa **primitivos de la JVM** (`int`, `double`) siempre que puede, y solo usa la versión objeto (`Integer`) cuando hace falta, por ejemplo con `Int?` (nulable) o dentro de colecciones.

## 8. Tipos especiales (adelanto)

| Tipo | Qué es |
|---|---|
| `Any` | La raíz de todos los tipos no nulables (como `Object` en Java) |
| `Unit` | "No devuelve nada útil" (como `void`) |
| `Nothing` | "Nunca devuelve": por ejemplo, una función que siempre lanza una excepción |

Los veremos con detalle más adelante.

## 9. Convenciones de nombres

- Variables y funciones: `camelCase` → `notaFinal`
- Constantes (`const val`): `UPPER_SNAKE_CASE` → `NOTA_MINIMA`
- Clases: `PascalCase` → `Estudiante`

## Resumen

- `val` por defecto, `var` si hace falta y `const val` para constantes fijas.
- El tipo se infiere, pero **nunca cambia**.
- Las conversiones son **explícitas** (`toLong()`, `toInt()`…).
- `/` entre enteros trunca. `Double` tiene imprecisión.
- `Char` no es un número.

➡️ Ejercicio: [`ejercicios/01-variables.md`](../ejercicios/01-variables.md)
