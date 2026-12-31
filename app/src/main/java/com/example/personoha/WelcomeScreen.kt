package com.example.personoha

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.personoha.ui.components.PersonohaLogo
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private val WelcomeDeepEmerald = Color(0xFF002B25)
private val WelcomeDarkestEmerald = Color(0xFF001A16)
private val WelcomeForestGreen = Color(0xFF064C3E)
private val WelcomeCardEmerald = Color(0xFF0B3B32)
private val WelcomeCardEmeraldElevated = Color(0xFF10493E)
private val WelcomeLuxuryGold = Color(0xFFE8BD62)
private val WelcomeLightGold = Color(0xFFFFD36A)
private val WelcomeMintAccent = Color(0xFF32DCC0)
private val WelcomeIvory = Color(0xFFFFF8E8)
private val WelcomeSoftSage = Color(0xFFC5D9CE)
private val WelcomeMutedSage = Color(0xFF93B3A4)

private enum class WelcomeFeatureIcon {
    ASSESSMENT,
    MENTOR,
    STYLE,
    DIARY,
    GROWTH
}

private data class WelcomeHighlightItem(
    val title: String,
    val detail: String,
    val badge: String
)

private data class WelcomeFeatureItem(
    val title: String,
    val description: String,
    val icon: WelcomeFeatureIcon
)

@Composable
fun WelcomeScreen(
    onSkip: () -> Unit,
    onGetStarted: () -> Unit,
    onSignIn: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    var selectedHighlightIndex by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        visible = true
    }

    val highlights = remember {
        listOf(
            WelcomeHighlightItem(
                title = "Understand Yourself",
                detail = "Uncover your strengths, emotional patterns, and natural rhythm.",
                badge = "01"
            ),
            WelcomeHighlightItem(
                title = "Build Better Habits",
                detail = "Turn calm daily intentions into lasting, realistic routines.",
                badge = "02"
            ),
            WelcomeHighlightItem(
                title = "Grow Every Day",
                detail = "Measure quiet progress with thoughtful milestones and reflections.",
                badge = "03"
            )
        )
    }

    val features = remember {
        listOf(
            WelcomeFeatureItem(
                title = "AI Personality Assessment",
                description = "Thoughtful insights into your mindset, confidence, and voice.",
                icon = WelcomeFeatureIcon.ASSESSMENT
            ),
            WelcomeFeatureItem(
                title = "AI Personal Mentor",
                description = "Calm, private guidance for everyday clarity and communication.",
                icon = WelcomeFeatureIcon.MENTOR
            ),
            WelcomeFeatureItem(
                title = "Style & Appearance Advisor",
                description = "Align your outer presence with your authentic inner confidence.",
                icon = WelcomeFeatureIcon.STYLE
            ),
            WelcomeFeatureItem(
                title = "My Inner Diary",
                description = "A private, encrypted sanctuary for mood tracking and reflection.",
                icon = WelcomeFeatureIcon.DIARY
            ),
            WelcomeFeatureItem(
                title = "Daily Personal Growth",
                description = "Mindful habits, streaks, and gentle encouragement every day.",
                icon = WelcomeFeatureIcon.GROWTH
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        WelcomeDarkestEmerald,
                        WelcomeDeepEmerald,
                        WelcomeForestGreen,
                        WelcomeDeepEmerald
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .displayCutoutPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. HEADER
            WelcomeHeader(
                onSignIn = onSignIn
            )

            Spacer(modifier = Modifier.height(22.dp))

            // 2. HERO SECTION
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(550)) + slideInVertically(tween(550)) { it / 6 }
            ) {
                WelcomeHeroSection()
            }

            Spacer(modifier = Modifier.height(22.dp))

            // 3. UNIQUE VISUAL ELEMENT
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(700, delayMillis = 120)) + slideInVertically(tween(700, delayMillis = 120)) { it / 6 }
            ) {
                WelcomeMountainSunriseCard()
            }

            Spacer(modifier = Modifier.height(26.dp))

            // 4. PERSONAL GROWTH HIGHLIGHTS
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(750, delayMillis = 200)) + slideInVertically(tween(750, delayMillis = 200)) { it / 8 }
            ) {
                WelcomeHighlightsSection(
                    highlights = highlights,
                    selectedIndex = selectedHighlightIndex,
                    onSelect = { selectedHighlightIndex = it }
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            // 5. PERSONOHA FEATURE SECTION
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(800, delayMillis = 260))
            ) {
                WelcomeFeaturesSection(features = features)
            }

            Spacer(modifier = Modifier.height(26.dp))

            // 6. MOTIVATIONAL SECTION
            WelcomeMotivationalQuote()

            Spacer(modifier = Modifier.height(24.dp))

            // 7. PRIMARY BUTTON
            WelcomePrimaryCta(
                onBeginJourney = onGetStarted,
                onSignIn = onSignIn,
                onSkip = onSkip
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun WelcomeHeader(
    onSignIn: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PersonohaLogo(
                size = 28.dp,
                showGlow = false,
                animated = false,
                showSparks = false,
                showBrandName = false
            )
            Text(
                text = "PERSONOHA",
                color = WelcomeLightGold,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.4.sp
            )
        }

        Surface(
            shape = RoundedCornerShape(50),
            color = WelcomeCardEmerald.copy(alpha = 0.75f),
            border = BorderStroke(1.dp, WelcomeLuxuryGold.copy(alpha = 0.45f)),
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .clickable(role = Role.Button, onClick = onSignIn)
        ) {
            Text(
                text = "Sign In",
                color = WelcomeLightGold,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
            )
        }
    }
}

