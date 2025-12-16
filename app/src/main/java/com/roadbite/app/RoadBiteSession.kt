package com.roadbite.app

import android.content.Intent
import androidx.car.app.Screen
import androidx.car.app.Session

class RoadBiteSession : Session() {
    override fun onCreateScreen(intent: Intent): Screen {
        return MainScreen(carContext)
    }
}
