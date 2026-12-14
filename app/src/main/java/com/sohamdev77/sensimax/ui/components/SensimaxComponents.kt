package com.sohamdev77.sensimax.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sohamdev77.sensimax.model.DeveloperInfo
import com.sohamdev77.sensimax.ui.theme.SensimaxColors
import kotlin.math.roundToInt

/**
 * Custom vector crosshair + precision bolt emblem for Sensimax.
 */
@Composable
fun SensimaxLogo(
    modifier: Modifier = Modifier,
    size: Dp = 64.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        SensimaxColors.ElectricCyan.copy(alpha = 0.22f),
                        SensimaxColors.CardDark
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size * 0.78f)) {
            val w = this.size.width
            val h = this.size.height
            val cx = w / 2f
            val cy = h / 2f
            val radius = w * 0.38f

            drawCircle(
                color = SensimaxColors.ElectricCyan,
                radius = radius,
                center = Offset(cx, cy),
                style = Stroke(width = w * 0.06f)
            )

            val tickLen = w * 0.12f
            val stroke = w * 0.06f
            drawLine(SensimaxColors.NeonEmerald, Offset(cx, cy - radius - tickLen * 0.5f), Offset(cx, cy - radius + tickLen * 0.5f), stroke, StrokeCap.Round)
            drawLine(SensimaxColors.NeonEmerald, Offset(cx, cy + radius - tickLen * 0.5f), Offset(cx, cy + radius + tickLen * 0.5f), stroke, StrokeCap.Round)
            drawLine(SensimaxColors.NeonEmerald, Offset(cx - radius - tickLen * 0.5f, cy), Offset(cx - radius + tickLen * 0.5f, cy), stroke, StrokeCap.Round)
            drawLine(SensimaxColors.NeonEmerald, Offset(cx + radius - tickLen * 0.5f, cy), Offset(cx + radius + tickLen * 0.5f, cy), stroke, StrokeCap.Round)

            val bolt = Path().apply {
                moveTo(w * 0.58f, h * 0.28f)
                lineTo(w * 0.39f, h * 0.28f)
                lineTo(w * 0.33f, h * 0.48f)
                lineTo(w * 0.50f, h * 0.48f)
                lineTo(w * 0.41f, h * 0.72f)
                lineTo(w * 0.61f, h * 0.72f)
                lineTo(w * 0.67f, h * 0.52f)
                lineTo(w * 0.50f, h * 0.52f)
                close()
            }
            drawPath(path = bolt, color = SensimaxColors.ElectricCyan)
        }
    }
}

@Composable
fun SensimaxCard(
    modifier: Modifier = Modifier,
    accentBorder: Color = SensimaxColors.CardBorder,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SensimaxColors.CardDark),
        border = BorderStroke(1.dp, accentBorder)
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
fun SensitivitySliderRow(
    label: String,
    value: Int,
    valueRange: ClosedFloatingPointRange<Float> = 1f..100f,
    unit: String = "%",
    accentColor: Color = SensimaxColors.ElectricCyan,
    onValueChange: (Int) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                color = SensimaxColors.TextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = accentColor.copy(alpha = 0.14f)
            ) {
                Text(
                    text = "$value$unit",
                    color = accentColor,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
        Slider(
            value = value.toFloat().coerceIn(valueRange.start, valueRange.endInclusive),
            onValueChange = { onValueChange(it.roundToInt()) },
            valueRange = valueRange,
            colors = SliderDefaults.colors(
                thumbColor = accentColor,
                activeTrackColor = accentColor,
                inactiveTrackColor = SensimaxColors.CardBorder
            )
        )
    }
}

@Composable
fun StatBadge(
    label: String,
    value: String,
    accent: Color = SensimaxColors.ElectricCyan,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = SensimaxColors.SurfaceDark,
        border = BorderStroke(1.dp, SensimaxColors.CardBorder)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = label,
                color = SensimaxColors.TextMuted,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                color = accent,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * Subtle, tasteful developer attribution footer used across primary screens.
 */
@Composable
fun AttributionFooter(
    onDeveloperClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .let { base ->
                if (onDeveloperClick != null) base.clickable { onDeveloperClick() } else base
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = DeveloperInfo.DESIGNED_AND_DEVELOPED,
            color = SensimaxColors.TextMuted,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = DeveloperInfo.GITHUB_LABEL,
            color = SensimaxColors.ElectricCyan.copy(alpha = 0.78f),
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
    }
}

