package com.example.ayurchain.data.model

data class HerbSpecies(
    val id: String,
    val name: String,
    val scientificName: String,
    val description: String? = null,
    val category: String = "General"
)