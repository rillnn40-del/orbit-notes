package com.rillnn.orbitnotes

/** Colours a note can take, cycled when a note is tapped. */
enum class NoteColor(val argb: Long) {
    SUN(0xFFFFE08A),
    MINT(0xFFA8E6CF),
    SKY(0xFFA0C4FF),
    ROSE(0xFFFFADAD);

    fun next(): NoteColor = entries[(ordinal + 1) % entries.size]
}

data class Note(val id: Int, val text: String, val color: NoteColor = NoteColor.SUN, val pinned: Boolean = false)

/** Pure, testable board state. Pinned notes always sort first, newest first within each group. */
data class NoteBoard(val notes: List<Note> = emptyList(), private val nextId: Int = 1) {
    fun add(text: String): NoteBoard {
        val clean = text.trim()
        if (clean.isEmpty()) return this
        return copy(notes = notes + Note(nextId, clean.take(MAX_LENGTH)), nextId = nextId + 1)
    }

    fun remove(id: Int) = copy(notes = notes.filterNot { it.id == id })

    fun togglePin(id: Int) = update(id) { it.copy(pinned = !it.pinned) }

    fun cycleColor(id: Int) = update(id) { it.copy(color = it.color.next()) }

    val ordered: List<Note>
        get() = notes.sortedWith(compareByDescending<Note> { it.pinned }.thenByDescending { it.id })

    private fun update(id: Int, f: (Note) -> Note) = copy(notes = notes.map { if (it.id == id) f(it) else it })

    companion object {
        const val MAX_LENGTH = 140
    }
}
