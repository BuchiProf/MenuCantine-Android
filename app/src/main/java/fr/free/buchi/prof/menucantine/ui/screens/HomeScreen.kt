package fr.free.buchi.prof.menucantine.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.free.buchi.prof.menucantine.R
import fr.free.buchi.prof.menucantine.model.DailyMenu
import fr.free.buchi.prof.menucantine.ui.theme.MyAppTheme

@Composable
fun HomeScreen(
    dailyMenusUiState: DailyMenusUiState,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(8.dp)
) {
    when (dailyMenusUiState) {
        is DailyMenusUiState.Loading -> LoadingScreen(modifier.size(200.dp))
        is DailyMenusUiState.Success ->
            MenuPagerScreen(
                dailyMenus = dailyMenusUiState.dailyMenus,
                modifier = modifier
                    .padding(
                        start = dimensionResource(R.dimen.padding_medium),
                        top = dimensionResource(R.dimen.padding_large),
                        end = dimensionResource(R.dimen.padding_medium),
                        bottom = dimensionResource(R.dimen.padding_large)
                    ),
                contentPadding = contentPadding
            )
        else -> ErrorScreen(retryAction, modifier)
    }
}

/**
 * The home screen displaying the loading message.
 */
@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading),
        modifier = modifier
    )
}

/**
 * The home screen displaying error message with re-attempt button.
 */
@Composable
fun ErrorScreen(retryAction: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(stringResource(R.string.loading_failed))
        Button(onClick = retryAction) {
            Text(stringResource(R.string.retry))
        }
    }
}

@Composable
fun DayMenuCard(dailyMenu: DailyMenu, modifier: Modifier = Modifier) {
        val scrollState = rememberScrollState()
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.verticalScroll(scrollState)
        ) {
            val titleStarters = stringResource(R.string.entrees)
            val titleDishes = stringResource(R.string.plats)
            val titleDesserts = stringResource(R.string.desserts)
            val descStarters = dailyMenu.entree
            val descDishes = dailyMenu.plat
            val descDesserts = dailyMenu.dessert

            Text(
                text = dailyMenu.dateTxt,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(R.dimen.padding_medium)),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            SimpleMenuCard(titleStarters, descStarters)
            SimpleMenuCard(titleDishes, descDishes)
            SimpleMenuCard(titleDesserts, descDesserts)


        }
    }


@Composable
fun SimpleMenuCard(positionPlat: String,
                   descriptionPlat: String,
                   modifier: Modifier = Modifier){
    Card(modifier = modifier
        .fillMaxWidth()
        .padding(dimensionResource(R.dimen.padding_small)),
        shape = RoundedCornerShape(8.dp)){
        Column(modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))) {
            Text(text = "$positionPlat :",
                style = MaterialTheme.typography.titleLarge,
                textDecoration = TextDecoration.Underline,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start)
            Text(text = descriptionPlat,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Justify,
                )
        }
    }
}

@Composable
private fun MenuPagerScreen(
    dailyMenus: List<DailyMenu>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    val pagerState = rememberPagerState(pageCount = {dailyMenus.size})
    HorizontalPager(
        modifier = modifier,
        state = pagerState
    ) {
        page ->
            val dailyMenu = dailyMenus[page]

            DayMenuCard(dailyMenu = dailyMenu, modifier = Modifier
                .fillMaxSize()
                )
        }
    }

/*

@Composable
private fun MenusListScreen(
    dailyMenus: List<DailyMenu>,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {

    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        items(
            items = dailyMenus,
            key = { elementMenu ->
                elementMenu.dateTxt
            }
        ) { elementMenu ->
            DayMenuCard(dailyMenu = elementMenu, modifier = Modifier.fillMaxSize())
        }
    }
}*/
@Preview(showBackground = true)
@Composable
fun SimpleCardScreenPreview() {
    SimpleMenuCard("Titre", "la presentation du plat, de l'entrée ou du dessert et tout autre description à afficher" )
}

@Preview(showBackground = true)
@Composable
fun LoadingScreenPreview() {
    MyAppTheme {
        LoadingScreen(
            Modifier
                .fillMaxSize()
                .size(200.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ErrorScreenPreview() {
    MyAppTheme {
        ErrorScreen({}, Modifier.fillMaxSize())
    }
}

