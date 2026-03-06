package Vista

import javafx.application.Application
import javafx.geometry.Insets
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.layout.VBox
import javafx.stage.Stage

class VistaEncertaNumeroGUI: Application() {
    override fun start(primaryStage: Stage) {
        // Botons
        val btnModeClar = Button("Mode clar")
        val btnModeFosc = Button("Mode fosc")
        val btnEncertar = Button("Encertar")
        // Text
        val txtNumeroEncertar = TextField()
        val lblResultat = Label()
        // Organitzar el contingut de la vista
        val vBox = VBox(10.0)
        vBox.padding = Insets(20.0)
        vBox.children.addAll (
            btnModeClar,
                    btnModeFosc,
            Label("Introdueix un número del 1 al 100:"),
            txtNumeroEncertar,
            btnEncertar,
            lblResultat
        )
        val scene = Scene(vBox, 300.0, 200.0)
        primaryStage.scene = scene
        primaryStage.show()
    }
}