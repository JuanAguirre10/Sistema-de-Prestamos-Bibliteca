package sistema

fun gestionarBiblioteca() {
    println("       SISTEMA DE BIBLIOTECA       \n")

    // Probando constructores
    val libro1 = Libro("El Quijote", "Miguel de Cervantes", "978-123456", 500)
    val libro2 = Libro("Cien Años de Soledad", "Gabriel García Márquez") // Constructor secundario

    println()

    // Probando herencia
    val libroDigital = LibroDigital(
        "Kotlin Programming",
        "JetBrains",
        "978-987654",
        300,
        "EPUB",
        15.5
    )

    val revista = Revista("National Geographic", "NG Society", 245, "Enero")

    println("\n    INFORMACIÓN DE MATERIALES  ")
    libro1.mostrarInfo()
    println()

    libro2.mostrarInfo()
    println()

    libroDigital.mostrarInfo()
    println()

    revista.mostrarInfo()
    println()

    // Probando getter y setter
    libro1.estado = "bueno"
    println("📖 ${libro1.estado}")
    libro1.estado = "excelente" // Se cambiará a "regular"
    println("📖 ${libro1.estado}")
    println()

    // Probando interfaces
    println("       PRÉSTAMOS        ")
    libro1.prestar()
    libro1.prestar() // Intentar prestar ya prestado

    libroDigital.prestar()
    libroDigital.descargar() // Método específico de LibroDigital

    revista.prestar()
    println()

    // Probando polimorfismo
    println("     DEVOLUCIONES         ")
    val materiales: List<Prestable> = listOf(libro1, libro2, libroDigital, revista)

    materiales.forEach { material ->
        material.devolver()
    }

    println("\n FIN DEL SISTEMA")
}

fun main() {
    gestionarBiblioteca()
}