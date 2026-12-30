package com.example.personoha.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.personoha.ui.navigation.EmotionType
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
import com.example.personoha.ui.theme.NavBorder
import com.example.personoha.ui.theme.NavEmerald
import com.example.personoha.ui.theme.NavInactiveSage
import com.example.personoha.ui.theme.SoftGold
import com.example.personoha.ui.theme.SoftSage
import com.example.personoha.ui.theme.TrackEmerald
import com.example.personoha.ui.theme.WarmIvory

@Composable
fun PersonohaBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DarkestEmerald, DeepEmerald, DarkForest.copy(alpha = 0.85f), DeepEmerald)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val leafStroke = Stroke(width = 1.dp.toPx(), cap = StrokeCap.Round)
            val leafColor = LuxuryGold.copy(alpha = 0.11f)

            val topBranch = Path().apply {
                moveTo(w * 1.04f, h * 0.02f)
                quadraticTo(w * 0.82f, h * 0.06f, w * 0.72f, h * 0.16f)
            }
            val topLeaf1 = Path().apply {
                moveTo(w * 0.88f, h * 0.055f)
                quadraticTo(w * 0.84f, h * 0.00f, w * 0.78f, h * 0.015f)
                quadraticTo(w * 0.80f, h * 0.06f, w * 0.88f, h * 0.055f)
            }
            val topLeaf2 = Path().apply {
                moveTo(w * 0.82f, h * 0.09f)
                quadraticTo(w * 0.89f, h * 0.12f, w * 0.90f, h * 0.16f)
                quadraticTo(w * 0.83f, h * 0.15f, w * 0.82f, h * 0.09f)
            }
            drawPath(topBranch, leafColor, style = leafStroke)
            drawPath(topLeaf1, leafColor, style = leafStroke)
            drawPath(topLeaf2, leafColor, style = leafStroke)

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(GoldGlow.copy(alpha = 0.18f), Color.Transparent),
                    center = Offset(w * 0.50f, 0f),
                    radius = w * 0.85f
                ),
                radius = w * 0.85f,
                center = Offset(w * 0.50f, 0f)
            )

            val lowerBranch = Path().apply {
                moveTo(-w * 0.03f, h * 0.82f)
                quadraticTo(w * 0.10f, h * 0.78f, w * 0.18f, h * 0.88f)
            }
            drawPath(lowerBranch, MintAccent.copy(alpha = 0.07f), style = leafStroke)
        }
        content()
    }
}

@Composable
fun PersonohaBrandMark(
    size: Dp = 64.dp,
    showWordmark: Boolean = false
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(size)
                .shadow(14.dp, CircleShape, ambientColor = LightGold, spotColor = LuxuryGold)
                .clip(CircleShape)
                .background(Brush.radialGradient(listOf(CardEmerald, DarkestEmerald)))
                .border(1.4.dp, LuxuryGold, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                PersonohaLineIcon(
                    icon = PersonohaIcon.CROWN,
                    color = LightGold,
                    size = size * 0.28f,
                    strokeWidthDp = 1.4.dp
                )
                Text(
                    text = "P",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = (size.value * 0.44f).sp,
                    lineHeight = (size.value * 0.42f).sp,
                    color = LightGold
                )
            }
        }
        if (showWordmark) {
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Personoha",
                style = MaterialTheme.typography.headlineMedium,
                color = LightGold
            )
            Text(
                text = "Your Personal Growth Companion",
                style = MaterialTheme.typography.bodySmall,
                color = SoftSage
            )
        }
    }
}

