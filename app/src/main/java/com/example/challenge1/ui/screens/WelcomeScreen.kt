package com.example.challenge1.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge1.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier){
    Box(modifier = modifier.fillMaxSize()) {
        Column (modifier = Modifier.fillMaxSize().padding(2.dp, 5.dp)){
            Row (modifier =  Modifier.fillMaxWidth()){
                Image(
                    painter = painterResource(id = R.drawable.welcome),
                    contentDescription = "Logo"
                )
            }
            Column (modifier =  Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally){
                Column {
                    Text(
                        text = "Discover Your",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 35.sp,
                        textAlign = TextAlign.Center,
                        color = Color(0xFF1D59CE),
                        modifier = Modifier.fillMaxWidth())
                    Text(
                        text = "Dream Job here",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 35.sp,
                        lineHeight = 40.sp,
                        textAlign = TextAlign.Center,
                        color = Color(0xFF1D59CE),
                        modifier = Modifier.fillMaxWidth())
                }
                Row (modifier = Modifier.padding(29.dp, 10.dp).padding(top = 10.dp)){
                    Text(
                        text = "Explore all the existing job roles based on your interest and study major",
                        fontWeight = FontWeight.Normal,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth())
                }
            }
        }
        Row (
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 70.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ){
            Button(
                onClick = {  },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1D59CE)
                ),
                modifier = Modifier
                    .width(160.dp)
                    .height(55.dp)
                    .shadow(
                        elevation = 8.dp,
                        spotColor = Color(0xFF1D59CE),
                        shape = RoundedCornerShape(12.dp)
                    )
            ) {
                Text(
                    text = "Login",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            TextButton(
                onClick = {  },
                modifier = Modifier
                    .width(160.dp)
                    .height(55.dp)
            ) {
                Text(
                    text = "Register",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen()
}