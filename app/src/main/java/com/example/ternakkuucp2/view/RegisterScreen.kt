package com.example.ternakkuucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ternakkuucp2.viewmodel.TernakViewModel

@Composable
fun RegisterScreen(
    viewModel: TernakViewModel,
    navigateBack: () -> Unit
) {

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(28.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("🌿", fontSize = 56.sp)

        Text(
            text = "Buat Akun",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text("Bergabung bersama TernakKU")

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,

            visualTransformation =
                PasswordVisualTransformation()
        )

        Text(
            text = "Password minimal 8 karakter",
            style = MaterialTheme.typography.bodySmall
        )

        if (viewModel.errorMessage.isNotEmpty()) {

            Text(
                viewModel.errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(Modifier.height(24.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),

            enabled = !viewModel.isLoading,

            onClick = {
                viewModel.register(
                    username,
                    email,
                    password,
                    navigateBack
                )
            }
        ) {
            Text(
                if (viewModel.isLoading)
                    "Memproses..."
                else
                    "Daftar"
            )
        }

        TextButton(
            onClick = navigateBack,
            enabled = !viewModel.isLoading
        ) {
            Text("Sudah punya akun? Masuk")
        }
    }
}