@Composable
fun PersonohaTopBar(
    title: String,
    eyebrow: String? = null,
    onBack: (() -> Unit)? = null,
    credits: Int? = null,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            Surface(
                onClick = onBack,
                shape = CircleShape,
                color = CardEmeraldDeep,
                border = BorderStroke(1.dp, GoldBorder),
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    PersonohaLineIcon(PersonohaIcon.BACK, LightGold, size = 18.dp)
                }
            }
            Spacer(Modifier.width(12.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            if (!eyebrow.isNullOrBlank()) {
                Text(
                    text = eyebrow.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MintAccent,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = WarmIvory,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (trailing != null) {
            trailing()
        } else if (credits != null) {
            CreditsBadge(credits = credits)
        }
    }
}

@Composable
fun CreditsBadge(
    credits: Int,
    onClick: (() -> Unit)? = null
) {
    val mod = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
    Row(
        modifier = mod
            .clip(RoundedCornerShape(50))
            .background(GoldGlow)
            .border(1.dp, GoldBorderStrong, RoundedCornerShape(50))
            .padding(horizontal = 11.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        PersonohaLineIcon(PersonohaIcon.STAR, LightGold, size = 14.dp)
        Spacer(Modifier.width(5.dp))
        Text(
            text = "$credits pts",
            style = MaterialTheme.typography.labelMedium,
            color = LightGold
        )
    }
}

@Composable
fun PersonohaCard(
    modifier: Modifier = Modifier,
    backgroundColor: Color = CardEmerald,
    borderColor: Color = GoldBorder,
    cornerRadius: Dp = 20.dp,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(18.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        shape = shape,
        color = backgroundColor,
        border = BorderStroke(1.dp, borderColor),
        shadowElevation = 4.dp
    ) {
        Column(modifier = Modifier.padding(contentPadding), content = content)
    }
}

@Composable
fun PersonohaPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isMint: Boolean = false,
    trailingIcon: PersonohaIcon? = PersonohaIcon.ARROW_RIGHT
) {
    val containerBrush = when {
        !enabled -> Brush.horizontalGradient(listOf(TrackEmerald, TrackEmerald))
        isMint -> Brush.horizontalGradient(listOf(MintAccent, Color(0xFF28BEA6)))
        else -> Brush.horizontalGradient(listOf(LightGold, LuxuryGold))
    }
    val contentColor = if (enabled) DarkestEmerald else MutedSage

    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .shadow(if (enabled) 10.dp else 0.dp, RoundedCornerShape(16.dp), ambientColor = LuxuryGold, spotColor = LuxuryGold)
            .clip(RoundedCornerShape(16.dp))
            .background(containerBrush),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = contentColor,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = contentColor
        ),
        contentPadding = PaddingValues(horizontal = 20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 15.sp, fontWeight = FontWeight.Bold),
                color = contentColor
            )
            if (trailingIcon != null) {
                Spacer(Modifier.width(8.dp))
                PersonohaLineIcon(trailingIcon, contentColor, size = 18.dp, strokeWidthDp = 2.dp)
            }
        }
    }
}

@Composable
fun PersonohaSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: PersonohaIcon? = null
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, GoldBorderStrong),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = CardEmeraldDeep.copy(alpha = 0.65f),
            contentColor = LightGold
        )
    ) {
        if (leadingIcon != null) {
            PersonohaLineIcon(leadingIcon, LightGold, size = 18.dp)
            Spacer(Modifier.width(8.dp))
        }
        Text(text = text, style = MaterialTheme.typography.labelLarge, color = LightGold)
    }
}

@Composable
fun PersonohaTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    leadingIcon: PersonohaIcon? = null,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: (() -> Unit)? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = SoftGold,
            modifier = Modifier.padding(bottom = 6.dp, start = 2.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = MutedSage, style = MaterialTheme.typography.bodyMedium) },
            singleLine = singleLine,
            minLines = minLines,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = WarmIvory),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            leadingIcon = if (leadingIcon != null) {
                { PersonohaLineIcon(leadingIcon, LuxuryGold, size = 18.dp) }
            } else null,
            trailingIcon = if (isPassword && onTogglePassword != null) {
                {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onTogglePassword),
                        contentAlignment = Alignment.Center
                    ) {
                        PersonohaLineIcon(
                            icon = if (passwordVisible) PersonohaIcon.EYE_OFF else PersonohaIcon.EYE,
                            color = SoftSage,
                            size = 18.dp
                        )
                    }
                }
            } else null,
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = CardEmeraldDeep,
                unfocusedContainerColor = CardEmeraldDeep.copy(alpha = 0.85f),
                focusedBorderColor = LightGold,
                unfocusedBorderColor = GoldBorder,
                cursorColor = LightGold,
                focusedTextColor = WarmIvory,
                unfocusedTextColor = WarmIvory
            )
        )
    }
}

@Composable
fun PersonohaProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Dp = 8.dp,
    fillColor: Color = LightGold,
    trackColor: Color = TrackEmerald
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(50))
            .background(trackColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .height(height)
                .clip(RoundedCornerShape(50))
                .background(Brush.horizontalGradient(listOf(fillColor, LuxuryGold)))
        )
    }
}

