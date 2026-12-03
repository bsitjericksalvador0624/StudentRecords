package com.example.studentrecords.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ValidationTest {

    @Test
    fun validInputReturnsNull() {
        assertNull(validateStudent("Maria Santos", "BSIT", "2"))
    }

    @Test
    fun blankNameIsRejected() {
        assertEquals("Name is required.", validateStudent("   ", "BSIT", "2"))
    }

    @Test
    fun blankCourseIsRejected() {
        assertEquals("Course is required.", validateStudent("Maria Santos", "", "2"))
    }

    @Test
    fun nonNumericYearIsRejected() {
        assertEquals(
            "Year level must be a whole number from 1 to 5.",
            validateStudent("Maria Santos", "BSIT", "two")
        )
    }

    @Test
    fun yearBelowRangeIsRejected() {
        assertEquals(
            "Year level must be from 1 to 5.",
            validateStudent("Maria Santos", "BSIT", "0")
        )
    }

    @Test
    fun yearAboveRangeIsRejected() {
        assertEquals(
            "Year level must be from 1 to 5.",
            validateStudent("Maria Santos", "BSIT", "6")
        )
    }

    @Test
    fun boundaryYearsAreAccepted() {
        assertNull(validateStudent("Maria Santos", "BSIT", "1"))
        assertNull(validateStudent("Maria Santos", "BSIT", "5"))
    }

    @Test
    fun surroundingSpacesAreIgnored() {
        assertNull(validateStudent("Maria Santos", "BSIT", " 3 "))
    }
}
