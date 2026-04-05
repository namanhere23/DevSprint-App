package com.example.ctrlcctrlv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ctrlcctrlv.ui.navigation.AppNavigation
import com.example.ctrlcctrlv.ui.theme.TechFestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TechFestTheme {
                AppNavigation()
            }
        }
    }
}