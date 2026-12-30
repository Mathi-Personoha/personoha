package com.example.personoha

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.personoha.ui.components.PersonohaBrandMark
import com.example.personoha.ui.theme.DarkestEmerald
import com.example.personoha.ui.theme.GoldBorderStrong
import com.example.personoha.ui.theme.LightGold
import com.example.personoha.ui.theme.LuxuryGold
import com.example.personoha.ui.theme.SoftGold
import com.example.personoha.ui.theme.SoftSage
import com.example.personoha.ui.theme.TrackEmerald
import com.example.personoha.ui.theme.WarmIvory
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun PersonohaSplashScreen(
    onFinished: () -> Unit,
) {
    val isPreview = LocalInspectionMode.current
    var progress by remember { mutableFloatStateOf(0f) }
    var started by remember { mutableStateOf(isPreview) }

    val imageScale by animateFloatAsState(
        targetValue = if (started) 1f else 1.07f,
        animationSpec = tween(durationMillis = 3200, easing = FastOutSlowInEasing),
        label = "Splash Background Scale"
    )

    val contentAlpha by animateFloatAsState(
        targetValue = if (isPreview || started) 1f else 0f,
        animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing),
        label = "Splash Content Alpha"
    )

    LaunchedEffect(Unit) {
        started = true
        while (progress < 1f) {
            delay(30.milliseconds)
            progress = (progress + 0.01f).coerceAtMost(1f)
        }
        delay(300.milliseconds)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkestEmerald)
    ) {
        // Motivational mountain climbing sunrise artwork
        Image(
            painter = painterResource(id = R.drawable.splash_mountain_bg),
            contentDescription = "Climber ascending a golden sunrise mountain trail",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = imageScale
                    scaleY = imageScale
                }
        )

        // Subtle emerald scrim at top & bottom so the central peak & climber shine clearly
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to DarkestEmerald.copy(alpha = 0.62f),
                        0.28f to Color.Transparent,
                        0.60f to Color.Transparent,
                        0.80f to DarkestEmerald.copy(alpha = 0.78f),
                        1.0f to DarkestEmerald.copy(alpha = 0.96f)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp)
                .alpha(contentAlpha),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(34.dp))

            // Brand emblem & title nestled in the calm starry sky
            PersonohaBrandMark(size = 64.dp, showWordmark = false)

            Spacer(Modifier.height(14.dp))

            Text(
                text = "Personoha",
                fontSize = 38.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                color = LightGold,
                letterSpacing = 0.5.sp
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Your Personal Growth Companion",
                color = WarmIvory.copy(alpha = 0.92f),
                fontSize = 15.sp,
                textAlign = TextAlign.Center
            )

            // Open center stage showcasing the climber, golden trail & sunrise summit
            Spacer(Modifier.weight(1f))

            SparklingLuxuryQuote(
                quote = "Your growth is your greatest luxury"
            )

            Spacer(Modifier.height(22.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SplashBenefit("◎", "Understand", "Yourself")
                SplashBenefit("↗", "Build", "Better Habits")
                SplashBenefit("❋", "Grow", "Everyday")
            }

            Spacer(Modifier.height(26.dp))

            Text(
                text = "Loading Your Growth Space ...",
                color = SoftSage,
                fontSize = 13.sp,
                letterSpacing = 0.3.sp
            )

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .weight(1f)
                        .height(8.dp)
                        .clip(RoundedCornerShape(50)),
                    color = LightGold,
                    trackColor = TrackEmerald.copy(alpha = 0.85f)
                )

                Spacer(Modifier.width(12.dp))

                Text(
                    text = "${(progress * 100).toInt()}%",
                    color = WarmIvory,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(Modifier.height(28.dp))
        }
    }
}

