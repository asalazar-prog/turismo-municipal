package com.asalazar.turismomunicipal.model

import com.asalazar.turismomunicipal.R

data class TouristSite(
    val name: String,
    val imageRes: Int
)

val touristSiteList = listOf(
    TouristSite(
        "Ecoparque Cerro del Borrego",
        R.drawable.cerro_borrego
    ),
    TouristSite(
        "Paseo del Río",
        R.drawable.paseo_rio
    ),
    TouristSite(
        "Palacio de Hierro",
        R.drawable.palacio_hierro
    ),
    TouristSite(
        "Teleférico de Orizaba",
        R.drawable.teleferico
    ),
    TouristSite(
        name = "Museo de Arte Popular de Veracruz",
        imageRes = R.drawable.museo_arte
    )
)
