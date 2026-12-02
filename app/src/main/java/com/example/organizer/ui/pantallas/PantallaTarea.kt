package com.example.organizer.ui.pantallas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.organizer.viewmodel.OrganizerTask
import com.example.organizer.viewmodel.OrganizerViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: OrganizerViewModel,
    onCreateTask: () -> Unit,
    onOpenCalendar: () -> Unit
) {
    val state by viewModel.uiState

    val filteredTasks = when (state.selectedFilter) {
        "Pendientes" -> state.tasks.filter { !it.completed }
        "Completadas" -> state.tasks.filter { it.completed }
        else -> state.tasks
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Organizer") },
                actions = {
                    TextButton(onClick = onOpenCalendar) {
                        Text("Calendario")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                "Mis tareas",
                fontSize = 26.sp,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = onCreateTask,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear tarea")
            }

            Spacer(Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    "Todas",
                    "Pendientes",
                    "Completadas"
                ).forEach { filter ->

                    FilterChip(
                        selected = state.selectedFilter == filter,
                        onClick = {
                            viewModel.onFilterChange(filter)
                        },
                        label = { Text(filter) }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            if (filteredTasks.isEmpty()) {

                Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Todavía no tienes tareas.")
                }

            } else {

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        filteredTasks,
                        key = { it.id }
                    ) { task ->

                        TaskItem(
                            task = task,
                            onToggle = {
                                viewModel.toggleTask(task.id)
                            },
                            onDelete = {
                                viewModel.deleteTask(task.id)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TaskItem(
    task: OrganizerTask,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        Modifier.fillMaxWidth()
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = task.completed,
                onCheckedChange = {
                    onToggle()
                }
            )

            Column(
                Modifier.weight(1f)
            ) {
                Text(
                    task.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    task.date,
                    style = MaterialTheme.typography.bodySmall
                )

                if (task.description.isNotBlank()) {
                    Text(task.description)
                }

                if (task.completed) {
                    Text(
                        "Completada",
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            TextButton(onClick = onDelete) {
                Text("Eliminar")
            }
        }
    }
}
