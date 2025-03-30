package fr.free.buchi.prof.menucantine.network

import fr.free.buchi.prof.menucantine.model.DailyMenu
import retrofit2.http.GET

interface MenuApiService {
    @GET("api_tab")
    suspend fun getMenus(): List<DailyMenu>
}
