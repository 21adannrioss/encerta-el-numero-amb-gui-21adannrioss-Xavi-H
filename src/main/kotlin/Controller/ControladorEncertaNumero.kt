package Controller

class ControladorEncertaNumero {
    private val numeroSecret: Int = (1..100).random()

    public fun comprovarNumero(num: Int): String {
        var missatge: String
        if (num == this.numeroSecret) missatge = "Has encertat"
        else if (num < this.numeroSecret) missatge = "El número a encertar és més gran."
        else missatge = "El número a encertar és més petit."
        return missatge
    }
}