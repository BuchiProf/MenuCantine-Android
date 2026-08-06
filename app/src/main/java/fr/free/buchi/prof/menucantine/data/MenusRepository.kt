package fr.free.buchi.prof.menucantine.data

import fr.free.buchi.prof.menucantine.model.DailyMenu
import fr.free.buchi.prof.menucantine.network.MenuApiService

/**
 * Repository retrieves amphibian data from underlying data source.
 */
interface MenusRepository {
    /** Retrieves list of amphibians from underlying data source */
    suspend fun getMenus(): List<DailyMenu>
}

/**
 * Network Implementation of repository that retrieves amphibian data from underlying data source.
 */
class DefaultMenusRepository(
    private val menuApiService: MenuApiService,
) : MenusRepository {
    /** Retrieves list of amphibians from underlying data source */
    override suspend fun getMenus(): List<DailyMenu> = menuApiService.getMenus()
}
