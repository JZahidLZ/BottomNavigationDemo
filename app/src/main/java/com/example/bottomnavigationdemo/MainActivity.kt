package com.example.bottomnavigationdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.bottomnavigationdemo.ui.pages.home.HomePage
import com.example.bottomnavigationdemo.ui.pages.main.MainScreen
import com.example.bottomnavigationdemo.ui.pages.main.ContentScreen
import com.example.bottomnavigationdemo.ui.login.LoginScreen
import com.example.bottomnavigationdemo.ui.navigation.AppNavGraph
import com.example.bottomnavigationdemo.ui.register.RegistrationScreen



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            MaterialTheme {
                AppNavGraph(navController = navController)
            }
        }

    }
}
