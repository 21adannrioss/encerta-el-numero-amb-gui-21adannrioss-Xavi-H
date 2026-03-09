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

    public fun setJugador(jugador: Jugador) {
        this.llistaJugadors.add(jugador)
    }

    /**
     * Genera el text del rànquing per mostrar-lo a la vista.
     *
     * @return Text amb el rànquing complet o un missatge si no hi ha dades
     * @author Xavi-H && 21adannrioss
     * @since 06/03/2026
     */
    public fun generarRankingText(): String {
        if (this.llistaJugadors.isEmpty()) return "No hi ha dades de rànquing."
        var textRanking = "--- RÀNQUING ---\n"
        for (jugador in this.llistaJugadors) {
            textRanking += "${jugador.getNom()}: ${jugador.getMillorPuntacio()} \n"
        }
        return textRanking
    }
}