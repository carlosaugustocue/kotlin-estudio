# Lección 02 — Operadores, strings y plantillas de texto

Código de ejemplo:
- [`01-fundamentos/Operadores.kt`](../01-fundamentos/Operadores.kt)
- [`01-fundamentos/Strings.kt`](../01-fundamentos/Strings.kt)
- [`01-fundamentos/leer-entrada.main.kts`](../01-fundamentos/leer-entrada.main.kts)

---

## PARTE 1 — Operadores

### 1.1 Aritméticos y de asignación

| Operador | Significado | Función equivalente |
|---|---|---|
| `a + b` | suma | `a.plus(b)` |
| `a - b` | resta | `a.minus(b)` |
| `a * b` | multiplicación | `a.times(b)` |
| `a / b` | división (entera si ambos son enteros) | `a.div(b)` |
| `a % b` | residuo | `a.rem(b)` |
| `a += b` | `a = a + b` (igual con `-=`, `*=`, `/=`, `%=`) | `a.plusAssign(b)` |

### 1.2 Incremento y decremento

```kotlin
var n = 5
println(n++)  // imprime 5 y DESPUÉS n vale 6   (postfijo)
println(++n)  // n vale 7 y DESPUÉS imprime 7   (prefijo)
```

### 1.3 Comparación

`==`, `!=`, `<`, `>`, `<=`, `>=`. También sirven con `String`, que se comparan en orden alfabético: `"abc" < "abd"` es `true`.

### 1.4 ⚠️ `==` vs `===` (diferencia clave con Java)

| | Kotlin | Java |
|---|---|---|
| ¿Mismo **contenido**? | `a == b` | `a.equals(b)` |
| ¿Mismo **objeto** en memoria? | `a === b` | `a == b` |

```kotlin
val s1 = "Kot" + "lin".lowercase()
val s2 = "Kotlin"
s1 == s2    // true   → mismo texto
s1 === s2   // false  → son objetos distintos
```
En Java, comparar strings con `==` es un error clásico. En Kotlin `==` hace lo correcto y además es **seguro con null**: `null == "a"` da `false` y no lanza una excepción.

### 1.5 Lógicos con cortocircuito

`&&` (Y), `||` (O), `!` (NO). Si el lado izquierdo ya decide el resultado, **el derecho no se evalúa**:
```kotlin
divisor != 0 && 10 / divisor > 1   // si divisor es 0, no llega a dividir
```

### 1.6 Rangos e `in` (adelanto de la lección 03)

```kotlin
nota in 3.0..5.0     // ¿está entre 3.0 y 5.0, incluidos?
'k' in 'a'..'z'
7 !in 1..5
```

### 1.7 Bits: palabras en vez de símbolos

| Kotlin | Java |
|---|---|
| `a and b` | `a & b` |
| `a or b` | `a \| b` |
| `a xor b` | `a ^ b` |
| `a shl n` | `a << n` |
| `a shr n` | `a >> n` |
| `a ushr n` | `a >>> n` |
| `a.inv()` | `~a` |

Son **funciones infix**: funciones que se escriben entre dos valores, sin punto ni paréntesis. Más adelante aprenderás a crear las tuyas.

### 1.8 Los operadores son funciones

`a + b` se traduce a `a.plus(b)`. Por eso puedes **sobrecargar operadores** en tus propias clases; por ejemplo, sumar dos vectores con `v1 + v2`. Lo veremos en POO.

### 1.9 Precedencia (de mayor a menor, simplificada)

1. Postfijos: `a++`, `a.b`, `a?.b`
2. Prefijos: `-a`, `!a`, `++a`
3. `*` `/` `%`
4. `+` `-`
5. `..` (rangos)
6. Funciones infix (`and`, `shl`…)
7. `?:` (Elvis)
8. `in`, `!in`, `is`
9. `<` `>` `<=` `>=`
10. `==` `!=` `===`
11. `&&`
12. `||`
13. Asignación: `=`, `+=`…

💡 Ante la duda, **usa paréntesis**. Se leen mejor.

---

## PARTE 2 — Strings

### 2.1 Los `String` son inmutables

Ninguna función modifica el string original: **todas devuelven uno nuevo**.
```kotlin
val s = "hola"
s.uppercase()      // devuelve "HOLA", pero s sigue siendo "hola"
val t = s.uppercase()  // así sí lo guardas
```

