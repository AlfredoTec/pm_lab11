package com.tecsup.pm_preguntas_lab11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.tecsup.pm_preguntas_lab11.ui.theme.Pm_preguntas_lab11Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Pm_preguntas_lab11Theme {
                LoginScreen()
            }
        }
    }
}
