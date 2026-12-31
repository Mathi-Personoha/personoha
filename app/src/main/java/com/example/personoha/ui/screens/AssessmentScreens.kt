package com.example.personoha.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.personoha.R
import com.example.personoha.ui.components.AiMentorIllustration
import com.example.personoha.ui.components.CreditsBadge
import com.example.personoha.ui.components.IconCircleBadge
import com.example.personoha.ui.components.PersonohaBottomNav
import com.example.personoha.ui.components.PersonohaCard
import com.example.personoha.ui.components.PersonohaIcon
import com.example.personoha.ui.components.PersonohaLineIcon
import com.example.personoha.ui.components.PersonohaPrimaryButton
import com.example.personoha.ui.components.PersonohaProgressBar
import com.example.personoha.ui.components.PersonohaSecondaryButton
import com.example.personoha.ui.components.PersonohaTopBar
import com.example.personoha.ui.components.PersonalityAuraIllustration
import com.example.personoha.ui.components.PillTag
import com.example.personoha.ui.components.ScreenScaffold
import com.example.personoha.ui.components.SectionHeader
import com.example.personoha.ui.navigation.PersonohaAppState
import com.example.personoha.ui.navigation.PersonohaAssessmentQuestions
import com.example.personoha.ui.navigation.Screen
import com.example.personoha.ui.theme.CardEmerald
import com.example.personoha.ui.theme.CardEmeraldDeep
import com.example.personoha.ui.theme.DarkForest
import com.example.personoha.ui.theme.DarkestEmerald
import com.example.personoha.ui.theme.DeepEmerald
import com.example.personoha.ui.theme.GoldBorder
import com.example.personoha.ui.theme.GoldBorderStrong
import com.example.personoha.ui.theme.GoldGlow
import com.example.personoha.ui.theme.LightGold
import com.example.personoha.ui.theme.LuxuryGold
import com.example.personoha.ui.theme.MintAccent
import com.example.personoha.ui.theme.MintGlow
import com.example.personoha.ui.theme.MutedSage
import com.example.personoha.ui.theme.SoftGold
import com.example.personoha.ui.theme.SoftSage
import com.example.personoha.ui.theme.WarmIvory
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// SCREEN 07 – TODAY DASHBOARD
@Composable
fun TodayDashboardScreen(appState: PersonohaAppState) {
    val completed = appState.completedHabitsCount
    val total = appState.habits.size.coerceAtLeast(1)
    val targetProgress = completed.toFloat() / total
    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "dashboardProgress"
    )

    var contentVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { contentVisible = true }

    val infiniteTransition = rememberInfiniteTransition(label = "dashboardAtmosphere")
    val particlePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dashboardParticles"
    )
    val sunGlowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.14f,
        targetValue = 0.26f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "peakSunGlow"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        DarkestEmerald,
                        DeepEmerald,
                        DarkForest.copy(alpha = 0.85f),
                        DeepEmerald
                    )
                )
            )
    ) {
        // Realistic mountain climbing background (upper-right climber & sunrise composition)
        Image(
            painter = painterResource(id = R.drawable.personoha_climbing_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.58f,
            modifier = Modifier.fillMaxSize()
        )

        // Smooth emerald gradient scrim: clear upper-right climber, deep readable lower half
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to DarkestEmerald.copy(alpha = 0.42f),
                        0.28f to DeepEmerald.copy(alpha = 0.22f),
                        0.55f to DeepEmerald.copy(alpha = 0.74f),
                        1.0f to DarkestEmerald.copy(alpha = 0.92f)
                    )
                )
        )

        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft golden sunlight glow near upper-right mountain peak
            val peakSun = Offset(w * 0.76f, h * 0.20f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        LightGold.copy(alpha = sunGlowAlpha),
                        LuxuryGold.copy(alpha = sunGlowAlpha * 0.35f),
                        Color.Transparent
                    ),
                    center = peakSun,
                    radius = w * 0.52f
                ),
                radius = w * 0.52f,
                center = peakSun
            )

            // Tiny floating golden particles
            val particles = listOf(
                Triple(0.18f, 0.24f, 0.0f),
                Triple(0.68f, 0.16f, 1.3f),
                Triple(0.84f, 0.30f, 2.4f),
                Triple(0.26f, 0.54f, 3.6f),
                Triple(0.74f, 0.64f, 4.8f),
                Triple(0.45f, 0.38f, 5.5f)
            )
            particles.forEachIndexed { idx, (px, py, offset) ->
                val dx = cos(particlePhase * 0.7f + offset) * 3.dp.toPx()
                val dy = sin(particlePhase + offset) * 5.dp.toPx()
                val alpha = (0.28f + 0.32f * sin(particlePhase + offset)).coerceIn(0.12f, 0.60f)
                drawCircle(
                    color = if (idx % 2 == 0) LightGold.copy(alpha = alpha) else MintAccent.copy(alpha = alpha * 0.65f),
                    radius = if (idx % 3 == 0) 2.dp.toPx() else 1.4.dp.toPx(),
                    center = Offset(w * px + dx, h * py + dy)
                )
            }
        }

        Column(modifier = Modifier.fillMaxSize()) {
            PersonohaTopBar(
                title = "Good morning, ${appState.userName}",
                eyebrow = "Tuesday · Dec 29, 2026",
                credits = appState.totalCredits
            )

            AnimatedVisibility(
                visible = contentVisible,
                enter = fadeIn(tween(420)) + slideInVertically(tween(420)) { it / 16 },
                modifier = Modifier.weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    // Daily motivation quote (left-aligned so upper-right climber & sunrise shine clearly)
                    PersonohaCard(
                        backgroundColor = CardEmeraldDeep.copy(alpha = 0.72f),
                        borderColor = GoldBorderStrong,
                        modifier = Modifier.padding(end = 96.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            PersonohaLineIcon(PersonohaIcon.SPARKLES, LightGold, size = 16.dp)
                            Spacer(Modifier.width(8.dp))
                            Text("DAILY MOTIVATION", style = MaterialTheme.typography.labelSmall, color = LightGold)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "“Confidence grows quietly every time you keep a small promise to yourself.”",
                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                            color = WarmIvory
                        )
                    }

                    Spacer(Modifier.height(14.dp))

                    // Daily progress card
                    PersonohaCard(
                        backgroundColor = CardEmerald.copy(alpha = 0.76f),
                        onClick = { appState.navigateTab(Screen.PROGRESS_DASHBOARD) }
                    ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("TODAY'S PROGRESS", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                        Text("$completed of $total tasks complete", style = MaterialTheme.typography.titleLarge, color = WarmIvory)
                    }
                    Text("${(targetProgress * 100).toInt()}%", style = MaterialTheme.typography.headlineMedium, color = LightGold)
                }
                Spacer(Modifier.height(12.dp))
                PersonohaProgressBar(progress = animatedProgress, height = 10.dp)
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("8-day growth streak", style = MaterialTheme.typography.bodySmall, color = SoftSage)
                    Text("View Progress →", style = MaterialTheme.typography.labelSmall, color = LightGold)
                }
            }

            Spacer(Modifier.height(14.dp))

            // AI Personal Mentor card
            PersonohaCard(
                backgroundColor = Color(0xFF0C3F36).copy(alpha = 0.80f),
                borderColor = MintAccent.copy(alpha = 0.45f),
                onClick = { appState.navigate(Screen.AI_GROWTH_COACH) }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AiMentorIllustration(modifier = Modifier.size(60.dp))
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("AI PERSONAL MENTOR", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                        Text("Your calm morning briefing is ready", style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                        Spacer(Modifier.height(3.dp))
                        Text("Tap for confidence & speaking coaching", style = MaterialTheme.typography.bodySmall, color = SoftSage)
                    }
                    PersonohaLineIcon(PersonohaIcon.CHEVRON_RIGHT, LightGold, size = 18.dp)
                }
            }

            Spacer(Modifier.height(18.dp))
            SectionHeader("Today's Tasks", "All Habits") { appState.navigate(Screen.DAILY_HABITS) }
            Spacer(Modifier.height(10.dp))

            appState.habits.take(3).forEach { habit ->
                PersonohaCard(
                    onClick = { appState.toggleHabit(habit.id) },
                    modifier = Modifier.padding(bottom = 10.dp),
                    backgroundColor = CardEmerald.copy(alpha = 0.78f),
                    borderColor = if (habit.completedToday) MintAccent.copy(alpha = 0.5f) else GoldBorder
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(if (habit.completedToday) MintAccent else Color.Transparent)
                                .border(1.5.dp, if (habit.completedToday) MintAccent else GoldBorderStrong, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            if (habit.completedToday) {
                                PersonohaLineIcon(PersonohaIcon.CHECK, DarkestEmerald, size = 14.dp, strokeWidthDp = 2.4.dp)
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(habit.title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                            Text(habit.subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                        PillTag("+${habit.credits}", if (habit.completedToday) MintAccent else LightGold, if (habit.completedToday) MintGlow else GoldGlow)
                    }
                }
            }

            Spacer(Modifier.height(10.dp))
            SectionHeader("Quick Spaces")
            Spacer(Modifier.height(10.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                QuickSpaceTile(
                    icon = PersonohaIcon.COMPASS,
                    label = "Assessment",
                    modifier = Modifier.weight(1f),
                    onClick = { appState.navigate(Screen.ASSESSMENT_INTRO) }
                )
                QuickSpaceTile(
                    icon = PersonohaIcon.HEART,
                    label = "Mood",
                    modifier = Modifier.weight(1f),
                    onClick = { appState.navigate(Screen.MOOD_CHECK_IN) }
                )
                QuickSpaceTile(
                    icon = PersonohaIcon.PALETTE,
                    label = "Style",
                    modifier = Modifier.weight(1f),
                    onClick = { appState.navigate(Screen.PERSONAL_STYLE) }
                )
                QuickSpaceTile(
                    icon = PersonohaIcon.MIC,
                    label = "Speak",
                    modifier = Modifier.weight(1f),
                    onClick = { appState.navigate(Screen.SPEAKING_PRACTICE) }
                )
            }
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(modifier = Modifier.weight(1f).height(1.dp).background(GoldBorder))
                Text(
                    text = "“Every version of you deserves to grow.”",
                    style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                    color = SoftGold,
                    textAlign = TextAlign.Center
                )
                Box(modifier = Modifier.weight(1f).height(1.dp).background(GoldBorder))
            }
            Spacer(Modifier.height(18.dp))
                }
            }
        }
    }
}

