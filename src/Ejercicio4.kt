open class Empleado(
    var nombre: String,
    var salario: Double
) {
    fun mostrarInfo() {
        println("Nombre: $nombre")
        println("Salario: C$ $salario")
    }
}

class Programador(
    nombre: String,
    salario: Double,
    var lenguaje: String
) : Empleado(nombre, salario) {

    fun mostrarDatosCompletos() {
        mostrarInfo()
        println("Lenguaje: $lenguaje")
        println("---------------------------")
    }
}

fun main() {
    val prog1 = Programador("Ana Marcela", 40000.0, "Kotlin")
    val prog2 = Programador("Luis Alberto", 40000.0, "Java")

    prog1.mostrarDatosCompletos()
    prog2.mostrarDatosCompletos()
}