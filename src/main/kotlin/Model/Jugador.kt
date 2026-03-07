package Model

/**
 * Data classe de dades que representa un jugador del joc.
 *
 * @property nom Nom del jugador
 * @property millorPuntuacio Millor puntuació aconseguida
 * @author Xavi-H && 21adannrioss
 * @since 07/03/2026
 */
data class Jugador(
    val nom: String,
    var millorPuntuacio: Int
)