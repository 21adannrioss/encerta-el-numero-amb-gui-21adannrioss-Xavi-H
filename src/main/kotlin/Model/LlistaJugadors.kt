package Model

/**
 * Classe encarregada de gestionar les dades dels jugadors i el rànquing de millors puntuacions del joc.
 *
 * @author Xavi-H && 21adannrioss
 * @since 07/03/2026
 */
class LlistaJugadors {
    private val llistaJugadors: MutableList<Jugador>

    /**
     * Inicialitza la llista de jugadors.
     *
     * @author Xavi-H && 21adannrioss
     * @since 07/03/2026
     */
    constructor() {
        this.llistaJugadors = mutableListOf()
    }

    /**
     * Setter per afegir un jugador a la llista
     * @author Xavi-H && Adan
     * @since 07/03/2026
     */
    public fun setJugador(jugador: Jugador) {
        this.llistaJugadors.add(jugador)
    }

    /**
     * Genera el text del rànquing per mostrar-lo a la vista ja ordenat.
     *
     * @return Text amb el rànquing complet o un missatge si no hi ha dades
     * @author Xavi-H && 21adannrioss
     * @since 06/03/2026
     */
    public fun generarRankingText(): String {
        if (this.llistaJugadors.isEmpty()) return "No hi ha dades de rànquing."

        val jugadorsOrdenats = this.llistaJugadors.toMutableList()
        for (i in 0 until jugadorsOrdenats.size - 1) {
            for (j in i + 1 until jugadorsOrdenats.size) {
                if (jugadorsOrdenats[i].getMillorPuntacio() < jugadorsOrdenats[j].getMillorPuntacio()) {
                    val posTemp = jugadorsOrdenats[i]
                    jugadorsOrdenats[i] = jugadorsOrdenats[j]
                    jugadorsOrdenats[j] = posTemp
                }
            }
        }
        var textRanking = "--- RÀNQUING ---\n"
        for (jugador in jugadorsOrdenats) {
            textRanking += "${jugador.getNom()}: ${jugador.getMillorPuntacio()} fitxes \n"
        }
        return textRanking
    }
}