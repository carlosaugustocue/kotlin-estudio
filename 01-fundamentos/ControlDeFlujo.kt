// Lección 03 — Control de flujo: if, when, rangos y bucles
// Ejecutar:
//   kotlinc ControlDeFlujo.kt -include-runtime -d flujo.jar && java -jar flujo.jar

fun main() {
    seccionIf()
    seccionWhen()
    seccionRangos()
    seccionBucles()
    seccionEtiquetas()
}

private fun seccionIf() {
    encabezado("1. if como sentencia y como EXPRESIÓN")
    val nota = 3.8

    // Como sentencia (estilo clásico)
    if (nota >= 3.0) {
        println("Aprobó")
    } else {
        println("Reprobó")
    }

    // Como expresión: devuelve un valor. Kotlin NO tiene el operador ternario ?:
    val estado = if (nota >= 3.0) "Aprobado" else "Reprobado"
    println("estado = $estado")

    // En un bloque, el valor es la ÚLTIMA expresión
    val mensaje = if (nota >= 4.5) {
        println("  (calculando mención...)")
        "Excelente"
    } else if (nota >= 3.0) {
        "Bien"
    } else {
        "A recuperar"
    }
    println("mensaje = $mensaje")

    // Como expresión, el else es OBLIGATORIO
    // val x = if (nota > 3) "sí"     // ❌ 'if' must have both main and 'else' branches
    val mayor = if (7 > 4) 7 else 4
    println("mayor = $mayor")
}

private fun seccionWhen() {
    encabezado("2. when: el switch con superpoderes")
    val dia = 3
    val nombreDia = when (dia) {
        1 -> "Lunes"
        2 -> "Martes"
        3 -> "Miércoles"
        4 -> "Jueves"
        5 -> "Viernes"
        6, 7 -> "Fin de semana"         // varios valores
        else -> "Día inválido"          // obligatorio si se usa como expresión
    }
    println("día $dia = $nombreDia")

    encabezado("2b. when con rangos")
    val nota = 4.2
    val letra = when (nota) {
        in 4.5..5.0 -> "A"
        in 4.0..<4.5 -> "B"             // ..< excluye el límite superior
        in 3.0..<4.0 -> "C"
        else -> "F"
    }
    println("nota $nota → $letra")

    encabezado("2c. when sin sujeto (cadena de if-else más limpia)")
    val temperatura = 31
    val clima = when {
        temperatura < 10 -> "Frío 🥶"
        temperatura < 25 -> "Templado 🙂"
        else -> "Calor 🥵"
    }
    println("$temperatura °C → $clima")

    encabezado("2d. when con tipos (is) y smart cast")
    describir(42)
    describir("Kotlin")
    describir(3.14)
    describir(listOf(1, 2, 3))

    encabezado("2e. when que captura una variable")
    when (val entrada = "15".toIntOrNull()) {
        null -> println("no es número")
        in 0..17 -> println("$entrada: menor de edad")
        else -> println("$entrada: mayor de edad")
    }

    encabezado("2f. Condiciones de guarda (guard) en when — Kotlin 2.2+")
    clasificar(8)
    clasificar(7)
    clasificar(-3)
}

private fun describir(x: Any) {
    val texto = when (x) {
        is Int -> "Int; el doble es ${x * 2}"            // x ya se trata como Int (smart cast)
        is String -> "String de ${x.length} letras"      // x ya se trata como String
        is Double -> "Double redondeado: ${x.toInt()}"
        else -> "otra cosa: ${x::class.simpleName}"
    }
    println("$x → $texto")
}

private fun clasificar(n: Int) {
    val r = when (n) {
        0 -> "cero"
        in 1..100 if n % 2 == 0 -> "positivo par"        // patrón + condición extra
        in 1..100 -> "positivo impar"
        else -> "fuera de rango"
    }
    println("$n → $r")
}

private fun seccionRangos() {
    encabezado("3. Rangos y progresiones")
    println("1..5        = ${(1..5).toList()}")
    println("1..<5       = ${(1..<5).toList()}")
    println("1 until 5   = ${(1 until 5).toList()}")
    println("5 downTo 1  = ${(5 downTo 1).toList()}")
    println("0..20 step 5= ${(0..20 step 5).toList()}")
    println("'a'..'e'    = ${('a'..'e').toList()}")
    println("(1..10).sum() = ${(1..10).sum()}, count = ${(1..10).count()}")
    println("5 in 1..10  = ${5 in 1..10}")
    println("(5..1).isEmpty() = ${(5..1).isEmpty()}   ← ¡cuidado! para bajar usa downTo")
    println("150.coerceIn(0, 100) = ${150.coerceIn(0, 100)}   ← limita a un rango")
}

private fun seccionBucles() {
    encabezado("4. for (siempre recorre algo: rango, colección, string...)")
    for (i in 1..3) print("$i ")
    println()
    for (i in 10 downTo 0 step 5) print("$i ")
    println()

    val materias = listOf("Cálculo", "Kotlin", "Inglés")
    for (m in materias) print("[$m] ")
    println()
    for (i in materias.indices) print("$i:${materias[i]} ")
    println()
    for ((i, m) in materias.withIndex()) print("#${i + 1} $m  ")
    println()

    encabezado("5. while y do-while")
    var cuenta = 3
    while (cuenta > 0) {
        print("$cuenta... ")
        cuenta--
    }
    println("¡despegue!")

    var intentos = 0
    do {
        intentos++                       // se ejecuta AL MENOS una vez
    } while (intentos < 0)
    println("do-while se ejecutó $intentos vez")

    encabezado("6. repeat")
    repeat(3) { vuelta -> print("vuelta $vuelta ") }
    println()

    encabezado("7. break y continue")
    for (i in 1..10) {
        if (i % 2 == 0) continue         // salta los pares
        if (i > 7) break                 // sale del bucle
        print("$i ")
    }
    println()
}

private fun seccionEtiquetas() {
    encabezado("8. Etiquetas: break/continue en bucles anidados")
    externo@ for (fila in 1..3) {
        for (col in 1..3) {
            if (col == 2) continue@externo   // pasa a la siguiente FILA
            if (fila == 3) break@externo     // sale de AMBOS bucles
            print("($fila,$col) ")
        }
    }
    println()
}

private fun encabezado(t: String) = println("\n── $t ──")
