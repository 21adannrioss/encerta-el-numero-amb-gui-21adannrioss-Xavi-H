package Exception

/**
 * Exception que es llençarà quan tingui 0 fitxes/punts i intenti reduir
 * @author Xavi-H && Adan
 * @since 10/02/2026
 */
class FitxesMenorACeroException: Exception {
    constructor(): this("Ja no pots tenir menys fitxes.") { }
    constructor(missatge: String): super(missatge) { }
}