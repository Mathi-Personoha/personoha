
package com.example.personoha

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WelcomeScreen(
    onSkip: () -> Unit,
    onGetStarted: () -> Unit,
    onSignIn: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF001B19),
                        Color(0xFF064C3E),
                        Color(0xFF002B25)
                    )
                )
            )
    ) {

        // MAIN CONTENT
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 25.dp)
        ) {

            // TOP BAR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 35.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "♛ PERSONOHA",
                    color = Color(0xFFFFD36A),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )

                // SKIP BUTTON
                TextButton(
                    onClick = onSkip
                ) {
                    Text(
                        text = "Skip →",
                        color = Color(0xFFFFD36A),
                        fontSize = 15.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(55.dp))

            // WELCOME LABEL
            Text(
                text = "WELCOME TO PERSONOHA",
                color = Color(0xFF9AE5D2),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(15.dp))

            // MAIN TITLE
            Text(
                text = "Your Journey\nStarts Here.",
                color = Color(0xFFFFF8E8),
                fontSize = 39.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                lineHeight = 47.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            // DESCRIPTION
            Text(
                text = "Discover yourself. Build better habits. Become the best version of you.",
                color = Color(0xFFD8E9DF),
                fontSize = 16.sp,
                lineHeight = 25.sp
            )

            Spacer(modifier = Modifier.height(35.dp))

            // GOLDEN DECORATIVE LINE
            Box(
                modifier = Modifier
                    .width(100.dp)
                    .height(2.dp)
                    .background(Color(0xFFFFD36A))
            )

            Spacer(modifier = Modifier.height(35.dp))

            // THREE BENEFITS
            WelcomeBenefit(
                icon = "✧",
                title = "Understand Yourself",
                description = "Discover your personality and strengths."
            )

            Spacer(modifier = Modifier.height(20.dp))

            WelcomeBenefit(
                icon = "♧",
                title = "Build Better Habits",
                description = "Create positive habits for everyday life."
            )

            Spacer(modifier = Modifier.height(20.dp))

            WelcomeBenefit(
                icon = "↗",
                title = "Grow Every Day",
                description = "Make small steps towards a better you."
            )

            Spacer(modifier = Modifier.weight(1f))

            // GET STARTED BUTTON
            Button(
                onClick = onGetStarted,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF32DCC0),
                    contentColor = Color(0xFF00362F)
                )
            ) {
                Text(
                    text = "Get Started  →",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // SIGN IN OPTION
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Already a member?",
                    color = Color.White,
                    fontSize = 13.sp
                )

                TextButton(
                    onClick = onSignIn
                ) {
                    Text(
                        text = "Sign In",
                        color = Color(0xFFFFD36A),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

// BENEFIT COMPONENT

@Composable
fun WelcomeBenefit(
    icon: String,
    title: String,
    description: String
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(15.dp)
    ) {

        Text(
            text = icon,
            color = Color(0xFFFFD36A),
            fontSize = 30.sp
        )

        Column {
            Text(
                text = title,
                color = Color(0xFFFFD36A),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = description,
                color = Color(0xFFD8E9DF),
                fontSize = 12.sp
            )
        }
    }
}

// TEMPORARY SIGN IN SCREEN

@Composable
fun SignInPlaceholder() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF002B25)),
        contentAlignment = Alignment.Center
    ) {

        Text(
            text = "Personoha Sign In Screen",
            color = Color(0xFFFFD36A),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