@Composable
private fun QuickSpaceTile(
    icon: PersonohaIcon,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = CardEmerald,
        border = BorderStroke(1.dp, GoldBorder)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PersonohaLineIcon(icon, LightGold, size = 20.dp)
            Spacer(Modifier.height(6.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = WarmIvory)
        }
    }
}

// SCREEN 08 – PERSONALITY ASSESSMENT INTRODUCTION
@Composable
fun AssessmentIntroScreen(appState: PersonohaAppState) {
    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Personality Discovery",
                eyebrow = "Self-Understanding",
                onBack = { appState.popBack() },
                credits = appState.totalCredits
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(10.dp))
            PersonalityAuraIllustration(modifier = Modifier.size(164.dp))
            Spacer(Modifier.height(12.dp))
            PillTag("5 gentle questions · ~3 min", MintAccent, MintGlow)
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Discover Your Personality.",
                style = MaterialTheme.typography.displaySmall,
                color = LightGold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "A calm, judgment-free reflection designed to understand how you think, connect, and grow best.",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(20.dp))

            PersonohaCard {
                Text("WHAT YOU'LL UNLOCK", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Spacer(Modifier.height(12.dp))
                IntroBullet(PersonohaIcon.STAR, "Clear overview of your natural strengths")
                Spacer(Modifier.height(10.dp))
                IntroBullet(PersonohaIcon.TARGET, "Personalized confidence & communication focus")
                Spacer(Modifier.height(10.dp))
                IntroBullet(PersonohaIcon.HEART, "Tailored daily prompts for emotional calm")
            }

            Spacer(Modifier.height(14.dp))
            PersonohaCard(backgroundColor = CardEmeraldDeep) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Progress", style = MaterialTheme.typography.labelMedium, color = SoftGold)
                    Text("${appState.assessmentAnswers.size} / ${PersonohaAssessmentQuestions.size} answered", style = MaterialTheme.typography.labelMedium, color = MintAccent)
                }
                Spacer(Modifier.height(8.dp))
                PersonohaProgressBar(appState.assessmentAnswers.size.toFloat() / PersonohaAssessmentQuestions.size)
            }

            Spacer(Modifier.height(22.dp))
            PersonohaPrimaryButton(
                text = "Start Assessment",
                onClick = {
                    appState.currentQuestionIndex = 0
                    appState.navigate(Screen.ASSESSMENT)
                }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun IntroBullet(icon: PersonohaIcon, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconCircleBadge(icon = icon, size = 34.dp)
        Spacer(Modifier.width(12.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium, color = WarmIvory)
    }
}

// SCREEN 09 – PERSONALITY ASSESSMENT
@Composable
fun PersonalityAssessmentScreen(appState: PersonohaAppState) {
    val questions = PersonohaAssessmentQuestions
    val idx = appState.currentQuestionIndex.coerceIn(0, questions.lastIndex)
    val q = questions[idx]
    val selectedOption = appState.assessmentAnswers[q.id]

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Question ${idx + 1} of ${questions.size}",
                eyebrow = q.category,
                onBack = { appState.popBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            PersonohaProgressBar((idx + 1).toFloat() / questions.size)
            Spacer(Modifier.height(20.dp))

            PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = GoldBorderStrong) {
                PillTag(q.category, MintAccent, MintGlow)
                Spacer(Modifier.height(14.dp))
                Text(
                    text = q.question,
                    style = MaterialTheme.typography.headlineMedium,
                    color = WarmIvory
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "Choose whichever feels closest to your everyday self.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftSage
                )
            }

            Spacer(Modifier.height(16.dp))

            q.options.forEachIndexed { optionIndex, optionText ->
                val isSelected = selectedOption == optionIndex
                PersonohaCard(
                    backgroundColor = if (isSelected) Color(0xFF155749) else CardEmerald,
                    borderColor = if (isSelected) LightGold else GoldBorder,
                    onClick = { appState.assessmentAnswers[q.id] = optionIndex },
                    modifier = Modifier.padding(bottom = 10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) LightGold else Color.Transparent)
                                .border(1.5.dp, if (isSelected) LightGold else GoldBorderStrong, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected) {
                                PersonohaLineIcon(PersonohaIcon.CHECK, DarkestEmerald, size = 13.dp, strokeWidthDp = 2.4.dp)
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(optionText, style = MaterialTheme.typography.bodyLarge, color = WarmIvory)
                    }
                }
            }

            Spacer(Modifier.height(18.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                PersonohaSecondaryButton(
                    text = "Previous",
                    modifier = Modifier.weight(1f),
                    onClick = {
                        if (idx > 0) appState.currentQuestionIndex = idx - 1 else appState.popBack()
                    }
                )
                PersonohaPrimaryButton(
                    text = if (idx == questions.lastIndex) "See Results" else "Next",
                    modifier = Modifier.weight(1f),
                    onClick = {
                        if (selectedOption == null) appState.assessmentAnswers[q.id] = 0
                        if (idx < questions.lastIndex) {
                            appState.currentQuestionIndex = idx + 1
                        } else {
                            appState.totalCredits += 40
                            appState.navigate(Screen.PERSONALITY_RESULTS)
                        }
                    }
                )
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 10 – PERSONALITY RESULTS
@Composable
fun PersonalityResultsScreen(appState: PersonohaAppState) {
    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Meet Your Personality",
                eyebrow = "Your Blueprint",
                onBack = { appState.popBack() },
                credits = appState.totalCredits
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            PersonalityAuraIllustration(modifier = Modifier.size(152.dp))
            Spacer(Modifier.height(8.dp))
            PillTag("The Warm Strategist", LightGold)
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Thoughtful, Poised\n& Quietly Driven",
                style = MaterialTheme.typography.displaySmall,
                color = WarmIvory,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "You combine deep empathy with steady ambition. With gentle vocal practice and consistent routines, your natural presence shines effortlessly.",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(18.dp))

            PersonohaCard {
                Text("PERSONALITY SCORE SNAPSHOT", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Spacer(Modifier.height(12.dp))
                ScoreMeter("Openness", 0.84f)
                Spacer(Modifier.height(10.dp))
                ScoreMeter("Confidence", 0.72f)
                Spacer(Modifier.height(10.dp))
                ScoreMeter("Communication", 0.76f)
                Spacer(Modifier.height(10.dp))
                ScoreMeter("Emotional Awareness", 0.88f)
            }

            Spacer(Modifier.height(14.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PersonohaCard(modifier = Modifier.weight(1f), backgroundColor = CardEmeraldDeep) {
                    Text("STRENGTHS", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                    Spacer(Modifier.height(6.dp))
                    Text("• Active listener\n• Calm under stress\n• Deep self-reflector", style = MaterialTheme.typography.bodySmall, color = WarmIvory)
                }
                PersonohaCard(modifier = Modifier.weight(1f), backgroundColor = CardEmeraldDeep) {
                    Text("GROWTH AREAS", style = MaterialTheme.typography.labelSmall, color = LightGold)
                    Spacer(Modifier.height(6.dp))
                    Text("• Speaking up early\n• Bold posture cues\n• Celebrating wins", style = MaterialTheme.typography.bodySmall, color = WarmIvory)
                }
            }

            Spacer(Modifier.height(20.dp))
            PersonohaPrimaryButton(
                text = "Explore My Traits",
                onClick = { appState.navigate(Screen.TRAIT_DETAIL) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun ScoreMeter(label: String, value: Float) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodyMedium, color = WarmIvory)
            Text("${(value * 100).toInt()}%", style = MaterialTheme.typography.labelMedium, color = LightGold)
        }
        Spacer(Modifier.height(5.dp))
        PersonohaProgressBar(progress = value, height = 7.dp)
    }
}

// SCREEN 11 – TRAIT DETAIL
@Composable
fun TraitDetailScreen(appState: PersonohaAppState) {
    val traits = listOf(
        Triple("Openness", 0.84f, "You welcome thoughtful ideas and enjoy refreshing routines when they feel meaningful."),
        Triple("Confidence", 0.72f, "Your inner belief is growing steadily. Brief posture and voice resets unlock instant presence."),
        Triple("Communication", 0.76f, "People feel heard around you. Leading with your main point makes your voice even clearer."),
        Triple("Emotional Awareness", 0.88f, "You sense shifts in mood early—use My Inner Diary to turn feelings into calm clarity.")
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Understand Your Traits",
                eyebrow = "Detailed Insights",
                onBack = { appState.popBack() },
                credits = appState.totalCredits
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            traits.forEachIndexed { idx, (name, score, description) ->
                PersonohaCard(modifier = Modifier.padding(bottom = 12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconCircleBadge(
                                icon = when (idx) {
                                    0 -> PersonohaIcon.SPARKLES
                                    1 -> PersonohaIcon.CROWN
                                    2 -> PersonohaIcon.MESSAGE
                                    else -> PersonohaIcon.HEART
                                },
                                size = 38.dp
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(name, style = MaterialTheme.typography.titleMedium, color = WarmIvory)
                        }
                        PillTag("${(score * 100).toInt()}%", LightGold)
                    }
                    Spacer(Modifier.height(10.dp))
                    PersonohaProgressBar(progress = score, height = 8.dp)
                    Spacer(Modifier.height(10.dp))
                    Text(description, style = MaterialTheme.typography.bodyMedium, color = SoftSage)
                }
            }

            Spacer(Modifier.height(10.dp))
            PersonohaPrimaryButton(
                text = "View My Growth Plan",
                onClick = { appState.navigateTab(Screen.GROWTH_PLAN) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 12 – GROWTH PLAN
@Composable
fun GrowthPlanScreen(appState: PersonohaAppState) {
    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "My Growth Plan",
                eyebrow = "Weekly Path",
                credits = appState.totalCredits
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Credits & weekly target summary
            PersonohaCard(backgroundColor = Color(0xFF0E4439), borderColor = GoldBorderStrong) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("WEEKLY IMPROVEMENT TARGET", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                        Text("12 of 16 activities completed", style = MaterialTheme.typography.titleLarge, color = WarmIvory)
                    }
                    CreditsBadge(credits = appState.totalCredits)
                }
                Spacer(Modifier.height(12.dp))
                PersonohaProgressBar(progress = 0.75f, height = 9.dp)
                Spacer(Modifier.height(10.dp))
                Text("Pace: ${appState.selectedPace} · Reminder ${appState.reminderTime}", style = MaterialTheme.typography.bodySmall, color = SoftSage)
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Start My Growth",
                trailingIcon = PersonohaIcon.SPARKLES,
                onClick = { appState.navigate(Screen.AI_GROWTH_COACH) }
            )

            Spacer(Modifier.height(20.dp))
            SectionHeader("Guided Growth Modules")
            Spacer(Modifier.height(10.dp))

            GrowthModuleRow(PersonohaIcon.CROWN, "Confidence Development", "Daily calm-power exercises", "82%", Screen.CONFIDENCE_DEV, appState)
            GrowthModuleRow(PersonohaIcon.TARGET, "Personal Development", "Small high-leverage daily actions", "65%", Screen.PERSONAL_DEV, appState)
            GrowthModuleRow(PersonohaIcon.MIC, "Communication & Voice", "Clarity tips & 60-second intro", "58%", Screen.COMMUNICATION_DEV, appState)
            GrowthModuleRow(PersonohaIcon.PALETTE, "Personal Style Advisor", "Find colors & outfits that elevate you", "70%", Screen.PERSONAL_STYLE, appState)
            GrowthModuleRow(PersonohaIcon.HEART, "Emotional Awareness", "Name, reflect & understand feelings", "90%", Screen.EMOTIONAL_AWARENESS, appState)
            GrowthModuleRow(PersonohaIcon.CALENDAR, "Daily Habits", "Track streaks & earn credits", "${appState.completedHabitsCount}/${appState.habits.size}", Screen.DAILY_HABITS, appState)

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun GrowthModuleRow(
    icon: PersonohaIcon,
    title: String,
    subtitle: String,
    badge: String,
    target: Screen,
    appState: PersonohaAppState
) {
    PersonohaCard(
        onClick = { appState.navigate(target) },
        modifier = Modifier.padding(bottom = 10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconCircleBadge(icon = icon, size = 44.dp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
            }
            PillTag(badge, LightGold)
            Spacer(Modifier.width(6.dp))
            PersonohaLineIcon(PersonohaIcon.CHEVRON_RIGHT, SoftSage, size = 16.dp)
        }
    }
}
