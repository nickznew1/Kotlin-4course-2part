
package com.example.coffeapp

import androidx.annotation.StringRes

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable

import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.coffeapp.datasource.DataSource
import com.example.coffeapp.model.Place

import com.example.coffeapp.ui.MainMenuScreen

import com.example.coffeapp.ui.PlaceDetailsScreen

import com.example.coffeapp.ui.StartOrderScreen
import com.example.coffeapp.ui.theme.PlacesListScreen

enum class LunchTrayScreen(@StringRes val title: Int) {
    Start(R.string.app_name),
    MainMenu(R.string.choose_category),
    CoffeeShops(R.string.coffee_shops),
    Cafes(R.string.cafes),
    PlaceDetails(R.string.place_details)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LunchTrayBar(
    currentScreen: LunchTrayScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier,
) {
    TopAppBar(
        title = {
            Text(stringResource(currentScreen.title))
        },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        }
    )
}

private const val PLACE_ID_ARG = "placeId"

@Composable
fun LunchTrayApp() {

    val navController: NavHostController = rememberNavController()

    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    val currentScreen = when (currentRoute) {

        "${LunchTrayScreen.PlaceDetails.name}/{$PLACE_ID_ARG}" ->
            LunchTrayScreen.PlaceDetails

        else -> LunchTrayScreen.values().firstOrNull {
            it.name == currentRoute
        } ?: LunchTrayScreen.Start
    }

    Scaffold(
        topBar = {
            LunchTrayBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = {
                    navController.navigateUp()
                }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = LunchTrayScreen.Start.name,
            modifier = Modifier.padding(innerPadding)
        ) {


            composable(route = LunchTrayScreen.Start.name) {
                StartOrderScreen(
                    onStartOrderButtonClicked = {
                        navController.navigate(
                            LunchTrayScreen.MainMenu.name
                        )
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                )
            }


            composable(route = LunchTrayScreen.MainMenu.name) {
                MainMenuScreen(
                    onNextButtonClicked = { category ->

                        when (category) {

                            Place.PlaceCategory.COFFEE_SHOPS -> {
                                navController.navigate(
                                    LunchTrayScreen.CoffeeShops.name
                                )
                            }

                            Place.PlaceCategory.CAFES -> {
                                navController.navigate(
                                    LunchTrayScreen.Cafes.name
                                )
                            }
                        }
                    }
                )
            }

            // 3. Список кофеен
            composable(route = LunchTrayScreen.CoffeeShops.name) {
                PlacesListScreen(
                    places = DataSource.coffeeShops,
                    onNextButtonClicked = { placeId ->

                        navController.navigate(
                            "${LunchTrayScreen.PlaceDetails.name}/$placeId"
                        )
                    }
                )
            }

            // 4. Список кафе
            composable(route = LunchTrayScreen.Cafes.name) {
                PlacesListScreen(
                    places = DataSource.cafes,
                    onNextButtonClicked = { placeId ->

                        navController.navigate(
                            "${LunchTrayScreen.PlaceDetails.name}/$placeId"
                        )
                    }
                )
            }


            composable(
                route = "${LunchTrayScreen.PlaceDetails.name}/{$PLACE_ID_ARG}",
                arguments = listOf(
                    navArgument(PLACE_ID_ARG) {
                        type = NavType.StringType
                    }
                )
            ) { entry ->

                val placeId = entry.arguments?.getString(PLACE_ID_ARG)

                val place = placeId?.let {
                    DataSource.findPlace(it)
                }

                if (place != null) {
                    PlaceDetailsScreen(
                        place = place,
                        onBackButtonClicked = {
                            navController.popBackStack()
                        }
                    )
                } else {
                    Text("Заведение не найдено")
                }
            }
        }
    }
}



