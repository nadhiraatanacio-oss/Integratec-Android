package pe.tecsup.integratec.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pe.tecsup.integratec.ui.login.TecsupAccent
import pe.tecsup.integratec.ui.login.TecsupBlue

@Composable
fun HomeScreen() {
    val grayBg = Color(0xFFF7F9FC)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(grayBg)
    ) {
        // Barra superior
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF003D7A))
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "INTEGRATEC",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(Modifier.weight(1f))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(TecsupAccent, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("CQ", color = Color(0xFF003D7A), fontWeight = FontWeight.Bold, fontSize = 11.sp)
            }
        }

        // Hero banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(listOf(TecsupBlue, Color(0xFF1A78D4)))
                )
                .padding(16.dp)
        ) {
            Column {
                Text("¡Bienvenido, Carlos! 👋", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Ciclo 2025-I — Tecnología Digital", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    HomeChip("🎓 Estudiante")
                    HomeChip("Código: 2023001234")
                }
            }
        }

        // Contenido
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Accesos rápidos",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = Color(0xFF4A6080),
                modifier = Modifier.padding(bottom = 10.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HomeMenuCard("📁", "Proyectos", "248 históricos", Modifier.weight(1f))
                HomeMenuCard("🤖", "Asistente IA", "Activo", Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HomeMenuCard("?", "Mi Grupo", "Sin grupo", Modifier.weight(1f))
                HomeMenuCard("📄", "Propuesta", "Sin propuesta", Modifier.weight(1f))
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "Estado de mi propuesta",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = Color(0xFF4A6080),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = Color.White,
                tonalElevation = 1.dp
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Aún no has registrado una propuesta", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Spacer(Modifier.height(4.dp))
                    Text("Primero registra tu grupo, luego podrás enviar tu propuesta.", fontSize = 11.sp, color = Color.Gray)
                    Spacer(Modifier.height(12.dp))

                    // Barra de progreso — sin weight dentro de Box
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        HomeDot(done = true)
                        HomeLine(modifier = Modifier.weight(1f), done = false)
                        HomeDot(current = true)
                        HomeLine(modifier = Modifier.weight(1f), done = false)
                        HomeDot()
                        HomeLine(modifier = Modifier.weight(1f), done = false)
                        HomeDot()
                        HomeLine(modifier = Modifier.weight(1f), done = false)
                        HomeDot()
                    }

                    Spacer(Modifier.height(4.dp))
                    Row(modifier = Modifier.fillMaxWidth()) {
                        listOf("Cuenta", "Grupo", "Propuesta", "Revisión", "Aprobado").forEach {
                            Text(it, fontSize = 8.sp, color = Color.Gray, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HomeChip(text: String) {
    Surface(
        color = Color.White.copy(alpha = 0.15f),
        shape = RoundedCornerShape(20.dp)
    ) {
        Text(
            text, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun HomeMenuCard(icon: String, title: String, sub: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = Color.White,
        tonalElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(icon, fontSize = 22.sp)
            Spacer(Modifier.height(4.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Text(sub, fontSize = 10.sp, color = Color.Gray)
        }
    }
}

@Composable
fun HomeDot(done: Boolean = false, current: Boolean = false) {
    val color = when {
        done -> Color(0xFF00B894)
        current -> Color(0xFF00AEEF)
        else -> Color(0xFFD8E2EF)
    }
    Box(
        modifier = Modifier
            .size(10.dp)
            .background(color, CircleShape)
    )
}

@Composable
fun HomeLine(modifier: Modifier, done: Boolean) {
    Box(
        modifier = modifier
            .height(2.dp)
            .background(if (done) Color(0xFF00B894) else Color(0xFFD8E2EF))
    )
}