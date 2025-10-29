package com.example.taller3.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.taller3.components.BottomComponent
import com.example.taller3.components.HeadingTextComponent
import com.example.taller3.components.MyTextFieldComponent
import com.example.taller3.components.NormalTextComponent
import com.example.taller3.components.PasswordTextFieldComponent

@Composable
fun LoginScreen(navController: NavHostController) {
    Surface(
        color = Color.White,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(28.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Column {
                NormalTextComponent(value = "Hola")
                HeadingTextComponent(value = "Bienvenido de nuevo")
            }
            Spacer(modifier = Modifier.height(25.dp))
            Column {
                MyTextFieldComponent(labelValue = "Correo electronico", icon = Icons.Outlined.Email)
                Spacer(modifier = Modifier.height(10.dp))
                PasswordTextFieldComponent(labelValue = "Contraseña", icon = Icons.Outlined.Lock)
            }
            BottomComponent(
                textQuery = "No tienes una cuenta? ",
                textClickable = "Registro",
                action = "Ingreso",
                navController
            )
        }
    }
}