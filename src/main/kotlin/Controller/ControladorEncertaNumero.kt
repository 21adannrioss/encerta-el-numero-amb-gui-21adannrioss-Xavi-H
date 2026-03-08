package Controller

import Model.Jugador
import Model.LlistaJugadors
import Model.Partida

/**
 * Comtrolador del programa principal, junta la vista amb els models de dades
 * @author Xavi-H && Adan
 * @since 06/03/2026
 */
class ControladorEncertaNumero {
    private val partida = Partida(0,100, 5)

    private val jugadors = LlistaJugadors()


    public fun comprovarNumero(num: Int): String {
        this.partida.aumentarIntents()
        this.partida.registrarIntent(num)
        var missatge: String
        if (num == this.partida.getNumeroRandom()) missatge = "Has encertat"
        else if (num < this.partida.getNumeroRandom()) missatge = "El número a encertar és més gran."
        else missatge = "El número a encertar és més petit."
        return missatge
    }

    public fun registrarJugador(nomJugador: String) {
        val jugador = Jugador(nomJugador, 0)
        jugadors.addJugador(jugador)
    }
}