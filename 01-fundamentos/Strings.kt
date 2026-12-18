// Lección 02 (parte 2) — Strings y plantillas de texto
// Ejecutar:
//   kotlinc Strings.kt -include-runtime -d strings.jar && java -jar strings.jar

fun main() {
    titulo("1. Plantillas de texto (string templates)")
    val nombre = "Carlos"
    val notas = listOf(4.5, 3.8, 4.1)
    println("Hola, $nombre")                                 // variable simple
    println("Tu nombre tiene ${nombre.length} letras")        // expresión → llaves
    println("Promedio: ${notas.average()}")
    println("¿Aprobó? ${if (notas.average() >= 3.0) "Sí" else "No"}")
    println("Precio: \$100   ← para escribir el símbolo $ se escapa")

    titulo("2. Secuencias de escape")
    println("Línea 1\nLínea 2")
    println("Col1\tCol2")
    println("Ella dijo: \"Hola\"   y una barra: \\")
    println("Unicode: \u2665  \u00F1")

    titulo("3. Raw strings (triple comilla)")
    val ruta = """C:\Users\carlos\nuevo"""                   // sin escapes
    println(ruta)
    val poema = """
        Kotlin es conciso,
        Kotlin es seguro,
        y se llama $nombre... ¡no, se llama Kotlin!
    """.trimIndent()                                           // quita la sangría común
    println(poema)
    val menu = """
        |1. Ver notas
        |2. Salir
    """.trimMargin()                                           // corta hasta el |
    println(menu)

    titulo("4. Acceso a caracteres")
    val lenguaje = "Kotlin"
    println("length=${lenguaje.length}, [0]=${lenguaje[0]}, first=${lenguaje.first()}, last=${lenguaje.last()}")
    print("Recorrido: ")
    for (c in lenguaje) print("$c-")
    println()
    // lenguaje[0] = 'k'   // ❌ los String son INMUTABLES

    titulo("5. Funciones útiles (todas devuelven un String NUEVO)")
    val frase = "  Universidad Humboldt  "
    println("[${frase.trim()}]")
    println(frase.trim().uppercase())
    println(frase.trim().lowercase())
    println(frase.trim().replace("Humboldt", "CUE"))
    println(frase.trim().substring(0, 11))
    println(frase.trim().split(" "))
    println("contains=${frase.contains("Hum")}, startsWith=${frase.trim().startsWith("Uni")}")
    println("indexOf('H')=${frase.trim().indexOf('H')}")
    println("reversed=${lenguaje.reversed()}, repeat=${"ja".repeat(3)}")
    println("padStart=[${"7".padStart(3, '0')}]  ← útil para códigos")
    println("lines=${"a\nb\nc".lines()}")

    titulo("6. Vacío vs en blanco")
    println("\"\".isEmpty()    = ${"".isEmpty()}")
    println("\"   \".isEmpty() = ${"   ".isEmpty()}")
    println("\"   \".isBlank() = ${"   ".isBlank()}   ← mejor para validar formularios")

    titulo("7. Comparación")
    println("\"kotlin\" == \"Kotlin\" → ${"kotlin" == "Kotlin"}")
    println("equals(ignoreCase)   → ${"kotlin".equals("Kotlin", ignoreCase = true)}")
    println("\"a\".compareTo(\"b\")   → ${"a".compareTo("b")}")

    titulo("8. Concatenación")
    println("Nota: " + 4.5)          // String + cualquier cosa → String
    // println(4.5 + " es la nota")  // ❌ Double + String no existe
    println(4.5.toString() + " es la nota")

    titulo("9. Formato de números")
    val promedio = 4.13333
    println("%.2f".format(promedio))
    println(String.format("%-10s|%5d|", "Kotlin", 42))

    titulo("10. Construir texto eficiente: buildString")
    val tabla = buildString {
        for (i in 1..5) append("5 x $i = ${5 * i}\n")
    }
    print(tabla)

    titulo("11. Conversión desde texto")
    println("\"42\".toInt() + 1        = ${"42".toInt() + 1}")
    println("\"4.5\".toDouble()        = ${"4.5".toDouble()}")
    println("\"hola\".toIntOrNull()    = ${"hola".toIntOrNull()}")
    println("\"true\".toBoolean()      = ${"true".toBoolean()}")
}

private fun titulo(texto: String) = println("\n── $texto ──")
