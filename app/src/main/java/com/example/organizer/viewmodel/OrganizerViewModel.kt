
package com.example.organizer.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class OrganizerViewModel : ViewModel() {

    var uiState = mutableStateOf(
        OrderUiState(
            date = SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.getDefault()
            ).format(Date())
        )
    )
        private set

    fun onTitleChange(value: String) {
        uiState.value = uiState.value.copy(
            title = value,
            errorMessage = null
        )
    }

    fun onDescriptionChange(value: String) {
        uiState.value = uiState.value.copy(
            description = value
        )
    }

    fun onDateChange(value: String) {
        uiState.value = uiState.value.copy(
            date = value,
            errorMessage = null
        )
    }

    fun onFilterChange(value: String) {
        uiState.value = uiState.value.copy(
            selectedFilter = value
        )
    }

    fun addTask(): Boolean {
        val current = uiState.value

        if (current.title.isBlank()) {
            uiState.value = current.copy(
                errorMessage = "El título es obligatorio."
            )
            return false
        }

        if (!isValidDate(current.date)) {
            uiState.value = current.copy(
                errorMessage = "Introduce una fecha válida: AAAA-MM-DD."
            )
            return false
        }

        val task = OrganizerTask(
            id = (current.tasks.maxOfOrNull { it.id } ?: 0) + 1,
            title = current.title.trim(),
            description = current.description.trim(),
            date = current.date
        )

        uiState.value = current.copy(
            tasks = current.tasks + task,
            title = "",
            description = "",
            errorMessage = null
        )

        return true
    }

    fun toggleTask(taskId: Int) {
        uiState.value = uiState.value.copy(
            tasks = uiState.value.tasks.map {
                if (it.id == taskId) {
                    it.copy(completed = !it.completed)
                } else {
                    it
                }
            }
        )
    }

    fun deleteTask(taskId: Int) {
        uiState.value = uiState.value.copy(
            tasks = uiState.value.tasks.filterNot {
                it.id == taskId
            }
        )
    }

    private fun isValidDate(value: String): Boolean {
        return try {
            val formatter = SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.getDefault()
            )
            formatter.isLenient = false
            formatter.parse(value) != null
        } catch (_: Exception) {
            false
        }
    }
}
