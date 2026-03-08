package Controller

import Vista.VistaEncertaNumeroGUI
import javafx.application.Application

// TODO: El controlador és qui ha de crear objectes dels tipus de dades i gestionar les dades per a ser mostrades a la vista.
// TODO: Fer que el min i max del random siguin parametritzats enlloc de 0-100 fixe, fer apostes, etc.
// TODO: El controlador ha de gestionar les possibles excepcions en temps d’execució.
/**
 * Comtrolador del programa principal, junta la vista amb els models de dades
 * @author Xavi-H && Adan
 * @since 06/03/2026
 */
fun execucióPrograma(){
    Application.launch(VistaEncertaNumeroGUI::class.java)
}