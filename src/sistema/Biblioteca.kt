package sistema

// Interface para acciones comunes
interface Prestable {
    fun prestar()
    fun devolver()
}

// Clase abstracta base
abstract class Material {
    abstract val titulo: String
    abstract val autor: String
    open val disponible: Boolean = true

    abstract fun mostrarInfo()
}

// Clase open para herencia
open class Libro(
    override val titulo: String,
    override val autor: String,
    val isbn: String,
    val paginas: Int = 100
) : Material(), Prestable {

    private var _disponible = true

    override val disponible: Boolean
        get() = _disponible

    init {
        println("Creando libro: $titulo")
    }

    // Constructor secundario
    constructor(titulo: String, autor: String) : this(titulo, autor, "SIN-ISBN", 50) {
        println("Libro creado sin ISBN")
    }

    override fun mostrarInfo() {
        println("📚 Libro: $titulo")
        println("   Autor: $autor")
        println("   Páginas: $paginas")
        println("   ISBN: $isbn")
        println("   Disponible: ${if (disponible) "Sí" else "No"}")
    }

    override fun prestar() {
        if (_disponible) {
            _disponible = false
            println("✅ Libro '$titulo' prestado correctamente")
        } else {
            println("❌ El libro '$titulo' no está disponible")
        }
    }

    override fun devolver() {
        _disponible = true
        println("📚 Libro '$titulo' devuelto correctamente")
    }

    // Getter y setter
    var estado: String = "nuevo"
        set(value) {
            field = when(value.lowercase()) {
                "nuevo", "bueno", "regular", "malo" -> value
                else -> "regular"
            }
        }
        get() = "Estado: $field"
}

// Subclase que hereda de Libro
class LibroDigital(
    titulo: String,
    autor: String,
    isbn: String,
    paginas: Int,
    val formato: String = "PDF",
    val tamanoMB: Double
) : Libro(titulo, autor, isbn, paginas) {

    override fun mostrarInfo() {
        println("💻 Libro Digital: $titulo")
        println("   Autor: $autor")
        println("   Páginas: $paginas")
        println("   Formato: $formato")
        println("   Tamaño: ${tamanoMB}MB")
        println("   Disponible: ${if (disponible) "Sí" else "No"}")
    }

    fun descargar() {
        println("⬇️ Descargando '$titulo' en formato $formato...")
    }
}

// Otra subclase
class Revista(
    override val titulo: String,
    override val autor: String,
    val numero: Int,
    val mes: String
) : Material(), Prestable {

    private var _disponible = true

    override val disponible: Boolean
        get() = _disponible

    override fun mostrarInfo() {
        println("📰 Revista: $titulo")
        println("   Editor: $autor")
        println("   Número: $numero")
        println("   Mes: $mes")
        println("   Disponible: ${if (disponible) "Sí" else "No"}")
    }

    override fun prestar() {
        if (_disponible) {
            _disponible = false
            println("✅ Revista '$titulo' prestada correctamente")
        } else {
            println("❌ La revista '$titulo' no está disponible")
        }
    }

    override fun devolver() {
        _disponible = true
        println("📰 Revista '$titulo' devuelta correctamente")
    }
}