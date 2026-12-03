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
package com.example.coffeapp.datasource

import com.example.coffeapp.R
import com.example.coffeapp.model.Place

/**
 * Map of available menu items to be displayed in the menu fragments.
 */
object DataSource {

    val coffeeShops: List<Place> = listOf(

        Place.CoffeeShop(
            id = "coffee_1",
            name = "Coffee House",
            description = "Уютная кофейня с ароматным кофе, " +
                    "свежими десертами и приятной атмосферой.",
            address = "ул. Ленина, 12",
            imageRes = R.drawable.kofe
        ),

        Place.CoffeeShop(
            id = "coffee_2",
            name = "Bean Brew",
            description = "Современная кофейня с большим " +
                    "выбором кофейных напитков.",
            address = "ул. Пушкина, 34",
            imageRes = R.drawable.kofe2
        )
    )


    val cafes: List<Place> = listOf(

        Place.Cafe(
            id = "cafe_1",
            name = "Italian Cafe",
            description = "Кафе с итальянской кухней, " +
                    "свежими ингредиентами и домашними десертами.",
            address = "пр. Мира, 25",
            imageRes = R.drawable.kofe3
        ),

        Place.Cafe(
            id = "cafe_2",
            name = "Family Cafe",
            description = "Уютное семейное кафе с разнообразным " +
                    "меню и комфортной обстановкой.",
            address = "ул. Садовая, 8",
            imageRes = R.drawable.kofe4
        )
    )


    private val allPlaces = coffeeShops + cafes


    fun findPlace(id: String): Place? {
        return allPlaces.firstOrNull { it.id == id }
    }
}