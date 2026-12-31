package com.example.personoha.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.personoha.ui.navigation.EmotionRecord
import com.example.personoha.ui.navigation.EmotionType
import com.example.personoha.ui.navigation.TaskRewardEvent
import com.example.personoha.ui.navigation.formatDateKey
import com.example.personoha.ui.navigation.formatReadableDate
import com.example.personoha.ui.navigation.todayDateKey
import com.example.personoha.ui.theme.CardEmerald
import com.example.personoha.ui.theme.CardEmeraldDeep
import com.example.personoha.ui.theme.CardEmeraldElevated
import com.example.personoha.ui.theme.DarkestEmerald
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
import com.example.personoha.ui.theme.TrackEmerald
import com.example.personoha.ui.theme.WarmIvory
import java.util.Calendar
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CreditsDisplay(
    credits: Int,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(50),
        color = GoldGlow,
        border = BorderStroke(1.dp, GoldBorderStrong),
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PersonohaLineIcon(PersonohaIcon.SPARKLES, LightGold, size = 14.dp)
            Spacer(Modifier.width(6.dp))
            Text(
                text = "$credits Credits",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = LightGold
            )
        }
    }
}

@Composable
fun TaskRewardDialog(
    event: TaskRewardEvent?,
    onDismiss: () -> Unit
) {
    if (event == null) return

    var showContent by remember(event) { mutableStateOf(false) }
    LaunchedEffect(event) { showContent = true }

    val infiniteTransition = rememberInfiniteTransition(label = "rewardConfetti")
    val confettiProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confettiFall"
    )
    val trophyGlow by infiniteTransition.animateFloat(
        initialValue = 0.28f,
        targetValue = 0.60f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "trophyGlow"
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkestEmerald.copy(alpha = 0.72f))
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedVisibility(
                visible = showContent,
                enter = fadeIn(tween(260)) + scaleIn(
                    initialScale = 0.84f,
                    animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
                ),
                exit = fadeOut(tween(180)) + scaleOut(targetScale = 0.9f)
            ) {
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = CardEmeraldDeep,
                    border = BorderStroke(1.5.dp, GoldBorderStrong),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(24.dp, RoundedCornerShape(28.dp))
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        // Golden confetti canvas overlay
                        Canvas(
                            modifier = Modifier
                                .matchParentSize()
                                .clip(RoundedCornerShape(28.dp))
                        ) {
                            val confettiColors = listOf(LightGold, LuxuryGold, MintAccent, SoftGold)
                            val seeds = listOf(
                                0.08f to 0.0f, 0.18f to 0.25f, 0.28f to 0.55f, 0.39f to 0.12f,
                                0.52f to 0.40f, 0.64f to 0.72f, 0.76f to 0.18f, 0.88f to 0.48f,
                                0.14f to 0.78f, 0.44f to 0.85f, 0.70f to 0.62f, 0.92f to 0.08f
                            )
                            seeds.forEachIndexed { idx, (xFrac, phase) ->
                                val yFrac = (confettiProgress + phase) % 1f
                                val sway = sin((yFrac * 2f * PI + idx).toFloat()) * 10.dp.toPx()
                                val cx = size.width * xFrac + sway
                                val cy = size.height * yFrac
                                val color = confettiColors[idx % confettiColors.size].copy(alpha = 0.82f)
                                if (idx % 2 == 0) {
                                    drawCircle(color = color, radius = 3.2.dp.toPx(), center = Offset(cx, cy))
                                } else {
                                    drawRect(
                                        color = color,
                                        topLeft = Offset(cx - 3.dp.toPx(), cy - 5.dp.toPx()),
                                        size = Size(6.dp.toPx(), 10.dp.toPx())
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 26.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Close X button at top-right
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = onDismiss) {
                                    Text("Close", color = MutedSage, style = MaterialTheme.typography.labelMedium)
                                }
                            }

                            // Golden trophy illustration with glow
                            Box(
                                modifier = Modifier.size(110.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    val r = size.minDimension / 2f
                                    drawCircle(
                                        brush = Brush.radialGradient(
                                            listOf(
                                                LightGold.copy(alpha = trophyGlow),
                                                LuxuryGold.copy(alpha = trophyGlow * 0.35f),
                                                Color.Transparent
                                            )
                                        ),
                                        radius = r,
                                        center = center
                                    )
                                    val w = size.width
                                    val h = size.height
                                    val goldStroke = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                                    // Trophy cup
                                    val cup = Path().apply {
                                        moveTo(w * 0.30f, h * 0.24f)
                                        lineTo(w * 0.70f, h * 0.24f)
                                        lineTo(w * 0.65f, h * 0.54f)
                                        quadraticTo(w * 0.50f, h * 0.66f, w * 0.35f, h * 0.54f)
                                        close()
                                    }
                                    drawPath(cup, brush = Brush.verticalGradient(listOf(LightGold, LuxuryGold)))
                                    drawPath(cup, color = SoftGold, style = goldStroke)
                                    // Handles
                                    val leftHandle = Path().apply {
                                        moveTo(w * 0.30f, h * 0.28f)
                                        cubicTo(w * 0.16f, h * 0.28f, w * 0.16f, h * 0.48f, w * 0.32f, h * 0.48f)
                                    }
                                    val rightHandle = Path().apply {
                                        moveTo(w * 0.70f, h * 0.28f)
                                        cubicTo(w * 0.84f, h * 0.28f, w * 0.84f, h * 0.48f, w * 0.68f, h * 0.48f)
                                    }
                                    drawPath(leftHandle, LightGold, style = goldStroke)
                                    drawPath(rightHandle, LightGold, style = goldStroke)
                                    // Stem & pedestal
                                    drawLine(LightGold, Offset(w * 0.50f, h * 0.60f), Offset(w * 0.50f, h * 0.74f), 3.dp.toPx(), StrokeCap.Round)
                                    drawRect(
                                        brush = Brush.horizontalGradient(listOf(LuxuryGold, LightGold, LuxuryGold)),
                                        topLeft = Offset(w * 0.34f, h * 0.74f),
                                        size = Size(w * 0.32f, h * 0.08f)
                                    )
                                }
                            }

                            Spacer(Modifier.height(10.dp))

                            Text(
                                text = "Wonderful! You did it!",
                                style = MaterialTheme.typography.headlineSmall.copy(
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = LightGold,
                                textAlign = TextAlign.Center
                            )

                            Spacer(Modifier.height(6.dp))

                            Text(
                                text = event.habitTitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = SoftSage,
                                textAlign = TextAlign.Center
                            )

                            Spacer(Modifier.height(14.dp))

                            Surface(
                                shape = RoundedCornerShape(50),
                                color = MintGlow,
                                border = BorderStroke(1.2.dp, MintAccent)
                            ) {
                                Text(
                                    text = "+${event.creditsEarned} Credits",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MintAccent,
                                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                                )
                            }

                            Spacer(Modifier.height(12.dp))

                            Text(
                                text = "Every small step makes you stronger.",
                                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                color = WarmIvory,
                                textAlign = TextAlign.Center
                            )

                            Spacer(Modifier.height(20.dp))

                            Button(
                                onClick = onDismiss,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MintAccent,
                                    contentColor = DarkestEmerald
                                )
                            ) {
                                Text(
                                    text = "Continue Growing",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmotionCalendar(
    displayedYear: Int,
    displayedMonthZeroBased: Int,
    emotionRecords: Map<String, EmotionRecord>,
    selectedDateKey: String,
    onPreviousMonth: () -> Unit,
    onNextMonth: () -> Unit,
    onSelectDate: (String) -> Unit
) {
    val weekDays = listOf("M", "T", "W", "T", "F", "S", "S")
    val monthNames = listOf(
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    )
    val cal = remember(displayedYear, displayedMonthZeroBased) {
        Calendar.getInstance().apply {
            set(Calendar.YEAR, displayedYear)
            set(Calendar.MONTH, displayedMonthZeroBased)
            set(Calendar.DAY_OF_MONTH, 1)
        }
    }
    val daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
    // Monday = 0 .. Sunday = 6
    val firstDowOffset = when (cal.get(Calendar.DAY_OF_WEEK)) {
        Calendar.MONDAY -> 0
        Calendar.TUESDAY -> 1
        Calendar.WEDNESDAY -> 2
        Calendar.THURSDAY -> 3
        Calendar.FRIDAY -> 4
        Calendar.SATURDAY -> 5
        else -> 6
    }
    val totalCells = firstDowOffset + daysInMonth
    val rows = (totalCells + 6) / 7
    val todayKey = remember { todayDateKey() }

    val monthPrefix = formatDateKey(displayedYear, displayedMonthZeroBased, 1).substring(0, 7)
    val monthTrackedCount = emotionRecords.keys.count { it.startsWith(monthPrefix) }

    PersonohaCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("EMOTION CALENDAR", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Text(
                    text = "${monthNames.getOrElse(displayedMonthZeroBased) { "" }} $displayedYear",
                    style = MaterialTheme.typography.titleMedium,
                    color = WarmIvory
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    shape = CircleShape,
                    color = CardEmeraldDeep,
                    border = BorderStroke(1.dp, GoldBorder),
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onPreviousMonth)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("‹", color = LightGold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Surface(
                    shape = CircleShape,
                    color = CardEmeraldDeep,
                    border = BorderStroke(1.dp, GoldBorder),
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onNextMonth)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("›", color = LightGold, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(Modifier.height(6.dp))
        PillTag("$monthTrackedCount days logged this month", MintAccent, MintGlow)
        Spacer(Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            weekDays.forEach { d ->
                Text(
                    text = d,
                    style = MaterialTheme.typography.labelSmall,
                    color = MutedSage,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
            }
        }
        Spacer(Modifier.height(6.dp))

        for (row in 0 until rows) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                for (col in 0 until 7) {
                    val cellIdx = row * 7 + col
                    val day = cellIdx - firstDowOffset + 1
                    if (day < 1 || day > daysInMonth) {
                        Spacer(modifier = Modifier.weight(1f).height(44.dp))
                    } else {
                        val dateKey = formatDateKey(displayedYear, displayedMonthZeroBased, day)
                        val record = emotionRecords[dateKey]
                        val isSelected = dateKey == selectedDateKey
                        val isToday = dateKey == todayKey

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 2.dp)
                                .height(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    when {
                                        record != null -> record.emotion.color.copy(alpha = if (isSelected) 0.34f else 0.18f)
                                        isSelected -> GoldGlow
                                        else -> CardEmeraldDeep
                                    }
                                )
                                .border(
                                    width = if (isSelected) 1.6.dp else 1.dp,
                                    color = when {
                                        isSelected -> LightGold
                                        isToday -> MintAccent
                                        record != null -> record.emotion.color.copy(alpha = 0.55f)
                                        else -> TrackEmerald
                                    },
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable { onSelectDate(dateKey) },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "$day",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = if (isSelected) LightGold else WarmIvory
                                )
                                if (record != null) {
                                    Text(
                                        text = record.emotion.emoji,
                                        fontSize = 14.sp,
                                        lineHeight = 16.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EmotionSelection(
    selectedEmotion: EmotionType,
    reflectionText: String,
    dateLabel: String,
    onSelectEmotion: (EmotionType) -> Unit,
    onReflectionChange: (String) -> Unit,
    onSaveMood: () -> Unit,
    isEditingExisting: Boolean
) {
    PersonohaCard(borderColor = GoldBorderStrong) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = if (isEditingExisting) "UPDATE MOOD" else "LOG DAILY MOOD",
                    style = MaterialTheme.typography.labelSmall,
                    color = MintAccent
                )
                Text(dateLabel, style = MaterialTheme.typography.titleMedium, color = WarmIvory)
            }
            PillTag("${selectedEmotion.emoji} ${selectedEmotion.label}", selectedEmotion.color, selectedEmotion.color.copy(alpha = 0.16f))
        }

        Spacer(Modifier.height(12.dp))

        val rows = EmotionType.entries.chunked(4)
        rows.forEach { rowItems ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowItems.forEach { emotion ->
                    val active = selectedEmotion == emotion
                    val scale by animateFloatAsState(
                        targetValue = if (active) 1.05f else 1f,
                        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
                        label = "emotionChipScale"
                    )
                    Surface(
                        onClick = { onSelectEmotion(emotion) },
                        modifier = Modifier
                            .weight(1f)
                            .scale(scale),
                        shape = RoundedCornerShape(14.dp),
                        color = if (active) emotion.color.copy(alpha = 0.25f) else CardEmeraldDeep,
                        border = BorderStroke(
                            width = if (active) 1.5.dp else 1.dp,
                            color = if (active) emotion.color else GoldBorder
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(emotion.emoji, fontSize = 20.sp)
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = emotion.label,
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                color = if (active) WarmIvory else SoftSage,
                                maxLines = 1
                            )
                        }
                    }
                }
                if (rowItems.size < 4) {
                    repeat(4 - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        Spacer(Modifier.height(6.dp))
        PersonohaTextField(
            value = reflectionText,
            onValueChange = onReflectionChange,
            label = "Optional Diary Reflection",
            placeholder = "How did this day feel for you?",
            singleLine = false,
            minLines = 2
        )
        Spacer(Modifier.height(12.dp))
        PersonohaPrimaryButton(
            text = if (isEditingExisting) "Update Mood" else "Save Mood",
            trailingIcon = PersonohaIcon.CHECK,
            onClick = onSaveMood
        )
    }
}

@Composable
fun EmotionPopup(
    emotion: EmotionType?,
    dateKey: String,
    onDismiss: () -> Unit
) {
    if (emotion == null) return

    var visible by remember(emotion, dateKey) { mutableStateOf(false) }
    LaunchedEffect(emotion, dateKey) { visible = true }

    val bounceScale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.4f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "emojiBounce"
    )

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = CardEmeraldElevated,
            border = BorderStroke(1.5.dp, emotion.color),
            modifier = Modifier.shadow(18.dp, RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = emotion.emoji,
                    fontSize = 54.sp,
                    modifier = Modifier.scale(bounceScale)
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "${emotion.label} Saved",
                    style = MaterialTheme.typography.titleLarge.copy(fontFamily = FontFamily.Serif),
                    color = LightGold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = formatReadableDate(dateKey),
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftSage
                )
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MintAccent,
                        contentColor = DarkestEmerald
                    )
                ) {
                    Text("Done", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun MoodSummaryCard(
    emotionRecords: Map<String, EmotionRecord>,
    modifier: Modifier = Modifier
) {
    val allRecords = emotionRecords.values.toList()
    val totalEntries = allRecords.size
    val mostFrequent = allRecords
        .groupingBy { it.emotion }
        .eachCount()
        .maxByOrNull { it.value }
    val sortedRecent = emotionRecords.entries
        .sortedBy { it.key }
        .takeLast(7)
    val trendPoints = sortedRecent.map { it.value.emotion.score }
        .ifEmpty { listOf(0.75f, 0.80f, 0.85f) }

    PersonohaCard(
        modifier = modifier,
        backgroundColor = CardEmeraldDeep,
        borderColor = GoldBorderStrong
    ) {
        Text("YOUR EMOTIONAL JOURNEY", style = MaterialTheme.typography.labelSmall, color = MintAccent)
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Mood Patterns & Reflections",
            style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Serif),
            color = WarmIvory
        )

        Spacer(Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                color = CardEmerald,
                border = BorderStroke(1.dp, GoldBorder)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("MOST FREQUENT", style = MaterialTheme.typography.labelSmall, color = MutedSage)
                    Spacer(Modifier.height(6.dp))
                    if (mostFrequent != null) {
                        Text(
                            text = "${mostFrequent.key.emoji} ${mostFrequent.key.label}",
                            style = MaterialTheme.typography.titleSmall,
                            color = LightGold
                        )
                        Text(
                            text = "${mostFrequent.value} entries",
                            style = MaterialTheme.typography.bodySmall,
                            color = SoftSage
                        )
                    } else {
                        Text("No entries yet", style = MaterialTheme.typography.bodySmall, color = SoftSage)
                    }
                }
            }

            Surface(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(14.dp),
                color = CardEmerald,
                border = BorderStroke(1.dp, GoldBorder)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("TOTAL MOODS", style = MaterialTheme.typography.labelSmall, color = MutedSage)
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "$totalEntries",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MintAccent
                    )
                    Text(
                        text = "Days recorded",
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftSage
                    )
                }
            }
        }

        if (sortedRecent.isNotEmpty()) {
            Spacer(Modifier.height(14.dp))
            Text("WEEKLY EMOTION SUMMARY", style = MaterialTheme.typography.labelSmall, color = SoftSage)
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                sortedRecent.forEach { (dateKey, rec) ->
                    val dayPart = dateKey.split("-").lastOrNull() ?: ""
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(CardEmerald)
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                    ) {
                        Text(rec.emotion.emoji, fontSize = 18.sp)
                        Spacer(Modifier.height(2.dp))
                        Text(dayPart, style = MaterialTheme.typography.labelSmall, color = MutedSage)
                    }
                }
            }
        }

        Spacer(Modifier.height(14.dp))
        val trendLabels = sortedRecent.map { it.key.split("-").lastOrNull() ?: "" }
            .ifEmpty { listOf("D1", "D2", "D3") }
        EmotionTrendGraph(
            values = trendPoints,
            labels = trendLabels
        )
    }
}

private data class DrawerMenuEntry(
    val label: String,
    val icon: PersonohaIcon,
    val isDestructive: Boolean = false,
    val onClick: () -> Unit
)

@Composable
fun PersonohaDrawerContent(
    userName: String,
    totalCredits: Int,
    onNavigateHome: () -> Unit,
    onNavigateProfile: () -> Unit,
    onNavigateSettings: () -> Unit,
    onNavigateNotifications: () -> Unit,
    onNavigatePrivacy: () -> Unit,
    onLogout: () -> Unit,
    onCloseDrawer: () -> Unit
) {
    var showHelpDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }

    val menuItems = listOf(
        DrawerMenuEntry("Home", PersonohaIcon.HOME) {
            onCloseDrawer()
            onNavigateHome()
        },
        DrawerMenuEntry("My Profile", PersonohaIcon.PROFILE) {
            onCloseDrawer()
            onNavigateProfile()
        },
        DrawerMenuEntry("Settings", PersonohaIcon.SETTINGS) {
            onCloseDrawer()
            onNavigateSettings()
        },
        DrawerMenuEntry("Notifications", PersonohaIcon.BELL) {
            onCloseDrawer()
            onNavigateNotifications()
        },
        DrawerMenuEntry("Help & Support", PersonohaIcon.MESSAGE) {
            showHelpDialog = true
        },
        DrawerMenuEntry("Privacy & Security", PersonohaIcon.SHIELD) {
            onCloseDrawer()
            onNavigatePrivacy()
        },
        DrawerMenuEntry("About Personoha", PersonohaIcon.INFO) {
            showAboutDialog = true
        },
        DrawerMenuEntry("Logout", PersonohaIcon.LOGOUT, isDestructive = true) {
            onCloseDrawer()
            onLogout()
        }
    )

    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            containerColor = CardEmeraldDeep,
            title = { Text("Help & Support", color = LightGold) },
            text = {
                Text(
                    "Need assistance with your growth plan, inner diary, or account? Reach out anytime at support@personoha.app or visit your Settings.",
                    color = WarmIvory
                )
            },
            confirmButton = {
                TextButton(onClick = { showHelpDialog = false }) {
                    Text("Got It", color = MintAccent)
                }
            }
        )
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            containerColor = CardEmeraldDeep,
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PersonohaLogo(size = 36.dp, showGlow = false, animated = true)
                    Spacer(Modifier.width(10.dp))
                    Text("About Personoha", color = LightGold)
                }
            },
            text = {
                Text(
                    "Personoha v1.0 · Your Personal Growth Companion.\nCrafted to help you build calm confidence, emotional awareness, and meaningful daily habits.",
                    color = WarmIvory
                )
            },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) {
                    Text("Close", color = MintAccent)
                }
            }
        )
    }

    Surface(
        modifier = Modifier
            .fillMaxHeight()
            .width(300.dp),
        color = DarkestEmerald,
        border = BorderStroke(1.dp, GoldBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                PersonohaLogo(size = 54.dp, showGlow = true, animated = true, showBrandName = false)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = "PERSONOHA",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        ),
                        color = LightGold
                    )
                    Text(
                        text = "Hello, $userName · $totalCredits pts",
                        style = MaterialTheme.typography.bodySmall,
                        color = SoftSage
                    )
                }
            }

            Spacer(Modifier.height(18.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(GoldBorder)
            )
            Spacer(Modifier.height(14.dp))

            menuItems.forEach { item ->
                val tint = if (item.isDestructive) Color(0xFFE58C8A) else LuxuryGold
                val textColor = if (item.isDestructive) Color(0xFFE58C8A) else WarmIvory
                Surface(
                    onClick = item.onClick,
                    shape = RoundedCornerShape(14.dp),
                    color = Color.Transparent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PersonohaLineIcon(item.icon, tint, size = 20.dp)
                        Spacer(Modifier.width(14.dp))
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.titleSmall,
                            color = textColor
                        )
                    }
                }
            }
        }
    }
}
