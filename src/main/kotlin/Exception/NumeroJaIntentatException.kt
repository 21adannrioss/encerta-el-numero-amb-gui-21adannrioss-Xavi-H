package Exception

class NumeroJaIntentatException: Exception {
    constructor(): this("Aquest número ja ha estat introduït!") { }
    constructor(missatge: String): super(missatge) { }

}