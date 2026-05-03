package com.example.bulgarianheritageguide.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ratings")
data class RatingEntity(
    @PrimaryKey val heritageId: Int,
    val rating: Float
)
