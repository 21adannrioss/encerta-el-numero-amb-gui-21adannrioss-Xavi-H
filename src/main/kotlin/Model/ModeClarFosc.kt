package Model

/**
 * Enum que permet gestionar el mode del color de la pantalla.
 * Permet els seguents tipus de modes:
 * - Clar
 * - Fosc
 * @author Xavi-H && 21adannrioss
 * @since 06/03/2026
 */
enum class ModeClarFosc (val imatgeFons: String,
                         val backgroundColor: String,
                         val textColor: String) {
    FOSC("/src/main/resources/fosc.jpg", "black", "white", ),
    CLAR("/src/main/resources/clar.jpg", "white", "black")
}