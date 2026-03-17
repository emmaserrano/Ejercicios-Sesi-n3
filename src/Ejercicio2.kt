data class Producto(
    val nombre: String,
    val precio: Double,
    val cantidad: Int
)

fun main() {
    val producto1 = Producto("Arroz", 20.0, 50)
    val producto2 = Producto("Frijoles", 25.0, 40)
    val producto3 = Producto("Azúcar", 18.5, 30)
    val producto4 = Producto("Aceite", 60.0, 20)
    val producto5 = Producto("Jabón", 15.0, 35)

    println("Lista de productos:\n")

    println(producto1)
    println(producto2)
    println(producto3)
    println(producto4)
    println(producto5)
}