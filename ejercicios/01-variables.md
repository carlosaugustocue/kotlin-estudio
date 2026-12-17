# Ejercicio 01 — Variables y tipos

Crea el archivo `ejercicios/Ejercicio01.kt` (o un script `ejercicio01.main.kts`) y resuelve:

## A. Ficha del estudiante
Declara, eligiendo bien entre `val`, `var` y `const val`:
- el nombre de la universidad (no cambia nunca),
- tu nombre,
- tu semestre actual (luego súmale 1),
- tres notas `Double`.

Calcula el promedio e imprime:
```
Estudiante: <nombre> — Semestre <n>
Promedio: <x>
¿Aprobado?: true/false   (nota mínima 3.0)
```

## B. Predice antes de ejecutar ✍️
Escribe en un comentario qué crees que imprime cada línea y **luego** compruébalo:
```kotlin
println(10 / 3)
println(10 / 3.0)
println(10 % 3)
println(1_000 * 1_000 * 1_000 * 3)
println(1_000L * 1_000 * 1_000 * 3)
println('A' + 2)
println("5" + 3)
println("12".toInt() + 3)
println("doce".toIntOrNull())
```

## C. ¿Compila o no? ✍️
Para cada línea, ¿compila? Si no, ¿por qué?
```kotlin
val a = 5
a = 6

var b = 5
b = 5.5

val c: Long = 5
val d: Int = 5
val e: Long = d

val f: Char = 65
const val G = "hola"   // dentro de main()
```

## D. Reto
Una variable `segundos = 100_000`. Calcula e imprime cuántos **días, horas, minutos y segundos** son, usando solo `/` y `%`.
Resultado esperado: `1 d, 3 h, 46 min, 40 s`
