class Bus {
    var numeroRuta = ""
    var capacidad = 0
    var conductor = ""

    fun iniciarRuta() {
        println("El bus de la ruta $numeroRuta ha iniciado su recorrido.")
        println("Conductor: $conductor")
        println("Capacidad: $capacidad pasajeros")
        println("---------------------------")
    }
}

fun main() {
    // Bus 1
    val bus1 = Bus()
    bus1.numeroRuta = "123"
    bus1.capacidad = 40
    bus1.conductor = "Carlos Martínez"

    // Bus 2
    val bus2 = Bus()
    bus2.numeroRuta = "106"
    bus2.capacidad = 30
    bus2.conductor = "Luis Gómez"

    // Ejecutar metodo
    bus1.iniciarRuta()
    bus2.iniciarRuta()
}