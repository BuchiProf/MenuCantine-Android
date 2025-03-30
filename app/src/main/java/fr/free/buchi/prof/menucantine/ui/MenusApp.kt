package fr.free.buchi.prof.menucantine.ui


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import fr.free.buchi.prof.menucantine.R
import fr.free.buchi.prof.menucantine.ui.screens.HomeScreen
import fr.free.buchi.prof.menucantine.ui.screens.MenuCantineViewModel


@Composable
fun MenuCantineApp() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            MenuTopAppBar()
        }
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val menuCantineViewModel: MenuCantineViewModel =
                viewModel(factory = MenuCantineViewModel.Companion.Factory)
            HomeScreen(
                dailyMenusUiState = menuCantineViewModel.dailyMenusUiState,
                retryAction = menuCantineViewModel::getMenus,
                modifier = Modifier.fillMaxSize(),
                contentPadding = it
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically){
                Image(
                    modifier = Modifier
                        .size(dimensionResource(R.dimen.image_size))
                        .padding(dimensionResource(R.dimen.padding_small))
                        .clip(MaterialTheme.shapes.small),
                    painter = painterResource(R.drawable.logo),

                    // Content Description is not needed here - image is decorative, and setting a
                    // null content description allows accessibility services to skip this element
                    // during navigation.

                    contentDescription = null
                )
            Text(
                stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium
            )
        }
}
    )
}

@Preview
@Composable
fun TopAppPreview(){
    MenuCantineApp()
}