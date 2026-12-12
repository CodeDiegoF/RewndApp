package com.example.rewndapp.repositories

import com.example.rewndapp.model.Estado
import com.example.rewndapp.model.Serie
import java.util.Calendar

object SerieRepository {
    private val series = mutableListOf(
        Serie(
            titulo = "Dark",
            anio = 2017,
            generos = "Misterio, ciencia ficción",
            pais = "Alemania",
            totalTemporadas = 3,
            episodios = 26,
            idioma = "Alemán",
            sinopsis = "La desaparición de un niño lleva a cuatro familias de un pequeño pueblo alemán a descubrir un misterio que atraviesa generaciones.",
            imagen = "https://image.tmdb.org/t/p/w500/apbrbWs8M9lyOpJYU5WXrpFbk1Z.jpg",
            estado = Estado.VIENDO,
            temporadasTerminadas = 1,
            temporadaEnCurso = 2
        ),
        Serie(
            titulo = "Severance",
            anio = 2022,
            generos = "Drama, ciencia ficción",
            pais = "Estados Unidos",
            totalTemporadas = 2,
            episodios = 19,
            idioma = "Inglés",
            sinopsis = "Los empleados de una empresa se someten a un procedimiento que separa sus recuerdos del trabajo de los de su vida personal.",
            imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRw5_9Fvdo-a5kuHwj_AlSo1EZoGeY4Fgot7IVCjnDZzg&s=10",
            estado = Estado.VIENDO,
            temporadasTerminadas = 0,
            temporadaEnCurso = 1
        ),
        Serie(
            titulo = "Attack on Titan",
            anio = 2013,
            generos = "Anime, acción, drama",
            pais = "Japón",
            totalTemporadas = 4,
            episodios = 89,
            idioma = "Japonés",
            sinopsis = "La humanidad lucha por sobrevivir tras los muros frente a unos gigantescos titanes.",
            imagen = "https://image.tmdb.org/t/p/w500/hTP1DtLGFamjfu8WqjnuQdP1n4i.jpg",
            estado = Estado.COMPLETADA,
            temporadasTerminadas = 4,
            temporadaEnCurso = 0
        ),
        Serie(
            titulo = "Bárbaros",
            anio = 2020,
            generos = "Drama histórico, acción",
            pais = "Alemania",
            totalTemporadas = 2,
            episodios = 12,
            idioma = "Alemán",
            sinopsis = "Tres guerreros unen sus destinos en la batalla que enfrentará a las tribus germanas contra Roma.",
            imagen = "https://image.tmdb.org/t/p/w342/r3cUaeLUGT8c0YIR8qCDDH2iJSU.jpg",
            estado = Estado.VIENDO,
            temporadasTerminadas = 0,
            temporadaEnCurso = 1
        ),
        Serie(
            titulo = "From",
            anio = 2022,
            generos = "Terror, misterio, ciencia ficción",
            pais = "Estados Unidos",
            totalTemporadas = 3,
            episodios = 30,
            idioma = "Inglés",
            sinopsis = "Los habitantes de un pueblo misterioso buscan una salida mientras sobreviven a criaturas nocturnas.",
            imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ1_Z9V_fpl8A7TPENkZBkoZvwuRJrTS4-k8MbIFo6GOA&s=10",
            estado = Estado.VIENDO,
            temporadasTerminadas = 1,
            temporadaEnCurso = 2
        ),
    )

