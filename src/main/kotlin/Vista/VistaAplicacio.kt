package Vista

import Controller.ControladorEncertaNumero
import javafx.application.Application
import javafx.stage.Stage

/**
 * Vista inicial que crida a la vista de registre, es la que crea el controlador que anira passant a la resta de vistes
 * @author Xavi-H && Adan
 * @since 09/03/2026
 */
class VistaAplicacio: Application() {
    private val controller = ControladorEncertaNumero()

    override fun start(stage: Stage) {
        val vistaRegistrarJugador = VistaRegistrarJugador(this.controller)
        vistaRegistrarJugador.start(stage)
    }
}