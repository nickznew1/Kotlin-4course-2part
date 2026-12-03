package com.example.coffeapp.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coffeapp.model.Place
import com.example.coffeapp.ui.PlaceListItem

@Composable
fun PlacesListScreen(
    places: List<Place>,
    onNextButtonClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    var selectedPlaceId by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    val selectedPlace = places.firstOrNull {
        it.id == selectedPlaceId
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(
                items = places,
                key = { it.id }
            ) { place ->

                PlaceListItem(
                    place = place,
                    selected = selectedPlaceId == place.id,
                    onClick = {
                        selectedPlaceId = place.id
                    }
                )
            }
        }

        Button(
            onClick = {
                selectedPlace?.let {
                    onNextButtonClicked(it.id)
                }
            },
            enabled = selectedPlace != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Далее")
        }
    }
}