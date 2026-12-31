package com.example.personoha.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.graphics.graphicsLayer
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class GoldenSparkParticle(
    val angleRad: Float,
    val baseRadiusFrac: Float,
    val outwardDriftFrac: Float,
    val upwardDriftFrac: Float,
    val sidewaysAmpDp: Float,
    val sizeDp: Float,
    val phaseOffset: Float,
    val speedMult: Float,
    val maxAlpha: Float,
    val isBokeh: Boolean,
    val isStar: Boolean,
    val isIvoryTint: Boolean
)

@Composable
fun PersonohaLogo(
    modifier: Modifier = Modifier,
    size: Dp = 64.dp,
    showGlow: Boolean = true,
    animated: Boolean = true,
    entranceAnimated: Boolean = false,
    showSparks: Boolean = true,
    showBrandName: Boolean = false,
    subtitle: String? = "Your Personal Growth Companion"
) {
    val scope = rememberCoroutineScope()
    var isVisible by remember { mutableStateOf(!entranceAnimated) }
    val popScale = remember { Animatable(if (entranceAnimated) 0.5f else 1.0f) }
    val flashAlpha = remember { Animatable(0f) }
    val tapScale = remember { Animatable(1f) }

    LaunchedEffect(entranceAnimated) {
        if (entranceAnimated) {
            delay(160)
            isVisible = true
            launch {
                popScale.animateTo(1.2f, animationSpec = tween(420, easing = FastOutSlowInEasing))
                popScale.animateTo(1.0f, animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy))
            }
            launch {
                flashAlpha.animateTo(0.75f, animationSpec = tween(300, easing = FastOutSlowInEasing))
                flashAlpha.animateTo(0f, animationSpec = tween(650, easing = FastOutSlowInEasing))
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "personohaLogoGlow")
    val continuousGlow by infiniteTransition.animateFloat(
        initialValue = 0.24f,
        targetValue = 0.52f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "logoGlowAlpha"
    )
    val sparklePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "logoSparkles"
    )
    val shineSweep by infiniteTransition.animateFloat(
        initialValue = -0.4f,
        targetValue = 1.4f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "logoShineSweep"
    )
    val particleFlow by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 7200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "goldenSparkFlow"
    )

    // Pre-computed asymmetrical golden spark, dust & bokeh particles around the emblem
    val sparkParticles = remember {
        val rng = Random(20261231)
        List(160) { idx ->
            // Bias density closer to the circular emblem (0.58..1.38) without crowding center P
            val t = rng.nextFloat()
            val radiusFrac = 0.56f + (t * t) * 0.88f
            val isBokeh = idx % 13 == 0
            val isStar = !isBokeh && idx % 11 == 0
            GoldenSparkParticle(
                angleRad = rng.nextFloat() * (2f * PI).toFloat(),
                baseRadiusFrac = radiusFrac,
                outwardDriftFrac = 0.04f + rng.nextFloat() * 0.14f,
                upwardDriftFrac = 0.05f + rng.nextFloat() * 0.18f,
                sidewaysAmpDp = 1.5f + rng.nextFloat() * 5.0f,
                sizeDp = when {
                    isBokeh -> 3.6f + rng.nextFloat() * 4.4f
                    isStar -> 2.8f + rng.nextFloat() * 2.6f
                    else -> 0.7f + rng.nextFloat() * 1.5f
                },
                phaseOffset = rng.nextFloat(),
                speedMult = if (idx % 3 == 0) 2f else 1f,
                maxAlpha = when {
                    isBokeh -> 0.18f + rng.nextFloat() * 0.24f
                    isStar -> 0.55f + rng.nextFloat() * 0.40f
                    else -> 0.35f + rng.nextFloat() * 0.55f
                },
                isBokeh = isBokeh,
                isStar = isStar,
                isIvoryTint = idx % 5 == 0
            )
        }
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedVisibility(
            visible = isVisible,
            enter = fadeIn(tween(420)) + scaleIn(initialScale = 0.7f, animationSpec = tween(420))
        ) {
            val glowCanvasSize = if (showGlow || entranceAnimated) {
                if (showSparks) size * 1.72f else size * 1.38f
            } else {
                size
            }
            Box(
                modifier = Modifier
                    .size(glowCanvasSize)
                    .graphicsLayer {
                        val combined = popScale.value * tapScale.value
                        scaleX = combined
                        scaleY = combined
                    }
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        scope.launch {
                            tapScale.animateTo(1.12f, animationSpec = tween(120, easing = FastOutSlowInEasing))
                            tapScale.animateTo(1.0f, animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy))
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                if (showGlow || entranceAnimated) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val r = this.size.minDimension / 2f
                        val emblemR = size.toPx() / 2f
                        val effectiveGlow = if (animated) continuousGlow else 0.32f
                        drawCircle(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    LightGold.copy(alpha = (effectiveGlow + flashAlpha.value).coerceAtMost(0.95f)),
                                    LuxuryGold.copy(alpha = effectiveGlow * 0.42f),
                                    Color(0xFFB98B32).copy(alpha = effectiveGlow * 0.14f),
                                    Color.Transparent
                                ),
                                center = center,
                                radius = r
                            ),
                            radius = r,
                            center = center
                        )

                        // Sweeping golden light-trail ribbons above & below the logo (exact aesthetic)
                        if (showSparks && size >= 44.dp) {
                            val ribbonBrushTop = Brush.sweepGradient(
                                listOf(
                                    Color.Transparent,
                                    LightGold.copy(alpha = 0.78f),
                                    WarmIvory.copy(alpha = 0.60f),
                                    LuxuryGold.copy(alpha = 0.25f),
                                    Color.Transparent
                                )
                            )
                            drawArc(
                                brush = ribbonBrushTop,
                                startAngle = 215f,
                                sweepAngle = 115f,
                                useCenter = false,
                                topLeft = Offset(center.x - emblemR * 1.24f, center.y - emblemR * 1.22f),
                                size = androidx.compose.ui.geometry.Size(emblemR * 2.48f, emblemR * 2.28f),
                                style = Stroke(width = 2.0.dp.toPx(), cap = StrokeCap.Round)
                            )
                            val ribbonBrushBottom = Brush.sweepGradient(
                                listOf(
                                    Color.Transparent,
                                    LuxuryGold.copy(alpha = 0.28f),
                                    LightGold.copy(alpha = 0.85f),
                                    WarmIvory.copy(alpha = 0.65f),
                                    LightGold.copy(alpha = 0.32f),
                                    Color.Transparent
                                )
                            )
                            drawArc(
                                brush = ribbonBrushBottom,
                                startAngle = 24f,
                                sweepAngle = 132f,
                                useCenter = false,
                                topLeft = Offset(center.x - emblemR * 1.22f, center.y - emblemR * 1.04f),
                                size = androidx.compose.ui.geometry.Size(emblemR * 2.44f, emblemR * 2.24f),
                                style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round)
                            )

                            // Top & bottom metallic flare spots on the golden ring
                            val flareAlpha = (0.55f + 0.35f * sin(sparklePhase)).coerceIn(0.35f, 0.95f)
                            drawCircle(
                                brush = Brush.radialGradient(
                                    listOf(WarmIvory.copy(alpha = flareAlpha), LightGold.copy(alpha = flareAlpha * 0.4f), Color.Transparent),
                                    center = Offset(center.x, center.y - emblemR),
                                    radius = emblemR * 0.28f
                                ),
                                radius = emblemR * 0.28f,
                                center = Offset(center.x, center.y - emblemR)
                            )
                            drawCircle(
                                brush = Brush.radialGradient(
                                    listOf(WarmIvory.copy(alpha = flareAlpha), LightGold.copy(alpha = flareAlpha * 0.4f), Color.Transparent),
                                    center = Offset(center.x, center.y + emblemR),
                                    radius = emblemR * 0.30f
                                ),
                                radius = emblemR * 0.30f,
                                center = Offset(center.x, center.y + emblemR)
                            )
                        }

                        if (entranceAnimated) {
                            // Golden orbital light-trail swooshes around the logo
                            val swooshBrush = Brush.sweepGradient(
                                listOf(
                                    Color.Transparent,
                                    LightGold.copy(alpha = 0.65f),
                                    LuxuryGold.copy(alpha = 0.25f),
                                    Color.Transparent,
                                    LightGold.copy(alpha = 0.55f),
                                    Color.Transparent
                                )
                            )
                            rotate(degrees = (sparklePhase * 180f / PI.toFloat()) * 0.15f, pivot = center) {
                                drawArc(
                                    brush = swooshBrush,
                                    startAngle = -28f,
                                    sweepAngle = 155f,
                                    useCenter = false,
                                    topLeft = Offset(center.x - r * 0.78f, center.y - r * 0.78f),
                                    size = androidx.compose.ui.geometry.Size(r * 1.56f, r * 1.56f),
                                    style = Stroke(width = 1.8.dp.toPx(), cap = StrokeCap.Round)
                                )
                                drawArc(
                                    brush = swooshBrush,
                                    startAngle = 152f,
                                    sweepAngle = 145f,
                                    useCenter = false,
                                    topLeft = Offset(center.x - r * 0.85f, center.y - r * 0.85f),
                                    size = androidx.compose.ui.geometry.Size(r * 1.70f, r * 1.70f),
                                    style = Stroke(width = 1.2.dp.toPx(), cap = StrokeCap.Round)
                                )
                            }
                        }

                        // Hundreds of glowing golden sparks, dust & soft bokeh around the emblem
                        if (showSparks && animated && size >= 44.dp) {
                            sparkParticles.forEach { p ->
                                val life = (particleFlow * p.speedMult + p.phaseOffset) % 1f
                                val envelope = sin(life * PI.toFloat()).coerceIn(0f, 1f)
                                val twinkle = 0.6f + 0.4f * sin(sparklePhase * 2f + p.phaseOffset * 12f)
                                val alpha = (p.maxAlpha * envelope * twinkle).coerceIn(0f, 1f)
                                if (alpha > 0.03f) {
                                    val rad = (p.baseRadiusFrac + p.outwardDriftFrac * life) * r * 0.72f
                                    // Keep center of P clear
                                    val safeRad = rad.coerceAtLeast(emblemR * 1.04f)
                                    val sway = sin(life * 2f * PI.toFloat() + p.phaseOffset * 6f) * p.sidewaysAmpDp.dp.toPx()
                                    val px = center.x + cos(p.angleRad) * safeRad + sway
                                    val py = center.y + sin(p.angleRad) * safeRad - (p.upwardDriftFrac * r * life)
                                    val baseColor = when {
                                        p.isIvoryTint -> WarmIvory
                                        p.isBokeh -> LuxuryGold
                                        else -> LightGold
                                    }

                                    when {
                                        p.isBokeh -> {
                                            val bRadius = p.sizeDp.dp.toPx()
                                            drawCircle(
                                                brush = Brush.radialGradient(
                                                    colors = listOf(
                                                        baseColor.copy(alpha = alpha),
                                                        baseColor.copy(alpha = alpha * 0.35f),
                                                        Color.Transparent
                                                    ),
                                                    center = Offset(px, py),
                                                    radius = bRadius
                                                ),
                                                radius = bRadius,
                                                center = Offset(px, py)
                                            )
                                        }
                                        p.isStar -> {
                                            drawFourPointSparkle(
                                                center = Offset(px, py),
                                                radius = p.sizeDp.dp.toPx() * (0.7f + 0.4f * twinkle),
                                                color = baseColor.copy(alpha = alpha)
                                            )
                                        }
                                        else -> {
                                            drawCircle(
                                                color = baseColor.copy(alpha = alpha),
                                                radius = p.sizeDp.dp.toPx(),
                                                center = Offset(px, py)
                                            )
                                        }
                                    }
                                }
                            }

                            // Larger signature star sparkles near crown & outer circular border
                            val crownAndRimStars = listOf(
                                Triple(-1.52f, 1.15f, 0.0f),
                                Triple(-0.55f, 1.18f, 1.8f),
                                Triple(0.65f, 1.22f, 3.1f),
                                Triple(2.45f, 1.20f, 4.4f),
                                Triple(3.70f, 1.16f, 2.2f)
                            )
                            crownAndRimStars.forEachIndexed { idx, (angle, mult, offset) ->
                                val pulse = ((sin(sparklePhase * 1.5f + offset) + 1f) * 0.5f)
                                val sx = center.x + cos(angle) * (emblemR * mult)
                                val sy = center.y + sin(angle) * (emblemR * mult)
                                val starR = (if (idx == 0) 6.2.dp.toPx() else 4.8.dp.toPx()) * (0.65f + 0.45f * pulse)
                                drawFourPointSparkle(
                                    center = Offset(sx, sy),
                                    radius = starR,
                                    color = WarmIvory.copy(alpha = 0.55f + 0.45f * pulse)
                                )
                            }
                        }
                    }
                }

                // Symmetrical paired-leaf golden laurel wreath hugging the lower-left and lower-right
                Canvas(modifier = Modifier.size(size * 1.24f)) {
                    drawLaurelWreath(
                        center = center,
                        radius = this.size.minDimension * 0.42f,
                        goldLight = LightGold,
                        goldDeep = LuxuryGold
                    )
                }

                Box(
                    modifier = Modifier
                        .size(size)
                        .shadow(
                            elevation = if (showGlow) 14.dp else 4.dp,
                            shape = CircleShape,
                            ambientColor = LightGold,
                            spotColor = LuxuryGold
                        )
                        .clip(CircleShape)
                        .background(Brush.radialGradient(listOf(Color(0xFF04261F), DarkestEmerald)))
                        .border(
                            width = (size.value * 0.016f).coerceIn(0.9f, 1.8f).dp,
                            brush = Brush.linearGradient(listOf(WarmIvory, LightGold, LuxuryGold, LightGold)),
                            shape = CircleShape
                        )
                        .padding((size.value * 0.032f).dp)
                        .border(
                            width = (size.value * 0.008f).coerceIn(0.5f, 1.0f).dp,
                            color = LuxuryGold.copy(alpha = 0.65f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // Sweeping metallic gold shine across the medallion
                    if (animated) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val w = this.size.width
                            val h = this.size.height
                            val bandStart = Offset(w * (shineSweep - 0.28f), h * (shineSweep - 0.28f))
                            val bandEnd = Offset(w * (shineSweep + 0.28f), h * (shineSweep + 0.28f))
                            drawCircle(
                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        WarmIvory.copy(alpha = 0.22f),
                                        LightGold.copy(alpha = 0.28f),
                                        Color.Transparent
                                    ),
                                    start = bandStart,
                                    end = bandEnd
                                ),
                                radius = this.size.minDimension / 2f,
                                center = center
                            )
                        }
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Exact solid metallic-gold 5-point royal crown with pearl tips
                        Canvas(modifier = Modifier.size(width = size * 0.32f, height = size * 0.20f)) {
                            val w = this.size.width
                            val h = this.size.height
                            val crownGold = Brush.verticalGradient(
                                listOf(WarmIvory, LightGold, LuxuryGold, Color(0xFFB98B32))
                            )
                            val crownPath = Path().apply {
                                moveTo(w * 0.14f, h * 0.78f)
                                lineTo(w * 0.08f, h * 0.30f)
                                lineTo(w * 0.29f, h * 0.54f)
                                lineTo(w * 0.50f, h * 0.16f)
                                lineTo(w * 0.71f, h * 0.54f)
                                lineTo(w * 0.92f, h * 0.30f)
                                lineTo(w * 0.86f, h * 0.78f)
                                close()
                            }
                            drawPath(crownPath, brush = crownGold)
                            // Crown base band
                            drawRoundRect(
                                brush = crownGold,
                                topLeft = Offset(w * 0.14f, h * 0.82f),
                                size = androidx.compose.ui.geometry.Size(w * 0.72f, h * 0.14f),
                                cornerRadius = androidx.compose.ui.geometry.CornerRadius(h * 0.07f)
                            )
                            // Pearl tips on the 3 main peaks + outer tips
                            drawCircle(WarmIvory, radius = h * 0.09f, center = Offset(w * 0.50f, h * 0.14f))
                            drawCircle(LightGold, radius = h * 0.07f, center = Offset(w * 0.08f, h * 0.28f))
                            drawCircle(LightGold, radius = h * 0.07f, center = Offset(w * 0.92f, h * 0.28f))
                        }
                        Text(
                            text = "P",
                            style = TextStyle(
                                brush = Brush.verticalGradient(
                                    listOf(WarmIvory, LightGold, LuxuryGold, Color(0xFFC5912C))
                                ),
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = (size.value * 0.46f).sp,
                                lineHeight = (size.value * 0.44f).sp,
                                shadow = Shadow(
                                    color = Color(0xAA00120E),
                                    offset = Offset(1.5f, 2.5f),
                                    blurRadius = 4f
                                )
                            )
                        )
                    }
                }
            }
        }

        if (showBrandName) {
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Personoha",
                style = MaterialTheme.typography.headlineMedium.copy(fontFamily = FontFamily.Serif),
                color = LightGold
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftSage
                )
            }
        }
    }
}

