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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.personoha.ui.components.GoldDivider
import com.example.personoha.ui.components.GrowthPlanIllustration
import com.example.personoha.ui.components.IconCircleBadge
import com.example.personoha.ui.components.MountainSunsetIllustration
import com.example.personoha.ui.components.PersonohaBackground
import com.example.personoha.ui.components.PersonohaBrandMark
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
import com.example.personoha.ui.theme.SoftGold
import com.example.personoha.ui.theme.SoftSage
import com.example.personoha.ui.theme.WarmIvory

// SCREEN 01 – WELCOME SCREEN
@Composable
fun WelcomeOnboardingScreen(appState: PersonohaAppState) {
    PersonohaBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PersonohaLineIcon(PersonohaIcon.CROWN, LightGold, size = 18.dp)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "PERSONOHA",
                        style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 2.sp),
                        color = LightGold
                    )
                }
                Text(
                    text = "Sign In",
                    style = MaterialTheme.typography.labelLarge,
                    color = LightGold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .clickable { appState.navigate(Screen.SIGN_IN) }
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Spacer(Modifier.height(18.dp))
            PersonohaBrandMark(size = 70.dp, showWordmark = true)
            Spacer(Modifier.height(18.dp))

            // Hero mountain sunset illustration with peaceful seated figure
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .border(1.dp, GoldBorderStrong, RoundedCornerShape(24.dp))
            ) {
                MountainSunsetIllustration(modifier = Modifier.fillMaxSize())
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .height(54.dp)
                        .background(
                            Brush.verticalGradient(listOf(Color.Transparent, DarkestEmerald.copy(alpha = 0.85f)))
                        )
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 12.dp)
                ) {
                    PillTag(
                        text = "Calm · Confident · Authentic",
                        color = SoftGold,
                        bgColor = DarkestEmerald.copy(alpha = 0.78f)
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            // Quick highlight pills strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HighlightChip(
                    icon = PersonohaIcon.SHIELD,
                    label = "100% Private",
                    modifier = Modifier.weight(1f)
                )
                HighlightChip(
                    icon = PersonohaIcon.MESSAGE,
                    label = "AI Mentor",
                    modifier = Modifier.weight(1f)
                )
                HighlightChip(
                    icon = PersonohaIcon.FLAME,
                    label = "Daily Rituals",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(16.dp))

            // Core highlights card
            PersonohaCard {
                Text(
                    text = "WHY PERSONOHA",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
                    color = MintAccent
                )
                Spacer(Modifier.height(12.dp))
                BenefitRow(PersonohaIcon.COMPASS, "Understand Yourself", "Gentle insights into your strengths & inner rhythm.")
                Spacer(Modifier.height(14.dp))
                BenefitRow(PersonohaIcon.GROWTH, "Build Better Habits", "Small, realistic daily practices that actually stick.")
                Spacer(Modifier.height(14.dp))
                BenefitRow(PersonohaIcon.SPARKLES, "Grow Everyday", "Celebrate progress with your private AI mentor.")
                Spacer(Modifier.height(14.dp))
                BenefitRow(PersonohaIcon.HEART, "Private Emotion Diary", "Reflect freely with mindful mood & thought check-ins.")
                Spacer(Modifier.height(14.dp))
                BenefitRow(PersonohaIcon.PALETTE, "Style & Presence", "Align your inner confidence with your daily expression.")
            }

            Spacer(Modifier.height(16.dp))

            // Trust & safety highlight
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardEmeraldDeep.copy(alpha = 0.72f))
                    .border(1.dp, GoldBorder, RoundedCornerShape(14.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PersonohaLineIcon(PersonohaIcon.LOCK, MintAccent, size = 16.dp)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = "Your reflections stay yours — calm, encrypted & judgment-free.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftSage
                )
            }

            Spacer(Modifier.height(18.dp))

            PersonohaPrimaryButton(
                text = "Get Started",
                onClick = { appState.navigate(Screen.GROWTH_GOALS) }
            )

            Spacer(Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("New here? ", style = MaterialTheme.typography.bodySmall, color = SoftSage)
                Text(
                    text = "Create Account",
                    style = MaterialTheme.typography.labelMedium,
                    color = MintAccent,
                    modifier = Modifier
                        .clickable { appState.navigate(Screen.CREATE_ACCOUNT) }
                        .padding(4.dp)
                )
                Text("  ·  ", color = MutedSage)
                Text(
                    text = "Sign In",
                    style = MaterialTheme.typography.labelMedium,
                    color = LightGold,
                    modifier = Modifier
                        .clickable { appState.navigate(Screen.SIGN_IN) }
                        .padding(4.dp)
                )
            }

            Spacer(Modifier.height(10.dp))
        }
    }
}

