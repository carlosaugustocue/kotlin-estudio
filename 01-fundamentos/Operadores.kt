// Lección 02 (parte 1) — Operadores
// Ejecutar:
//   kotlinc Operadores.kt -include-runtime -d operadores.jar && java -jar operadores.jar

fun main() {
    tema("1. Aritméticos")
    val a = 17
    val b = 5
    println("a + b = ${a + b}")
    println("a - b = ${a - b}")
    println("a * b = ${a * b}")
    println("a / b = ${a / b}     (entera)")
    println("a % b = ${a % b}     (residuo)")
    println("-a    = ${-a}")

    tema("2. Asignación compuesta")
    var total = 10
    total += 5;  println("+= 5  → $total")
    total -= 3;  println("-= 3  → $total")
    total *= 2;  println("*= 2  → $total")
    total /= 4;  println("/= 4  → $total")
    total %= 4;  println("%= 4  → $total")

    tema("3. Incremento y decremento")
    var n = 5
    println("n++ devuelve ${n++}, y después n = $n")   // postfijo: usa y luego suma
    println("++n devuelve ${++n}, y después n = $n")   // prefijo: suma y luego usa
    n--
    println("n-- → $n")

    tema("4. Comparación")
    println("5 == 5  → ${5 == 5}")
    println("5 != 3  → ${5 != 3}")
    println("5 > 3   → ${5 > 3}")
    println("5 <= 3  → ${5 <= 3}")
    println("\"abc\" < \"abd\" → ${"abc" < "abd"}   (orden alfabético)")

    tema("5. == (igualdad estructural) vs === (misma referencia)")
    val s1 = "Kot" + "lin".lowercase()
    val s2 = "Kotlin"
    println("s1 == s2  → ${s1 == s2}    (mismo contenido; en Java sería .equals())")
    println("s1 === s2 → ${s1 === s2}   (¿es el mismo objeto en memoria?)")

    tema("6. Lógicos")
    val tieneNota = true
    val asistio = false
    println("&& → ${tieneNota && asistio}")
    println("|| → ${tieneNota || asistio}")
    println("!  → ${!tieneNota}")
    // Cortocircuito: si la izquierda decide, la derecha no se evalúa
    val divisor = 0
    println("divisor != 0 && 10 / divisor > 1 → ${divisor != 0 && 10 / divisor > 1}  (no explota)")

    tema("7. Rangos e 'in' (adelanto)")
    val nota = 4.2
    println("nota in 3.0..5.0 → ${nota in 3.0..5.0}")
    println("'k' in 'a'..'z'  → ${'k' in 'a'..'z'}")
    println("7 !in 1..5       → ${7 !in 1..5}")

    tema("8. Operaciones de bits (son funciones infix, no símbolos)")
    val x = 0b1100   // 12
    val y = 0b1010   // 10
    println("x and y = ${x and y}   (& en Java)")
    println("x or y  = ${x or y}   (| en Java)")
    println("x xor y = ${x xor y}    (^ en Java)")
    println("x shl 1 = ${x shl 1}   (<< en Java)")
    println("x shr 2 = ${x shr 2}    (>> en Java)")
    println("x.inv() = ${x.inv()}  (~ en Java)")

    tema("9. Los operadores son funciones")
    println("a + b      = ${a + b}")
    println("a.plus(b)  = ${a.plus(b)}     ← lo mismo")
    println("a.rem(b)   = ${a.rem(b)}      ← %")
    println("a.compareTo(b) = ${a.compareTo(b)}  ← > < >= <=  (positivo: a es mayor)")
}

private fun tema(titulo: String) = println("\n── $titulo ──")