@Composable
private fun WelcomeHeroSection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "YOUR PERSONAL GROWTH UNIVERSE",
            color = WelcomeMintAccent,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.2.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Clean official Personoha logo without sparks
        PersonohaLogo(
            size = 84.dp,
            showGlow = true,
            animated = true,
            entranceAnimated = false,
            showSparks = false,
            showBrandName = false
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Discover the Best\nVersion of You.",
            color = WelcomeIvory,
            fontSize = 31.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            lineHeight = 39.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Your Personal Growth Companion.",
            color = WelcomeSoftSage,
            fontSize = 15.sp,
            fontWeight = FontWeight.Normal,
            letterSpacing = 0.3.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun WelcomeMountainSunriseCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(16f / 10f)
            .shadow(16.dp, RoundedCornerShape(24.dp))
            .clip(RoundedCornerShape(24.dp))
            .border(1.2.dp, WelcomeLuxuryGold, RoundedCornerShape(24.dp))
    ) {
        Image(
            painter = painterResource(id = R.drawable.welcome_mountain_sunrise),
            contentDescription = "Realistic mountain sunrise with a person sitting on a rock overlooking a misty valley",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(68.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, WelcomeDarkestEmerald.copy(alpha = 0.88f))
                    )
                )
        )

        Surface(
            shape = RoundedCornerShape(50),
            color = WelcomeDarkestEmerald.copy(alpha = 0.80f),
            border = BorderStroke(1.dp, WelcomeLuxuryGold.copy(alpha = 0.55f)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 12.dp)
        ) {
            Text(
                text = "Every journey begins within.",
                color = WelcomeLightGold,
                fontSize = 12.5.sp,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }
    }
}

@Composable
private fun WelcomeHighlightsSection(
    highlights: List<WelcomeHighlightItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "PERSONAL GROWTH HIGHLIGHTS",
            color = WelcomeMintAccent,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.8.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            highlights.forEachIndexed { index, item ->
                val isSelected = index == selectedIndex
                val borderColor by animateColorAsState(
                    targetValue = if (isSelected) WelcomeMintAccent else WelcomeLuxuryGold.copy(alpha = 0.35f),
                    animationSpec = tween(220),
                    label = "highlightBorder"
                )
                val containerColor by animateColorAsState(
                    targetValue = if (isSelected) WelcomeCardEmeraldElevated else WelcomeCardEmerald,
                    animationSpec = tween(220),
                    label = "highlightBg"
                )
                val elevation by animateDpAsState(
                    targetValue = if (isSelected) 10.dp else 2.dp,
                    animationSpec = tween(220),
                    label = "highlightElevation"
                )

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = containerColor,
                    border = BorderStroke(1.dp, borderColor),
                    modifier = Modifier
                        .weight(1f)
                        .shadow(elevation, RoundedCornerShape(18.dp))
                        .clip(RoundedCornerShape(18.dp))
                        .clickable(role = Role.Tab) { onSelect(index) }
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = item.badge,
                            color = if (isSelected) WelcomeMintAccent else WelcomeLuxuryGold,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = item.title,
                            color = WelcomeIvory,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 17.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Interactive detail banner for selected highlight
        val active = highlights.getOrElse(selectedIndex) { highlights.first() }
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = WelcomeDarkestEmerald.copy(alpha = 0.70f),
            border = BorderStroke(1.dp, WelcomeMintAccent.copy(alpha = 0.30f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = active.detail,
                color = WelcomeSoftSage,
                fontSize = 13.sp,
                lineHeight = 19.sp,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
            )
        }
    }
}

