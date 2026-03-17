open class Persona(
    var nombre: String,
    var edad: Int
) {
    fun mostrarPersona() {
        println("Nombre: $nombre")
        println("Edad: $edad")
    }
}

class Docente(
    nombre: String,
    edad: Int,
    var especialidad: String,
    var salario: Double
) : Persona(nombre, edad) {

    fun mostrarDocente() {
        mostrarPersona()
        println("Especialidad: $especialidad")
        println("Salario: C$ $salario")
        println("---------------------------")
    }
}

class EstudianteUni(
    nombre: String,
    edad: Int,
    var carrera: String,
    var anio: Int
) : Persona(nombre, edad) {

    fun mostrarEstudiante() {
        mostrarPersona()
        println("Carrera: $carrera")
        println("Año: $anio")
        println("---------------------------")
    }
}

fun main() {
    val docente1 = Docente("Ana Marcela", 40, "Programación", 20000.0)
    val estudiante1 = EstudianteUni("Luis Alberto", 20, "Ingeniería en Sistemas", 2)

    docente1.mostrarDocente()
    estudiante1.mostrarEstudiante()
}