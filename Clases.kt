package com.example.lib

class Persona(val nombre: String, val edad: Int, val ciudad: String) {
    fun saludar() {
        println("Hola, me llamo $nombre y tengo $edad años.")
    }
    fun esMayorDeEdad(): Boolean {
        return edad >= 18
    }
}

class CuentaBancaria(val titular: String) {
    var saldo: Double = 0.0

    fun depositar(cantidad: Double) {
        saldo += cantidad
        println("Deposito exitoso de $cantidad. Nuevo saldo: $saldo")
    }

    fun retirar(cantidad: Double) {
        // Verificamos que la cantidad a retirar no supere el saldo actual
        if (cantidad <= saldo) {
            saldo -= cantidad
            println("Retiro exitoso de $cantidad. Saldo restante: $saldo")
        } else {
            println("Saldo insuficiente.")
        }
    }

    fun mostrarSaldo() {
        println("Titular: $titular | Saldo actual: $saldo")
    }
}

// --- CLASES DE ANIMALES ---
open class Animal(val nombre: String, val edad: Int) {
    open fun hacerSonido() {
        println("Sonido genérico.")
    }

    fun describirse() {
        println("Soy $nombre y tengo $edad años.")
    }
}

class Perro(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("Guau")
    }
    }

class Gato(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("Miau")
    }
}

    class Vaca(nombre: String, edad: Int) : Animal(nombre, edad) {
    override fun hacerSonido() {
        println("Mu")
    }
}

interface Figura {
    fun calcularArea(): Double
    fun calcularPerimetro(): Double
}

class Rectangulo(val base: Double, val altura: Double) : Figura {
    override fun calcularArea() = base * altura
    override fun calcularPerimetro() = 2 * (base + altura)
}

class Circulo(val radio: Double) : Figura {
    override fun calcularArea(): Double {
        return Math.PI * radio * radio
    }
    override fun calcularPerimetro(): Double {
        return 2 * Math.PI * radio
    }
}

abstract class Vehiculo(val marca: String, val velocidadMaxima: Int) {
    abstract fun tipoVehiculo(): String
    fun mostrarInfo() {
        println("${tipoVehiculo()}: $marca, Vel. max: $velocidadMaxima km/h")
    }
}

class Auto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Auto"
}

class Moto(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Moto"
}

class Camion(marca: String, velMax: Int) : Vehiculo(marca, velMax) {
    override fun tipoVehiculo() = "Camion"
}

fun main() {
    // Pruebas de personas
    val persona1 = Persona("Ana", 20, "Guadalajara")
    persona1.saludar()
    println("${persona1.nombre} es mayor de edad: ${persona1.esMayorDeEdad()}")

    val persona2 = Persona("Luis", 15, "León")
    persona2.saludar()
    println("${persona2.nombre} es mayor de edad: ${persona2.esMayorDeEdad()}")
    println("")
    // Pruebas de cuentas bancarias
    val cuenta = CuentaBancaria("Maria Garcia")
    cuenta.depositar(1000.0)
    cuenta.retirar(400.0)
    cuenta.retirar(800.0)
    cuenta.mostrarSaldo()
    println("")
    // Pruebas de Animales
    val perro = Perro("Rex", 3)
    perro.describirse()
    perro.hacerSonido()

    val gato = Gato("Pelusa", 2)
    gato.describirse()
    gato.hacerSonido()

    val vaca = Vaca("Lola", 5)
    vaca.describirse()
    vaca.hacerSonido()
    println("")
    //Pruevas de Figuras
    val rect = Rectangulo(5.0, 3.0)
    val circ = Circulo(4.0)

    println("Rectangulo - Area: %.2f, Perimetro: %.2f".format(rect.calcularArea(), rect.calcularPerimetro()))
    println("Circulo - Area: %.2f, Perimetro: %.2f".format(circ.calcularArea(), circ.calcularPerimetro()))
    println("")
    // Pruebas de Vehiculos
    val vehiculos: List<Vehiculo> = listOf(
        Auto("Toyota", 180),
        Moto("Honda", 220),
        Camion("Volvo", 120)
    )

    for (vehiculo in vehiculos) {
        vehiculo.mostrarInfo()
    }
}
