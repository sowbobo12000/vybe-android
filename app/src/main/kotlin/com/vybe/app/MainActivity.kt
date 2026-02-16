package com.vybe.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.vybe.app.presentation.navigation.VybeNavHost
import com.vybe.app.presentation.theme.VybeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            VybeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = VybeTheme.colors.background,
                ) {
                    VybeNavHost()
                }
            }
        }
    }
}
