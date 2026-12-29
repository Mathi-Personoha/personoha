
package com.example.personoha

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun PersonohaSplashScreen(
    onFinished: () -> Unit
) {

    var progress by remember {
        mutableFloatStateOf(0f)
    }

    LaunchedEffect(Unit) {

        while (progress < 1f) {
            delay(30)
            progress = (progress + 0.01f).coerceAtMost(1f)
        }

        delay(300)
        onFinished()
    }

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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(Modifier.height(100.dp))

            // GOLDEN CROWN
            Text(
                text = "♛",
                fontSize = 35.sp,
                color = Color(0xFFFFD36A)
            )

            // GOLDEN P LOGO
            Text(
                text = "P",
                fontSize = 110.sp,
                fontFamily = FontFamily.Serif,
                color = Color(0xFFFFD36A)
            )

            // APP NAME
            Text(
                text = "Personoha",
                fontSize = 42.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFFD36A)
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Your Personal Growth Companion",
                color = Color.White,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(35.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                SplashBenefit("◎", "Understand", "Yourself")
                SplashBenefit("↗", "Build", "Better Habits")
                SplashBenefit("❋", "Grow", "Everyday")
            }

            Spacer(Modifier.weight(1f))

            Text(
                text = "Loading Your Growth Space ...",
                color = Color.White,
                fontSize = 16.sp
            )

            Spacer(Modifier.height(15.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .weight(1f)
                        .height(12.dp),
                    color = Color(0xFFFFD36A),
                    trackColor = Color(0xFF41665B)
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = "${(progress * 100).toInt()}%",
                    color = Color.White
                )
            }

            Spacer(Modifier.height(45.dp))
        }
    }
}

@Composable
fun SplashBenefit(
    icon: String,
    title: String,
    subtitle: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = icon,
            color = Color(0xFFFFD36A),
            fontSize = 28.sp
        )

        Text(
            text = title,
            color = Color.White,
            fontSize = 12.sp
        )

        Text(
            text = subtitle,
            color = Color.White,
            fontSize = 12.sp
        )
    }
}
