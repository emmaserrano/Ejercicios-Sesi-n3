class Taxi {
    var placa = ""
    var conductor = ""
    var modelo = ""

    fun iniciarServicio() {
        println(" Taxi con placa $placa ha iniciado servicio.")
        println("Conductor: $conductor")
        println("Modelo: $modelo")
        println("---------------------------")
    }
}

fun main() {
    // Taxi 1
    val taxi1 = Taxi()
    taxi1.placa = "M-12345"
    taxi1.conductor = "Pedro Ruiz"
    taxi1.modelo = "Toyota Corolla"

    // Taxi 2
    val taxi2 = Taxi()
    taxi2.placa = "M-67890"
    taxi2.conductor = "Juan López"
    taxi2.modelo = "Hyundai Elantra"

    // Taxi 3
    val taxi3 = Taxi()
    taxi3.placa = "M-54321"
    taxi3.conductor = "Carlos Méndez"
    taxi3.modelo = "Kia Rio"

    // Iniciar servicio
    taxi1.iniciarServicio()
    taxi2.iniciarServicio()
    taxi3.iniciarServicio()
}