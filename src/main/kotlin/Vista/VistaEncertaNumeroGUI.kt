package Vista

import Controller.ControladorEncertaNumero
import Model.ModeClarFosc
import javafx.application.Application
import javafx.geometry.Insets
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.ComboBox
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.layout.VBox
import javafx.stage.Stage

// Faltaria hacer:
// TODO: Que el boton de nueva partida haga una nueva
// TODO: Hacer una especie de puntuaciones para si lo acierta a la primera gana x puntos etc y guardarlo en la lista de la clase DadesJugadorsHighScore
// TODO: Boton para ver ranquin de todos los jugadores ordenados por puntuacion
// TODO: El controlador ha de gestionar les possibles excepcions en temps d’execució. No se si se refiere a usar excepciones literales o solo controlar errores.

class VistaEncertaNumeroGUI(private val controlador: ControladorEncertaNumero): Application() {

    // Interficie gràfica
    override fun start(primaryStage: Stage) {
        // Botons
        val btnModeClar = Button("Mode clar")
        val btnModeFosc = Button("Mode fosc")
        val btnEncertar = Button("Encertar")
        val btnNovaPartida = Button("Nova partida")
        // Text
        val txtNumeroEncertar = TextField()
        // Label
        val lblResultat = Label()
        // Desplegable
        val desplegableColors = ComboBox<ModeClarFosc>()
        desplegableColors.items.addAll(ModeClarFosc.values()) // Afageix els colors del enum al desplegable

        // Events dels botons
        btnEncertar.setOnAction { // Quan es cliqui el botó d'encertar número
            val numeroUsuari = txtNumeroEncertar.text.toIntOrNull()
            if (numeroUsuari == null) lblResultat.text = "Introdueix un número entre 1 i 100"
            else {
                val resultat = controlador.comprovarNumero(numeroUsuari)
                lblResultat.text = resultat
            }
        }

        // Quan s'interactuï amb el desplegable
        desplegableColors.setOnAction {
            val colorTriat = desplegableColors.value
            primaryStage.scene.root.style = "-fx-background-color: ${colorTriat.backgroundColor};"

            // Aplica el color de text a tots els Labels
            primaryStage.scene.root.lookupAll(".label").forEach {
                if (it is Label) it.style = "-fx-text-fill: ${colorTriat.textColor};"
            }
        }
        // Organitzar el contingut de la vista
        val vBox = VBox(10.0)
        vBox.padding = Insets(20.0)
        vBox.children.addAll (
            Label("Escull el color de fons"),
            desplegableColors,
            Label("Introdueix un número del 1 al 100:"),
            txtNumeroEncertar,
            btnEncertar,
            lblResultat,
            btnNovaPartida
        )
        primaryStage.title = "Vista encerta el número GUI"
        primaryStage.scene = Scene(vBox, 300.0, 200.0)
        primaryStage.show()
    }

}