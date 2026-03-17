data class Pedido(
    val cliente: String,
    val platillo: String,
    val precio: Double
)

fun main() {
    val pedido1 = Pedido("Juan Carlos", "Gallo Pinto con carne", 120.0)
    val pedido2 = Pedido("María López", "Nacatamal", 90.0)
    val pedido3 = Pedido("Carlos Castillo", "Tajadas con queso", 70.0)

    println("Lista de pedidos:\n")

    mostrarPedido(pedido1)
    mostrarPedido(pedido2)
    mostrarPedido(pedido3)
}

fun mostrarPedido(p: Pedido) {
    println("Cliente: ${p.cliente}")
    println("Platillo: ${p.platillo}")
    println("Precio: C$ ${p.precio}")
    println("---------------------------")
}