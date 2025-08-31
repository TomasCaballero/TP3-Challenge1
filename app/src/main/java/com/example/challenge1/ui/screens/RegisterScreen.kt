package com.example.challenge1.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge1.ui.components.InputForm
import com.example.challenge1.ui.components.PrimaryButton
import com.example.challenge1.ui.components.SecondaryButton
import com.example.challenge1.ui.components.SocialLoginButton
import com.example.challenge1.R

@Composable
fun RegisterScreen(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 30.dp), // Padding general
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))
        Text(
            text = "Create Account",
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            color = Color(0xFF1D59CE)
        )

        Spacer(modifier = Modifier.height(20.dp)) // Espacio

        Text(
            text = "Create an account so you can explore all the\nexisting jobs",
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            lineHeight = 25.sp,
            textAlign = TextAlign.Center,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(90.dp))

        Column (modifier = Modifier.fillMaxWidth()) {
            InputForm("Email",modifier = Modifier.fillMaxWidth(), borderColor = Color(0xFF1D59CE), borderWidth = 2.dp)
            InputForm("Password")
            InputForm("Confirm Password")
//            Box(
//                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
//                contentAlignment = Alignment.CenterEnd
//            ) {
//                Text(
//                    text = "Forgot your password?",
//                    fontWeight = FontWeight.Bold,
//                    fontSize = 14.sp,
//                    color = Color(0xFF1D59CE)
//                )
//            }
            Spacer(modifier = Modifier.height(40.dp))
            PrimaryButton("Login", modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryButton("Already have an account", modifier = Modifier.fillMaxWidth())

        }
        Spacer(modifier = Modifier.height(80.dp))
        Text(
            text = "Or continue with",
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = Color(0xFF1D59CE)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
        ) {
            SocialLoginButton(R.drawable.google, "Login with Google")
            SocialLoginButton(R.drawable.facebook, "Login with Facebook")
            SocialLoginButton(R.drawable.apple, "Login with Apple")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrerScreenPreview() {
    RegisterScreen()
}