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
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.personoha.ui.components.CreditsBadge
import com.example.personoha.ui.components.EmotionTrendGraph
import com.example.personoha.ui.components.IconCircleBadge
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
import com.example.personoha.ui.navigation.PersonohaAppState
import com.example.personoha.ui.navigation.Screen
import com.example.personoha.ui.theme.CardEmerald
import com.example.personoha.ui.theme.CardEmeraldDeep
import com.example.personoha.ui.theme.DarkestEmerald
import com.example.personoha.ui.theme.GoldBorder
import com.example.personoha.ui.theme.GoldBorderStrong
import com.example.personoha.ui.theme.GoldGlow
import com.example.personoha.ui.theme.LightGold
import com.example.personoha.ui.theme.LuxuryGold
import com.example.personoha.ui.theme.MintAccent
import com.example.personoha.ui.theme.MintGlow
import com.example.personoha.ui.theme.MutedSage
import com.example.personoha.ui.theme.SoftRose
import com.example.personoha.ui.theme.SoftRoseBg
import com.example.personoha.ui.theme.SoftSage
import com.example.personoha.ui.theme.TrackEmerald
import com.example.personoha.ui.theme.WarmIvory

// SCREEN 25 – HABIT DETAIL
@Composable
fun HabitDetailScreen(appState: PersonohaAppState) {
    val habit = appState.selectedHabit()

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Find Your Signature Habit",
                eyebrow = habit.category,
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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconCircleBadge(PersonohaIcon.FLAME, LightGold, GoldGlow, 48.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(habit.title, style = MaterialTheme.typography.titleLarge, color = WarmIvory)
                        Text(habit.subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                    }
                }
                Spacer(Modifier.height(14.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatMiniBox("${habit.streak} days", "Streak", Modifier.weight(1f))
                    StatMiniBox("+${habit.credits} pts", "Reward", Modifier.weight(1f))
                    StatMiniBox(if (habit.completedToday) "Done" else "Pending", "Today", Modifier.weight(1f))
                }
            }

            Spacer(Modifier.height(16.dp))
            PersonohaCard {
                Text("DECEMBER CONSISTENCY CALENDAR", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Spacer(Modifier.height(10.dp))
                for (week in 0 until 5) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        for (dow in 0 until 7) {
                            val day = week * 7 + dow + 1
                            if (day > 29) {
                                Spacer(Modifier.size(34.dp))
                            } else {
                                val done = habit.completedDays.contains(day)
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(if (done) MintAccent.copy(alpha = 0.25f) else CardEmeraldDeep)
                                        .border(1.dp, if (done) MintAccent else TrackEmerald, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("$day", style = MaterialTheme.typography.labelSmall, color = if (done) MintAccent else MutedSage)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(18.dp))
            PersonohaPrimaryButton(
                text = if (habit.completedToday) "Completed Today (Undo)" else "Mark as Complete (+${habit.credits} pts)",
                trailingIcon = PersonohaIcon.CHECK,
                isMint = !habit.completedToday,
                onClick = { appState.toggleHabit(habit.id) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun StatMiniBox(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(CardEmerald)
            .border(1.dp, GoldBorder, RoundedCornerShape(14.dp))
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, style = MaterialTheme.typography.titleMedium, color = LightGold)
        Text(label, style = MaterialTheme.typography.labelSmall, color = SoftSage)
    }
}

// SCREEN 26 – PROGRESS DASHBOARD (WITH INTEGRATED EMOTION GRAPH)
@Composable
fun ProgressDashboardScreen(appState: PersonohaAppState) {
    val weekBars = listOf(0.65f, 0.80f, 0.55f, 0.90f, 0.72f, 0.88f, 0.78f)
    val weekLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    val moodPoints = listOf(0.56f, 0.64f, 0.60f, 0.74f, 0.78f, 0.84f, appState.lastMoodEmotion.score)

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Your Everyday Growth",
                eyebrow = "Progress Dashboard",
                credits = appState.totalCredits
            )
        },
        bottomBar = {
            PersonohaBottomNav(
                activeScreen = Screen.PROGRESS_DASHBOARD,
                onNavigateTab = { appState.navigateTab(it) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatMiniBox("${appState.totalCredits}", "Credits Pts", Modifier.weight(1f))
                StatMiniBox("28", "Tasks Done", Modifier.weight(1f))
                StatMiniBox("8 days", "Best Streak", Modifier.weight(1f))
            }

            Spacer(Modifier.height(14.dp))

            // INTEGRATED EMOTION GRAPH
            EmotionTrendGraph(values = moodPoints, labels = weekLabels)

            Spacer(Modifier.height(14.dp))

            // Weekly habit consistency bars
            PersonohaCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("WEEKLY PROGRESS", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                        Text("Habit Consistency", style = MaterialTheme.typography.titleMedium, color = WarmIvory)
                    }
                    PillTag("81% avg", LightGold)
                }
                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    weekBars.forEachIndexed { idx, frac ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .width(24.dp)
                                    .height((frac * 86).dp)
                                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                    .background(if (idx == 3 || idx == 5) LightGold else MintAccent.copy(alpha = 0.72f))
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(weekLabels[idx], style = MaterialTheme.typography.labelSmall, color = MutedSage)
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaCard(onClick = { appState.navigate(Screen.PERSONALITY_RESULTS) }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconCircleBadge(PersonohaIcon.COMPASS, size = 42.dp)
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Personality Overview", style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                        Text("The Warm Strategist · Confidence +12% this month", style = MaterialTheme.typography.bodySmall, color = SoftSage)
                    }
                    PersonohaLineIcon(PersonohaIcon.CHEVRON_RIGHT, LightGold, size = 16.dp)
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Celebrate Milestones",
                trailingIcon = PersonohaIcon.TROPHY,
                onClick = { appState.navigate(Screen.MILESTONES) }
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

// SCREEN 27 – MILESTONES
@Composable
fun MilestonesScreen(appState: PersonohaAppState) {
    val badges = listOf(
        Triple("First Reflection", "Completed your first Inner Diary entry", Pair(true, "+40 pts")),
        Triple("Steady Seven", "Maintained a 7-day daily habit streak", Pair(true, "+75 pts")),
        Triple("Clear Voice", "Finished a 60-Second Intro session", Pair(true, "+50 pts")),
        Triple("Poised Presence", "Earn 500 total Personoha credits", Pair(appState.totalCredits >= 500, "240 / 500"))
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Celebrate Your Growth",
                eyebrow = "Milestones & Rewards",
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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconCircleBadge(PersonohaIcon.TROPHY, LightGold, GoldGlow, 52.dp)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("NEXT MILESTONE", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                        Text("Poised Presence Badge", style = MaterialTheme.typography.titleLarge, color = LightGold)
                        Text("${(500 - appState.totalCredits).coerceAtLeast(0)} pts remaining", style = MaterialTheme.typography.bodySmall, color = SoftSage)
                    }
                }
                Spacer(Modifier.height(12.dp))
                PersonohaProgressBar((appState.totalCredits / 500f).coerceIn(0f, 1f), height = 9.dp)
            }

            Spacer(Modifier.height(18.dp))
            SectionHeader("Achievements")
            Spacer(Modifier.height(10.dp))

            badges.forEach { (title, desc, meta) ->
                val (unlocked, reward) = meta
                PersonohaCard(
                    borderColor = if (unlocked) LightGold.copy(alpha = 0.65f) else GoldBorder,
                    modifier = Modifier.padding(bottom = 10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconCircleBadge(
                            icon = if (unlocked) PersonohaIcon.STAR else PersonohaIcon.LOCK,
                            tint = if (unlocked) LightGold else MutedSage,
                            bgColor = if (unlocked) GoldGlow else CardEmeraldDeep,
                            size = 44.dp
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                        PillTag(reward, if (unlocked) MintAccent else MutedSage, if (unlocked) MintGlow else CardEmeraldDeep)
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 28 – PROFILE
@Composable
fun ProfileScreen(appState: PersonohaAppState) {
    var showEditDialog by remember { mutableStateOf(false) }
    var editName by remember { mutableStateOf(appState.userName) }
    var editBio by remember { mutableStateOf(appState.userBio) }

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Profile",
                eyebrow = "Personal Space",
                credits = appState.totalCredits
            )
        },
        bottomBar = {
            PersonohaBottomNav(
                activeScreen = Screen.PROFILE,
                onNavigateTab = { appState.navigateTab(it) }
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
            Box(
                modifier = Modifier
                    .size(92.dp)
                    .clip(CircleShape)
                    .background(CardEmeraldDeep)
                    .border(2.dp, LuxuryGold, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = appState.userName.take(1).uppercase(),
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 40.sp),
                    color = LightGold
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(appState.userName, style = MaterialTheme.typography.headlineMedium, color = WarmIvory)
            Text(appState.userEmail, style = MaterialTheme.typography.bodySmall, color = SoftSage)
            Spacer(Modifier.height(8.dp))
            Text(appState.userBio, style = MaterialTheme.typography.bodyMedium, color = SoftSage, textAlign = TextAlign.Center)
            Spacer(Modifier.height(14.dp))
            CreditsBadge(credits = appState.totalCredits) { appState.navigate(Screen.MILESTONES) }

            Spacer(Modifier.height(18.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatMiniBox("28", "Tasks Done", Modifier.weight(1f))
                StatMiniBox("${appState.diaryEntries.size}", "Diary Notes", Modifier.weight(1f))
                StatMiniBox("8d", "Streak", Modifier.weight(1f))
            }

            Spacer(Modifier.height(16.dp))
            PersonohaSecondaryButton(
                text = "Edit Profile",
                leadingIcon = PersonohaIcon.EDIT,
                onClick = {
                    editName = appState.userName
                    editBio = appState.userBio
                    showEditDialog = true
                }
            )

            Spacer(Modifier.height(16.dp))
            ProfileNavRow(PersonohaIcon.COMPASS, "Personality Overview", "The Warm Strategist") { appState.navigate(Screen.PERSONALITY_RESULTS) }
            ProfileNavRow(PersonohaIcon.TROPHY, "Milestones & Badges", "View rewards") { appState.navigate(Screen.MILESTONES) }
            ProfileNavRow(PersonohaIcon.SETTINGS, "Settings", "Reminders & preferences") { appState.navigate(Screen.SETTINGS) }
            ProfileNavRow(PersonohaIcon.SHIELD, "Privacy and Data", "Diary lock & controls") { appState.navigate(Screen.PRIVACY_AND_DATA) }
            Spacer(Modifier.height(18.dp))
        }
    }

    if (showEditDialog) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            containerColor = CardEmerald,
            title = { Text("Edit Profile", color = LightGold, style = MaterialTheme.typography.headlineSmall) },
            text = {
                Column {
                    PersonohaTextField(editName, { editName = it }, "First Name", "Maya")
                    Spacer(Modifier.height(10.dp))
                    PersonohaTextField(editBio, { editBio = it }, "Growth Bio", "Your personal intention", singleLine = false, minLines = 3)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (editName.isNotBlank()) appState.userName = editName.trim()
                        if (editBio.isNotBlank()) appState.userBio = editBio.trim()
                        showEditDialog = false
                    }
                ) {
                    Text("Save", color = LightGold, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Cancel", color = SoftSage)
                }
            }
        )
    }
}

@Composable
private fun ProfileNavRow(icon: PersonohaIcon, title: String, subtitle: String, onClick: () -> Unit) {
    PersonohaCard(onClick = onClick, modifier = Modifier.padding(bottom = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconCircleBadge(icon, size = 38.dp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
            }
            PersonohaLineIcon(PersonohaIcon.CHEVRON_RIGHT, LightGold, size = 16.dp)
        }
    }
}

// SCREEN 29 – SETTINGS
@Composable
fun SettingsScreen(appState: PersonohaAppState) {
    var showHelpDialog by remember { mutableStateOf(false) }

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Settings",
                eyebrow = "Preferences",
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
            SectionHeader("Account & Reminders")
            Spacer(Modifier.height(10.dp))
            SettingsToggleRow(PersonohaIcon.BELL, "Push Notifications", "Gentle growth nudges", appState.notificationsEnabled) {
                appState.notificationsEnabled = it
            }
            SettingsToggleRow(PersonohaIcon.CLOCK, "Daily Reminder", "Scheduled for ${appState.reminderTime}", appState.dailyReminderEnabled) {
                appState.dailyReminderEnabled = it
            }
            SettingsToggleRow(PersonohaIcon.SPARKLES, "Royal Gold Glow", "Subtle ambient highlights", appState.royalGlowEnabled) {
                appState.royalGlowEnabled = it
            }

            Spacer(Modifier.height(14.dp))
            SectionHeader("Security & Support")
            Spacer(Modifier.height(10.dp))
            ProfileNavRow(PersonohaIcon.LOCK, "Password Management", "Change or secure login") {
                appState.navigate(Screen.PRIVACY_AND_DATA)
            }
            ProfileNavRow(PersonohaIcon.SHIELD, "Privacy and Data", "Diary lock & AI preferences") {
                appState.navigate(Screen.PRIVACY_AND_DATA)
            }
            ProfileNavRow(PersonohaIcon.INFO, "Help & Support", "Tips & contact team") {
                showHelpDialog = true
            }

            Spacer(Modifier.height(14.dp))
            Surface(
                onClick = { appState.resetTo(Screen.SIGN_IN) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = SoftRoseBg,
                border = BorderStroke(1.dp, SoftRose.copy(alpha = 0.55f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PersonohaLineIcon(PersonohaIcon.LOGOUT, SoftRose, size = 18.dp)
                    Spacer(Modifier.width(8.dp))
                    Text("Log Out", style = MaterialTheme.typography.labelLarge, color = SoftRose)
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            containerColor = CardEmerald,
            title = { Text("Help & Support", color = LightGold, style = MaterialTheme.typography.headlineSmall) },
            text = {
                Text(
                    "Need a hand? Reach the Personoha care team anytime at support@personoha.app.",
                    color = SoftSage,
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(onClick = { showHelpDialog = false }) {
                    Text("Close", color = LightGold, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
private fun SettingsToggleRow(
    icon: PersonohaIcon,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    PersonohaCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconCircleBadge(icon, size = 38.dp)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = DarkestEmerald,
                    checkedTrackColor = LightGold,
                    uncheckedThumbColor = SoftSage,
                    uncheckedTrackColor = TrackEmerald
                )
            )
        }
    }
}

// SCREEN 30 – PRIVACY AND DATA
@Composable
fun PrivacyAndDataScreen(appState: PersonohaAppState) {
    var showDeleteConfirm by remember { mutableStateOf(false) }
    var showExportNotice by remember { mutableStateOf(false) }

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Privacy and Data",
                eyebrow = "Your Control",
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
            PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = MintAccent.copy(alpha = 0.45f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PersonohaLineIcon(PersonohaIcon.SHIELD, MintAccent, size = 22.dp)
                    Spacer(Modifier.width(10.dp))
                    Text("Privacy-First Promise", style = MaterialTheme.typography.titleMedium, color = WarmIvory)
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    "Your Inner Diary is strictly yours. Personoha never sells personal reflections or shares your entries.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftSage
                )
            }

            Spacer(Modifier.height(16.dp))
            SettingsToggleRow(PersonohaIcon.LOCK, "Private Diary Lock", "Require device unlock for Inner Diary", appState.diaryLockEnabled) {
                appState.diaryLockEnabled = it
            }
            SettingsToggleRow(PersonohaIcon.SPARKLES, "AI Personalization", "Tailor coaching prompts gently", appState.aiPersonalizationEnabled) {
                appState.aiPersonalizationEnabled = it
            }
            SettingsToggleRow(PersonohaIcon.INFO, "Anonymous Insights", "Share non-identifying usage stats", appState.analyticsSharingEnabled) {
                appState.analyticsSharingEnabled = it
            }

            Spacer(Modifier.height(10.dp))
            PersonohaSecondaryButton(
                text = "Export My Data Summary",
                onClick = { showExportNotice = true }
            )

            Spacer(Modifier.height(16.dp))
            Surface(
                onClick = { showDeleteConfirm = true },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = SoftRoseBg,
                border = BorderStroke(1.dp, SoftRose.copy(alpha = 0.65f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PersonohaLineIcon(PersonohaIcon.TRASH, SoftRose, size = 18.dp)
                    Spacer(Modifier.width(8.dp))
                    Text("Delete Account", style = MaterialTheme.typography.labelLarge, color = SoftRose)
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    if (showExportNotice) {
        AlertDialog(
            onDismissRequest = { showExportNotice = false },
            containerColor = CardEmerald,
            title = { Text("Export Prepared", color = LightGold, style = MaterialTheme.typography.headlineSmall) },
            text = {
                Text(
                    "Your habits, milestones, and Inner Diary summary are ready for encrypted download.",
                    color = SoftSage,
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(onClick = { showExportNotice = false }) {
                    Text("Done", color = LightGold, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            containerColor = CardEmerald,
            title = { Text("Delete Account?", color = SoftRose, style = MaterialTheme.typography.headlineSmall) },
            text = {
                Text(
                    "This permanently removes your profile, habits, Emotion Calendar, and Inner Diary entries. This action cannot be undone.",
                    color = SoftSage,
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        appState.resetTo(Screen.WELCOME)
                    }
                ) {
                    Text("Delete", color = SoftRose, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text("Keep Account", color = LightGold)
                }
            }
        )
    }
}
