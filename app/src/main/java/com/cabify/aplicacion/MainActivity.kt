package com.cabify.aplicacion

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cabify.aplicacion.domain.model.TripOffer
import com.cabify.aplicacion.ui.ParametrosScreen
import com.cabify.aplicacion.ui.ReservasScreen
import com.cabify.aplicacion.viewmodel.MainViewModel
import androidx.compose.runtime.collectAsState

class MainActivity : ComponentActivity() {

    private val vm: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val nav = rememberNavController()
                AppNav(
                    nav = nav,
                    vm = vm,
                    onOpenAccessibility = {
                        startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                    },
                    onOpenNotificationAccess = {
                        startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                    },
                    onOpenCabify = {
                        val pm = packageManager
                        val intent = pm.getLaunchIntentForPackage("com.cabify.aplicacion")
                        if (intent != null) startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
private fun AppNav(
    nav: NavHostController,
    vm: MainViewModel,
    onOpenAccessibility: () -> Unit,
    onOpenNotificationAccess: () -> Unit,
    onOpenCabify: () -> Unit
) {
    NavHost(navController = nav, startDestination = "params") {
        composable("params") {
            val prefs by vm.prefs.collectAsState()
            ParametrosScreen(
                prefs = prefs,
                onSave = { vm.updatePrefs(it) },
                onGoReservas = { nav.navigate("reservas") },
                onOpenAccessibilitySettings = onOpenAccessibility,
                onOpenNotificationAccess = onOpenNotificationAccess
            )
        }
        composable("reservas") {
            val offers by vm.acceptedOffers.collectAsState()
            ReservasScreen(
                offers = offers,
                onAcceptTap = { _: TripOffer -> onOpenCabify() },
                onBack = { nav.popBackStack() }
            )
        }
    }
}
