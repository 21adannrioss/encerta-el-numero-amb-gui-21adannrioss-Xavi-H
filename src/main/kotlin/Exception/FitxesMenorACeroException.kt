package Exception

class FitxesMenorACeroException: Exception {
    constructor(): this("Ja no pots tenir menys fitxes.") { }
    constructor(missatge: String): super(missatge) { }
}