package com.rillnn.orbitnotes.platform

import android.app.Application
import com.pico.spatial.ui.foundation.dsl.launch
import com.rillnn.orbitnotes.mainApp

class OrbitNotesApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        launch(::mainApp)
    }
}