@Composable
private fun SparklingLuxuryQuote(
    quote: String,
) {
    val infiniteTransition = rememberInfiniteTransition(label = "Quote Sparkles")

    val twinkleA by infiniteTransition.animateFloat(
        initialValue = 0.25f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Twinkle A"
    )
    val twinkleB by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Twinkle B"
    )
    val twinkleC by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "Twinkle C"
    )
    val shimmerOffset by infiniteTransition.animateFloat(
        initialValue = -300f,
        targetValue = 900f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "Gold Shimmer"
    )

    val shape = RoundedCornerShape(50)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        // Twinkling 4-point golden sparkles around the quote
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
        ) {
            drawSparkleStar(
                center = Offset(size.width * 0.06f, size.height * 0.22f),
                radius = (7.dp.toPx()) * (0.7f + 0.3f * twinkleA),
                color = LightGold.copy(alpha = twinkleA)
            )
            drawSparkleStar(
                center = Offset(size.width * 0.14f, size.height * 0.84f),
                radius = 4.dp.toPx() * (0.7f + 0.3f * twinkleC),
                color = SoftGold.copy(alpha = twinkleC)
            )
            drawSparkleStar(
                center = Offset(size.width * 0.87f, size.height * 0.14f),
                radius = 5.dp.toPx() * (0.7f + 0.3f * twinkleB),
                color = WarmIvory.copy(alpha = twinkleB)
            )
            drawSparkleStar(
                center = Offset(size.width * 0.95f, size.height * 0.72f),
                radius = 7.5.dp.toPx() * (0.7f + 0.3f * twinkleA),
                color = LightGold.copy(alpha = twinkleA)
            )
            drawSparkleStar(
                center = Offset(size.width * 0.50f, size.height * 0.06f),
                radius = 4.5.dp.toPx() * (0.75f + 0.25f * twinkleC),
                color = LightGold.copy(alpha = twinkleC * 0.9f)
            )
            drawCircle(
                color = LightGold.copy(alpha = 0.65f * twinkleB),
                radius = 1.6.dp.toPx(),
                center = Offset(size.width * 0.24f, size.height * 0.08f)
            )
            drawCircle(
                color = SoftGold.copy(alpha = 0.7f * twinkleA),
                radius = 1.6.dp.toPx(),
                center = Offset(size.width * 0.76f, size.height * 0.90f)
            )
        }

        // Translucent emerald & gold highlighted pill containing the quote
        Row(
            modifier = Modifier
                .clip(shape)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            DarkestEmerald.copy(alpha = 0.58f),
                            Color(0xFF0A362E).copy(alpha = 0.72f),
                            DarkestEmerald.copy(alpha = 0.58f)
                        )
                    )
                )
                .border(
                    width = 1.dp,
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            LuxuryGold.copy(alpha = 0.25f),
                            GoldBorderStrong,
                            LightGold.copy(alpha = 0.85f),
                            GoldBorderStrong,
                            LuxuryGold.copy(alpha = 0.25f)
                        )
                    ),
                    shape = shape
                )
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            SparkleGlyph(
                alpha = twinkleA,
                modifier = Modifier.size(14.dp)
            )

            Spacer(Modifier.width(8.dp))

            Text(
                text = "“$quote”",
                modifier = Modifier.weight(1f, fill = false),
                maxLines = 1,
                style = TextStyle(
                    brush = Brush.linearGradient(
                        colors = listOf(SoftGold, LightGold, WarmIvory, LightGold, SoftGold),
                        start = Offset(shimmerOffset, 0f),
                        end = Offset(shimmerOffset + 260f, 40f)
                    ),
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.2.sp,
                    shadow = Shadow(
                        color = DarkestEmerald.copy(alpha = 0.9f),
                        offset = Offset(0f, 1.5f),
                        blurRadius = 6f
                    )
                ),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.width(8.dp))

            SparkleGlyph(
                alpha = twinkleB,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun SparkleGlyph(
    alpha: Float,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        drawSparkleStar(
            center = Offset(size.width / 2f, size.height / 2f),
            radius = size.minDimension * 0.5f * (0.8f + 0.2f * alpha),
            color = LightGold.copy(alpha = alpha)
        )
    }
}

private fun DrawScope.drawSparkleStar(
    center: Offset,
    radius: Float,
    color: Color
) {
    val inner = radius * 0.28f
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x + inner * 0.4f, center.y - inner * 0.4f, center.x + radius, center.y)
        quadraticTo(center.x + inner * 0.4f, center.y + inner * 0.4f, center.x, center.y + radius)
        quadraticTo(center.x - inner * 0.4f, center.y + inner * 0.4f, center.x - radius, center.y)
        quadraticTo(center.x - inner * 0.4f, center.y - inner * 0.4f, center.x, center.y - radius)
        close()
    }
    drawPath(path, color = color)
    drawCircle(
        color = WarmIvory.copy(alpha = color.alpha * 0.85f),
        radius = radius * 0.22f,
        center = center
    )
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
            color = LightGold,
            fontSize = 22.sp
        )

        Spacer(Modifier.height(2.dp))

        Text(
            text = title,
            color = WarmIvory,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = subtitle,
            color = SoftSage,
            fontSize = 11.sp
        )
    }
}
