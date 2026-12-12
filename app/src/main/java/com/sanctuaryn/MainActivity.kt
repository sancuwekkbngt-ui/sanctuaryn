package com.sanctuaryn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.sanctuaryn.ui.SanctuarynApp
import com.sanctuaryn.ui.theme.SanctuarynTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        setContent {
            SanctuarynTheme {
                SanctuarynApp()
            }
        }
    }
}
