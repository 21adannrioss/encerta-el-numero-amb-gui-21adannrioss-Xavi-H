package Model

import Exception.NumeroForaRangException
import Exception.NumeroJaIntentatException
import Exception.SenseIntentsException

class Partida {
    private val min: Int
    private val max: Int
    private val intentsMax: Int
    private var numeroRandom: Int
    private var intentsActuals: Int
    private var historial: MutableList<Int>

    constructor(min: Int, max: Int, intentsMax: Int) {
        this.min = min
        this.max = max
        this.intentsMax = intentsMax
        this.intentsActuals = 0
        this.historial = mutableListOf()
        this.numeroRandom = (this.min..this.max).random()
    }

    /**
     * Comprova si un número ja existeix dins de l'historial d'intents del jugador.
     *
     * @param numero Número que es vol comprovar.
     * @return 'true' si el número ja ha estat jugat, 'false' en cas contrari.
     * @author Xavi-H && 21adannrioss
     * @since 07/03/2026
     */
    public fun jaExisteix(numero: Int): Boolean {
        for (n in this.historial) {
            if (n == numero) return true
        }
        return false
    }

    /**
     * Registra un nou intent del jugador.
     * Si el número encara no existeix a l'historial, s'afegeix a la llista de números jugats.
     *
     * @param numero Número que el jugador ha intentat introduir
     * @author Xavi-H && 21adannrioss
     * @since 07/03/2026
     */
    @Throws(NumeroJaIntentatException::class, NumeroForaRangException::class)
    public fun registrarIntent(numero: Int) {
        if (numero >= this.min && numero <= this.max) {
            if (!jaExisteix(numero)){
                this.historial.add(numero)
            } else{
                throw NumeroJaIntentatException()
            }
        } else {
            throw NumeroForaRangException()
        }
    }

    /**
     * Genera un text amb tots els números que el jugador ha intentat durant la partida.
     *
     * @return String amb el llistat de números o un missatge indicant que encara no hi ha intents
     * @author Xavi-H && 21adannrioss
     * @since 06/03/2026
     */
    public fun obtenirHistorial(): String {
        if (this.historial.isEmpty()) return "Cap número encara"

        var text = ""
        for (i in 0 until this.historial.size) {
            text += this.historial[i].toString()
            if (i < this.historial.size - 1) {
                text += ", "
            }
        }
        return text
    }

    /**
     * Reinicia completament l'historial de números jugats.
     *
     * @author Xavi-H && 21adannrioss
     * @since 06/03/2026
     */
    public fun reiniciar() {
        this.historial.clear()
        this.intentsActuals = 0
        this.numeroRandom = (this.min..this.max).random()
    }

    /**
     * Setter que aumenta en 1 els intents actuals que ha fet l'usuari
     * @author Xavi-H && 21adannrioss
     * @since 08/03/2026
     */
    public fun aumentarIntents(){
        if(this.intentsActuals < 5) {
            this.intentsActuals++
        } else {
            throw SenseIntentsException()
        }
    }

    /**
     * Getter que retorna el numero random generat
     * @author Xavi-H && 21adannrioss
     * @since 08/03/2026
     */
    public fun getNumeroRandom(): Int{
        return this.numeroRandom
    }

    /**
     * Getter que retorna els intents actuals
     *
     * @author Xavi-H && 21adannrioss
     * @since 08/03/2026
     */
    public fun getIntentsActuals(): Int{
        return this.intentsActuals
    }

    /**
     * Getter que retorna el màxim d'intents permesos
     *
     * @author Xavi-H && 21adannrioss
     * @since 08/03/2026
     */
    public fun getIntentsMax(): Int{
        return this.intentsMax
    }
}