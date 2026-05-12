package pe.tecsup.integratec.ui.register

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pe.tecsup.integratec.ui.login.TecsupBlue
import pe.tecsup.integratec.ui.login.TecsupAccent
import pe.tecsup.integratec.ui.login.ErrorRed
import pe.tecsup.integratec.ui.login.GrayLight

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onGoToLogin: () -> Unit
) {
    var nombres by remember { mutableStateOf("") }
    var apellidos by remember { mutableStateOf("") }
    var codigo by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GrayLight)
    ) {
        // Barra superior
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

        // Formulario con scroll
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "Registro de Estudiante",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TecsupBlue
            )
            Text(
                text = "Todos los campos son obligatorios",
                fontSize = 13.sp,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            // Nombres
            Text("Nombres", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(
                value = nombres,
                onValueChange = { nombres = it },
                placeholder = { Text("Ej: Carlos Andrés") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))

            // Apellidos
            Text("Apellidos", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(
                value = apellidos,
                onValueChange = { apellidos = it },
                placeholder = { Text("Ej: Quispe Torres") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))

            // Código
            Text("Código de Estudiante", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(
                value = codigo,
                onValueChange = { codigo = it },
                placeholder = { Text("Ej: 2023001234") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))

            // Correo
            Text("Correo institucional", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                placeholder = { Text("nombre@tecsup.edu.pe") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true,
                isError = correo.isNotEmpty() && !correo.endsWith("@tecsup.edu.pe")
            )
            if (correo.isNotEmpty() && !correo.endsWith("@tecsup.edu.pe")) {
                Text("⚠ Debe ser correo @tecsup.edu.pe", color = ErrorRed, fontSize = 11.sp)
            }

            Spacer(Modifier.height(12.dp))

            // Contraseña
            Text("Contraseña", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Spacer(Modifier.height(4.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                placeholder = { Text("Mínimo 8 caracteres") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            // Requisitos de contraseña
            Spacer(Modifier.height(8.dp))
            Surface(
                color = Color(0xFFE8F4FC),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text("La contraseña debe tener:", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TecsupBlue)
                    Spacer(Modifier.height(4.dp))
                    val ok = Color(0xFF00B894)
                    val pending = Color.Gray
                    Text(
                        text = if (password.length >= 8) "✓ Mínimo 8 caracteres" else "○ Mínimo 8 caracteres",
                        color = if (password.length >= 8) ok else pending,
                        fontSize = 11.sp
                    )
                    Text(
                        text = if (password.any { it.isUpperCase() }) "✓ Una letra mayúscula" else "○ Una letra mayúscula",
                        color = if (password.any { it.isUpperCase() }) ok else pending,
                        fontSize = 11.sp
                    )
                    Text(
                        text = if (password.any { it.isDigit() }) "✓ Un número" else "○ Un número",
                        color = if (password.any { it.isDigit() }) ok else pending,
                        fontSize = 11.sp
                    )
                }
            }

            if (errorMsg.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text(errorMsg, color = ErrorRed, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(20.dp))

            // Botón crear cuenta
            Button(
                onClick = {
                    when {
                        nombres.isEmpty() || apellidos.isEmpty() || codigo.isEmpty() || correo.isEmpty() || password.isEmpty() ->
                            errorMsg = "⚠ Completa todos los campos"
                        !correo.endsWith("@tecsup.edu.pe") ->
                            errorMsg = "⚠ Usa tu correo @tecsup.edu.pe"
                        password.length < 8 ->
                            errorMsg = "⚠ La contraseña debe tener al menos 8 caracteres"
                        else -> {
                            errorMsg = ""
                            onRegisterSuccess()
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TecsupBlue),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("CREAR CUENTA →", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text("¿Ya tienes cuenta? ", color = Color.Gray, fontSize = 13.sp)
                TextButton(
                    onClick = onGoToLogin,
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("Inicia sesión", color = TecsupBlue, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }
    }
}