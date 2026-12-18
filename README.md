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

## Ruta de aprendizaje

- [x] **00** Historia y ecosistema → [`notas/00-historia-y-ecosistema.md`](notas/00-historia-y-ecosistema.md)
- [x] **01** Variables, tipos básicos, `val` vs `var`, inferencia de tipos → [`notas/01-variables-y-tipos.md`](notas/01-variables-y-tipos.md)
- [x] **02** Operadores, strings y plantillas de texto → [`notas/02-operadores-y-strings.md`](notas/02-operadores-y-strings.md)
- [x] **03** Control de flujo: `if` como expresión, `when`, rangos, bucles → [`notas/03-control-de-flujo.md`](notas/03-control-de-flujo.md)
- [ ] **04** Funciones: parámetros por defecto y nombrados, funciones de una sola expresión
- [ ] **05** Null safety: `?`, `?.`, `?:`, `!!`, smart casts
- [ ] **06** Colecciones: `List`, `Set`, `Map`, mutables vs inmutables
- [ ] **07** Lambdas y funciones de orden superior (`map`, `filter`, `fold`)
- [ ] **08** Clases, constructores, propiedades, visibilidad
- [ ] **09** `data class`, `enum`, `sealed`, `object`, `companion object`
- [ ] **10** Herencia, interfaces y clases abstractas
- [ ] **11** Funciones de extensión y scope functions (`let`, `apply`, `run`, `also`, `with`)
- [ ] **12** Genéricos y varianza (`in`, `out`, `reified`)
- [ ] **13** Manejo de errores: excepciones, `Result`, `runCatching`
- [ ] **14** Secuencias, delegados (`by lazy`, `observable`) e interoperabilidad con Java
- [ ] **15** Coroutines: `suspend`, `launch`, `async`, `Flow`
- [ ] **16** Gradle, testing y estructura de un proyecto real
- [ ] **17** Ecosistema: Android/Compose, Ktor, Kotlin Multiplatform

## Cómo ejecutar

```bash
# Con el compilador de Kotlin (sdk install kotlin)
kotlinc 01-fundamentos/HolaMundo.kt -include-runtime -d hola.jar
java -jar hola.jar

# O como script (sin main ni jar), con un archivo .main.kts que exista
kotlinc -script 01-fundamentos/hola.main.kts
```

También se puede probar código en línea en <https://play.kotlinlang.org>.

## Recursos

- Documentación oficial: <https://kotlinlang.org/docs/home.html>
- Kotlin Koans: <https://play.kotlinlang.org/koans>
