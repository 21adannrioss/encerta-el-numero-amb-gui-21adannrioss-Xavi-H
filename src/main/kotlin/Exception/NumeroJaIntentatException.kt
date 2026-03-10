package Exception

/**
 * Exception que es llençara quan ja hagi introduit el número que esta intentant
 * @author Xavi-H && Adan
 * @since 09/03/2026
 */
class NumeroJaIntentatException: Exception {
    constructor(): this("Aquest número ja ha estat introduït!") { }
    constructor(missatge: String): super(missatge) { }

}