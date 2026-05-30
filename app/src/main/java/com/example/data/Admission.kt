package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "admissions")
data class Admission(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val fullName: String,
    val mobileNumber: String,
    val courseName: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isContacted: Boolean = false
)
