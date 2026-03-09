package Exception

class NumeroForaRangException: Exception {
    constructor(): this("El número ha d'estar dins del rang permès.") { }
    constructor(missatge: String): super(missatge) { }
}