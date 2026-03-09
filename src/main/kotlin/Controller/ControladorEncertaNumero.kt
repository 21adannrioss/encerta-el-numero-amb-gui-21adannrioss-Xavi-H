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
    private var jugador = Jugador("")

    fun comprovarNumero(num: Int): String {
        if (this.partida.jaExisteix(num)) return "Aquest número ja l'has provat!"

        this.partida.aumentarIntents()
        this.jugador.reduirPunts()
        this.partida.registrarIntent(num)

        if (num == this.partida.getNumeroRandom()) return "Has encertat el número!"
        if (this.partida.getIntentsActuals() >= this.partida.getIntentsMax()) return "Has perdut! El número era ${this.partida.getNumeroRandom()}"
        if (num < this.partida.getNumeroRandom()) return "El número és més gran"
        return "El número és més petit"
    }

    public fun registrarJugador(nomJugador: String) {
        this.jugador = Jugador(nomJugador)
    }

    public fun novaPartida(){
        this.jugadors.setJugador(this.jugador)
        this.partida.reiniciar()
    }

    public fun obtenirHistorial(): String{
        return this.partida.obtenirHistorial()
    }

    public fun comprovarIntents(): Int{
        val intentsRestants: Int = partida.getIntentsMax() - partida.getIntentsActuals()
        return intentsRestants
    }
    public  fun getJugador(): Jugador {
        return this.jugador
    }

    public fun generarRanking(): String{
        return this.jugadors.generarRankingText()
    }

}