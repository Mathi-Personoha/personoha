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
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.personoha.ui.components.EmotionCalendar
import com.example.personoha.ui.components.EmotionPopup
import com.example.personoha.ui.components.EmotionSelection
import com.example.personoha.ui.components.IconCircleBadge
import com.example.personoha.ui.components.MoodSummaryCard
import com.example.personoha.ui.components.PersonohaBottomNav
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
import com.example.personoha.ui.navigation.EmotionType
import com.example.personoha.ui.navigation.PersonohaAppState
import com.example.personoha.ui.navigation.Screen
import com.example.personoha.ui.navigation.formatReadableDate
import java.util.Calendar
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
import com.example.personoha.ui.theme.TrackEmerald
import com.example.personoha.ui.theme.WarmIvory

// SCREEN 21 – EMOTIONAL AWARENESS
@Composable
fun EmotionalAwarenessScreen(appState: PersonohaAppState) {
    val cards = listOf(
        Triple("Calm & Grounded", "Notice what brings quiet ease into your day.", EmotionType.CALM),
        Triple("Restless or Anxious", "Gentle breath slows the swirl of future worries.", EmotionType.ANXIOUS),
        Triple("Energized & Joyful", "Savor good moments so your mind remembers them.", EmotionType.EXCITED)
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Make Room for Feelings",
                eyebrow = "Emotional Awareness",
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
            PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = MintAccent.copy(alpha = 0.4f)) {
                Text("SUPPORTIVE AI GUIDANCE", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Emotions are quiet messengers, not verdicts. Naming a feeling softens its weight immediately.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmIvory
                )
            }

            Spacer(Modifier.height(18.dp))
            SectionHeader("Emotion Recognition")
            Spacer(Modifier.height(10.dp))

            cards.forEach { (title, desc, emotion) ->
                PersonohaCard(modifier = Modifier.padding(bottom = 10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(emotion.color.copy(alpha = 0.22f))
                                .border(1.dp, emotion.color.copy(alpha = 0.6f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(emotion.emoji, color = emotion.color, fontSize = 19.sp)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Explore My Emotions",
                onClick = { appState.navigate(Screen.MOOD_CHECK_IN) }
            )
            Spacer(Modifier.height(10.dp))
            PersonohaSecondaryButton(
                text = "Open My Inner Diary",
                leadingIcon = PersonohaIcon.JOURNAL,
                onClick = { appState.navigateTab(Screen.INNER_DIARY) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 22 – MOOD CHECK-IN
@Composable
fun MoodCheckInScreen(appState: PersonohaAppState) {
    var selectedEmotion by remember { mutableStateOf(appState.lastMoodEmotion) }
    var intensity by remember { mutableFloatStateOf(appState.lastMoodIntensity.toFloat()) }
    var note by remember { mutableStateOf("") }

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "How Are You Feeling?",
                eyebrow = "Mood Check-In",
                onBack = { appState.popBack() },
                credits = appState.totalCredits
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                "Tap the emotion that feels truest right now.",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage
            )
            Spacer(Modifier.height(16.dp))

            EmotionType.entries.chunked(4).forEach { rowEmotions ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    rowEmotions.forEach { emotion ->
                        val active = selectedEmotion == emotion
                        Surface(
                            onClick = { selectedEmotion = emotion },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(18.dp),
                            color = if (active) emotion.color.copy(alpha = 0.25f) else CardEmerald,
                            border = BorderStroke(if (active) 1.6.dp else 1.dp, if (active) emotion.color else GoldBorder)
                        ) {
                            Column(
                                modifier = Modifier.padding(vertical = 14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(emotion.emoji, fontSize = 24.sp)
                                Spacer(Modifier.height(6.dp))
                                Text(emotion.label, style = MaterialTheme.typography.labelSmall, color = WarmIvory)
                            }
                        }
                    }
                    if (rowEmotions.size < 4) {
                        repeat(4 - rowEmotions.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            PersonohaCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Mood Intensity", style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                    PillTag("${intensity.toInt()} / 5", selectedEmotion.color, selectedEmotion.color.copy(alpha = 0.16f))
                }
                Spacer(Modifier.height(8.dp))
                Slider(
                    value = intensity,
                    onValueChange = { intensity = it },
                    valueRange = 1f..5f,
                    steps = 3,
                    colors = SliderDefaults.colors(
                        thumbColor = LightGold,
                        activeTrackColor = selectedEmotion.color,
                        inactiveTrackColor = TrackEmerald
                    )
                )
                Spacer(Modifier.height(8.dp))
                PersonohaTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = "Optional Short Note",
                    placeholder = "What gently shaped your mood today?",
                    singleLine = false,
                    minLines = 3
                )
            }

            Spacer(Modifier.height(20.dp))
            PersonohaPrimaryButton(
                text = "Save Mood (+15 pts)",
                onClick = {
                    appState.saveMoodCheckIn(selectedEmotion, intensity.toInt(), note)
                    appState.navigateTab(Screen.INNER_DIARY)
                }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 23 – MY INNER DIARY (WITH INTEGRATED EMOTION CALENDAR)
@Composable
fun InnerDiaryScreen(appState: PersonohaAppState) {
    var entryText by remember { mutableStateOf("") }
    var chosenEmotion by remember { mutableStateOf<EmotionType?>(EmotionType.CALM) }
    var savedBanner by remember { mutableStateOf(false) }

    val initialCal = remember { Calendar.getInstance() }
    var displayedYear by remember { mutableIntStateOf(initialCal.get(Calendar.YEAR)) }
    var displayedMonth by remember { mutableIntStateOf(initialCal.get(Calendar.MONTH)) }

    val selectedRecord = appState.emotionRecords[appState.selectedDateKey]
    var moodSelectorEmotion by remember(appState.selectedDateKey, selectedRecord) {
        mutableStateOf(selectedRecord?.emotion ?: EmotionType.CALM)
    }
    var moodReflection by remember(appState.selectedDateKey, selectedRecord) {
        mutableStateOf(selectedRecord?.reflection ?: "")
    }
    var isEditingSelectedDate by remember(appState.selectedDateKey) {
        mutableStateOf(selectedRecord == null)
    }
    var popupEmotion by remember { mutableStateOf<EmotionType?>(null) }

    EmotionPopup(
        emotion = popupEmotion,
        dateKey = appState.selectedDateKey,
        onDismiss = { popupEmotion = null }
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "A Moment to Reflect",
                eyebrow = "My Inner Diary · Private",
                credits = appState.totalCredits
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .verticalScroll(rememberScrollState())
        ) {
            // Private badge
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardEmeraldDeep)
                    .border(1.dp, MintAccent.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
                    .padding(horizontal = 12.dp, vertical = 9.dp)
            ) {
                PersonohaLineIcon(PersonohaIcon.LOCK, MintAccent, size = 16.dp)
                Spacer(Modifier.width(8.dp))
                Text(
                    "Your private, judgment-free reflection space.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftSage,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    "Check-In",
                    style = MaterialTheme.typography.labelSmall,
                    color = LightGold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { appState.navigate(Screen.MOOD_CHECK_IN) }
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }

            Spacer(Modifier.height(14.dp))

            PersonohaCard(borderColor = GoldBorderStrong) {
                Text("PROMPT · WHAT HAPPENED TODAY?", style = MaterialTheme.typography.labelSmall, color = LightGold)
                Spacer(Modifier.height(8.dp))
                PersonohaTextField(
                    value = entryText,
                    onValueChange = {
                        entryText = it
                        savedBanner = false
                    },
                    label = "Write freely",
                    placeholder = "Today I felt proud when... or I noticed...",
                    singleLine = false,
                    minLines = 4
                )
                Spacer(Modifier.height(10.dp))
                Text("Tag a feeling (optional)", style = MaterialTheme.typography.labelSmall, color = SoftSage)
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    EmotionType.entries.take(4).forEach { em ->
                        val active = chosenEmotion == em
                        Text(
                            text = em.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (active) DarkestEmerald else WarmIvory,
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(if (active) em.color else CardEmeraldDeep)
                                .border(1.dp, if (active) em.color else GoldBorder, RoundedCornerShape(50))
                                .clickable { chosenEmotion = if (active) null else em }
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
                Spacer(Modifier.height(14.dp))
                PersonohaPrimaryButton(
                    text = if (savedBanner) "Saved to My Inner Diary (+25 pts)" else "Save My Diary",
                    trailingIcon = PersonohaIcon.CHECK,
                    onClick = {
                        if (entryText.isNotBlank()) {
                            appState.saveDiaryEntry(entryText, chosenEmotion)
                            entryText = ""
                            savedBanner = true
                        }
                    }
                )
            }

            Spacer(Modifier.height(16.dp))

            // INTEGRATED EMOTION CALENDAR
            EmotionCalendar(
                displayedYear = displayedYear,
                displayedMonthZeroBased = displayedMonth,
                emotionRecords = appState.emotionRecords,
                selectedDateKey = appState.selectedDateKey,
                onPreviousMonth = {
                    if (displayedMonth == 0) {
                        displayedMonth = 11
                        displayedYear -= 1
                    } else {
                        displayedMonth -= 1
                    }
                },
                onNextMonth = {
                    if (displayedMonth == 11) {
                        displayedMonth = 0
                        displayedYear += 1
                    } else {
                        displayedMonth += 1
                    }
                },
                onSelectDate = { dateKey ->
                    appState.selectedDateKey = dateKey
                }
            )

            Spacer(Modifier.height(14.dp))

            // SELECTED DATE DETAILS & EDIT / SAVE MOOD
            if (selectedRecord != null && !isEditingSelectedDate) {
                PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = selectedRecord.emotion.color.copy(alpha = 0.65f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(selectedRecord.emotion.emoji, fontSize = 32.sp)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text(formatReadableDate(selectedRecord.dateKey), style = MaterialTheme.typography.labelSmall, color = SoftSage)
                                Text(selectedRecord.emotion.label, style = MaterialTheme.typography.titleMedium, color = LightGold)
                            }
                        }
                        TextButton(onClick = { isEditingSelectedDate = true }) {
                            Text("Edit Mood", color = MintAccent, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = selectedRecord.reflection.ifBlank { "No diary reflection added for this day." },
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmIvory
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Reflection: Naming your ${selectedRecord.emotion.label.lowercase()} state builds emotional clarity.",
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftSage
                    )
                }
                Spacer(Modifier.height(14.dp))
            } else {
                EmotionSelection(
                    selectedEmotion = moodSelectorEmotion,
                    reflectionText = moodReflection,
                    dateLabel = formatReadableDate(appState.selectedDateKey),
                    onSelectEmotion = { moodSelectorEmotion = it },
                    onReflectionChange = { moodReflection = it },
                    onSaveMood = {
                        appState.saveEmotionForDate(
                            dateKey = appState.selectedDateKey,
                            emotion = moodSelectorEmotion,
                            reflection = moodReflection,
                            intensity = 4,
                            awardCredit = true
                        )
                        isEditingSelectedDate = false
                        popupEmotion = moodSelectorEmotion
                    },
                    isEditingExisting = selectedRecord != null
                )
                Spacer(Modifier.height(14.dp))
            }

            // YOUR EMOTIONAL JOURNEY SUMMARY
            MoodSummaryCard(emotionRecords = appState.emotionRecords)

            Spacer(Modifier.height(16.dp))
            SectionHeader("Recent Reflections", "Emotions") { appState.navigate(Screen.EMOTIONAL_AWARENESS) }
            Spacer(Modifier.height(10.dp))

            appState.diaryEntries.take(3).forEach { entry ->
                PersonohaCard(backgroundColor = CardEmeraldDeep, modifier = Modifier.padding(bottom = 10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(entry.dateLabel, style = MaterialTheme.typography.labelSmall, color = MutedSage)
                        entry.emotion?.let {
                            PillTag(it.label, it.color, it.color.copy(alpha = 0.16f))
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(entry.text, style = MaterialTheme.typography.bodyMedium, color = WarmIvory)
                    Spacer(Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(CardEmerald)
                            .padding(8.dp)
                    ) {
                        PersonohaLineIcon(PersonohaIcon.SPARKLES, MintAccent, size = 14.dp)
                        Spacer(Modifier.width(6.dp))
                        Text(entry.aiNote, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

// SCREEN 24 – DAILY HABITS
@Composable
fun DailyHabitsScreen(appState: PersonohaAppState) {
    var showAddDialog by remember { mutableStateOf(false) }
    var newTitle by remember { mutableStateOf("") }
    var newSubtitle by remember { mutableStateOf("") }

    val completed = appState.completedHabitsCount
    val total = appState.habits.size.coerceAtLeast(1)

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Small Daily Habits",
                eyebrow = "Consistent Growth",
                onBack = if (appState.canGoBack) ({ appState.popBack() }) else null,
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
                        Text("TODAY'S HABITS", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                        Text("$completed of $total completed", style = MaterialTheme.typography.titleLarge, color = WarmIvory)
                    }
                    PillTag("${appState.totalCredits} pts", LightGold)
                }
                Spacer(Modifier.height(10.dp))
                PersonohaProgressBar(completed.toFloat() / total, height = 9.dp)
            }

            Spacer(Modifier.height(16.dp))
            appState.habits.forEach { habit ->
                PersonohaCard(
                    onClick = {
                        appState.selectedHabitId = habit.id
                        appState.navigate(Screen.HABIT_DETAIL)
                    },
                    borderColor = if (habit.completedToday) MintAccent.copy(alpha = 0.5f) else GoldBorder,
                    modifier = Modifier.padding(bottom = 10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(if (habit.completedToday) MintAccent else Color.Transparent)
                                .border(1.5.dp, if (habit.completedToday) MintAccent else GoldBorderStrong, CircleShape)
                                .clickable { appState.toggleHabit(habit.id) },
                            contentAlignment = Alignment.Center
                        ) {
                            if (habit.completedToday) {
                                PersonohaLineIcon(PersonohaIcon.CHECK, DarkestEmerald, size = 14.dp, strokeWidthDp = 2.4.dp)
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(habit.title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                            Text("${habit.category} · ${habit.streak}-day streak", style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                        PillTag("+${habit.credits}", if (habit.completedToday) MintAccent else LightGold, if (habit.completedToday) MintGlow else GoldGlow)
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
            PersonohaPrimaryButton(
                text = "Add New Habit",
                trailingIcon = PersonohaIcon.PLUS,
                onClick = { showAddDialog = true }
            )
            Spacer(Modifier.height(20.dp))
        }
    }

    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            containerColor = CardEmerald,
            title = { Text("New Daily Habit", color = LightGold, style = MaterialTheme.typography.headlineSmall) },
            text = {
                Column {
                    PersonohaTextField(newTitle, { newTitle = it }, "Habit Name", "e.g., 5-min evening stretch")
                    Spacer(Modifier.height(10.dp))
                    PersonohaTextField(newSubtitle, { newSubtitle = it }, "Short Note", "Why it matters to you")
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        appState.addHabit(newTitle, newSubtitle, "Growth", 20)
                        newTitle = ""
                        newSubtitle = ""
                        showAddDialog = false
                    }
                ) {
                    Text("Add", color = LightGold, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel", color = SoftSage)
                }
            }
        )
    }
}
