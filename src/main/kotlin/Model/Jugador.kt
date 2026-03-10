package Model

import Exception.FitxesMenorACeroException

/**
 * Classe de dades que representa un jugador del joc.
 *
 * @property nom Nom del jugador
 * @property millorPuntuacio Millor puntuació aconseguida
 * @author Xavi-H && 21adannrioss
 * @since 07/03/2026
 */
class Jugador{
    private val nom: String
    private var millorPuntuacio: Int

    constructor(nom: String){
        this.nom = nom
        this.millorPuntuacio = 100
    }

    // Cada cop que falli l'encert se li resta 20 punts a la puntuació total
    public fun reduirPunts(){
        if (this.millorPuntuacio > 0) this.millorPuntuacio -= 20
        else throw FitxesMenorACeroException()
    }

    public fun getMillorPuntacio(): Int {
        return this.millorPuntuacio
    }

    public fun getNom(): String{
        return this.nom
    }

}