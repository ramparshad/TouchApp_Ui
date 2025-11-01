package com.ramparshad.touchappui

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import com.ramparshad.touchappui.AppUi.HomeScreen
import com.ramparshad.touchappui.ui.theme.TouchAppUITheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.P)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TouchAppUITheme {
                HomeScreen()
            }
        }
    }
}