@Composable
private fun HighlightChip(
    icon: PersonohaIcon,
    label: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(CardEmeraldDeep.copy(alpha = 0.85f))
            .border(1.dp, GoldBorder, RoundedCornerShape(14.dp))
            .padding(horizontal = 10.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        PersonohaLineIcon(icon = icon, color = LightGold, size = 14.dp)
        Spacer(Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = WarmIvory,
            maxLines = 1
        )
    }
}

@Composable
private fun BenefitRow(icon: PersonohaIcon, title: String, subtitle: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconCircleBadge(icon = icon, tint = LightGold, bgColor = GoldGlow, size = 40.dp)
        Spacer(Modifier.width(12.dp))
        Column {
            Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
        }
    }
}

// SCREEN 02 – SIGN IN
@Composable
fun SignInScreen(appState: PersonohaAppState) {
    var email by remember { mutableStateOf(appState.userEmail) }
    var password by remember { mutableStateOf("••••••••") }
    var passwordVisible by remember { mutableStateOf(false) }
    var showForgotDialog by remember { mutableStateOf(false) }

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Sign In",
                eyebrow = "Welcome Back",
                onBack = { appState.popBack() }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(10.dp))
            PersonohaBrandMark(size = 64.dp, showWordmark = false)
            Spacer(Modifier.height(14.dp))
            Text(
                text = "Welcome back",
                style = MaterialTheme.typography.displaySmall,
                color = LightGold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Step back into your calm, private growth space.",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(24.dp))

            PersonohaCard {
                PersonohaTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Email Address",
                    placeholder = "maya@example.com",
                    leadingIcon = PersonohaIcon.MAIL,
                    keyboardType = KeyboardType.Email
                )
                Spacer(Modifier.height(14.dp))
                PersonohaTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = "Password",
                    placeholder = "Enter your password",
                    leadingIcon = PersonohaIcon.LOCK,
                    isPassword = true,
                    passwordVisible = passwordVisible,
                    onTogglePassword = { passwordVisible = !passwordVisible },
                    keyboardType = KeyboardType.Password
                )
                Spacer(Modifier.height(8.dp))
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                    Text(
                        text = "Forgot password?",
                        style = MaterialTheme.typography.labelMedium,
                        color = LightGold,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { showForgotDialog = true }
                            .padding(horizontal = 6.dp, vertical = 4.dp)
                    )
                }
                Spacer(Modifier.height(14.dp))
                PersonohaPrimaryButton(
                    text = "Sign In",
                    onClick = {
                        if (email.isNotBlank()) appState.userEmail = email.trim()
                        appState.navigate(Screen.GROWTH_GOALS)
                    }
                )
            }

            Spacer(Modifier.height(18.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardEmeraldDeep.copy(alpha = 0.7f))
                    .border(1.dp, GoldBorder, RoundedCornerShape(14.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                PersonohaLineIcon(PersonohaIcon.SHIELD, MintAccent, size = 18.dp)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = "Your reflections & personality data stay encrypted and strictly private.",
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftSage
                )
            }

            Spacer(Modifier.height(22.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("New to Personoha? ", style = MaterialTheme.typography.bodyMedium, color = SoftSage)
                Text(
                    text = "Create Account",
                    style = MaterialTheme.typography.labelLarge,
                    color = LightGold,
                    modifier = Modifier
                        .clickable { appState.navigate(Screen.CREATE_ACCOUNT) }
                        .padding(4.dp)
                )
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            containerColor = CardEmerald,
            title = { Text("Reset Password", color = LightGold, style = MaterialTheme.typography.headlineSmall) },
            text = {
                Text(
                    "We’ve prepared a secure reset link for $email. Check your inbox to choose a fresh password.",
                    color = SoftSage,
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                TextButton(onClick = { showForgotDialog = false }) {
                    Text("Got It", color = LightGold, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

// SCREEN 03 – CREATE ACCOUNT
@Composable
fun CreateAccountScreen(appState: PersonohaAppState) {
    var fullName by remember { mutableStateOf(appState.userName) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var agreed by remember { mutableStateOf(true) }

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Create Account",
                eyebrow = "Begin Your Journey",
                onBack = { appState.popBack() }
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
                text = "A space built just for you.",
                style = MaterialTheme.typography.headlineMedium,
                color = LightGold
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Create your personal account to save habits, insights, and private diary entries.",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage
            )
            Spacer(Modifier.height(18.dp))

            PersonohaCard {
                PersonohaTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = "Full Name",
                    placeholder = "Maya Lin",
                    leadingIcon = PersonohaIcon.USER
                )
                Spacer(Modifier.height(12.dp))
                PersonohaTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Email Address",
                    placeholder = "maya@example.com",
                    leadingIcon = PersonohaIcon.MAIL,
                    keyboardType = KeyboardType.Email
                )
                Spacer(Modifier.height(12.dp))
                PersonohaTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = "Create Password",
                    placeholder = "Minimum 8 characters",
                    leadingIcon = PersonohaIcon.LOCK,
                    isPassword = true,
                    passwordVisible = passwordVisible,
                    onTogglePassword = { passwordVisible = !passwordVisible },
                    keyboardType = KeyboardType.Password
                )
                Spacer(Modifier.height(12.dp))
                PersonohaTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = "Confirm Password",
                    placeholder = "Re-enter your password",
                    leadingIcon = PersonohaIcon.LOCK,
                    isPassword = true,
                    passwordVisible = passwordVisible,
                    onTogglePassword = { passwordVisible = !passwordVisible },
                    keyboardType = KeyboardType.Password
                )
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { agreed = !agreed },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = agreed,
                        onCheckedChange = { agreed = it },
                        colors = CheckboxDefaults.colors(
                            checkedColor = LightGold,
                            checkmarkColor = DarkestEmerald,
                            uncheckedColor = GoldBorderStrong
                        )
                    )
                    Text(
                        text = "I agree to the Terms & Private Data Pledge.",
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftSage
                    )
                }
                Spacer(Modifier.height(14.dp))
                PersonohaPrimaryButton(
                    text = "Create Account",
                    enabled = agreed,
                    onClick = {
                        if (fullName.isNotBlank()) appState.userName = fullName.trim().split(" ").first()
                        if (email.isNotBlank()) appState.userEmail = email.trim()
                        appState.navigate(Screen.GROWTH_GOALS)
                    }
                )
            }

            Spacer(Modifier.height(18.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Already have an account? ", style = MaterialTheme.typography.bodyMedium, color = SoftSage)
                Text(
                    text = "Sign In",
                    style = MaterialTheme.typography.labelLarge,
                    color = LightGold,
                    modifier = Modifier
                        .clickable { appState.navigate(Screen.SIGN_IN) }
                        .padding(4.dp)
                )
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

// SCREEN 04 – GROWTH GOALS
@Composable
fun GrowthGoalsScreen(appState: PersonohaAppState) {
    val goals = listOf(
        Triple("Feel more confident", "Build quiet self-assurance in daily life", PersonohaIcon.CROWN),
        Triple("Communicate better", "Express ideas with warmth and clarity", PersonohaIcon.MESSAGE),
        Triple("Understand my emotions", "Reflect calmly without self-judgment", PersonohaIcon.HEART),
        Triple("Refine my personal style", "Dress in a way that feels authentically you", PersonohaIcon.PALETTE)
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Growth Goals",
                eyebrow = "Step 1 of 3",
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
            PersonohaProgressBar(progress = 0.33f)
            Spacer(Modifier.height(20.dp))
            Text(
                text = "What would you like\nto grow?",
                style = MaterialTheme.typography.displaySmall,
                color = WarmIvory
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Select one or more focus areas. You can adjust them anytime.",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage
            )
            Spacer(Modifier.height(20.dp))

            goals.forEach { (title, desc, icon) ->
                val selected = appState.selectedGoals.contains(title)
                PersonohaCard(
                    backgroundColor = if (selected) Color(0xFF155749) else CardEmerald,
                    borderColor = if (selected) LightGold else GoldBorder,
                    onClick = { appState.toggleGoal(title) },
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconCircleBadge(
                            icon = icon,
                            tint = if (selected) DarkestEmerald else LightGold,
                            bgColor = if (selected) LightGold else GoldGlow,
                            size = 44.dp
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, style = MaterialTheme.typography.titleMedium, color = WarmIvory)
                            Spacer(Modifier.height(2.dp))
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(CircleShape)
                                .background(if (selected) LightGold else Color.Transparent)
                                .border(1.5.dp, if (selected) LightGold else GoldBorderStrong, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                PersonohaLineIcon(PersonohaIcon.CHECK, DarkestEmerald, size = 14.dp, strokeWidthDp = 2.4.dp)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Continue (${appState.selectedGoals.size} selected)",
                enabled = appState.selectedGoals.isNotEmpty(),
                onClick = { appState.navigate(Screen.YOUR_PACE) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 05 – YOUR PACE
@Composable
fun YourPaceScreen(appState: PersonohaAppState) {
    val times = listOf("07:30 AM", "08:00 AM", "12:30 PM", "07:00 PM", "09:00 PM")
    val paces = listOf(
        Triple("Light start", "5 min / day · One gentle reflection & prompt", PersonohaIcon.STAR),
        Triple("Steady growth", "10–15 min / day · Habit + coach tip + mood note", PersonohaIcon.GROWTH),
        Triple("Deep practice", "20–25 min / day · Full voice, style & journal rhythm", PersonohaIcon.FLAME)
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Your Pace",
                eyebrow = "Step 2 of 3",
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
            PersonohaProgressBar(progress = 0.66f)
            Spacer(Modifier.height(20.dp))
            Text(
                text = "Find your pace.",
                style = MaterialTheme.typography.displaySmall,
                color = WarmIvory
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Choose a daily rhythm that feels peaceful and sustainable.",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage
            )
            Spacer(Modifier.height(18.dp))

            Text("DAILY REMINDER TIME", style = MaterialTheme.typography.labelSmall, color = MintAccent)
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                times.take(3).forEach { time ->
                    val active = appState.reminderTime == time
                    Surface(
                        onClick = { appState.reminderTime = time },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        color = if (active) LightGold else CardEmeraldDeep,
                        border = BorderStroke(1.dp, if (active) LightGold else GoldBorder)
                    ) {
                        Text(
                            text = time,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (active) DarkestEmerald else WarmIvory,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 12.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                times.drop(3).forEach { time ->
                    val active = appState.reminderTime == time
                    Surface(
                        onClick = { appState.reminderTime = time },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        color = if (active) LightGold else CardEmeraldDeep,
                        border = BorderStroke(1.dp, if (active) LightGold else GoldBorder)
                    ) {
                        Text(
                            text = time,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (active) DarkestEmerald else WarmIvory,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 12.dp)
                        )
                    }
                }
            }

            Spacer(Modifier.height(22.dp))
            Text("DAILY COMMITMENT", style = MaterialTheme.typography.labelSmall, color = MintAccent)
            Spacer(Modifier.height(10.dp))

            paces.forEach { (title, desc, icon) ->
                val active = appState.selectedPace == title
                PersonohaCard(
                    backgroundColor = if (active) Color(0xFF155749) else CardEmerald,
                    borderColor = if (active) LightGold else GoldBorder,
                    onClick = { appState.selectedPace = title },
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconCircleBadge(
                            icon = icon,
                            tint = if (active) DarkestEmerald else LightGold,
                            bgColor = if (active) LightGold else GoldGlow
                        )
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, style = MaterialTheme.typography.titleMedium, color = WarmIvory)
                            Text(desc, style = MaterialTheme.typography.bodySmall, color = SoftSage)
                        }
                        if (active) {
                            PillTag("Selected", LightGold)
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Build My Plan",
                onClick = { appState.navigate(Screen.PLAN_READY) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

// SCREEN 06 – PLAN READY
@Composable
fun PlanReadyScreen(appState: PersonohaAppState) {
    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Plan Ready",
                eyebrow = "Step 3 of 3",
                onBack = { appState.popBack() }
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
            PersonohaProgressBar(progress = 1f)
            Spacer(Modifier.height(18.dp))
            GrowthPlanIllustration(modifier = Modifier.size(168.dp))
            Spacer(Modifier.height(12.dp))
            PillTag("Personalized for ${appState.userName}", MintAccent, MintGlow)
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Your Plan Is Ready.",
                style = MaterialTheme.typography.displaySmall,
                color = LightGold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "${appState.selectedPace} · Reminder at ${appState.reminderTime}\nFocus: ${appState.selectedGoals.joinToString(" · ")}",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(18.dp))
            GoldDivider()
            Spacer(Modifier.height(18.dp))

            PersonohaCard {
                Text("YOUR FIRST THREE SUGGESTIONS", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Spacer(Modifier.height(14.dp))
                SuggestedPlanRow("01", "Discover Your Personality", "Take the gentle 5-question reflection", "+40 pts")
                Spacer(Modifier.height(12.dp))
                SuggestedPlanRow("02", "Try a 60-Second Intro", "Build calm vocal presence", "+30 pts")
                Spacer(Modifier.height(12.dp))
                SuggestedPlanRow("03", "Write in My Inner Diary", "Capture one honest feeling today", "+25 pts")
            }

            Spacer(Modifier.height(22.dp))
            PersonohaPrimaryButton(
                text = "Go to Today",
                onClick = { appState.navigateTab(Screen.TODAY_DASHBOARD) }
            )
            Spacer(Modifier.height(10.dp))
            PersonohaSecondaryButton(
                text = "Start Personality Assessment",
                leadingIcon = PersonohaIcon.SPARKLES,
                onClick = { appState.navigate(Screen.ASSESSMENT_INTRO) }
            )
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SuggestedPlanRow(step: String, title: String, subtitle: String, reward: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(GoldGlow)
                .border(1.dp, GoldBorderStrong, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(step, style = MaterialTheme.typography.labelSmall, color = LightGold)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = WarmIvory)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = SoftSage)
        }
        PillTag(reward, LightGold)
    }
}
