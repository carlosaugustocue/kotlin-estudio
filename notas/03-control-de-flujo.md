# Lección 03 — Control de flujo

Código de ejemplo: [`01-fundamentos/ControlDeFlujo.kt`](../01-fundamentos/ControlDeFlujo.kt)

## Idea clave: expresiones vs sentencias

- Una **sentencia** *hace* algo (`println(...)`).
- Una **expresión** *produce un valor* (`2 + 3`).

En Kotlin, `if`, `when` y `try` son **expresiones**: devuelven un valor que puedes guardar. En Java son solo sentencias. Por eso Kotlin no necesita el operador ternario.

> La asignación (`x = 5`) **no** es una expresión en Kotlin: `if (x = 5)` no compila. Así se evita un error clásico de C y Java.

---

## 1. `if`

```kotlin
// Sentencia
if (nota >= 3.0) println("Aprobó") else println("Reprobó")

// Expresión (reemplaza al ternario de Java: cond ? a : b)
val estado = if (nota >= 3.0) "Aprobado" else "Reprobado"

// Con bloques: el valor es la ÚLTIMA línea del bloque
val mensaje = if (nota >= 4.5) {
    println("calculando...")
    "Excelente"            // ← este es el valor
} else if (nota >= 3.0) {
    "Bien"
} else {
    "A recuperar"
}
```
⚠️ Usado como expresión, el `else` es **obligatorio**: el compilador necesita un valor para todos los casos.

---

## 2. `when` ⭐

Reemplaza al `switch` de Java, pero sin `break` y sin el problema de que la ejecución "se caiga" al caso siguiente (*fall-through*).

### 2.1 Con sujeto
```kotlin
val nombreDia = when (dia) {
    1 -> "Lunes"
    2 -> "Martes"
    6, 7 -> "Fin de semana"      // varios valores separados por coma
    else -> "Inválido"
}
```

### 2.2 Con rangos y colecciones
```kotlin
when (nota) {
    in 4.5..5.0  -> "A"
    in 4.0..<4.5 -> "B"
    !in 0.0..5.0 -> "Nota inválida"
    else -> "C o menos"
}
```

### 2.3 Sin sujeto: un `if-else-if` más legible
```kotlin
val clima = when {
    temperatura < 10 -> "Frío"
    temperatura < 25 -> "Templado"
    else -> "Calor"
}
```
Se evalúa de arriba abajo y gana la **primera** condición verdadera.

### 2.4 Con tipos (`is`) y *smart cast*
```kotlin
fun describir(x: Any) = when (x) {
    is Int    -> "el doble es ${x * 2}"   // aquí x ya es Int
    is String -> "tiene ${x.length} letras" // aquí x ya es String
    else      -> "otra cosa"
}
```
**Smart cast**: después de comprobar `is Int`, el compilador **sabe** que `x` es `Int` y no hace falta convertirlo. En Java tendrías que escribir `((Integer) x)`.

### 2.5 Capturar el sujeto en una variable
```kotlin
when (val edad = readln().toIntOrNull()) {
    null     -> println("no es número")
    in 0..17 -> println("$edad: menor")
    else     -> println("$edad: mayor")
}
// edad solo existe dentro del when
```

### 2.6 Condiciones de guarda (Kotlin 2.2+)
Añaden una condición extra a una rama, con `if`:
```kotlin
when (n) {
    in 1..100 if n % 2 == 0 -> "positivo par"
    in 1..100               -> "positivo impar"
    else                    -> "fuera de rango"
}
```

### 2.7 Exhaustividad
Si usas `when` como expresión, debe cubrir **todos** los casos, normalmente con `else`. Con `enum`, `Boolean` y `sealed class` el compilador puede comprobar que cubriste todo **sin** `else`. Lo veremos en la lección 09.

---

## 3. Rangos y progresiones

| Expresión | Resultado | Notas |
|---|---|---|
| `1..5` | 1, 2, 3, 4, 5 | incluye ambos extremos |
| `1..<5` | 1, 2, 3, 4 | excluye el final (Kotlin 1.9+) |
| `1 until 5` | 1, 2, 3, 4 | forma clásica de `..<` |
| `5 downTo 1` | 5, 4, 3, 2, 1 | descendente |
| `0..20 step 5` | 0, 5, 10, 15, 20 | con salto |
| `'a'..'e'` | a, b, c, d, e | también con `Char` |
| `5..1` | **vacío** ⚠️ | para bajar usa `downTo` |

Útiles: `x in 1..10`, `(1..10).sum()`, `.count()`, `.reversed()`, `.toList()` y `valor.coerceIn(0, 100)`, que limita un valor a un rango.

Un rango no crea una lista en memoria: guarda solo el inicio, el fin y el paso.

---

## 4. Bucles

### 4.1 `for`: siempre recorre algo
No existe el `for (int i = 0; i < n; i++)` de Java. En su lugar:
```kotlin
for (i in 0..<n) { }                 // 0 a n-1
for (i in 10 downTo 0 step 2) { }
for (materia in materias) { }         // colección
for (c in "Kotlin") { }               // caracteres
for (i in materias.indices) { }       // índices 0..size-1
for ((i, m) in materias.withIndex()) { }  // índice y valor a la vez
```

### 4.2 `while` y `do-while`
```kotlin
while (cuenta > 0) { cuenta-- }        // puede ejecutarse 0 veces

do {
    val entrada = readln()
} while (entrada != "salir")           // se ejecuta AL MENOS 1 vez
```
En un `do-while`, las variables declaradas dentro del bloque **sí** se ven en la condición.

### 4.3 `repeat`
```kotlin
repeat(3) { vuelta -> println("vuelta $vuelta") }   // vuelta = 0, 1, 2
```

### 4.4 `break` y `continue`
- `continue`: salta a la siguiente vuelta.
- `break`: sale del bucle.

### 4.5 Etiquetas para bucles anidados
```kotlin
externo@ for (fila in 1..3) {
    for (col in 1..3) {
        if (col == 2) continue@externo   // siguiente fila
        if (fila == 3) break@externo     // sale de ambos bucles
    }
}
```
Una etiqueta es `nombre@` delante del bucle, y se usa con `break@nombre` o `continue@nombre`.

---

## Comparación rápida con Java

| Java | Kotlin |
|---|---|
| `c ? a : b` | `if (c) a else b` |
| `switch` + `case` + `break` | `when` + `->` |
| `case 6: case 7:` | `6, 7 ->` |
| `default:` | `else ->` |
| `instanceof` + cast | `is` + smart cast |
| `for (int i=0; i<n; i++)` | `for (i in 0..<n)` |
| `for (int i=n; i>=0; i--)` | `for (i in n downTo 0)` |

## Resumen

- `if` y `when` **devuelven valores**: úsalos para asignar.
- `when` reemplaza al `switch` y a las cadenas de `if-else`, y entiende valores, rangos, tipos y guardas.
- *Smart cast*: después de `is`, el tipo ya está convertido.
- Rangos: `..`, `..<`, `downTo`, `step`.
- `for` recorre cosas; no hay `for` estilo C.
- Las etiquetas `@` controlan bucles anidados.

➡️ Ejercicio: [`ejercicios/03-control-de-flujo.md`](../ejercicios/03-control-de-flujo.md)
