package com.btpformation.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.btpformation.app.data.FavoritesStore
import com.btpformation.app.ui.BtpApp
import com.btpformation.app.ui.theme.BtpTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val store = FavoritesStore(applicationContext)
        setContent {
            BtpTheme {
                BtpApp(store)
            }
        }
    }
}
