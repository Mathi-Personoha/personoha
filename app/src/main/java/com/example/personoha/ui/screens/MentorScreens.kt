package com.example.personoha.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.personoha.ui.components.AiMentorIllustration
import com.example.personoha.ui.components.IconCircleBadge
import com.example.personoha.ui.components.PersonohaCard
import com.example.personoha.ui.components.PersonohaIcon
import com.example.personoha.ui.components.PersonohaLineIcon
import com.example.personoha.ui.components.PersonohaPrimaryButton
import com.example.personoha.ui.components.PersonohaProgressBar
import com.example.personoha.ui.components.PersonohaSecondaryButton
import com.example.personoha.ui.components.PersonohaTextField
import com.example.personoha.ui.components.PersonohaTopBar
import com.example.personoha.ui.components.PillTag
import com.example.personoha.ui.components.ScreenScaffold
import com.example.personoha.ui.components.SectionHeader
import com.example.personoha.ui.navigation.PersonohaAppState
import com.example.personoha.ui.navigation.Screen
import com.example.personoha.ui.theme.CardEmerald
import com.example.personoha.ui.theme.CardEmeraldDeep
import com.example.personoha.ui.theme.DarkestEmerald
import com.example.personoha.ui.theme.GoldBorder
import com.example.personoha.ui.theme.GoldBorderStrong
import com.example.personoha.ui.theme.GoldGlow
import com.example.personoha.ui.theme.LightGold
import com.example.personoha.ui.theme.MintAccent
import com.example.personoha.ui.theme.MintGlow
import com.example.personoha.ui.theme.MutedSage
import com.example.personoha.ui.theme.SoftSage
import com.example.personoha.ui.theme.WarmIvory
import kotlinx.coroutines.delay

// SCREEN 13 – AI GROWTH COACH
@Composable
fun AiGrowthCoachScreen(appState: PersonohaAppState) {
    var showChatDialog by remember { mutableStateOf(false) }
    var draftMessage by remember { mutableStateOf("") }

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Your Growth Coach",
                eyebrow = "AI Personal Mentor",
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
            AiMentorIllustration(modifier = Modifier.size(136.dp))
            Spacer(Modifier.height(10.dp))
            PillTag("Here for you · Private & Supportive", MintAccent, MintGlow)
            Spacer(Modifier.height(12.dp))

            PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = MintAccent.copy(alpha = 0.45f)) {
                Text(
                    text = "“${appState.userName}, your calm consistency is your quiet superpower. Today, focus on speaking one sentence slower than usual.”",
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmIvory,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.height(18.dp))
            SectionHeader("Daily Guidance")
            Spacer(Modifier.height(10.dp))

            CoachCard(PersonohaIcon.CROWN, "Confidence Reset", "2-min posture & breath grounding", Screen.CONFIDENCE_DEV, appState)
            CoachCard(PersonohaIcon.MIC, "Speaking Clarity", "Warm up with the 60-second intro", Screen.COMMUNICATION_DEV, appState)
            CoachCard(PersonohaIcon.HEART, "Emotional Check-In", "Pause and name your current feeling", Screen.EMOTIONAL_AWARENESS, appState)
            CoachCard(PersonohaIcon.PALETTE, "Everyday Presence", "Refine your signature style palette", Screen.PERSONAL_STYLE, appState)

            Spacer(Modifier.height(16.dp))
            PersonohaPrimaryButton(
                text = "Chat with AI Mentor",
                trailingIcon = PersonohaIcon.MESSAGE,
                isMint = true,
                onClick = { showChatDialog = true }
            )
            Spacer(Modifier.height(20.dp))
        }
    }

    if (showChatDialog) {
        AlertDialog(
            onDismissRequest = { showChatDialog = false },
            containerColor = CardEmerald,
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PersonohaLineIcon(PersonohaIcon.SPARKLES, LightGold, size = 18.dp)
                    Spacer(Modifier.width(8.dp))
                    Text("AI Growth Coach", color = LightGold, style = MaterialTheme.typography.headlineSmall)
                }
            },
            text = {
                Column(modifier = Modifier.imePadding()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(CardEmeraldDeep)
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        appState.mentorMessages.takeLast(4).forEach { msg ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                contentAlignment = if (msg.isUser) Alignment.CenterEnd else Alignment.CenterStart
                            ) {
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (msg.isUser) DarkestEmerald else WarmIvory,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (msg.isUser) LightGold else CardEmerald)
                                        .padding(horizontal = 10.dp, vertical = 7.dp)
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    PersonohaTextField(
                        value = draftMessage,
                        onValueChange = { draftMessage = it },
                        label = "Ask your mentor",
                        placeholder = "Tip for confidence or speaking..."
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        appState.sendMentorMessage(draftMessage)
                        draftMessage = ""
                    }
                ) {
                    Text("Send", color = MintAccent, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showChatDialog = false }) {
                    Text("Close", color = SoftSage)
                }
            }
        )
    }
}

