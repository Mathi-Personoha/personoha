package com.example.personoha.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.personoha.ui.theme.CardEmeraldDeep
import com.example.personoha.ui.theme.DarkForest
import com.example.personoha.ui.theme.DarkestEmerald
import com.example.personoha.ui.theme.DeepEmerald
import com.example.personoha.ui.theme.LightGold
import com.example.personoha.ui.theme.LuxuryGold
import com.example.personoha.ui.theme.MintAccent
import com.example.personoha.ui.theme.SoftGold

enum class PersonohaIcon {
    HOME, GROWTH, JOURNAL, PROGRESS, PROFILE,
    BACK, CHEVRON_RIGHT, CHECK, PLUS, SPARKLES,
    CROWN, LOCK, EYE, EYE_OFF, MAIL, USER,
    SHIELD, BELL, CLOCK, SETTINGS, LOGOUT, TRASH,
    MIC, PLAY, STOP, WAVE, HEART, COMPASS,
    STAR, TROPHY, FLAME, CALENDAR, EDIT, INFO,
    PALETTE, SHIRT, MESSAGE, TARGET, ARROW_RIGHT
}

@Composable
fun PersonohaLineIcon(
    icon: PersonohaIcon,
    color: Color = LuxuryGold,
    size: Dp = 22.dp,
    strokeWidthDp: Dp = 1.7.dp,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = Stroke(
            width = strokeWidthDp.toPx(),
            cap = StrokeCap.Round,
            join = StrokeJoin.Round
        )

        when (icon) {
            PersonohaIcon.HOME -> {
                val p = Path().apply {
                    moveTo(w * 0.16f, h * 0.48f)
                    lineTo(w * 0.50f, h * 0.18f)
                    lineTo(w * 0.84f, h * 0.48f)
                    moveTo(w * 0.25f, h * 0.42f)
                    lineTo(w * 0.25f, h * 0.82f)
                    lineTo(w * 0.75f, h * 0.82f)
                    lineTo(w * 0.75f, h * 0.42f)
                }
                drawPath(p, color, style = stroke)
                drawLine(color, Offset(w * 0.42f, h * 0.82f), Offset(w * 0.42f, h * 0.60f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.58f, h * 0.82f), Offset(w * 0.58f, h * 0.60f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.42f, h * 0.60f), Offset(w * 0.58f, h * 0.60f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.GROWTH -> {
                val stem = Path().apply {
                    moveTo(w * 0.50f, h * 0.84f)
                    cubicTo(w * 0.50f, h * 0.60f, w * 0.52f, h * 0.42f, w * 0.50f, h * 0.22f)
                }
                val leftLeaf = Path().apply {
                    moveTo(w * 0.50f, h * 0.64f)
                    cubicTo(w * 0.24f, h * 0.64f, w * 0.18f, h * 0.44f, w * 0.22f, h * 0.36f)
                    cubicTo(w * 0.34f, h * 0.36f, w * 0.48f, h * 0.48f, w * 0.50f, h * 0.64f)
                }
                val rightLeaf = Path().apply {
                    moveTo(w * 0.50f, h * 0.48f)
                    cubicTo(w * 0.76f, h * 0.48f, w * 0.82f, h * 0.28f, w * 0.78f, h * 0.20f)
                    cubicTo(w * 0.66f, h * 0.20f, w * 0.52f, h * 0.32f, w * 0.50f, h * 0.48f)
                }
                drawPath(stem, color, style = stroke)
                drawPath(leftLeaf, color, style = stroke)
                drawPath(rightLeaf, color, style = stroke)
            }

            PersonohaIcon.JOURNAL -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.22f, h * 0.16f),
                    size = Size(w * 0.56f, h * 0.68f),
                    cornerRadius = CornerRadius(w * 0.10f),
                    style = stroke
                )
                drawLine(color, Offset(w * 0.34f, h * 0.16f), Offset(w * 0.34f, h * 0.84f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.44f, h * 0.36f), Offset(w * 0.66f, h * 0.36f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.44f, h * 0.52f), Offset(w * 0.66f, h * 0.52f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.44f, h * 0.66f), Offset(w * 0.58f, h * 0.66f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.PROGRESS -> {
                drawLine(color, Offset(w * 0.18f, h * 0.80f), Offset(w * 0.84f, h * 0.80f), stroke.width, StrokeCap.Round)
                drawRoundRect(color, Offset(w * 0.24f, h * 0.54f), Size(w * 0.13f, h * 0.26f), CornerRadius(w * 0.04f), style = stroke)
                drawRoundRect(color, Offset(w * 0.44f, h * 0.36f), Size(w * 0.13f, h * 0.44f), CornerRadius(w * 0.04f), style = stroke)
                drawRoundRect(color, Offset(w * 0.64f, h * 0.22f), Size(w * 0.13f, h * 0.58f), CornerRadius(w * 0.04f), style = stroke)
            }

            PersonohaIcon.PROFILE, PersonohaIcon.USER -> {
                drawCircle(color, radius = w * 0.17f, center = Offset(w * 0.50f, h * 0.34f), style = stroke)
                val body = Path().apply {
                    moveTo(w * 0.20f, h * 0.82f)
                    cubicTo(w * 0.20f, h * 0.56f, w * 0.80f, h * 0.56f, w * 0.80f, h * 0.82f)
                }
                drawPath(body, color, style = stroke)
            }

            PersonohaIcon.BACK -> {
                val p = Path().apply {
                    moveTo(w * 0.62f, h * 0.22f)
                    lineTo(w * 0.32f, h * 0.50f)
                    lineTo(w * 0.62f, h * 0.78f)
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.CHEVRON_RIGHT -> {
                val p = Path().apply {
                    moveTo(w * 0.38f, h * 0.24f)
                    lineTo(w * 0.66f, h * 0.50f)
                    lineTo(w * 0.38f, h * 0.76f)
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.ARROW_RIGHT -> {
                drawLine(color, Offset(w * 0.20f, h * 0.50f), Offset(w * 0.78f, h * 0.50f), stroke.width, StrokeCap.Round)
                val p = Path().apply {
                    moveTo(w * 0.56f, h * 0.28f)
                    lineTo(w * 0.79f, h * 0.50f)
                    lineTo(w * 0.56f, h * 0.72f)
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.CHECK -> {
                val p = Path().apply {
                    moveTo(w * 0.22f, h * 0.52f)
                    lineTo(w * 0.42f, h * 0.72f)
                    lineTo(w * 0.79f, h * 0.28f)
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.PLUS -> {
                drawLine(color, Offset(w * 0.50f, h * 0.22f), Offset(w * 0.50f, h * 0.78f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.22f, h * 0.50f), Offset(w * 0.78f, h * 0.50f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.SPARKLES -> {
                val star = Path().apply {
                    moveTo(w * 0.50f, h * 0.14f)
                    quadraticTo(w * 0.53f, h * 0.47f, w * 0.84f, h * 0.50f)
                    quadraticTo(w * 0.53f, h * 0.53f, w * 0.50f, h * 0.86f)
                    quadraticTo(w * 0.47f, h * 0.53f, w * 0.16f, h * 0.50f)
                    quadraticTo(w * 0.47f, h * 0.47f, w * 0.50f, h * 0.14f)
                    close()
                }
                drawPath(star, color, style = stroke)
                drawCircle(color, w * 0.045f, Offset(w * 0.76f, h * 0.22f))
            }

            PersonohaIcon.CROWN -> {
                val crown = Path().apply {
                    moveTo(w * 0.16f, h * 0.72f)
                    lineTo(w * 0.22f, h * 0.34f)
                    lineTo(w * 0.38f, h * 0.50f)
                    lineTo(w * 0.50f, h * 0.24f)
                    lineTo(w * 0.62f, h * 0.50f)
                    lineTo(w * 0.78f, h * 0.34f)
                    lineTo(w * 0.84f, h * 0.72f)
                    close()
                }
                drawPath(crown, color, style = stroke)
                drawLine(color, Offset(w * 0.20f, h * 0.82f), Offset(w * 0.80f, h * 0.82f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.LOCK -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.24f, h * 0.46f),
                    size = Size(w * 0.52f, h * 0.36f),
                    cornerRadius = CornerRadius(w * 0.08f),
                    style = stroke
                )
                val shackle = Path().apply {
                    moveTo(w * 0.34f, h * 0.46f)
                    lineTo(w * 0.34f, h * 0.34f)
                    cubicTo(w * 0.34f, h * 0.14f, w * 0.66f, h * 0.14f, w * 0.66f, h * 0.34f)
                    lineTo(w * 0.66f, h * 0.46f)
                }
                drawPath(shackle, color, style = stroke)
                drawCircle(color, w * 0.045f, Offset(w * 0.50f, h * 0.63f))
            }

            PersonohaIcon.EYE, PersonohaIcon.EYE_OFF -> {
                val eye = Path().apply {
                    moveTo(w * 0.14f, h * 0.50f)
                    quadraticTo(w * 0.50f, h * 0.16f, w * 0.86f, h * 0.50f)
                    quadraticTo(w * 0.50f, h * 0.84f, w * 0.14f, h * 0.50f)
                    close()
                }
                drawPath(eye, color, style = stroke)
                drawCircle(color, w * 0.11f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                if (icon == PersonohaIcon.EYE_OFF) {
                    drawLine(color, Offset(w * 0.20f, h * 0.80f), Offset(w * 0.80f, h * 0.20f), stroke.width, StrokeCap.Round)
                }
            }

            PersonohaIcon.MAIL -> {
                drawRoundRect(
                    color = color,
                    topLeft = Offset(w * 0.16f, h * 0.26f),
                    size = Size(w * 0.68f, h * 0.48f),
                    cornerRadius = CornerRadius(w * 0.08f),
                    style = stroke
                )
                val flap = Path().apply {
                    moveTo(w * 0.18f, h * 0.30f)
                    lineTo(w * 0.50f, h * 0.55f)
                    lineTo(w * 0.82f, h * 0.30f)
                }
                drawPath(flap, color, style = stroke)
            }

            PersonohaIcon.SHIELD -> {
                val p = Path().apply {
                    moveTo(w * 0.50f, h * 0.14f)
                    lineTo(w * 0.80f, h * 0.26f)
                    lineTo(w * 0.80f, h * 0.52f)
                    cubicTo(w * 0.80f, h * 0.72f, w * 0.64f, h * 0.82f, w * 0.50f, h * 0.88f)
                    cubicTo(w * 0.36f, h * 0.82f, w * 0.20f, h * 0.72f, w * 0.20f, h * 0.52f)
                    lineTo(w * 0.20f, h * 0.26f)
                    close()
                }
                drawPath(p, color, style = stroke)
                val check = Path().apply {
                    moveTo(w * 0.38f, h * 0.50f)
                    lineTo(w * 0.47f, h * 0.59f)
                    lineTo(w * 0.64f, h * 0.40f)
                }
                drawPath(check, color, style = stroke)
            }

            PersonohaIcon.BELL -> {
                val p = Path().apply {
                    moveTo(w * 0.24f, h * 0.68f)
                    lineTo(w * 0.28f, h * 0.42f)
                    cubicTo(w * 0.28f, h * 0.18f, w * 0.72f, h * 0.18f, w * 0.72f, h * 0.42f)
                    lineTo(w * 0.76f, h * 0.68f)
                    close()
                }
                drawPath(p, color, style = stroke)
                drawLine(color, Offset(w * 0.18f, h * 0.68f), Offset(w * 0.82f, h * 0.68f), stroke.width, StrokeCap.Round)
                drawCircle(color, w * 0.06f, Offset(w * 0.50f, h * 0.79f), style = stroke)
            }

            PersonohaIcon.CLOCK -> {
                drawCircle(color, w * 0.34f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                drawLine(color, Offset(w * 0.50f, h * 0.30f), Offset(w * 0.50f, h * 0.52f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.50f, h * 0.52f), Offset(w * 0.64f, h * 0.60f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.SETTINGS -> {
                drawCircle(color, w * 0.14f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                drawCircle(color, w * 0.29f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                drawLine(color, Offset(w * 0.50f, h * 0.14f), Offset(w * 0.50f, h * 0.22f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.50f, h * 0.78f), Offset(w * 0.50f, h * 0.86f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.14f, h * 0.50f), Offset(w * 0.22f, h * 0.50f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.78f, h * 0.50f), Offset(w * 0.86f, h * 0.50f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.LOGOUT -> {
                val box = Path().apply {
                    moveTo(w * 0.48f, h * 0.22f)
                    lineTo(w * 0.22f, h * 0.22f)
                    lineTo(w * 0.22f, h * 0.78f)
                    lineTo(w * 0.48f, h * 0.78f)
                }
                drawPath(box, color, style = stroke)
                drawLine(color, Offset(w * 0.42f, h * 0.50f), Offset(w * 0.80f, h * 0.50f), stroke.width, StrokeCap.Round)
                val arrow = Path().apply {
                    moveTo(w * 0.66f, h * 0.34f)
                    lineTo(w * 0.82f, h * 0.50f)
                    lineTo(w * 0.66f, h * 0.66f)
                }
                drawPath(arrow, color, style = stroke)
            }

            PersonohaIcon.TRASH -> {
                drawLine(color, Offset(w * 0.22f, h * 0.30f), Offset(w * 0.78f, h * 0.30f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.38f, h * 0.20f), Offset(w * 0.62f, h * 0.20f), stroke.width, StrokeCap.Round)
                drawRoundRect(color, Offset(w * 0.28f, h * 0.30f), Size(w * 0.44f, h * 0.52f), CornerRadius(w * 0.06f), style = stroke)
                drawLine(color, Offset(w * 0.43f, h * 0.44f), Offset(w * 0.43f, h * 0.68f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.57f, h * 0.44f), Offset(w * 0.57f, h * 0.68f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.MIC -> {
                drawRoundRect(color, Offset(w * 0.37f, h * 0.16f), Size(w * 0.26f, h * 0.42f), CornerRadius(w * 0.13f), style = stroke)
                val arc = Path().apply {
                    moveTo(w * 0.24f, h * 0.46f)
                    cubicTo(w * 0.24f, h * 0.74f, w * 0.76f, h * 0.74f, w * 0.76f, h * 0.46f)
                }
                drawPath(arc, color, style = stroke)
                drawLine(color, Offset(w * 0.50f, h * 0.68f), Offset(w * 0.50f, h * 0.84f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.34f, h * 0.84f), Offset(w * 0.66f, h * 0.84f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.PLAY -> {
                val tri = Path().apply {
                    moveTo(w * 0.32f, h * 0.22f)
                    lineTo(w * 0.78f, h * 0.50f)
                    lineTo(w * 0.32f, h * 0.78f)
                    close()
                }
                drawPath(tri, color, style = stroke)
            }

            PersonohaIcon.STOP -> {
                drawRoundRect(color, Offset(w * 0.28f, h * 0.28f), Size(w * 0.44f, h * 0.44f), CornerRadius(w * 0.08f), style = stroke)
            }

            PersonohaIcon.WAVE -> {
                drawLine(color, Offset(w * 0.20f, h * 0.44f), Offset(w * 0.20f, h * 0.56f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.35f, h * 0.28f), Offset(w * 0.35f, h * 0.72f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.50f, h * 0.18f), Offset(w * 0.50f, h * 0.82f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.65f, h * 0.32f), Offset(w * 0.65f, h * 0.68f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.80f, h * 0.42f), Offset(w * 0.80f, h * 0.58f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.HEART -> {
                val p = Path().apply {
                    moveTo(w * 0.50f, h * 0.80f)
                    cubicTo(w * 0.14f, h * 0.56f, w * 0.14f, h * 0.24f, w * 0.36f, h * 0.24f)
                    cubicTo(w * 0.44f, h * 0.24f, w * 0.48f, h * 0.30f, w * 0.50f, h * 0.35f)
                    cubicTo(w * 0.52f, h * 0.30f, w * 0.56f, h * 0.24f, w * 0.64f, h * 0.24f)
                    cubicTo(w * 0.86f, h * 0.24f, w * 0.86f, h * 0.56f, w * 0.50f, h * 0.80f)
                    close()
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.COMPASS -> {
                drawCircle(color, w * 0.34f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                val needle = Path().apply {
                    moveTo(w * 0.62f, h * 0.38f)
                    lineTo(w * 0.54f, h * 0.56f)
                    lineTo(w * 0.38f, h * 0.62f)
                    lineTo(w * 0.46f, h * 0.44f)
                    close()
                }
                drawPath(needle, color, style = stroke)
            }

            PersonohaIcon.STAR -> {
                val p = Path().apply {
                    moveTo(w * 0.50f, h * 0.16f)
                    lineTo(w * 0.60f, h * 0.38f)
                    lineTo(w * 0.84f, h * 0.40f)
                    lineTo(w * 0.66f, h * 0.56f)
                    lineTo(w * 0.72f, h * 0.80f)
                    lineTo(w * 0.50f, h * 0.67f)
                    lineTo(w * 0.28f, h * 0.80f)
                    lineTo(w * 0.34f, h * 0.56f)
                    lineTo(w * 0.16f, h * 0.40f)
                    lineTo(w * 0.40f, h * 0.38f)
                    close()
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.TROPHY -> {
                val cup = Path().apply {
                    moveTo(w * 0.28f, h * 0.20f)
                    lineTo(w * 0.72f, h * 0.20f)
                    lineTo(w * 0.68f, h * 0.48f)
                    cubicTo(w * 0.66f, h * 0.62f, w * 0.34f, h * 0.62f, w * 0.32f, h * 0.48f)
                    close()
                }
                drawPath(cup, color, style = stroke)
                drawLine(color, Offset(w * 0.50f, h * 0.58f), Offset(w * 0.50f, h * 0.78f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.34f, h * 0.80f), Offset(w * 0.66f, h * 0.80f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.FLAME -> {
                val p = Path().apply {
                    moveTo(w * 0.50f, h * 0.16f)
                    cubicTo(w * 0.78f, h * 0.38f, w * 0.80f, h * 0.68f, w * 0.50f, h * 0.84f)
                    cubicTo(w * 0.20f, h * 0.68f, w * 0.22f, h * 0.42f, w * 0.42f, h * 0.30f)
                    cubicTo(w * 0.42f, h * 0.44f, w * 0.56f, h * 0.38f, w * 0.50f, h * 0.16f)
                    close()
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.CALENDAR -> {
                drawRoundRect(color, Offset(w * 0.18f, h * 0.24f), Size(w * 0.64f, h * 0.58f), CornerRadius(w * 0.08f), style = stroke)
                drawLine(color, Offset(w * 0.18f, h * 0.42f), Offset(w * 0.82f, h * 0.42f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.34f, h * 0.16f), Offset(w * 0.34f, h * 0.30f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.66f, h * 0.16f), Offset(w * 0.66f, h * 0.30f), stroke.width, StrokeCap.Round)
                drawCircle(color, w * 0.04f, Offset(w * 0.36f, h * 0.58f))
                drawCircle(color, w * 0.04f, Offset(w * 0.50f, h * 0.58f))
                drawCircle(color, w * 0.04f, Offset(w * 0.64f, h * 0.58f))
            }

            PersonohaIcon.EDIT -> {
                val p = Path().apply {
                    moveTo(w * 0.24f, h * 0.76f)
                    lineTo(w * 0.28f, h * 0.58f)
                    lineTo(w * 0.66f, h * 0.20f)
                    lineTo(w * 0.80f, h * 0.34f)
                    lineTo(w * 0.42f, h * 0.72f)
                    close()
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.INFO -> {
                drawCircle(color, w * 0.34f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                drawLine(color, Offset(w * 0.50f, h * 0.46f), Offset(w * 0.50f, h * 0.68f), stroke.width, StrokeCap.Round)
                drawCircle(color, w * 0.035f, Offset(w * 0.50f, h * 0.34f))
            }

            PersonohaIcon.PALETTE -> {
                drawCircle(color, w * 0.34f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                drawCircle(color, w * 0.055f, Offset(w * 0.38f, h * 0.40f))
                drawCircle(color, w * 0.055f, Offset(w * 0.54f, h * 0.34f))
                drawCircle(color, w * 0.055f, Offset(w * 0.64f, h * 0.48f))
                drawCircle(color, w * 0.06f, Offset(w * 0.46f, h * 0.64f), style = stroke)
            }

            PersonohaIcon.SHIRT -> {
                val p = Path().apply {
                    moveTo(w * 0.34f, h * 0.20f)
                    lineTo(w * 0.16f, h * 0.34f)
                    lineTo(w * 0.24f, h * 0.48f)
                    lineTo(w * 0.32f, h * 0.42f)
                    lineTo(w * 0.32f, h * 0.80f)
                    lineTo(w * 0.68f, h * 0.80f)
                    lineTo(w * 0.68f, h * 0.42f)
                    lineTo(w * 0.76f, h * 0.48f)
                    lineTo(w * 0.84f, h * 0.34f)
                    lineTo(w * 0.66f, h * 0.20f)
                    quadraticTo(w * 0.50f, h * 0.34f, w * 0.34f, h * 0.20f)
                    close()
                }
                drawPath(p, color, style = stroke)
            }

            PersonohaIcon.MESSAGE -> {
                val p = Path().apply {
                    moveTo(w * 0.20f, h * 0.24f)
                    lineTo(w * 0.80f, h * 0.24f)
                    lineTo(w * 0.80f, h * 0.64f)
                    lineTo(w * 0.42f, h * 0.64f)
                    lineTo(w * 0.24f, h * 0.80f)
                    lineTo(w * 0.24f, h * 0.64f)
                    lineTo(w * 0.20f, h * 0.64f)
                    close()
                }
                drawPath(p, color, style = stroke)
                drawLine(color, Offset(w * 0.34f, h * 0.40f), Offset(w * 0.66f, h * 0.40f), stroke.width, StrokeCap.Round)
                drawLine(color, Offset(w * 0.34f, h * 0.51f), Offset(w * 0.56f, h * 0.51f), stroke.width, StrokeCap.Round)
            }

            PersonohaIcon.TARGET -> {
                drawCircle(color, w * 0.34f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                drawCircle(color, w * 0.20f, Offset(w * 0.50f, h * 0.50f), style = stroke)
                drawCircle(color, w * 0.06f, Offset(w * 0.50f, h * 0.50f))
            }
        }
    }
}

@Composable
fun MountainSunsetIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                listOf(
                    Color(0xFF032D27),
                    Color(0xFF0B4D3E),
                    Color(0xFF3E4B33),
                    Color(0xFF1A382F)
                )
            )
        )

        val sunCenter = Offset(w * 0.50f, h * 0.46f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(LightGold.copy(alpha = 0.52f), LuxuryGold.copy(alpha = 0.16f), Color.Transparent),
                center = sunCenter,
                radius = w * 0.42f
            ),
            radius = w * 0.42f,
            center = sunCenter
        )
        drawCircle(
            brush = Brush.verticalGradient(listOf(LightGold, LuxuryGold)),
            radius = h * 0.17f,
            center = sunCenter
        )

        listOf(
            Offset(0.18f, 0.20f), Offset(0.32f, 0.14f), Offset(0.68f, 0.16f),
            Offset(0.82f, 0.26f), Offset(0.24f, 0.34f), Offset(0.76f, 0.36f)
        ).forEachIndexed { idx, pt ->
            drawCircle(
                color = SoftGold.copy(alpha = if (idx % 2 == 0) 0.7f else 0.4f),
                radius = if (idx % 2 == 0) 2.2.dp.toPx() else 1.5.dp.toPx(),
                center = Offset(w * pt.x, h * pt.y)
            )
        }

        val farRidge = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.62f)
            lineTo(w * 0.22f, h * 0.44f)
            lineTo(w * 0.40f, h * 0.58f)
            lineTo(w * 0.62f, h * 0.38f)
            lineTo(w * 0.82f, h * 0.54f)
            lineTo(w, h * 0.45f)
            lineTo(w, h)
            close()
        }
        drawPath(farRidge, Color(0xFF0A3A31))

        val midRidge = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.72f)
            lineTo(w * 0.28f, h * 0.54f)
            lineTo(w * 0.52f, h * 0.66f)
            lineTo(w * 0.74f, h * 0.50f)
            lineTo(w, h * 0.66f)
            lineTo(w, h)
            close()
        }
        drawPath(midRidge, Color(0xFF052E27))

        val rimStroke = Path().apply {
            moveTo(0f, h * 0.72f)
            lineTo(w * 0.28f, h * 0.54f)
            lineTo(w * 0.52f, h * 0.66f)
            lineTo(w * 0.74f, h * 0.50f)
            lineTo(w, h * 0.66f)
        }
        drawPath(rimStroke, LuxuryGold.copy(alpha = 0.40f), style = Stroke(width = 1.2.dp.toPx()))

        val plateau = Path().apply {
            moveTo(0f, h)
            lineTo(0f, h * 0.84f)
            quadraticTo(w * 0.50f, h * 0.68f, w, h * 0.84f)
            lineTo(w, h)
            close()
        }
        drawPath(plateau, DarkestEmerald)

        val cx = w * 0.50f
        val base = h * 0.765f
        drawCircle(color = DarkestEmerald, radius = h * 0.048f, center = Offset(cx, base - h * 0.145f))
        drawCircle(
            color = LightGold.copy(alpha = 0.55f),
            radius = h * 0.052f,
            center = Offset(cx, base - h * 0.145f),
            style = Stroke(width = 1.1.dp.toPx())
        )
        val person = Path().apply {
            moveTo(cx - h * 0.095f, base)
            quadraticTo(cx - h * 0.075f, base - h * 0.095f, cx - h * 0.028f, base - h * 0.10f)
            lineTo(cx + h * 0.028f, base - h * 0.10f)
            quadraticTo(cx + h * 0.075f, base - h * 0.095f, cx + h * 0.095f, base)
            close()
        }
        drawPath(person, DarkestEmerald)
        drawPath(person, LuxuryGold.copy(alpha = 0.42f), style = Stroke(width = 1.dp.toPx()))
    }
}

@Composable
fun GrowthPlanIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f

        drawCircle(
            brush = Brush.radialGradient(listOf(LightGold.copy(alpha = 0.25f), Color.Transparent)),
            radius = minOf(w, h) * 0.48f,
            center = Offset(cx, cy)
        )
        drawCircle(LuxuryGold.copy(alpha = 0.35f), minOf(w, h) * 0.38f, Offset(cx, cy), style = Stroke(1.2.dp.toPx()))
        drawCircle(MintAccent.copy(alpha = 0.28f), minOf(w, h) * 0.28f, Offset(cx, cy), style = Stroke(1.dp.toPx()))

        val stroke = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        val centerPetal = Path().apply {
            moveTo(cx, cy + h * 0.22f)
            cubicTo(cx - w * 0.14f, cy, cx - w * 0.10f, cy - h * 0.22f, cx, cy - h * 0.28f)
            cubicTo(cx + w * 0.10f, cy - h * 0.22f, cx + w * 0.14f, cy, cx, cy + h * 0.22f)
        }
        val leftPetal = Path().apply {
            moveTo(cx, cy + h * 0.22f)
            cubicTo(cx - w * 0.28f, cy + h * 0.14f, cx - w * 0.30f, cy - h * 0.08f, cx - w * 0.20f, cy - h * 0.14f)
            cubicTo(cx - w * 0.08f, cy - h * 0.06f, cx - w * 0.04f, cy + h * 0.08f, cx, cy + h * 0.22f)
        }
        val rightPetal = Path().apply {
            moveTo(cx, cy + h * 0.22f)
            cubicTo(cx + w * 0.28f, cy + h * 0.14f, cx + w * 0.30f, cy - h * 0.08f, cx + w * 0.20f, cy - h * 0.14f)
            cubicTo(cx + w * 0.08f, cy - h * 0.06f, cx + w * 0.04f, cy + h * 0.08f, cx, cy + h * 0.22f)
        }
        drawPath(leftPetal, LuxuryGold.copy(alpha = 0.85f), style = stroke)
        drawPath(rightPetal, LuxuryGold.copy(alpha = 0.85f), style = stroke)
        drawPath(centerPetal, LightGold, style = stroke)
        drawCircle(MintAccent, 4.dp.toPx(), Offset(cx, cy - h * 0.34f))
    }
}

@Composable
fun PersonalityAuraIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.38f

        drawCircle(
            brush = Brush.radialGradient(listOf(MintAccent.copy(alpha = 0.24f), LuxuryGold.copy(alpha = 0.10f), Color.Transparent)),
            radius = minOf(w, h) * 0.49f,
            center = Offset(cx, cy)
        )
        drawCircle(LuxuryGold.copy(alpha = 0.55f), r, Offset(cx, cy), style = Stroke(1.6.dp.toPx()))
        drawCircle(CardEmeraldDeep, r * 0.78f, Offset(cx, cy))

        val diamond = Path().apply {
            moveTo(cx, cy - r * 0.65f)
            lineTo(cx + r * 0.58f, cy)
            lineTo(cx, cy + r * 0.65f)
            lineTo(cx - r * 0.58f, cy)
            close()
        }
        drawPath(diamond, LightGold.copy(alpha = 0.18f))
        drawPath(diamond, LightGold, style = Stroke(1.8.dp.toPx(), join = StrokeJoin.Round))

        val inner = Path().apply {
            moveTo(cx, cy - r * 0.36f)
            lineTo(cx + r * 0.32f, cy)
            lineTo(cx, cy + r * 0.36f)
            lineTo(cx - r * 0.32f, cy)
            close()
        }
        drawPath(inner, MintAccent.copy(alpha = 0.9f), style = Stroke(1.5.dp.toPx()))
        drawCircle(LightGold, 4.dp.toPx(), Offset(cx, cy))
    }
}

@Composable
fun AiMentorIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val r = minOf(w, h) * 0.36f

        drawCircle(
            brush = Brush.radialGradient(listOf(MintAccent.copy(alpha = 0.32f), Color.Transparent)),
            radius = minOf(w, h) * 0.5f,
            center = Offset(cx, cy)
        )
        drawCircle(
            brush = Brush.linearGradient(listOf(DarkForest, DeepEmerald)),
            radius = r,
            center = Offset(cx, cy)
        )
        drawCircle(LuxuryGold, r, Offset(cx, cy), style = Stroke(2.dp.toPx()))
        drawCircle(MintAccent.copy(alpha = 0.6f), r * 1.18f, Offset(cx, cy), style = Stroke(1.dp.toPx()))

        val spark = Path().apply {
            moveTo(cx, cy - r * 0.52f)
            quadraticTo(cx + r * 0.08f, cy - r * 0.08f, cx + r * 0.52f, cy)
            quadraticTo(cx + r * 0.08f, cy + r * 0.08f, cx, cy + r * 0.52f)
            quadraticTo(cx - r * 0.08f, cy + r * 0.08f, cx - r * 0.52f, cy)
            quadraticTo(cx - r * 0.08f, cy - r * 0.08f, cx, cy - r * 0.52f)
            close()
        }
        drawPath(spark, LightGold)
        drawCircle(MintAccent, 3.5.dp.toPx(), Offset(cx + r * 0.56f, cy - r * 0.50f))
        drawCircle(SoftGold, 2.5.dp.toPx(), Offset(cx - r * 0.62f, cy + r * 0.42f))
    }
}
