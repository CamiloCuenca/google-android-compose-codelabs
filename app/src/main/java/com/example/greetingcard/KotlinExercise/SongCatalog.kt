package com.example.greetingcard.KotlinExercise

class SongCatalog(
    val title: String,
    val artist: String,
    val releaseYear: Int,
    val playCount: Int
) {


    /**
     *  5. Catálogo de canciones
     * Imagina que necesitas crear una app de reproducción de música.
     *
     * Crea una clase que pueda representar la estructura de una canción. La clase Song debe incluir estos elementos de código:
     *
     * Propiedades para el título, el artista, el año de publicación y el recuento de reproducciones
     * Propiedad que indica si la canción es popular (si el recuento de reproducciones es inferior a 1,000, considera que es poco popular)
     * Un método para imprimir la descripción de una canción en este formato:
     * "[Título], interpretada por [artista], se lanzó en [año de lanzamiento]".
     *
     */

    // Propiedad calculada
    val isPopular: Boolean
        get() = playCount >= 1000

    fun descriptionSong() {
        println("\"$title\", interpretada por $artist, se lanzó en $releaseYear.")
    }
}

fun main() {
    val song = SongCatalog(
        title = "Enemigo",
        artist = "Enjambre",
        releaseYear = 2023,
        playCount = 13000
    )

    song.descriptionSong()
    println("¿Es popular? ${song.isPopular}")
}