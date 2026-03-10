package Controller

import Model.Jugador
import Model.LlistaJugadors
import Model.Partida
import Exception.*

/**
 * Controlador del programa principal, junta la vista amb els models de dades
 *
 * @author Xavi-H && 21adannrioss
 * @since 06/03/2026
 */
class ControladorEncertaNumero {
    private var partida = Partida(0,100, 5)
    private val jugadors = LlistaJugadors()
    private var jugador = Jugador("")

    @Throws(NumeroJaIntentatException::class, NumeroForaRangException::class, SenseIntentsException::class)
    fun comprovarNumero(num: Int): String {
        try {
            this.partida.aumentarIntents()
        } catch (e: SenseIntentsException) {
            println(e.message)
        }

        this.jugador.reduirPunts()

        try {
            this.partida.registrarIntent(num)
        } catch (e: NumeroForaRangException){
            println(e.message)
        } catch (e: NumeroJaIntentatException) {
            println(e.message)
        }

        if (num == this.partida.getNumeroRandom()) return "Has encertat el número!"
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

    public fun getJugador(): Jugador {
        return this.jugador
    }

    public fun getNumeroRandom(): Int {
        return this.partida.getNumeroRandom()
    }

    public fun generarRanking(): String{
        return this.jugadors.generarRankingText()
    }
}