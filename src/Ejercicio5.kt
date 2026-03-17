class CuentaBancaria(
    private var numeroCuenta: String,
    private var saldo: Double
) {

    fun depositar(monto: Double) {
        if (monto > 0) {
            saldo += monto
            println("Depósito exitoso de C$ $monto")
        } else {
            println("Monto inválido")
        }
    }

    fun retirar(monto: Double) {
        if (monto <= saldo && monto > 0) {
            saldo -= monto
            println("Retiro exitoso de C$ $monto")
        } else {
            println("Fondos insuficientes o monto inválido")
        }
    }

    fun consultarSaldo() {
        println("Cuenta: $numeroCuenta")
        println("Saldo actual: C$ $saldo")
        println("---------------------------")
    }
}

fun main() {
    val cuenta1 = CuentaBancaria("001-123", 1000.0)

    cuenta1.consultarSaldo()

    cuenta1.depositar(500.0)
    cuenta1.consultarSaldo()

    cuenta1.retirar(300.0)
    cuenta1.consultarSaldo()
}