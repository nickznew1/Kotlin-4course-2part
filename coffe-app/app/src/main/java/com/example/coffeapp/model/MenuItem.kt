package com.example.coffeapp.model

import androidx.annotation.DrawableRes
import java.text.NumberFormat


sealed class Place(
    open val id: String,
    open val name: String,
    open val description: String,
    open val address: String,
    @DrawableRes open val imageRes: Int
) {

    data class CoffeeShop(
        override val id: String,
        override val name: String,
        override val description: String,
        override val address: String,
        @DrawableRes override val imageRes: Int
    ) : Place(
        id,
        name,
        description,
        address,
        imageRes
    )

    data class Cafe(
        override val id: String,
        override val name: String,
        override val description: String,
        override val address: String,
        @DrawableRes override val imageRes: Int
    ) : Place(
        id,
        name,
        description,
        address,
        imageRes
    )
    enum class PlaceCategory {
        COFFEE_SHOPS,
        CAFES
    }
}