### 2.2 Plantillas de texto ⭐

```kotlin
"Hola, $nombre"                         // variable → $
"Tiene ${nombre.length} letras"          // expresión → ${}
"¿Aprobó? ${if (prom >= 3) "Sí" else "No"}"
"Cuesta \$100"                           // $ literal
```
Es mucho más legible que concatenar: `"Hola, " + nombre + ", tienes " + edad`.

### 2.3 Escapes

`\n` (nueva línea), `\t` (tabulador), `\"`, `\'`, `\\`, `\$`, `\uXXXX` (Unicode: `\u00F1` es ñ).

### 2.4 Raw strings `"""`

No procesan escapes: ideales para rutas, JSON, SQL o expresiones regulares. Las plantillas `$` sí funcionan dentro.
```kotlin
val ruta = """C:\Users\carlos\nuevo"""

val sql = """
    SELECT *
    FROM estudiantes
    WHERE nota >= 3.0
""".trimIndent()        // quita la sangría común

val menu = """
    |1. Ver notas
    |2. Salir
""".trimMargin()        // quita todo hasta el |
```

### 2.5 Acceso y recorrido

```kotlin
val s = "Kotlin"
s.length     // 6
s[0]         // 'K'  (un Char)
s.first()    // 'K'
s.last()     // 'n'
for (c in s) print(c)
s[0] = 'k'   // ❌ inmutable
```

### 2.6 Funciones más usadas

| Función | Resultado |
|---|---|
| `trim()` | quita espacios en los extremos |
| `uppercase()` / `lowercase()` | MAYÚSCULAS / minúsculas |
| `replace("a", "b")` | reemplaza |
| `substring(0, 3)` | desde el índice 0 hasta el 3 (sin incluir el 3) |
| `split(" ")` | `List<String>` |
| `contains("x")`, `startsWith`, `endsWith` | `Boolean` |
| `indexOf('x')` | posición, o `-1` |
| `reversed()`, `repeat(3)` | invierte, repite |
| `padStart(3, '0')` | `"7"` → `"007"` |
| `lines()` | divide por saltos de línea |
| `isEmpty()` / `isBlank()` | `""` / `""` o solo espacios |

### 2.7 Comparación

```kotlin
"kotlin" == "Kotlin"                         // false
"kotlin".equals("Kotlin", ignoreCase = true)  // true
"a".compareTo("b")                            // negativo → "a" va antes
```

### 2.8 Concatenación: el orden importa

```kotlin
"Nota: " + 4.5         // ✅ String.plus(Any?) existe
4.5 + " es la nota"    // ❌ Double.plus(String) NO existe
```

### 2.9 Formato

```kotlin
"%.2f".format(4.13333)                  // "4.13" (con configuración regional en español puede salir "4,13")
String.format("%-10s|%5d|", "Kotlin", 42)  // alineación en columnas
```
Códigos: `%d` entero, `%f` decimal, `%s` texto, `%n` salto de línea.

### 2.10 `buildString`: texto en un bucle

Concatenar con `+` dentro de un bucle crea muchos strings intermedios. Es mejor así:
```kotlin
val tabla = buildString {
    for (i in 1..5) append("5 x $i = ${5 * i}\n")
}
```
(Usa un `StringBuilder` por debajo).

---

## PARTE 3 — Leer del teclado

```kotlin
val nombre = readln()                 // lee una línea (String)
val edad = readln().toIntOrNull()     // número seguro: null si no es válido
val linea = readlnOrNull()            // null si se acabó la entrada (EOF)
```

`readln()` apareció en Kotlin 1.6; antes se usaba `readLine()!!`.

Pruébalo: `kotlinc -script leer-entrada.main.kts`

---

## Resumen

- Los operadores son funciones (`+` → `plus`).
- **`==` compara contenido** y **`===` compara referencia** (al revés que en Java).
- Los operadores de bits son palabras: `and`, `or`, `shl`…
- Los `String` son inmutables: cada función devuelve uno nuevo.
- Las plantillas `$x` y `${expr}` sustituyen la concatenación.
- `"""raw"""` con `trimIndent()` sirve para texto de varias líneas.
- `readln()` lee del teclado. Combínalo con `toIntOrNull()`.

➡️ Ejercicio: [`ejercicios/02-operadores-strings.md`](../ejercicios/02-operadores-strings.md)
