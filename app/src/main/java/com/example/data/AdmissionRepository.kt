package com.example.data

import kotlinx.coroutines.flow.Flow

class AdmissionRepository(private val admissionDao: AdmissionDao) {
    val allAdmissions: Flow<List<Admission>> = admissionDao.getAllAdmissions()

    suspend fun insert(admission: Admission) {
        admissionDao.insert(admission)
    }

    suspend fun updateContacted(id: Int, isContacted: Boolean) {
        admissionDao.updateContacted(id, isContacted)
    }

    suspend fun delete(id: Int) {
        admissionDao.delete(id)
    }
}
