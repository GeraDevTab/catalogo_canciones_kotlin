class Cancion(
    val titulo: String,
    val artista: String,
    val anioPublicacion: Int,
    var recuentoReproduccion: Int,
    var isPopular: Boolean
) {
    fun imprimirDescripcion() {
        println("$titulo, interpretada por $artista, se lanzó en $anioPublicacion")
    }
}