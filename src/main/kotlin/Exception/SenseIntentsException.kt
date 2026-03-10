package Exception

/**
 * Exception que es llençara quan ja hagi utilitzat tots els intents disponibles
 * @author Xavi-H && Adan
 * @since 09/03/2026
 */
class SenseIntentsException: Exception {
    constructor(): this("Ja no queden intents disponibles!") { }
    constructor(missatge: String): super(missatge) { }
}