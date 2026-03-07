package Model

/**
 * Classe encarregada de gestionar les dades dels jugadors i el rànquing de millors puntuacions del joc.
 *
 * @author Xavi-H && 21adannrioss
 * @since 07/03/2026
 */
class DadesJugadorsIHighScore {
    private val llistaJugadors: MutableList<Jugador>

    /**
     * Inicialitza la llista de jugadors.
     *
     * @param llistaJugados Llista inicial de jugadors amb les seves puntuacions
     * @author Xavi-H && 21adannrioss
     * @since 07/03/2026
     */
    constructor(llistaJugados: MutableList<Jugador>) {
        this.llistaJugadors = llistaJugados
    }

    /**
     * Actualitza el rànquing amb la puntuació d'un jugador.
     *
     * @param nom Nom del jugador
     * @param intents Nombre d'intents realitzats a la partida
     * @author Xavi-H && 21adannrioss
     * @since 07/03/2026
     */
    public fun actualitzarRanking(nom: String, intents: Int) {
        var trobat = false

        for (j in llistaJugadors) {
            if (j.nom.equals(nom, ignoreCase = true)) {
                if (intents < j.millorPuntuacio) {
                    j.millorPuntuacio = intents
                }
                trobat = true
            }
        }

        if (!trobat) {
            llistaJugadors.add(Jugador(nom, intents))
        }
    }

    /**
     * Genera el text del rànquing per mostrar-lo a la vista.
     *
     * @return Text amb el rànquing complet o un missatge si no hi ha dades
     * @author Xavi-H && 21adannrioss
     * @since 06/03/2026
     */
    public fun generarRankingText(): String {
        if (llistaJugadors.isEmpty()) return "No hi ha dades de rànquing."

        var textRanking = "--- RÀNQUING ---\n"
        for (jugador in llistaJugadors) {
            textRanking += "${jugador.nom}: ${jugador.millorPuntuacio} intents\n"
        }
        return textRanking
    }
}