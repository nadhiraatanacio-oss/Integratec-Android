package pe.tecsup.integratec

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import pe.tecsup.integratec.navigation.NavGraph
import pe.tecsup.integratec.ui.theme.IntegratecTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntegratecTheme {
                NavGraph()
            }
        }
    }
}