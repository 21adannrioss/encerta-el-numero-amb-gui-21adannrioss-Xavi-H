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
// TODO: Ordenar ranking de puntuacion
// TODO: Mejorar Diseño de la vista i mejorar README (esto lo hacemos mañana cuando lo tengamos todo echo)
// TODO: El controlador ha de gestionar les possibles excepcions en temps d’execució. No se si se refiere a usar excepciones literales o solo controlar errores.

class VistaEncertaNumeroGUI(private val controlador: ControladorEncertaNumero): Application() {

    // Interficie gràfica
    override fun start(primaryStage: Stage) {

        // Botons
        val btnEncertar = Button("Encertar")
        val btnNovaPartida = Button("Nova partida")
        val btnMostrarRanking = Button("Mostrar Ranking Jugadors")

        // Text
        val txtNumeroEncertar = TextField()

        // Labels
        val lblMissatge = Label()
        val lblResultat = Label()
        val lblHistorial = Label("Números provats: ")
        var lblPuntuacioJugador = Label("La teva puntuació: ${controlador.getJugador().getMillorPuntacio()}")
        var lblRankingJugadors = Label()

        // Desplegable per colors
        val desplegableColors = ComboBox<ModeClarFosc>()
        desplegableColors.items.addAll(ModeClarFosc.values())

        // EVENT 1 → Botó encertar
        btnEncertar.setOnAction {

            val numeroUsuari = txtNumeroEncertar.text.toIntOrNull()

            if (lblResultat.text == "Has encertat el número!" || lblResultat.text == "Ja has guanyat, no pots tornar a adivinar.") lblResultat.text = "Ja has guanyat, no pots tornar a adivinar."
            else if (controlador.comprovarIntents() == 0 || lblResultat.text == "Ja has perdut, no pots tornar a adivinar.") lblResultat.text = "Ja has perdut, no pots tornar a adivinar."
            else {
                if (numeroUsuari == null) lblResultat.text = "Introdueix un número vàlid entre 1 i 100"
                else {
                    val resultat = controlador.comprovarNumero(numeroUsuari)
                    lblPuntuacioJugador.text = "La teva puntuació: ${controlador.getJugador().getMillorPuntacio()}"
                    lblResultat.text = resultat
                    // Actualitzar historial
                    lblHistorial.text = "Números provats: ${controlador.obtenirHistorial()}"
                }
            }
        }

        // Nova partida
        btnNovaPartida.setOnAction {
            controlador.novaPartida()
            lblResultat.text = "Nova partida iniciada!"
            lblHistorial.text = "Números provats: "
            txtNumeroEncertar.clear()
            val vistaRegistrarJugador = VistaRegistrarJugador(controlador)
            vistaRegistrarJugador.start(primaryStage)
        }

        // Canviar mode clar/fosc
        desplegableColors.setOnAction {

            val colorTriat = desplegableColors.value

            primaryStage.scene.root.style = "-fx-background-color: ${colorTriat.backgroundColor};"

            primaryStage.scene.root.lookupAll(".label").forEach {
                if (it is Label) it.style = "-fx-text-fill: ${colorTriat.textColor};"
            }
        }

        // Mouse en el botó
        btnEncertar.setOnMouseEntered {
            lblMissatge.text = "Prova sort!"
        }

        btnMostrarRanking.setOnAction {
            lblRankingJugadors.text = controlador.generarRanking()
        }

        // Organitzar el contingut de la vista
        val vBox = VBox(10.0)
        vBox.padding = Insets(20.0)
        vBox.children.addAll(
            Label("Escull el color de fons"),
            desplegableColors,
            Label("Introdueix un número del 1 al 100:"),
            txtNumeroEncertar,
            btnEncertar,
            lblPuntuacioJugador,
            lblMissatge,
            lblResultat,
            lblHistorial,
            btnNovaPartida,
            btnMostrarRanking,
            lblRankingJugadors
        )

        primaryStage.title = "Encerta el número"
        primaryStage.scene = Scene(vBox, 620.0, 450.0)
        primaryStage.show()
    }
}