class Estudiante {
    var nombre = ""
    var carnet = ""
    var carrera = ""
    var anio = 0

    fun mostrarDatos() {
        println("Nombre: $nombre")
        println("Carnet: $carnet")
        println("Carrera: $carrera")
        println("Año: $anio")
        println("---------------------------")
    }
}

fun main() {
    // Estudiante 1
    val estudiante1 = Estudiante()
    estudiante1.nombre = "Juan Perez"
    estudiante1.carnet = "20232022"
    estudiante1.carrera = "Ingeniería en Sistemas"
    estudiante1.anio = 1

    // Estudiante 2
    val estudiante2 = Estudiante()
    estudiante2.nombre = "Maria Lopez"
    estudiante2.carnet = "12345678"
    estudiante2.carrera = "Ingeniería en Sistemas"
    estudiante2.anio = 2

    // Estudiante 3
    val estudiante3 = Estudiante()
    estudiante3.nombre = "Carlos Gomez"
    estudiante3.carnet = "20212020"
    estudiante3.carrera = "Ingeniería en Sistemas"
    estudiante3.anio = 3

    // Mostrar datos
    estudiante1.mostrarDatos()
    estudiante2.mostrarDatos()
    estudiante3.mostrarDatos()
}