// Lección 01 — Variables y tipos básicos
// Ejecutar:
//   kotlinc Variables.kt -include-runtime -d variables.jar && java -jar variables.jar

// const val: constante en tiempo de compilación (solo en el nivel superior o en un object)
const val UNIVERSIDAD = "Alexander von Humboldt"
const val NOTA_MINIMA = 3.0

fun main() {
    seccion("1. val vs var")
    val nombre = "Carlos"        // solo lectura: no se puede reasignar
    var semestre = 5             // mutable: se puede reasignar
    semestre += 1
    // nombre = "Otro"           // ❌ error: Val cannot be reassigned
    // semestre = "seis"         // ❌ error: el tipo de una var no cambia (Int)
    println("$nombre está en el semestre $semestre de la $UNIVERSIDAD")

    seccion("2. Inferencia y tipo explícito")
    val edad = 20                // el compilador infiere Int
    val promedio: Double = 4.1   // tipo explícito
    val activo: Boolean
    activo = true                // declarar sin valor exige escribir el tipo
    println("edad=${edad::class.simpleName}, promedio=${promedio::class.simpleName}, activo=$activo")

    seccion("3. Enteros")
    val b: Byte = 127                    // 8 bits
    val s: Short = 32_767                // 16 bits
    val i = 2_147_483_647                // Int, 32 bits (el _ es solo para leer mejor)
    val l = 9_000_000_000                // no cabe en Int → se infiere Long (64 bits)
    val l2 = 1L                          // sufijo L → Long
    val hex = 0xFF                       // hexadecimal = 255
    val bin = 0b1010                     // binario = 10
    println("Byte=$b Short=$s Int=$i Long=$l l2=$l2 hex=$hex bin=$bin")
    println("Rango Int: ${Int.MIN_VALUE} .. ${Int.MAX_VALUE}")

    seccion("4. Decimales")
    val d = 3.14                         // Double por defecto (64 bits)
    val f = 3.14f                        // sufijo f → Float (32 bits)
    println("Double=$d Float=$f")
    println("0.1 + 0.2 = ${0.1 + 0.2}    ← ¡cuidado con la precisión!")

    seccion("5. Sin conversiones implícitas")
    val entero: Int = 10
    // val largo: Long = entero      // ❌ error: Int no se convierte solo a Long
    val largo: Long = entero.toLong()
    val texto = "42".toInt()         // String → Int
    val decimal = entero.toDouble()
    println("largo=$largo texto+1=${texto + 1} decimal=$decimal")
    println("\"abc\".toIntOrNull() = ${"abc".toIntOrNull()}   ← no lanza error, da null")

    seccion("6. Aritmética: trampas comunes")
    println("7 / 2   = ${7 / 2}      (división entera)")
    println("7 / 2.0 = ${7 / 2.0}    (si hay un Double, el resultado es Double)")
    println("7 % 2   = ${7 % 2}      (residuo)")
    println("Int.MAX_VALUE + 1 = ${Int.MAX_VALUE + 1}   ← desbordamiento silencioso")

    seccion("7. Char y Boolean")
    val letra = 'K'                      // comillas simples
    println("letra=$letra código=${letra.code} siguiente=${letra + 1} esDígito=${letra.isDigit()}")
    val aprobado = promedio >= NOTA_MINIMA
    println("aprobado=$aprobado, && → ${aprobado && activo}, || → ${false || activo}, ! → ${!aprobado}")

    seccion("8. Sin signo (unsigned)")
    val u: UInt = 4_000_000_000u
    println("UInt=$u (rango 0..${UInt.MAX_VALUE})")

    seccion("9. val no significa objeto inmutable")
    val lista = mutableListOf("Kotlin")
    lista.add("Java")                    // ✅ el contenido sí cambia
    // lista = mutableListOf()           // ❌ lo que no cambia es la referencia
    println("lista=$lista")
}

fun seccion(titulo: String) = println("\n── $titulo ──")
