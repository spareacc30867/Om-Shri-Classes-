package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AdmissionDao {
    @Query("SELECT * FROM admissions ORDER BY timestamp DESC")
    fun getAllAdmissions(): Flow<List<Admission>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(admission: Admission)

    @Query("DELETE FROM admissions WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("UPDATE admissions SET isContacted = :isContacted WHERE id = :id")
    suspend fun updateContacted(id: Int, isContacted: Boolean)
}
