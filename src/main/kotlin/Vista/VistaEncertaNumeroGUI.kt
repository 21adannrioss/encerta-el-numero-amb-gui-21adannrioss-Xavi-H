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

// Faltaria hacer:
// TODO: El modo claro y oscuro, y poder cambiar entre ellos
// TODO: Boton para empezar una nueva partida
// TODO: Hacer como una pestaña antes de la partida para guardar nombre del jugador y almacenarlo en la lista de jugadores
// TODO: Hacer una especie de puntuaciones para si lo acierta a la primera gana x puntos etc y guardarlo en la lista de la clase DadesJugadorsHighScore
// TODO: Boton para ver ranquin de todos los jugadores ordenados por puntuacion
// TODO: El controlador ha de gestionar les possibles excepcions en temps d’execució. No se si se refiere a usar excepciones literales o solo controlar errores.
// TODO: Hacer un Readme.md bien explicado

class VistaEncertaNumeroGUI: Application() {

    // Controlador de la lógica
    val controlador = ControladorEncertaNumero()

    // Interficie gràfica
    override fun start(primaryStage: Stage) {
        // Botons
        val btnModeClar = Button("Mode clar")
        val btnModeFosc = Button("Mode fosc")
        val btnEncertar = Button("Encertar")
        // Text
        val txtNumeroEncertar = TextField()
        // Label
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
        // Events dels botons
        btnEncertar.setOnAction { // Quan es cliqui
            val numeroUsuari = txtNumeroEncertar.text.toIntOrNull()
            if (numeroUsuari == null) lblResultat.text = "Introdueix un número entre 1 i 100"
            else {
                val resultat = controlador.comprovarNumero(numeroUsuari)
                lblResultat.text = resultat
            }
        }

        val scene = Scene(vBox, 300.0, 200.0)
        primaryStage.title = "Vista encerta el número GUI"
        primaryStage.scene = scene
        primaryStage.show()
    }

}