@Composable
fun GoldDivider(modifier: Modifier = Modifier, width: Dp = 64.dp) {
    Box(
        modifier = modifier
            .width(width)
            .height(2.dp)
            .clip(RoundedCornerShape(50))
            .background(
                Brush.horizontalGradient(listOf(LuxuryGold.copy(alpha = 0.2f), LightGold, LuxuryGold.copy(alpha = 0.2f)))
            )
    )
}

@Composable
fun SectionHeader(
    title: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = title, style = MaterialTheme.typography.headlineSmall, color = WarmIvory)
        if (actionLabel != null && onAction != null) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelMedium,
                color = LightGold,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable(onClick = onAction)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

private data class PersonohaNavItem(
    val screen: Screen,
    val label: String,
    val icon: PersonohaIcon
)

private fun resolveActiveBottomTab(screen: Screen): Screen = when (screen) {
    Screen.TODAY_DASHBOARD -> Screen.TODAY_DASHBOARD
    Screen.GROWTH_PLAN,
    Screen.ASSESSMENT_INTRO,
    Screen.ASSESSMENT,
    Screen.PERSONALITY_RESULTS,
    Screen.TRAIT_DETAIL,
    Screen.AI_GROWTH_COACH,
    Screen.CONFIDENCE_DEV,
    Screen.PERSONAL_DEV,
    Screen.COMMUNICATION_DEV,
    Screen.SPEAKING_PRACTICE,
    Screen.PRACTICE_FEEDBACK,
    Screen.PERSONAL_STYLE,
    Screen.STYLE_GUIDE -> Screen.GROWTH_PLAN
    Screen.INNER_DIARY,
    Screen.EMOTIONAL_AWARENESS,
    Screen.MOOD_CHECK_IN,
    Screen.DAILY_HABITS -> Screen.INNER_DIARY
    Screen.PROGRESS_DASHBOARD,
    Screen.MILESTONES,
    Screen.HABIT_DETAIL -> Screen.PROGRESS_DASHBOARD
    Screen.PROFILE,
    Screen.SETTINGS,
    Screen.PRIVACY_AND_DATA -> Screen.PROFILE
    else -> Screen.TODAY_DASHBOARD
}

@Composable
fun PersonohaBottomNavigation(
    currentScreen: Screen,
    onNavigateTab: (Screen) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        PersonohaNavItem(Screen.TODAY_DASHBOARD, "HOME", PersonohaIcon.HOME),
        PersonohaNavItem(Screen.GROWTH_PLAN, "GROWTH", PersonohaIcon.TRENDING_UP),
        PersonohaNavItem(Screen.INNER_DIARY, "JOURNAL", PersonohaIcon.BOOK_OPEN),
        PersonohaNavItem(Screen.PROGRESS_DASHBOARD, "PROGRESS", PersonohaIcon.CHART_COMBINED),
        PersonohaNavItem(Screen.PROFILE, "PROFILE", PersonohaIcon.PROFILE)
    )
    val activeTab = resolveActiveBottomTab(currentScreen)
    val shape = RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(16.dp, shape),
        shape = shape,
        color = NavEmerald,
        border = BorderStroke(1.dp, NavBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 6.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEach { item ->
                val isSelected = activeTab == item.screen
                val tint by animateColorAsState(
                    targetValue = if (isSelected) LightGold else NavInactiveSage,
                    animationSpec = tween(200),
                    label = "navTint"
                )
                val indicatorWidth by animateDpAsState(
                    targetValue = if (isSelected) 22.dp else 0.dp,
                    animationSpec = tween(220),
                    label = "navIndicator"
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { onNavigateTab(item.screen) }
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .width(indicatorWidth)
                            .height(3.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) MintAccent else Color.Transparent)
                    )
                    Spacer(Modifier.height(5.dp))
                    PersonohaLineIcon(
                        icon = item.icon,
                        color = tint,
                        size = 21.dp,
                        strokeWidthDp = if (isSelected) 1.9.dp else 1.6.dp
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            letterSpacing = 0.5.sp
                        ),
                        color = tint,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun PersonohaBottomNav(
    activeScreen: Screen,
    onNavigateTab: (Screen) -> Unit
) {
    PersonohaBottomNavigation(
        currentScreen = activeScreen,
        onNavigateTab = onNavigateTab
    )
}

@Composable
fun ScreenScaffold(
    topBar: @Composable () -> Unit = {},
    bottomBar: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    PersonohaBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            topBar()
            Box(modifier = Modifier.weight(1f)) {
                content(PaddingValues(horizontal = 20.dp, vertical = 8.dp))
            }
            bottomBar()
        }
    }
}

