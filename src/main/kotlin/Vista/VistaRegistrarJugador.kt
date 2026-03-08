package Vista

import Controller.ControladorEncertaNumero
import javafx.application.Application
import javafx.geometry.Insets
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.layout.VBox
import javafx.stage.Stage

class VistaRegistrarJugador: Application() {
    private val controller = ControladorEncertaNumero()
    override fun start(primaryStage: Stage) {
        val txtNomJugador = TextField()
        val btnRegistrarJugador = Button("Registrar Jugador")
        val missatge = Label()

        val vBox = VBox(10.0)
        vBox.padding = Insets(20.0)
        vBox.children.addAll (
            Label("Introdueix el teu nom:"),
            txtNomJugador,
            btnRegistrarJugador,
            missatge
        )
        btnRegistrarJugador.setOnAction {
            val nomJugador = txtNomJugador.text
            if (nomJugador.isNotBlank()){
                controller.registrarJugador(nomJugador)
                val vistaJoc = VistaEncertaNumeroGUI(controller)
                vistaJoc.start(primaryStage)
            } else {
                missatge.text = "Introdueix el teu nom!"
            }
        }
        primaryStage.scene = Scene(vBox, 300.0, 200.0)
        primaryStage.title = "Registrar Jugador"
        primaryStage.show()
    }
}