package com.example.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.Admission
import com.example.data.AppDatabase
import com.example.data.AdmissionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class StudentReview(
    val id: Int,
    val name: String,
    val role: String,
    val rating: Int,
    val comment: String
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: AdmissionRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = AdmissionRepository(database.admissionDao())
    }

    val admissions: StateFlow<List<Admission>> = repository.allAdmissions
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Form states
    var formFullName by mutableStateOf("")
    var formMobileNumber by mutableStateOf("")
    var formCourseInterested by mutableStateOf("Basic to Advanced Tailoring") // Default
    var formMessage by mutableStateOf("")
    var formSuccessMessage by mutableStateOf<String?>(null)
    var formErrorMessage by mutableStateOf<String?>(null)

    // Gallery Lightbox state
    var lightboxImageUri by mutableStateOf<String?>(null)

    // Gallery Category filter
    var selectedGalleryCategory by mutableStateOf("All")

    // Course search & filter query
    var courseSearchQuery by mutableStateOf("")
    var selectedCourseCategory by mutableStateOf("All")

    // Interactive Student Reviews state and form variables
    var reviewsList = androidx.compose.runtime.mutableStateListOf<StudentReview>(
        StudentReview(
            id = 1,
            name = "Neha Patel",
            role = "Housewife & Boutique Owner in Surat",
            rating = 5,
            comment = "Om Shri Classes completely changed my life! I was a housewife with no previous styling experience. Parul Ben guided me so patiently. Today, I run my own micro-boutique from home and earn ₹15,000 every month!"
        ),
        StudentReview(
            id = 2,
            name = "Kajal Vadhel",
            role = "Fashion Design Aspirant",
            rating = 5,
            comment = "The Designer Blouse making course is excellent. The fitting secrets taught are unavailable anywhere else. My clients are so happy with the perfect fitting!"
        ),
        StudentReview(
            id = 3,
            name = "Meera Shah",
            role = "College Student (Adajan)",
            rating = 5,
            comment = "I learned western wear stitching during my summer vacation. Class timing was very flexible, and the training was completely practical!"
        )
    )

    var reviewFormName by mutableStateOf("")
    var reviewFormComment by mutableStateOf("")
    var reviewFormRating by mutableStateOf(5)
    var showReviewSheet by mutableStateOf(false)
    var reviewSuccessMessage by mutableStateOf<String?>(null)

    fun submitReview() {
        if (reviewFormName.isBlank() || reviewFormComment.isBlank()) {
            return
        }
        val newReview = StudentReview(
            id = reviewsList.size + 1,
            name = reviewFormName,
            role = "Enrolled Student",
            rating = reviewFormRating,
            comment = reviewFormComment
        )
        reviewsList.add(0, newReview)
        reviewFormName = ""
        reviewFormComment = ""
        reviewFormRating = 5
        reviewSuccessMessage = "Thank you! Your verified review has been posted successfully."
    }

    // Tab navigation state
    var currentTab by mutableStateOf("home") // "home", "courses", "gallery", "testimonials", "contact", "admissions"

    fun submitAdmissionForm() {
        if (formFullName.isBlank()) {
            formErrorMessage = "Please enter your full name"
            return
        }
        if (formMobileNumber.isBlank() || formMobileNumber.length < 10) {
            formErrorMessage = "Please enter a valid 10-digit mobile number"
            return
        }

        viewModelScope.launch {
            try {
                val newAdmission = Admission(
                    fullName = formFullName,
                    mobileNumber = formMobileNumber,
                    courseName = formCourseInterested,
                    message = formMessage
                )
                repository.insert(newAdmission)
                
                // Clear fields
                formFullName = ""
                formMobileNumber = ""
                formMessage = ""
                formErrorMessage = null
                formSuccessMessage = "Thank you! Your enquiry has been submitted. Parul Ben will contact you soon."
            } catch (e: Exception) {
                formErrorMessage = "Submission failed: ${e.message}"
            }
        }
    }

    fun deleteAdmission(id: Int) {
        viewModelScope.launch {
            repository.delete(id)
        }
    }

    fun markAdmissionContacted(id: Int, isContacted: Boolean) {
        viewModelScope.launch {
            repository.updateContacted(id, isContacted)
        }
    }

    fun resetFormStatus() {
        formSuccessMessage = null
        formErrorMessage = null
    }
}
