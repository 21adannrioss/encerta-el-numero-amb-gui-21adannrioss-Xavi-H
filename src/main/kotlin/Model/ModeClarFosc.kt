package Model

/**
 * Enum que permet gestionar el mode del color de la pantalla.
 * Permet els seguents tipus de modes:
 * - Clar
 * - Fosc
 * @author Xavi-H && 21adannrioss
 * @since 06/03/2026
 */
enum class ModeClarFosc (val consoleColor: String,
                         val backgroundColor: String,
                         val textColor: String) {
    RESET("\u001b[0m", "transparent", "black"),
    FOSC("\u001b[0;30m", "black", "white"),
    CLAR("\u001b[0;37m", "white", "black")
}