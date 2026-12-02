package com.example.organizer.viewmodel

data class OrganizerTask(
    val id: Int,
    val title: String,
    val description: String,
    val date: String,
    val completed: Boolean = false
)

data class OrderUiState(
    val tasks: List<OrganizerTask> = emptyList(),
    val title: String = "",
    val description: String = "",
    val date: String = "",
    val errorMessage: String? = null,
    val selectedFilter: String = "Todas"
)
