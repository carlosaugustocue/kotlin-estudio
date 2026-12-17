# Ejercicio 00 — Tu primer programa

1. Abre una terminal **nueva** (para que cargue SDKMAN) y verifica la instalación:
   ```bash
   kotlinc -version
   ```
2. Compila y ejecuta el ejemplo:
   ```bash
   cd ~/Desktop/Humboldt/kotlin-estudio
   kotlinc 01-fundamentos/HolaMundo.kt -include-runtime -d hola.jar
   java -jar hola.jar
   ```
3. Mira cómo ve Java tu código Kotlin (desensamblador de bytecode):
   ```bash
   kotlinc 01-fundamentos/HolaMundo.kt -d out/
   javap out/HolaMundoKt.class
   ```
   Pregunta: ¿qué nombre tiene la clase y qué firma tiene `main`?
4. Modifica `HolaMundo.kt`: cambia `nombre` por tu nombre y la `nota` por otros valores. Prueba qué pasa si intentas reasignar `nombre = "otro"` (pista: `val`).
5. Prueba el modo script, sin `main` ni jar. Crea `prueba.main.kts` con:
   ```kotlin
   println("Kotlin ${KotlinVersion.CURRENT}")
   ```
   y ejecútalo con `kotlinc -script prueba.main.kts`.
