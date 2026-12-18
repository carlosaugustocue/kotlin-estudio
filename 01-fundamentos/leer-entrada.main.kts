// Lección 02 (parte 3) — Leer datos del teclado
// Ejecutar:  kotlinc -script leer-entrada.main.kts

print("¿Cómo te llamas? ")
val nombre = readln()                       // lee una línea como String

print("¿Cuántos años tienes? ")
val edad = readln().toIntOrNull()           // convierte de forma segura

if (edad == null) {
    println("Eso no es un número 🤔")
} else {
    println("Hola, ${nombre.trim()}. El próximo año tendrás ${edad + 1}.")
}
