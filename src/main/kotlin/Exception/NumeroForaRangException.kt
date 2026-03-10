package Exception

/**
 * Exception que es llençara quan s'introdueixi un número fora del rang acceptat
 * @author Xavi-H && Adan
 * @since 09/03/2026
 */
class NumeroForaRangException: Exception {
    constructor(): this("El número ha d'estar dins del rang permès.") { }
    constructor(missatge: String): super(missatge) { }
}