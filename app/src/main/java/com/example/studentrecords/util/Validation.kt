package com.example.studentrecords.util

/**
 * Validates the add/edit student form.
 *
 * @return null when the input is valid, otherwise a message describing the first problem.
 */
fun validateStudent(name: String, course: String, yearText: String): String? {
    if (name.isBlank()) return "Name is required."
    if (course.isBlank()) return "Course is required."

    val year = yearText.trim().toIntOrNull()
        ?: return "Year level must be a whole number from 1 to 5."
    if (year !in 1..5) return "Year level must be from 1 to 5."

    return null
}
