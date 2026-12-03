package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditStudentScreen(viewModel: StudentViewModel, studentId: Int, onDone: () -> Unit) {
    var loaded by remember { mutableStateOf(false) }
    var student by remember { mutableStateOf<Student?>(null) }
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    // Load the record once and prefill the fields.
    LaunchedEffect(studentId) {
        val found = viewModel.getStudent(studentId)
        student = found
        if (found != null) {
            name = found.name
            course = found.course
            year = found.yearLevel.toString()
        }
        loaded = true
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Edit student") }) }
    ) { innerPadding ->
        val current = student
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!loaded) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else if (current == null) {
                Text("Student not found.")
                Button(onClick = onDone) { Text("Back") }
            } else {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = course,
                    onValueChange = { course = it },
                    label = { Text("Course") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = year,
                    onValueChange = { year = it },
                    label = { Text("Year level (1-5)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                error?.let {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = {
                        val message = validateStudent(name, course, year)
                        val yearValue = year.trim().toIntOrNull()
                        if (message != null) {
                            error = message
                        } else if (yearValue == null) {
                            error = "Year level must be a number"
                        } else {
                            viewModel.updateStudent(
                                current.copy(
                                    name = name.trim(),
                                    course = course.trim(),
                                    yearLevel = yearValue
                                )
                            )
                            onDone()
                        }
                    }) { Text("Save") }

                    OutlinedButton(onClick = onDone) { Text("Cancel") }

                    Button(
                        onClick = { showDeleteDialog = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        )
                    ) { Text("Delete") }
                }

                if (showDeleteDialog) {
                    DeleteConfirmDialog(
                        studentName = current.name,
                        onConfirm = {
                            showDeleteDialog = false
                            viewModel.deleteStudent(current)
                            onDone()
                        },
                        onDismiss = { showDeleteDialog = false }
                    )
                }
            }
        }
    }
}