    // Series que se pueden encontrar al buscar (más adelante vendrán de la API)
    private val catalogo = listOf(
        Serie(
            titulo = "The Bear",
            anio = 2022,
            generos = "Drama, comedia",
            pais = "Estados Unidos",
            totalTemporadas = 3,
            episodios = 28,
            idioma = "Inglés",
            sinopsis = "Un joven chef regresa a Chicago para hacerse cargo del restaurante familiar y transformarlo junto a su equipo.",
            imagen = "https://i.pinimg.com/736x/74/d0/3c/74d03c5c4cc15f6edd7e77a24ed02b9a.jpg",
            estado = Estado.POR_VER
        ),
        Serie(
            titulo = "We Bare Bears",
            anio = 2015,
            generos = "Animación, comedia",
            pais = "Estados Unidos",
            totalTemporadas = 4,
            episodios = 140,
            idioma = "Inglés",
            sinopsis = "Tres hermanos osos intentan encajar en la vida humana en San Francisco.",
            imagen = "https://es.web.img3.acsta.net/pictures/15/09/02/15/43/027663.jpg",
            estado = Estado.POR_VER
        ),
        Serie(
            titulo = "The Last of Us",
            anio = 2023,
            generos = "Drama, supervivencia",
            pais = "Estados Unidos",
            totalTemporadas = 1,
            episodios = 9,
            idioma = "Inglés",
            sinopsis = "Joel y Ellie atraviesan una América devastada para encontrar una posible cura.",
            imagen = "https://image.tmdb.org/t/p/w500/uKvVjHNqB5VmOrdxqAt2F7J78ED.jpg",
            estado = Estado.POR_VER
        )
    )

    // Series de ejemplo para la lista común(estrenos del año actual)
    private val estrenos = listOf(
        Serie(
            titulo = "A Knight of the Seven Kingdoms",
            anio = 2026,
            generos = "Fantasía, aventura, drama",
            pais = "Estados Unidos",
            totalTemporadas = 1,
            episodios = 6,
            idioma = "Inglés",
            sinopsis = "Un caballero de costumbres humildes y su joven escudero recorren los Siete Reinos en busca de aventuras.",
            imagen = "https://m.media-amazon.com/images/M/MV5BYzg4M2U3YWMtMWY4MS00MzFkLTk2ZWQtOThiOGYxZDEyMGQ2XkEyXkFqcGc@._V1_.jpg",
            estado = Estado.POR_VER
        ),
        Serie(
            titulo = "Star Trek: Starfleet Academy",
            anio = 2026,
            generos = "Ciencia ficción, aventura, drama",
            pais = "Estados Unidos",
            totalTemporadas = 1,
            episodios = 10,
            idioma = "Inglés",
            sinopsis = "Una nueva generación de cadetes aprende a convertirse en oficiales de la Flota Estelar mientras vive aventuras a través de la galaxia.",
            imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRnuqXZpTmEXPS52YBpjgN1PwkwFn-CqJseLKD9tgA0Ag&s=10",
            estado = Estado.POR_VER
        ),
        Serie(
            titulo = "Agatha Christie's Seven Dials",
            anio = 2026,
            generos = "Misterio, crimen, drama",
            pais = "Reino Unido",
            totalTemporadas = 1,
            episodios = 3,
            idioma = "Inglés",
            sinopsis = "Tras una muerte inesperada en una fiesta de campo, una joven investigadora descubre una conspiración y sigue la pista de los misteriosos Seven Dials.",
            imagen = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQcD1C5_UMlvR_tHL6fOXlOZfvI8-AqgLGPboMzjmGFQQ&s=10",
            estado = Estado.POR_VER
        )
    )

    fun getSeries(): List<Serie> {
        return series.toList()
    }

    fun getEstrenos(): List<Serie> {
        val anioActual = Calendar.getInstance().get(Calendar.YEAR)
        return estrenos
            .filter { it.anio == anioActual }
            .map{ estreno ->
                series.find { it.titulo == estreno.titulo } ?: estreno }
    }

    fun addSerie(serie: Serie) {
        series.add(serie)
    }

    fun updateSerie(serie: Serie) {
        val posicion = series.indexOfFirst { it.id == serie.id }
        if (posicion != -1) {
            series[posicion] = serie
        }
    }

    fun deleteSerie(id: String) {
        series.removeAll { it.id == id }
    }

    fun buscarSeries(texto: String): List<Serie> {
        if (texto.isBlank()) {
            return emptyList()
        }
        return catalogo.filter { serie ->
            serie.titulo.contains(texto, ignoreCase = true) && series.none { it.id == serie.id }
        }
    }
}