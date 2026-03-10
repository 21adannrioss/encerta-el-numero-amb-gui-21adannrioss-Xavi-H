package Vista

import Controller.ControladorEncertaNumero
import javafx.application.Application
import javafx.stage.Stage

class VistaAplicacio: Application() {
    private val controller = ControladorEncertaNumero()

    override fun start(stage: Stage) {
        val vistaRegistrarJugador = VistaRegistrarJugador(this.controller)
        vistaRegistrarJugador.start(stage)
    }
}