private fun DrawScope.drawLaurelWreath(
    center: Offset,
    radius: Float,
    goldLight: Color,
    goldDeep: Color
) {
    val leafBrush = Brush.linearGradient(listOf(WarmIvory, goldLight, goldDeep, Color(0xFFB98B32)))
    val stemStroke = Stroke(width = (radius * 0.018f).coerceAtLeast(0.9f), cap = StrokeCap.Round)
    val veinWidth = (radius * 0.010f).coerceAtLeast(0.6f)

    // Thin curved golden stems along left & right sides
    drawArc(
        color = goldDeep.copy(alpha = 0.85f),
        startAngle = 100f,
        sweepAngle = 86f,
        useCenter = false,
        topLeft = Offset(center.x - radius * 0.955f, center.y - radius * 0.955f),
        size = androidx.compose.ui.geometry.Size(radius * 1.91f, radius * 1.91f),
        style = stemStroke
    )
    drawArc(
        color = goldDeep.copy(alpha = 0.85f),
        startAngle = -6f,
        sweepAngle = 86f,
        useCenter = false,
        topLeft = Offset(center.x - radius * 0.955f, center.y - radius * 0.955f),
        size = androidx.compose.ui.geometry.Size(radius * 1.91f, radius * 1.91f),
        style = stemStroke
    )

    // Paired inner + outer pointed-oval leaves with fine golden center veins
    val steps = 8
    for (i in 0 until steps) {
        val t = i.toFloat() / (steps - 1)
        val leafSize = radius * (0.125f + 0.045f * sin(t * PI.toFloat()))

        // Left branch (102° -> 184°)
        val angleLeft = 102f + t * 82f
        val radLeft = angleLeft * (PI / 180.0).toFloat()
        val lx = center.x + cos(radLeft) * radius
        val ly = center.y + sin(radLeft) * radius

        rotate(degrees = angleLeft - 148f, pivot = Offset(lx, ly)) {
            val outer = Path().apply {
                moveTo(lx, ly - leafSize * 1.1f)
                quadraticTo(lx + leafSize * 0.44f, ly, lx, ly + leafSize * 0.9f)
                quadraticTo(lx - leafSize * 0.44f, ly, lx, ly - leafSize * 1.1f)
                close()
            }
            drawPath(outer, brush = leafBrush)
            drawLine(WarmIvory.copy(alpha = 0.55f), Offset(lx, ly - leafSize * 0.8f), Offset(lx, ly + leafSize * 0.65f), veinWidth, StrokeCap.Round)
        }
        val lix = center.x + cos(radLeft) * (radius * 0.91f)
        val liy = center.y + sin(radLeft) * (radius * 0.91f)
        rotate(degrees = angleLeft - 110f, pivot = Offset(lix, liy)) {
            val inner = Path().apply {
                moveTo(lix, liy - leafSize * 0.85f)
                quadraticTo(lix + leafSize * 0.38f, liy, lix, liy + leafSize * 0.75f)
                quadraticTo(lix - leafSize * 0.38f, liy, lix, liy - leafSize * 0.85f)
                close()
            }
            drawPath(inner, brush = leafBrush)
            drawLine(WarmIvory.copy(alpha = 0.50f), Offset(lix, liy - leafSize * 0.6f), Offset(lix, liy + leafSize * 0.5f), veinWidth, StrokeCap.Round)
        }

        // Right branch (78° -> -4°)
        val angleRight = 78f - t * 82f
        val radRight = angleRight * (PI / 180.0).toFloat()
        val rx = center.x + cos(radRight) * radius
        val ry = center.y + sin(radRight) * radius

        rotate(degrees = angleRight - 32f, pivot = Offset(rx, ry)) {
            val outer = Path().apply {
                moveTo(rx, ry - leafSize * 1.1f)
                quadraticTo(rx + leafSize * 0.44f, ry, rx, ry + leafSize * 0.9f)
                quadraticTo(rx - leafSize * 0.44f, ry, rx, ry - leafSize * 1.1f)
                close()
            }
            drawPath(outer, brush = leafBrush)
            drawLine(WarmIvory.copy(alpha = 0.55f), Offset(rx, ry - leafSize * 0.8f), Offset(rx, ry + leafSize * 0.65f), veinWidth, StrokeCap.Round)
        }
        val rix = center.x + cos(radRight) * (radius * 0.91f)
        val riy = center.y + sin(radRight) * (radius * 0.91f)
        rotate(degrees = angleRight - 70f, pivot = Offset(rix, riy)) {
            val inner = Path().apply {
                moveTo(rix, riy - leafSize * 0.85f)
                quadraticTo(rix + leafSize * 0.38f, riy, rix, riy + leafSize * 0.75f)
                quadraticTo(rix - leafSize * 0.38f, riy, rix, riy - leafSize * 0.85f)
                close()
            }
            drawPath(inner, brush = leafBrush)
            drawLine(WarmIvory.copy(alpha = 0.50f), Offset(rix, riy - leafSize * 0.6f), Offset(rix, riy + leafSize * 0.5f), veinWidth, StrokeCap.Round)
        }
    }
}

