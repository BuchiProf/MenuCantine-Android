package fr.free.buchi.prof.menucantine.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import fr.free.buchi.prof.menucantine.data.MenusRepository
import fr.free.buchi.prof.menucantine.AmphibiansApplication
import fr.free.buchi.prof.menucantine.model.DailyMenu
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

/**
 * UI state for the Home screen
 */
sealed interface DailyMenusUiState {
    data class Success(val dailyMenus: List<DailyMenu>) : DailyMenusUiState
    object Error : DailyMenusUiState
    object Loading : DailyMenusUiState
}

/**
 * ViewModel containing the app data and method to retrieve the data
 */
class MenuCantineViewModel(private val amphibiansRepository: MenusRepository) : ViewModel() {

    var dailyMenusUiState: DailyMenusUiState by mutableStateOf(DailyMenusUiState.Loading)
        private set

    init {
        getMenus()
    }

    fun getMenus() {
        viewModelScope.launch {
            dailyMenusUiState = DailyMenusUiState.Loading
            dailyMenusUiState = try {
                DailyMenusUiState.Success(amphibiansRepository.getMenus())
            } catch (e: IOException) {
                DailyMenusUiState.Error
            } catch (e: HttpException) {
                DailyMenusUiState.Error
            }
        }
    }

    /**
     * Factory for [MenuCantineViewModel] that takes [MenusRepository] as a dependency
     */
    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as AmphibiansApplication)
                val amphibiansRepository = application.container.amphibiansRepository
                MenuCantineViewModel(amphibiansRepository = amphibiansRepository)
            }
        }
    }
}