@Composable
private fun CoachCard(
    icon: PersonohaIcon,
    title: String,
    subtitle: String,
    target: Screen,
    appState: PersonohaAppState
) {
    PersonohaCard(
        onClick = { appState.navigate(target) },
        modifier = Modifier.padding(bottom = 10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconCircleBadge(icon = icon, size = 40.dp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
            }
            PersonohaLineIcon(PersonohaIcon.CHEVRON_RIGHT, LightGold, size = 16.dp)
        }
    }
}

// SCREEN 14 – CONFIDENCE DEVELOPMENT
@Composable
fun ConfidenceDevScreen(appState: PersonohaAppState) {
    val tips = listOf(
        Triple("Open Posture Reset", "Drop your shoulders back and relax your jaw for 20 seconds.", "+15 pts"),
        Triple("Own One Clear Win", "Recall one moment this week where you handled things gracefully.", "+15 pts"),
        Triple("Gentle Eye Contact", "Hold warm, relaxed eye contact as you finish a greeting.", "+20 pts")
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "A Confident Start",
                eyebrow = "Confidence Development",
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
            PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = GoldBorderStrong) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("CONFIDENCE LEVEL", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                        Text("${appState.todayConfidenceScore}% Grounded", style = MaterialTheme.typography.headlineMedium, color = LightGold)
                    }
                    IconCircleBadge(PersonohaIcon.CROWN, LightGold, GoldGlow, 46.dp)
                }
                Spacer(Modifier.height(10.dp))
                PersonohaProgressBar(appState.todayConfidenceScore / 100f, height = 9.dp)
                Spacer(Modifier.height(8.dp))
                Text("Real confidence is calm self-trust, not loud perfection.", style = MaterialTheme.typography.bodySmall, color = SoftSage)
            }

            Spacer(Modifier.height(18.dp))
            SectionHeader("Today's Confidence Practices")
            Spacer(Modifier.height(10.dp))

            tips.forEach { (title, body, pts) ->
                PersonohaCard(modifier = Modifier.padding(bottom = 10.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        IconCircleBadge(PersonohaIcon.STAR, size = 36.dp)
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                            Spacer(Modifier.height(3.dp))
                            Text(body, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                        PillTag(pts, LightGold)
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Track Confidence (+5%)",
                onClick = {
                    appState.todayConfidenceScore = (appState.todayConfidenceScore + 5).coerceAtMost(100)
                    appState.totalCredits += 15
                    appState.navigate(Screen.PERSONAL_DEV)
                }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 15 – PERSONAL DEVELOPMENT
@Composable
fun PersonalDevScreen(appState: PersonohaAppState) {
    val actions = listOf(
        Triple("a1", "Pause Before Replying", "Take one steady breath before answering in meetings."),
        Triple("a2", "Name Three Strengths", "Write three qualities you appreciate in yourself."),
        Triple("a3", "Tidy One Small Corner", "Clear visual clutter to create calm mental focus."),
        Triple("a4", "Kind Self-Talk Swap", "Replace one harsh thought with a gentle encouragement.")
    )
    val doneRatio = appState.devActionsCompleted.size.toFloat() / actions.size

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Build Confidence",
                eyebrow = "Personal Development",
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
            PersonohaCard(backgroundColor = CardEmeraldDeep) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Daily Action Progress", style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                    Text("${appState.devActionsCompleted.size} / ${actions.size}", style = MaterialTheme.typography.labelMedium, color = LightGold)
                }
                Spacer(Modifier.height(8.dp))
                PersonohaProgressBar(doneRatio, height = 8.dp)
            }

            Spacer(Modifier.height(18.dp))
            SectionHeader("Small Daily Actions")
            Spacer(Modifier.height(10.dp))

            actions.forEach { (id, title, subtitle) ->
                val done = appState.devActionsCompleted.contains(id)
                PersonohaCard(
                    onClick = { appState.toggleDevAction(id, 15) },
                    borderColor = if (done) MintAccent.copy(alpha = 0.55f) else GoldBorder,
                    modifier = Modifier.padding(bottom = 10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(if (done) MintAccent else Color.Transparent)
                                .border(1.5.dp, if (done) MintAccent else GoldBorderStrong, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            if (done) {
                                PersonohaLineIcon(PersonohaIcon.CHECK, DarkestEmerald, size = 14.dp, strokeWidthDp = 2.4.dp)
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                        PillTag(if (done) "Done" else "+15 pts", if (done) MintAccent else LightGold, if (done) MintGlow else GoldGlow)
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Next: Communicate Clearly",
                onClick = { appState.navigate(Screen.COMMUNICATION_DEV) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 16 – COMMUNICATION DEVELOPMENT
@Composable
fun CommunicationDevScreen(appState: PersonohaAppState) {
    val pillars = listOf(
        Triple(PersonohaIcon.WAVE, "Warm Vocal Clarity", "Enunciate sentence endings softly instead of trailing off."),
        Triple(PersonohaIcon.CLOCK, "Unrushed Pacing", "Add a gentle 1-second pause after your main idea."),
        Triple(PersonohaIcon.PROFILE, "Open Body Language", "Relax your hands at waist height and angle slightly forward."),
        Triple(PersonohaIcon.MESSAGE, "Simple Structure", "Lead with one clear sentence, then share a short example.")
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Communicate Clearly",
                eyebrow = "Communication Growth",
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
            PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = GoldBorderStrong) {
                Text("SPEAKING PRESENCE", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Your voice becomes magnetic when you feel unhurried and genuinely present.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmIvory
                )
            }

            Spacer(Modifier.height(18.dp))
            pillars.forEach { (icon, title, desc) ->
                PersonohaCard(modifier = Modifier.padding(bottom = 10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconCircleBadge(icon = icon, size = 42.dp)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                            Spacer(Modifier.height(2.dp))
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Practice Now (60-Sec Intro)",
                trailingIcon = PersonohaIcon.MIC,
                onClick = { appState.navigate(Screen.SPEAKING_PRACTICE) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 17 – SPEAKING PRACTICE
@Composable
fun SpeakingPracticeScreen(appState: PersonohaAppState) {
    var isRecording by remember { mutableStateOf(false) }
    var isPlaying by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(0) }
    var hasRecording by remember { mutableStateOf(appState.lastSpeakingRecorded) }

    LaunchedEffect(isRecording) {
        if (isRecording) {
            seconds = 0
            while (isRecording && seconds < 60) {
                delay(1000)
                seconds++
            }
            if (seconds >= 60) {
                isRecording = false
                hasRecording = true
                appState.lastSpeakingDurationSec = seconds
                appState.lastSpeakingRecorded = true
            }
        }
    }

    LaunchedEffect(isPlaying) {
        if (isPlaying) {
            delay(2500)
            isPlaying = false
        }
    }

    val formattedTime = "00:${seconds.toString().padStart(2, '0')}"

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "The 60-Second Intro",
                eyebrow = "Speaking Practice",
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
            PersonohaCard(backgroundColor = CardEmeraldDeep) {
                Text("SIMPLE SELF-INTRODUCTION PROMPT", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Spacer(Modifier.height(8.dp))
                Text(
                    "Share your name, what brings you energy lately, and one goal you're excited about this season.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmIvory
                )
            }

            Spacer(Modifier.height(28.dp))

            // Glowing recording medallion
            Surface(
                onClick = {
                    if (isRecording) {
                        isRecording = false
                        hasRecording = true
                        appState.lastSpeakingDurationSec = seconds.coerceAtLeast(12)
                        appState.lastSpeakingRecorded = true
                    } else {
                        isRecording = true
                        hasRecording = false
                    }
                },
                shape = CircleShape,
                color = if (isRecording) MintGlow else GoldGlow,
                border = BorderStroke(2.dp, if (isRecording) MintAccent else LightGold),
                modifier = Modifier.size(136.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    PersonohaLineIcon(
                        icon = if (isRecording) PersonohaIcon.STOP else PersonohaIcon.MIC,
                        color = if (isRecording) MintAccent else LightGold,
                        size = 42.dp
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = if (isRecording) "STOP" else "RECORD",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isRecording) MintAccent else LightGold
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
            Text(
                text = formattedTime,
                style = MaterialTheme.typography.displaySmall.copy(fontSize = 34.sp),
                color = WarmIvory
            )
            Text(
                text = when {
                    isRecording -> "Listening calmly… take your time"
                    hasRecording -> "Recording saved · ready for gentle feedback"
                    else -> "Tap the circle to begin your 60-second intro"
                },
                style = MaterialTheme.typography.bodySmall,
                color = SoftSage
            )

            Spacer(Modifier.height(20.dp))

            if (hasRecording && !isRecording) {
                PersonohaSecondaryButton(
                    text = if (isPlaying) "Playing Back..." else "Playback Recording",
                    leadingIcon = PersonohaIcon.PLAY,
                    onClick = { isPlaying = true }
                )
                Spacer(Modifier.height(12.dp))
            }

            PersonohaPrimaryButton(
                text = "View Speaking Feedback",
                onClick = {
                    if (!hasRecording) {
                        appState.lastSpeakingDurationSec = 44
                        appState.lastSpeakingRecorded = true
                    }
                    appState.totalCredits += 30
                    appState.navigate(Screen.PRACTICE_FEEDBACK)
                }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 18 – PRACTICE FEEDBACK
@Composable
fun PracticeFeedbackScreen(appState: PersonohaAppState) {
    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Your Speaking Feedback",
                eyebrow = "Warm Analysis",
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
            PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = GoldBorderStrong) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("SESSION SUMMARY", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                        Text("${appState.lastSpeakingDurationSec}s Intro Completed", style = MaterialTheme.typography.titleLarge, color = WarmIvory)
                    }
                    PillTag("+30 pts", LightGold)
                }
                Spacer(Modifier.height(8.dp))
                Text("Warm, grounded delivery with reassuring pacing.", style = MaterialTheme.typography.bodyMedium, color = SoftSage)
            }

            Spacer(Modifier.height(14.dp))
            FeedbackMetricCard("Speech Clarity", "88% · Clear & Warm", 0.88f, "Your opening sentence was crisp and easy to follow.")
            FeedbackMetricCard("Speaking Pace", "128 wpm · Balanced", 0.82f, "A lovely calm tempo—natural pauses gave your ideas room.")
            FeedbackMetricCard("Filler Words", "Only 2 ('um', 'like')", 0.78f, "Try replacing brief fillers with a silent half-second breath.")

            Spacer(Modifier.height(10.dp))
            PersonohaCard {
                Text("GENTLE SUGGESTION", style = MaterialTheme.typography.labelSmall, color = LightGold)
                Spacer(Modifier.height(6.dp))
                Text("End your introduction with a warm invitation like “I’d love to hear what you’re working on too.”", style = MaterialTheme.typography.bodyMedium, color = WarmIvory)
            }

            Spacer(Modifier.height(18.dp))
            PersonohaPrimaryButton(
                text = "Practice Again",
                trailingIcon = PersonohaIcon.MIC,
                onClick = { appState.popBack() }
            )
            Spacer(Modifier.height(10.dp))
            PersonohaSecondaryButton(
                text = "Return to Growth Plan",
                onClick = { appState.navigateTab(Screen.GROWTH_PLAN) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun FeedbackMetricCard(title: String, value: String, progress: Float, note: String) {
    PersonohaCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
            Text(value, style = MaterialTheme.typography.labelMedium, color = LightGold)
        }
        Spacer(Modifier.height(8.dp))
        PersonohaProgressBar(progress = progress, height = 7.dp)
        Spacer(Modifier.height(8.dp))
        Text(note, style = MaterialTheme.typography.bodySmall, color = SoftSage)
    }
}
