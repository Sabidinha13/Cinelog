package com.cinelog.app.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.cinelog.app.data.model.Movie

/**
 * ENTIDADE - mapeada para uma tabela no banco de dados Room (SQLite).
 * @Entity define o nome da tabela.
 * @PrimaryKey define a chave primária (autoGenerate = true cria IDs automáticos).
 * @ColumnInfo define o nome da coluna no banco.
 */
@Entity(tableName = "movies")
data class MovieEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "year")
    val year: Int,

    @ColumnInfo(name = "genre")
    val genre: String,

    @ColumnInfo(name = "director")
    val director: String,

    @ColumnInfo(name = "synopsis")
    val synopsis: String,

    @ColumnInfo(name = "poster_url")
    val posterUrl: String = "",

    @ColumnInfo(name = "my_rating")
    val myRating: Float = 0f,

    @ColumnInfo(name = "watched")
    val watched: Boolean = false,

    @ColumnInfo(name = "favorite")
    val favorite: Boolean = false,

    @ColumnInfo(name = "added_at")
    val addedAt: Long = System.currentTimeMillis()
) {
    /** Converte Entidade (banco) → Data Class (domínio) */
    fun toMovie(): Movie = Movie(
        id = id,
        title = title,
        year = year,
        genre = genre,
        director = director,
        synopsis = synopsis,
        posterUrl = posterUrl,
        myRating = myRating,
        watched = watched,
        favorite = favorite,
        addedAt = addedAt
    )

    companion object {
        /** Converte Data Class (domínio) → Entidade (banco) */
        fun fromMovie(movie: Movie): MovieEntity = MovieEntity(
            id = movie.id,
            title = movie.title,
            year = movie.year,
            genre = movie.genre,
            director = movie.director,
            synopsis = movie.synopsis,
            posterUrl = movie.posterUrl,
            myRating = movie.myRating,
            watched = movie.watched,
            favorite = movie.favorite,
            addedAt = movie.addedAt
        )
    }
}
