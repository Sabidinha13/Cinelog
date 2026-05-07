package com.cinelog.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Banco de dados Room do app.
 * @Database lista as entidades e define a versão do banco.
 * Singleton para evitar múltiplas instâncias.
 */
@Database(
    entities = [MovieEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun movieDao(): MovieDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cinelog_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    /** Popula o banco com filmes de exemplo na primeira execução */
    private class DatabaseCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    populateDatabase(database.movieDao())
                }
            }
        }

        suspend fun populateDatabase(dao: MovieDao) {
            val sampleMovies = listOf(
                MovieEntity(
                    title = "Parasita",
                    year = 2019,
                    genre = "Drama / Thriller",
                    director = "Bong Joon-ho",
                    synopsis = "A família Kim, vivendo na pobreza, infiltra-se aos poucos na vida da rica família Park. O que começa como uma oportunidade logo se transforma em algo muito mais sombrio.",
                    posterUrl = "https://image.tmdb.org/t/p/w500/7IiTTgloJzvGI1TAYymCfbfl3vT.jpg",
                    myRating = 5f,
                    watched = true,
                    favorite = true
                ),
                MovieEntity(
                    title = "Oppenheimer",
                    year = 2023,
                    genre = "Drama / Histórico",
                    director = "Christopher Nolan",
                    synopsis = "A história do físico J. Robert Oppenheimer e seu papel no desenvolvimento da bomba atômica durante a Segunda Guerra Mundial.",
                    posterUrl = "https://image.tmdb.org/t/p/w500/8Gxv8gSFCU0XGDykEGv7zR1n2ua.jpg",
                    myRating = 4.5f,
                    watched = true,
                    favorite = true
                ),
                MovieEntity(
                    title = "Duna",
                    year = 2021,
                    genre = "Ficção Científica",
                    director = "Denis Villeneuve",
                    synopsis = "Paul Atreides, um jovem brilhante e talentoso nascido com um grande destino, deve viajar para o planeta mais perigoso do universo para garantir o futuro de sua família e de seu povo.",
                    posterUrl = "https://image.tmdb.org/t/p/w500/d5NXSklXo0qyIYkgV94XAgMIckC.jpg",
                    myRating = 4f,
                    watched = true,
                    favorite = false
                ),
                MovieEntity(
                    title = "Barbie",
                    year = 2023,
                    genre = "Comédia / Fantasia",
                    director = "Greta Gerwig",
                    synopsis = "Barbie e Ken embarcam em uma jornada de descoberta pelo mundo real depois que Barbie começa a ter pensamentos sobre a morte.",
                    posterUrl = "https://image.tmdb.org/t/p/w500/iuFNMS8U5cb6xfzi51Dbkovj7vM.jpg",
                    myRating = 3.5f,
                    watched = true,
                    favorite = false
                ),
                MovieEntity(
                    title = "Interstellar",
                    year = 2014,
                    genre = "Ficção Científica / Drama",
                    director = "Christopher Nolan",
                    synopsis = "Um grupo de astronautas viaja através de um buraco de minhoca no espaço na tentativa de garantir a sobrevivência da humanidade.",
                    posterUrl = "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lZFWsdRX1iFe.jpg",
                    myRating = 5f,
                    watched = true,
                    favorite = true
                ),
                MovieEntity(
                    title = "Pobres Criaturas",
                    year = 2023,
                    genre = "Drama / Fantasia",
                    director = "Yorgos Lanthimos",
                    synopsis = "A história extraordinária de Bella Baxter, uma jovem mulher trazida de volta à vida pelo brilhante e excêntrico cientista Dr. Godwin Baxter.",
                    posterUrl = "https://image.tmdb.org/t/p/w500/kCGlIMHnOm8JPXq3rXM6c5wMxcT.jpg",
                    myRating = 4f,
                    watched = false,
                    favorite = false
                )
            )
            sampleMovies.forEach { dao.insertMovie(it) }
        }
    }
}
