package fr.free.buchi.prof.menucantine.data

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import fr.free.buchi.prof.menucantine.network.MenuApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

/**
 * Dependency Injection container at the application level.
 */
interface AppContainer {
    val menusRepository: MenusRepository
}

/**
 * Implementation for the Dependency Injection container at the application level.
 *
 * Variables are initialized lazily and the same instance is shared across the whole app.
 */
class DefaultAppContainer : AppContainer {
    companion object {
        private const val BASE_URL = "https://louismarchal.eu.pythonanywhere.com/"
    }
    /**
     * Use the Retrofit builder to build a retrofit object using a kotlinx.serialization converter
     */
    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(BASE_URL)
        .build()

    /**
     * Retrofit service object for creating api calls
     */
    private val retrofitService: MenuApiService by lazy {
        retrofit.create(MenuApiService::class.java)
    }

    /**
     * DI implementation for Menus repository
     */
    override val menusRepository: MenusRepository by lazy {
        DefaultMenusRepository(retrofitService)
    }
}
