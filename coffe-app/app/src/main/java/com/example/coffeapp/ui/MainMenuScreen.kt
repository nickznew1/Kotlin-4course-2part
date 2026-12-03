/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.coffeapp.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp

import com.example.coffeapp.model.Place


@Composable
fun MainMenuScreen(
    onNextButtonClicked: (Place.PlaceCategory) -> Unit,
    modifier: Modifier = Modifier
) {

    var selectedCategory by rememberSaveable {
        mutableStateOf<Place.PlaceCategory?>(null)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Выберите тип заведения",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        Place.PlaceCategory.values().forEach { category ->

            val selected = selectedCategory == category

            val title = when (category) {
                Place.PlaceCategory.COFFEE_SHOPS -> "Кофейни"
                Place.PlaceCategory.CAFES -> "Кафе"
            }

            val description = when (category) {
                Place.PlaceCategory.COFFEE_SHOPS ->
                    "Ароматный кофе и десерты"

                Place.PlaceCategory.CAFES ->
                    "Вкусная еда и уютная атмосфера"
            }

            Card(
                onClick = {
                    selectedCategory = category
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),

                border = if (selected) {
                    BorderStroke(
                        2.dp,
                        MaterialTheme.colorScheme.primary
                    )
                } else null,

                colors = CardDefaults.cardColors(
                    containerColor = if (selected) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                val category = selectedCategory

                if (category != null) {
                    onNextButtonClicked(category as Place.PlaceCategory)
                }
            },
            enabled = selectedCategory != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Далее")
        }
    }
}
