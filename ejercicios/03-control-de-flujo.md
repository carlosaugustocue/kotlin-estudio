# Ejercicio 03 — Control de flujo

Crea `ejercicios/Ejercicio03.kt`.

## A. Predice la salida ✍️
```kotlin
for (i in 10 downTo 1 step 3) print("$i ")
println()
for (i in 1..<4) print("$i ")
println()
for (i in 5..1) print("$i ")      // ¿qué imprime?
println("fin")

val x = 7
val r = when {
    x > 5 -> "grande"
    x > 3 -> "mediano"
    else -> "pequeño"
}
println(r)

var n = 0
do { n++ } while (n < 0)
println(n)

externo@ for (i in 1..3) {
    for (j in 1..3) {
        if (i * j == 4) break@externo
        print("$i$j ")
    }
}
```

## B. Reescribe sin `var` ni `if` como sentencia
```kotlin
var tarifa: Int
if (edad < 12) {
    tarifa = 5000
} else if (edad >= 60) {
    tarifa = 3000
} else {
    tarifa = 8000
}
```
Hazlo **dos veces**: una con `if` como expresión y otra con `when`.

## C. FizzBuzz (el clásico de las entrevistas)
Del 1 al 30: si es múltiplo de 3 imprime `Fizz`, si es de 5 imprime `Buzz`, si es de ambos `FizzBuzz` y si no, el número. Usa `when` sin sujeto.

## D. Calculadora
Lee dos números y un operador (`+ - * / %`) con `readln()`. Usa `when (operador)` para calcular. Controla la división entre cero y el operador inválido.

## E. Menú repetitivo
Con `do-while`, muestra un menú hasta que el usuario escriba `0`:
```
1. Tabla de multiplicar   (pide un número y la imprime del 1 al 10)
2. ¿Es primo?             (pide un número y responde)
3. Suma 1..n              (pide n e imprime la suma)
0. Salir
```

## F. Reto: triángulo con bucles anidados
Pide `n` e imprime (para n = 4):
```
   *
  ***
 *****
*******
```
Pista: `" ".repeat(...)`, `"*".repeat(...)`.

## G. Reto 2: describir
Escribe `fun clasificar(x: Any): String` con `when` e `is` que devuelva:
- `Int` negativo → `"entero negativo"`, `Int` par → `"entero par"`, otro `Int` → `"entero impar"` (usa guardas `if`)
- `String` vacío → `"texto vacío"`, otro `String` → `"texto de N letras"`
- `Boolean` → `"booleano"`
- cualquier otra cosa → `"desconocido"`