private fun DrawScope.drawFourPointSparkle(
    center: Offset,
    radius: Float,
    color: Color
) {
    val inner = radius * 0.24f
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + inner, center.y - inner)
        lineTo(center.x + radius, center.y)
        lineTo(center.x + inner, center.y + inner)
        lineTo(center.x, center.y + radius)
        lineTo(center.x - inner, center.y + inner)
        lineTo(center.x - radius, center.y)
        lineTo(center.x - inner, center.y - inner)
        close()
    }
    drawPath(path = path, color = color)
}

@Composable
fun PersonohaBrandMark(
    size: Dp = 64.dp,
    showWordmark: Boolean = false
) {
    PersonohaLogo(
        size = size,
        showGlow = true,
        animated = true,
        entranceAnimated = false,
        showBrandName = showWordmark
    )
}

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

val LocalOpenDrawer = compositionLocalOf<(() -> Unit)?> { null }

@Composable
fun PersonohaTopBar(
    title: String,
    eyebrow: String? = null,
    onBack: (() -> Unit)? = null,
    onMenuClick: (() -> Unit)? = LocalOpenDrawer.current,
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
                    PersonohaLineIcon(PersonohaIcon.BACK, LuxuryGold, size = 18.dp)
                }
            }
            Spacer(Modifier.width(12.dp))
        } else if (onMenuClick != null) {
            Surface(
                onClick = onMenuClick,
                shape = CircleShape,
                color = CardEmeraldDeep,
                border = BorderStroke(1.dp, GoldBorder),
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    PersonohaLineIcon(PersonohaIcon.MENU, LuxuryGold, size = 18.dp)
                }
            }
            Spacer(Modifier.width(10.dp))
            PersonohaLogo(
                size = 34.dp,
                showGlow = false,
                animated = true,
                showBrandName = false
            )
            Spacer(Modifier.width(10.dp))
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