@Composable
fun IconCircleBadge(
    icon: PersonohaIcon,
    tint: Color = LightGold,
    bgColor: Color = GoldGlow,
    size: Dp = 42.dp
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(bgColor)
            .border(1.dp, tint.copy(alpha = 0.35f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        PersonohaLineIcon(icon, tint, size = size * 0.48f)
    }
}

@Composable
fun PillTag(
    text: String,
    color: Color = LightGold,
    bgColor: Color = GoldGlow
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.4.sp),
        color = color,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .border(1.dp, color.copy(alpha = 0.32f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

@Composable
fun EmotionCalendarCard(
    emotionByDay: Map<Int, EmotionType>,
    selectedDay: Int,
    onSelectDay: (Int) -> Unit
) {
    val weekDays = listOf("M", "T", "W", "T", "F", "S", "S")
    PersonohaCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("EMOTION CALENDAR", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Text("December 2026", style = MaterialTheme.typography.titleMedium, color = WarmIvory)
            }
            PillTag("29 days tracked", MintAccent, MintGlow)
        }
        Spacer(Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            weekDays.forEach { d ->
                Text(
                    text = d,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSage,
                    modifier = Modifier.width(34.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
        Spacer(Modifier.height(8.dp))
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
                        val emotion = emotionByDay[day]
                        val isSelected = day == selectedDay
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        emotion != null -> emotion.color.copy(alpha = if (isSelected) 0.38f else 0.20f)
                                        else -> CardEmeraldDeep
                                    }
                                )
                                .border(
                                    width = if (isSelected) 1.5.dp else 1.dp,
                                    color = if (isSelected) LightGold else emotion?.color?.copy(alpha = 0.55f) ?: TrackEmerald,
                                    shape = CircleShape
                                )
                                .clickable { onSelectDay(day) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$day",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) LightGold else WarmIvory
                            )
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        val selectedEmotion = emotionByDay[selectedDay]
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(CardEmeraldDeep)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Dec $selectedDay · ${selectedEmotion?.label ?: "No check-in yet"}",
                style = MaterialTheme.typography.bodySmall,
                color = WarmIvory
            )
            if (selectedEmotion != null) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(selectedEmotion.color)
                )
            }
        }
    }
}

@Composable
fun EmotionTrendGraph(
    values: List<Float>,
    labels: List<String>
) {
    PersonohaCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("EMOTION GRAPH", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Text("Mood Rhythm Over Time", style = MaterialTheme.typography.titleMedium, color = WarmIvory)
            }
            PillTag("Steady Upward", LightGold)
        }
        Spacer(Modifier.height(14.dp))
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
        ) {
            if (values.size < 2) return@Canvas
            val padX = 16.dp.toPx()
            val padY = 14.dp.toPx()
            val usableW = size.width - padX * 2
            val usableH = size.height - padY * 2
            val stepX = usableW / (values.size - 1)

            for (g in 0..3) {
                val y = padY + usableH * (g / 3f)
                drawLine(TrackEmerald, Offset(padX, y), Offset(size.width - padX, y), 1.dp.toPx())
            }

            val pts = values.mapIndexed { idx, v ->
                Offset(padX + idx * stepX, padY + usableH * (1f - v.coerceIn(0f, 1f)))
            }

            val linePath = Path().apply {
                moveTo(pts.first().x, pts.first().y)
                for (i in 0 until pts.size - 1) {
                    val midX = (pts[i].x + pts[i + 1].x) / 2f
                    cubicTo(midX, pts[i].y, midX, pts[i + 1].y, pts[i + 1].x, pts[i + 1].y)
                }
            }
            val fillPath = Path().apply {
                addPath(linePath)
                lineTo(pts.last().x, size.height - padY)
                lineTo(pts.first().x, size.height - padY)
                close()
            }
            drawPath(
                fillPath,
                brush = Brush.verticalGradient(listOf(MintAccent.copy(alpha = 0.28f), Color.Transparent))
            )
            drawPath(
                linePath,
                brush = Brush.horizontalGradient(listOf(MintAccent, LightGold)),
                style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
            pts.forEachIndexed { idx, pt ->
                drawCircle(DarkestEmerald, 5.dp.toPx(), pt)
                drawCircle(if (idx == pts.lastIndex) LightGold else MintAccent, 3.5.dp.toPx(), pt)
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            labels.forEach { label ->
                Text(label, style = MaterialTheme.typography.labelSmall, color = MutedSage)
            }
        }
    }
}
