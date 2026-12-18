# Ejercicio 02 — Operadores y strings

Crea `ejercicios/Ejercicio02.kt` o scripts `.main.kts`.

## A. Predice antes de ejecutar ✍️
```kotlin
var x = 10
println(x++ + ++x)
println(x)

val a = "Hola"
val b = "Ho" + "la".lowercase()
println(a == b)
println(a === b)

println(5 > 3 && 2 > 4 || 1 == 1)
println("Kotlin".substring(1, 4))
println("  espacio  ".length)
println("  espacio  ".trim().length)
println("ab".repeat(2) + 'c')
println(6 and 3)
println(1 shl 4)
```

## B. Generador de correo institucional
Lee por teclado (`readln()`) el **nombre** y el **apellido**, y genera:
```
Correo: carlos.augusto@cue.edu.co
Usuario: CARLOS_AUGUSTO
Iniciales: C.A.
```
Requisitos: quitar los espacios sobrantes y pasar a minúsculas o mayúsculas según el caso. Pista: `trim()`, `lowercase()`, `first()`.

## C. Boletín de notas
Con `val materias = listOf("Matemáticas", "Programación", "Inglés")` y `val notas = listOf(3.456, 4.8, 2.9)`, imprime una tabla alineada con `format` y `buildString`:
```
Materia         | Nota | Estado
----------------+------+----------
Matemáticas     | 3.46 | Aprobado
Programación    | 4.80 | Aprobado
Inglés          | 2.90 | Reprobado
```
Pista: `"%-15s | %4.2f | %s".format(...)`, `"-".repeat(16)`.

## D. Palíndromo
Lee una frase y responde si es palíndromo, ignorando espacios y mayúsculas.
`"Anita lava la tina"` → `true`.
Pista: `replace(" ", "")`, `lowercase()`, `reversed()`, `==`.

## E. Reto: contador
Dado un texto, cuenta **vocales**, **consonantes**, **dígitos** y **espacios** recorriéndolo con `for (c in texto)`.
Pista: `c in "aeiou"`, `c.isLetter()`, `c.isDigit()`, `c.isWhitespace()`, `c.lowercaseChar()`.