@Composable
private fun WelcomeFeaturesSection(
    features: List<WelcomeFeatureItem>
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "INSIDE PERSONOHA",
            color = WelcomeMintAccent,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.8.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Crafted for calm, intentional growth",
            color = WelcomeIvory,
            fontSize = 20.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(14.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            features.forEach { feature ->
                WelcomeFeatureCard(feature = feature)
            }
        }
    }
}

@Composable
private fun WelcomeFeatureCard(feature: WelcomeFeatureItem) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = WelcomeCardEmerald,
        border = BorderStroke(1.dp, WelcomeLuxuryGold.copy(alpha = 0.34f)),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(18.dp))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(WelcomeLuxuryGold.copy(alpha = 0.14f))
                    .border(1.dp, WelcomeLuxuryGold.copy(alpha = 0.40f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                WelcomeFeatureLineIcon(
                    icon = feature.icon,
                    color = WelcomeLightGold,
                    size = 20.dp
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = feature.title,
                    color = WelcomeIvory,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = feature.description,
                    color = WelcomeMutedSage,
                    fontSize = 12.5.sp,
                    lineHeight = 18.sp
                )
            }
        }
    }
}

@Composable
private fun WelcomeMotivationalQuote() {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = WelcomeDarkestEmerald.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, WelcomeLuxuryGold.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .width(42.dp)
                    .height(2.dp)
                    .background(WelcomeLuxuryGold)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = buildAnnotatedString {
                    append("“Every version of you ")
                    withStyle(SpanStyle(color = WelcomeLightGold, fontWeight = FontWeight.Bold)) {
                        append("deserves to grow")
                    }
                    append(".”")
                },
                color = WelcomeIvory,
                fontSize = 19.sp,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                lineHeight = 27.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun WelcomePrimaryCta(
    onBeginJourney: () -> Unit,
    onSignIn: () -> Unit,
    onSkip: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(
                    elevation = 16.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = WelcomeMintAccent,
                    spotColor = WelcomeMintAccent
                )
        ) {
            Button(
                onClick = onBeginJourney,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = WelcomeMintAccent,
                    contentColor = WelcomeDarkestEmerald
                )
            ) {
                Text(
                    text = "Begin Your Journey  →",
                    fontSize = 16.5.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.4.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already a member?",
                color = WelcomeSoftSage,
                fontSize = 13.sp
            )
            TextButton(onClick = onSignIn) {
                Text(
                    text = "Sign In",
                    color = WelcomeLightGold,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = "·",
                color = WelcomeMutedSage,
                fontSize = 13.sp
            )
            TextButton(onClick = onSkip) {
                Text(
                    text = "Skip",
                    color = WelcomeMutedSage,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun WelcomeCrownIcon(
    color: Color,
    size: Dp
) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val crown = Path().apply {
            moveTo(w * 0.14f, h * 0.74f)
            lineTo(w * 0.22f, h * 0.30f)
            lineTo(w * 0.39f, h * 0.54f)
            lineTo(w * 0.50f, h * 0.22f)
            lineTo(w * 0.61f, h * 0.54f)
            lineTo(w * 0.78f, h * 0.30f)
            lineTo(w * 0.86f, h * 0.74f)
            close()
        }
        drawPath(
            path = crown,
            color = color,
            style = Stroke(
                width = 1.6.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )
        drawLine(
            color = color,
            start = Offset(w * 0.16f, h * 0.84f),
            end = Offset(w * 0.84f, h * 0.84f),
            strokeWidth = 1.6.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun WelcomeFeatureLineIcon(
    icon: WelcomeFeatureIcon,
    color: Color,
    size: Dp
) {
    Canvas(modifier = Modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = Stroke(
            width = 1.7.dp.toPx(),
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )

        when (icon) {
            WelcomeFeatureIcon.ASSESSMENT -> {
                drawCircle(color, radius = w * 0.34f, center = Offset(w * 0.50f, h * 0.50f), style = stroke)
                val diamond = Path().apply {
                    moveTo(w * 0.50f, h * 0.28f)
                    lineTo(w * 0.62f, h * 0.50f)
                    lineTo(w * 0.50f, h * 0.72f)
                    lineTo(w * 0.38f, h * 0.50f)
                    close()
                }
                drawPath(diamond, color, style = stroke)
            }

            WelcomeFeatureIcon.MENTOR -> {
                val bubble = Path().apply {
                    moveTo(w * 0.20f, h * 0.22f)
                    lineTo(w * 0.80f, h * 0.22f)
                    quadraticTo(w * 0.86f, h * 0.22f, w * 0.86f, h * 0.28f)
                    lineTo(w * 0.86f, h * 0.64f)
                    quadraticTo(w * 0.86f, h * 0.70f, w * 0.80f, h * 0.70f)
                    lineTo(w * 0.44f, h * 0.70f)
                    lineTo(w * 0.26f, h * 0.84f)
                    lineTo(w * 0.28f, h * 0.70f)
                    lineTo(w * 0.20f, h * 0.70f)
                    quadraticTo(w * 0.14f, h * 0.70f, w * 0.14f, h * 0.64f)
                    lineTo(w * 0.14f, h * 0.28f)
                    quadraticTo(w * 0.14f, h * 0.22f, w * 0.20f, h * 0.22f)
                }
                drawPath(bubble, color, style = stroke)
                drawLine(color, Offset(w * 0.32f, h * 0.42f), Offset(w * 0.68f, h * 0.42f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.32f, h * 0.54f), Offset(w * 0.56f, h * 0.54f), stroke.width, StrokeCap.Round)
            }

            WelcomeFeatureIcon.STYLE -> {
                val hanger = Path().apply {
                    moveTo(w * 0.50f, h * 0.26f)
                    cubicTo(w * 0.50f, h * 0.18f, w * 0.62f, h * 0.18f, w * 0.60f, h * 0.28f)
                    lineTo(w * 0.50f, h * 0.36f)
                    lineTo(w * 0.14f, h * 0.68f)
                    lineTo(w * 0.86f, h * 0.68f)
                    close()
                }
                drawPath(hanger, color, style = stroke)
            }

            WelcomeFeatureIcon.DIARY -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.22f, h * 0.16f),
                    size = Size(w * 0.56f, h * 0.68f),
                    cornerRadius = CornerRadius(w * 0.10f),
                    style = stroke
                )
                drawLine(color, Offset(w * 0.34f, h * 0.16f), Offset(w * 0.34f, h * 0.84f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.44f, h * 0.38f), Offset(w * 0.66f, h * 0.38f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.44f, h * 0.54f), Offset(w * 0.66f, h * 0.54f), stroke.width, StrokeCap.Round)
            }

            WelcomeFeatureIcon.GROWTH -> {
                val trend = Path().apply {
                    moveTo(w * 0.16f, h * 0.72f)
                    lineTo(w * 0.42f, h * 0.46f)
                    lineTo(w * 0.58f, h * 0.58f)
                    lineTo(w * 0.84f, h * 0.26f)
                }
                drawPath(trend, color, style = stroke)
                val head = Path().apply {
                    moveTo(w * 0.66f, h * 0.26f)
                    lineTo(w * 0.84f, h * 0.26f)
                    lineTo(w * 0.84f, h * 0.44f)
                }
                drawPath(head, color, style = stroke)
            }
        }
    }
}

// TEMPORARY SIGN IN SCREEN
@Composable
fun SignInPlaceholder() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WelcomeDeepEmerald),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Personoha Sign In Screen",
            color = WelcomeLightGold,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
