package com.example.userauthenticationapp.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.userauthenticationapp.data.UserDao
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavController,
    userDao: UserDao
) {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") }
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                scope.launch {

                    val user =
                        userDao.login(
                            username,
                            password
                        )

                    if (user != null) {

                        navController.navigate(
                            "home/${user.username}"
                        )

                    } else {

                        Toast.makeText(
                            context,
                            "Invalid Login",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        ) {
            Text("Login")
        }

        TextButton(
            onClick = {
                navController.navigate("register")
            }
        ) {
            Text("Register Here")
        }
    }
}