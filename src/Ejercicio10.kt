class Libro {
    var titulo = ""
    var autor = ""
    var anioPublicacion = 0

    fun mostrarInformacion() {
        println("Título: $titulo")
        println("Autor: $autor")
        println("Año de publicación: $anioPublicacion")
        println("---------------------------")
    }
}

fun main() {
    // Libro 1
    val libro1 = Libro()
    libro1.titulo = "Clean Code"
    libro1.autor = "Robert C. Martin"
    libro1.anioPublicacion = 2008

    // Libro 2
    val libro2 = Libro()
    libro2.titulo = "Introduction to Algorithms"
    libro2.autor = "Thomas H. Cormen"
    libro2.anioPublicacion = 2009

    // Libro 3
    val libro3 = Libro()
    libro3.titulo = "Kotlin Programming"
    libro3.autor = "Big Nerd Ranch"
    libro3.anioPublicacion = 2019

    // Libro 4
    val libro4 = Libro()
    libro4.titulo = "The Pragmatic Programmer"
    libro4.autor = "Andrew Hunt"
    libro4.anioPublicacion = 1999

    println("Lista de libros:\n")

    libro1.mostrarInformacion()
    libro2.mostrarInformacion()
    libro3.mostrarInformacion()
    libro4.mostrarInformacion()
}