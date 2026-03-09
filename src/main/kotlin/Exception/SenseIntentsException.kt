package Exception

class SenseIntentsException: Exception {
    constructor(): this("Ja no queden intents disponibles!") { }
    constructor(missatge: String): super(missatge) { }
}