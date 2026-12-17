fun main() {
    val nombre = "Humboldt"   // inmutable
    var contador = 0          // mutable
    contador += 1

    println("¡Hola, $nombre! Contador: $contador")

    val nota = 4.2
    val resultado = when {
        nota >= 4.5 -> "Excelente"
        nota >= 3.0 -> "Aprobado"
        else -> "Reprobado"
    }
    println("Nota $nota: $resultado")
}
