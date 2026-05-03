package com.example.bulgarianheritageguide.model

data class HeritageObject(
    val id: Int,
    val name: String,
    val shortDescription: String,
    val fullDescription: String,
    val category: Category,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String
)
