package com.rillnn.orbitnotes

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.dsl.DefaultWindowContainer
import com.pico.spatial.ui.foundation.dsl.SpatialAppScope

/** Entry point: one planar window that holds a board of sticky notes. */
fun mainApp(scope: SpatialAppScope) =
    with(scope) {
        DefaultWindowContainer {
            PicoTheme { NotesScreen(Modifier.windowConstraints(width = 640.dp, height = 720.dp)) }
        }
    }
