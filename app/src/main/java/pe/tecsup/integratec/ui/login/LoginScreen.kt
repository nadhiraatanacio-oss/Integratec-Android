package pe.tecsup.integratec.ui.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val TecsupBlue = Color(0xFF0055A5)
val TecsupAccent = Color(0xFF00AEEF)
val GrayLight = Color(0xFFF7F9FC)
val GrayBorder = Color(0xFFD8E2EF)
val ErrorRed = Color(0xFFE53935)

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onGoToRegister: () -> Unit
) {
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GrayLight)
    ) {
        // Barra superior azul
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(TecsupBlue)
                .padding(14.dp)
        ) {
            Text(
                text = "TECSUP  |  INTEGRATEC",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }

        // Contenido principal
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Iniciar Sesión",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = TecsupBlue
            )
            Text(
                text = "Ingresa con tus credenciales institucionales",
                fontSize = 13.sp,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Campo correo
            Text("Correo institucional", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                placeholder = { Text("nombre@tecsup.edu.pe") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Campo contraseña
            Text("Contraseña", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(4.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("••••••••") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            // Mensaje de error
            if (errorMsg.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(errorMsg, color = ErrorRed, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Botón ingresar
            Button(
                onClick = {
                    if (correo.isEmpty() || password.isEmpty()) {
                        errorMsg = "⚠ Completa todos los campos"
                    } else if (!correo.endsWith("@tecsup.edu.pe")) {
                        errorMsg = "⚠ Usa tu correo @tecsup.edu.pe"
                    } else {
                        errorMsg = ""
                        onLoginSuccess()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TecsupBlue),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("INGRESAR →", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Link a registro
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text("¿No tienes cuenta? ", color = Color.Gray, fontSize = 13.sp)
                TextButton(
                    onClick = onGoToRegister,
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("Regístrate aquí", color = TecsupBlue, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }
    }
}