package com.garagenote_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.garagenote_android.app.AppRoot
import com.garagenote_android.app.di.AppViewModelFactory
import com.garagenote_android.ui.theme.GarageNoteAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GarageNoteAndroidTheme {
                val app = application as GarageNoteApplication
                AppRoot(AppViewModelFactory(app.container))
            }
        }
    }
}
