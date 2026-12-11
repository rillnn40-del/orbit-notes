package com.rillnn.orbitnotes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NoteBoardTest {
    @Test fun blankNotesAreIgnored() {
        assertTrue(NoteBoard().add("   ").notes.isEmpty())
    }

    @Test fun pinnedNotesSortFirst() {
        val b = NoteBoard().add("a").add("b").add("c").togglePin(1)
        assertEquals(listOf(1, 3, 2), b.ordered.map { it.id })
    }

    @Test fun colorCyclesAndWraps() {
        var b = NoteBoard().add("a")
        repeat(4) { b = b.cycleColor(1) }
        assertEquals(NoteColor.SUN, b.notes.first().color)
    }

    @Test fun removeDeletesOnlyThatNote() {
        val b = NoteBoard().add("a").add("b").remove(1)
        assertEquals(listOf("b"), b.notes.map { it.text })
    }
}
