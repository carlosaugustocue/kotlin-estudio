# Kotlin — Estudio

Repositorio de estudio de **Kotlin** · Universidad Alexander von Humboldt.

## Estructura

| Carpeta | Tema |
|---|---|
| `01-fundamentos` | Variables (`val`/`var`), tipos, control de flujo, `when` |
| `02-funciones` | Funciones, parámetros por defecto, lambdas, funciones de extensión |
| `03-colecciones` | `List`, `Set`, `Map`, operaciones (`map`, `filter`, `fold`) |
| `04-poo` | Clases, `data class`, herencia, interfaces, `object`, `sealed` |
| `05-null-safety` | Tipos nulables, `?.`, `?:`, `!!`, `let` |
| `06-coroutines` | `suspend`, `launch`, `async`, `Flow` |
| `ejercicios` | Prácticas y retos |
| `notas` | Apuntes de clase |

## Cómo ejecutar

```bash
# Con el compilador de Kotlin (sdk install kotlin)
kotlinc 01-fundamentos/HolaMundo.kt -include-runtime -d hola.jar
java -jar hola.jar

# O como script
kotlinc -script archivo.main.kts
```

También se puede probar código en línea en <https://play.kotlinlang.org>.

## Recursos

- Documentación oficial: <https://kotlinlang.org/docs/home.html>
- Kotlin Koans: <https://play.kotlinlang.org/koans>
