package Model

/**
 * Classe encarregada de gestionar el llistat de números aleatoris que ja han estat jugats o intentats durant la partida.
 *
 * @author Xavi-H && 21adannrioss
 * @since 07/03/2026
 */
class LlistatNumerosRandomsJugats {
    private val historial: MutableList<Int>

    /**
     * Inicialitza l'historial de números jugats.
     *
     * @param historial Llista inicial de números jugats
     * @author Xavi-H && 21adannrioss
     * @since 07/03/2026
     */
    constructor(historial: MutableList<Int>) {
        this.historial = historial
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
    public fun registrarIntent(numero: Int) {
        if (!jaExisteix(numero)) {
            this.historial.add(numero)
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
    }
}