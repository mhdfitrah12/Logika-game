package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.HotspotIconType
import com.example.data.model.RoomHotspot
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.Burgundy
import com.example.ui.theme.CharcoalBlack
import com.example.ui.theme.CrimsonSeal
import com.example.ui.theme.DarkNavy
import com.example.ui.theme.DeepSlate
import com.example.ui.theme.EmeraldLogic
import com.example.ui.theme.IvoryWhite
import com.example.ui.theme.MidnightBlue
import com.example.ui.theme.OutlineGoldMuted
import com.example.ui.theme.SoftGold
import kotlin.math.roundToInt

@Composable
fun LogicCrystalCanvas(
    modifier: Modifier = Modifier,
    restoredRatio: Float = 1f
) {
    val infiniteTransition = rememberInfiniteTransition(label = "crystal_glow")
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val radius = minOf(w, h) * 0.42f

        // Radial Aura
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    AntiqueGold.copy(alpha = (0.28f * restoredRatio + 0.08f) * pulse.coerceAtMost(1.05f)),
                    Burgundy.copy(alpha = 0.14f),
                    Color.Transparent
                ),
                center = Offset(cx, cy),
                radius = radius * 1.25f
            ),
            radius = radius * 1.25f,
            center = Offset(cx, cy)
        )

        // Outer Brass Detective Ring
        drawCircle(
            color = AntiqueGold.copy(alpha = 0.65f),
            radius = radius * 0.94f,
            center = Offset(cx, cy),
            style = Stroke(width = 3.dp.toPx())
        )
        drawCircle(
            color = OutlineGoldMuted,
            radius = radius * 0.82f,
            center = Offset(cx, cy),
            style = Stroke(width = 1.2.dp.toPx())
        )

        // Crystal Silhouette
        val top = Offset(cx, cy - radius * 0.72f)
        val upperLeft = Offset(cx - radius * 0.40f, cy - radius * 0.25f)
        val upperRight = Offset(cx + radius * 0.40f, cy - radius * 0.25f)
        val lowerLeft = Offset(cx - radius * 0.34f, cy + radius * 0.32f)
        val lowerRight = Offset(cx + radius * 0.34f, cy + radius * 0.32f)
        val bottom = Offset(cx, cy + radius * 0.74f)

        val crystalPath = Path().apply {
            moveTo(top.x, top.y)
            lineTo(upperRight.x, upperRight.y)
            lineTo(lowerRight.x, lowerRight.y)
            lineTo(bottom.x, bottom.y)
            lineTo(lowerLeft.x, lowerLeft.y)
            lineTo(upperLeft.x, upperLeft.y)
            close()
        }

        drawPath(
            path = crystalPath,
            brush = Brush.linearGradient(
                colors = listOf(
                    SoftGold.copy(alpha = 0.92f),
                    AntiqueGold,
                    Burgundy.copy(alpha = 0.85f)
                ),
                start = top,
                end = bottom
            )
        )

        // Crystal Facet Lines
        val innerCenterTop = Offset(cx, cy - radius * 0.28f)
        val innerCenterBottom = Offset(cx, cy + radius * 0.34f)
        val facetColor = IvoryWhite.copy(alpha = 0.55f)

        drawLine(facetColor, top, innerCenterTop, strokeWidth = 1.5.dp.toPx())
        drawLine(facetColor, upperLeft, innerCenterTop, strokeWidth = 1.2.dp.toPx())
        drawLine(facetColor, upperRight, innerCenterTop, strokeWidth = 1.2.dp.toPx())
        drawLine(facetColor, innerCenterTop, innerCenterBottom, strokeWidth = 1.4.dp.toPx())
        drawLine(facetColor, lowerLeft, innerCenterBottom, strokeWidth = 1.2.dp.toPx())
        drawLine(facetColor, lowerRight, innerCenterBottom, strokeWidth = 1.2.dp.toPx())
        drawLine(facetColor, bottom, innerCenterBottom, strokeWidth = 1.5.dp.toPx())
        drawPath(crystalPath, color = SoftGold, style = Stroke(width = 2.dp.toPx()))
    }
}

@Composable
fun CharacterPortraitCanvas(
    portraitId: String,
    modifier: Modifier = Modifier
) {
    val accentColor = when (portraitId) {
        "mentor" -> SoftGold
        "scientist" -> EmeraldLogic
        "guardian" -> CrimsonSeal
        "librarian" -> AntiqueGold
        "detective" -> SoftGold
        "dean" -> AntiqueGold
        else -> SoftGold
    }

    Canvas(
        modifier = modifier
            .clip(CircleShape)
            .background(
                Brush.radialGradient(
                    colors = listOf(DeepSlate, CharcoalBlack)
                )
            )
            .border(1.5.dp, AntiqueGold.copy(alpha = 0.7f), CircleShape)
    ) {
        val w = size.width
        val h = size.height
        val cx = w / 2f

        // Shoulders / Academic Robe or Coat
        val coatPath = Path().apply {
            moveTo(w * 0.14f, h)
            quadraticTo(w * 0.22f, h * 0.64f, cx, h * 0.63f)
            quadraticTo(w * 0.78f, h * 0.64f, w * 0.86f, h)
            close()
        }
        drawPath(
            path = coatPath,
            color = when (portraitId) {
                "guardian", "dean" -> Burgundy
                "scientist" -> Color(0xFF1F3B3A)
                else -> MidnightBlue
            }
        )
        drawPath(coatPath, color = accentColor.copy(alpha = 0.45f), style = Stroke(1.5.dp.toPx()))

        // Head
        drawCircle(
            color = Color(0xFFD9C3A5),
            radius = w * 0.18f,
            center = Offset(cx, h * 0.40f)
        )

        // Headwear / Hair silhouette
        when (portraitId) {
            "mentor", "librarian" -> {
                // Hijab / Academic shawl wrap
                val scarf = Path().apply {
                    moveTo(cx - w * 0.21f, h * 0.56f)
                    quadraticTo(cx - w * 0.24f, h * 0.19f, cx, h * 0.17f)
                    quadraticTo(cx + w * 0.24f, h * 0.19f, cx + w * 0.21f, h * 0.56f)
                    lineTo(cx + w * 0.15f, h * 0.42f)
                    quadraticTo(cx, h * 0.26f, cx - w * 0.15f, h * 0.42f)
                    close()
                }
                drawPath(scarf, color = if (portraitId == "mentor") Burgundy else Color(0xFF2B3F66))
            }
            "detective" -> {
                // Classic fedora brim + crown
                drawRoundRect(
                    color = CharcoalBlack,
                    topLeft = Offset(cx - w * 0.20f, h * 0.14f),
                    size = Size(w * 0.40f, h * 0.14f),
                    cornerRadius = CornerRadius(6f, 6f)
                )
                drawLine(
                    color = AntiqueGold,
                    start = Offset(cx - w * 0.27f, h * 0.28f),
                    end = Offset(cx + w * 0.27f, h * 0.28f),
                    strokeWidth = 3.dp.toPx()
                )
            }
            "dean" -> {
                // Academic mortarboard / crown cap
                val cap = Path().apply {
                    moveTo(cx, h * 0.10f)
                    lineTo(cx + w * 0.28f, h * 0.22f)
                    lineTo(cx, h * 0.30f)
                    lineTo(cx - w * 0.28f, h * 0.22f)
                    close()
                }
                drawPath(cap, color = CharcoalBlack)
                drawPath(cap, color = AntiqueGold, style = Stroke(1.4.dp.toPx()))
            }
            else -> {
                drawArc(
                    color = Color(0xFF2B2520),
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.19f, h * 0.20f),
                    size = Size(w * 0.38f, h * 0.28f)
                )
            }
        }

        // Spectacles / Monocle for scholar vibe
        if (portraitId in listOf("archivist", "scientist", "dean", "mentor")) {
            val eyeY = h * 0.40f
            drawCircle(
                color = SoftGold,
                radius = w * 0.055f,
                center = Offset(cx - w * 0.07f, eyeY),
                style = Stroke(1.2.dp.toPx())
            )
            drawCircle(
                color = SoftGold,
                radius = w * 0.055f,
                center = Offset(cx + w * 0.07f, eyeY),
                style = Stroke(1.2.dp.toPx())
            )
            drawLine(SoftGold, Offset(cx - w * 0.015f, eyeY), Offset(cx + w * 0.015f, eyeY), 1.2.dp.toPx())
        }
    }
}

@Composable
fun InteractiveRoomScene(
    levelId: Int,
    hotspots: List<RoomHotspot>,
    discoveredHotspotIds: Set<String>,
    onHotspotClick: (RoomHotspot) -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hotspot_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    BoxWithConstraints(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .border(1.5.dp, OutlineGoldMuted, RoundedCornerShape(16.dp))
            .background(CharcoalBlack)
    ) {
        val boxWidthPx = constraints.maxWidth.toFloat()
        val boxHeightPx = constraints.maxHeight.toFloat()

        // Architectural Room Illustration Canvas
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Background Gradient Atmosphere per Room
            val topColor = when (levelId) {
                3 -> Color(0xFF0A1E24)
                4 -> Color(0xFF10192D)
                6 -> Color(0xFF1D1520)
                8 -> Color(0xFF1B1228)
                else -> CharcoalBlack
            }
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(topColor, MidnightBlue, DarkNavy)
                )
            )

            // Floor Perspective
            val floorPath = Path().apply {
                moveTo(0f, h * 0.72f)
                lineTo(w, h * 0.72f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(floorPath, color = Color(0xFF0C1222))
            drawLine(OutlineGoldMuted.copy(alpha = 0.5f), Offset(0f, h * 0.72f), Offset(w, h * 0.72f), 1.5.dp.toPx())

            // Perspective Floor Grid Lines
            for (i in 1..5) {
                val xTop = w * (i / 6f)
                val xBottom = w * ((i - 3f) * 0.35f + 0.5f)
                drawLine(
                    color = OutlineGoldMuted.copy(alpha = 0.22f),
                    start = Offset(xTop, h * 0.72f),
                    end = Offset(xBottom, h),
                    strokeWidth = 1.dp.toPx()
                )
            }

            // Gothic Arch Windows on Back Wall
            for (idx in listOf(0.22f, 0.50f, 0.78f)) {
                val archW = w * 0.16f
                val archX = w * idx - archW / 2f
                val archPath = Path().apply {
                    moveTo(archX, h * 0.62f)
                    lineTo(archX, h * 0.25f)
                    quadraticTo(w * idx, h * 0.08f, archX + archW, h * 0.25f)
                    lineTo(archX + archW, h * 0.62f)
                    close()
                }
                drawPath(
                    archPath,
                    brush = Brush.verticalGradient(
                        listOf(AntiqueGold.copy(alpha = 0.15f), MidnightBlue.copy(alpha = 0.4f))
                    )
                )
                drawPath(archPath, color = OutlineGoldMuted.copy(alpha = 0.5f), style = Stroke(1.4.dp.toPx()))
            }

            // Room-specific silhouettes
            when (levelId) {
                1 -> {
                    // Chalkboard + Desk
                    drawRoundRect(
                        color = Color(0xFF152822),
                        topLeft = Offset(w * 0.56f, h * 0.24f),
                        size = Size(w * 0.28f, h * 0.24f),
                        cornerRadius = CornerRadius(6f, 6f)
                    )
                    drawRoundRect(
                        color = OutlineGoldMuted,
                        topLeft = Offset(w * 0.56f, h * 0.24f),
                        size = Size(w * 0.28f, h * 0.24f),
                        cornerRadius = CornerRadius(6f, 6f),
                        style = Stroke(2.dp.toPx())
                    )
                    drawRect(Color(0xFF3E2A1E), Offset(w * 0.12f, h * 0.60f), Size(w * 0.26f, h * 0.14f))
                }
                2 -> {
                    // Silver Mirror + Lockbox
                    drawOval(
                        color = SoftGold.copy(alpha = 0.18f),
                        topLeft = Offset(w * 0.14f, h * 0.22f),
                        size = Size(w * 0.16f, h * 0.34f)
                    )
                    drawOval(
                        color = SoftGold,
                        topLeft = Offset(w * 0.14f, h * 0.22f),
                        size = Size(w * 0.16f, h * 0.34f),
                        style = Stroke(2.dp.toPx())
                    )
                }
                3 -> {
                    // Lab flasks & terminal glow
                    drawRoundRect(
                        color = EmeraldLogic.copy(alpha = 0.18f),
                        topLeft = Offset(w * 0.42f, h * 0.28f),
                        size = Size(w * 0.24f, h * 0.26f),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    drawCircle(EmeraldLogic.copy(alpha = 0.35f), w * 0.05f, Offset(w * 0.20f, h * 0.56f))
                }
                4 -> {
                    // Bridge Chasm & Pillars
                    drawRect(Color(0xFF060912), Offset(0f, h * 0.72f), Size(w, h * 0.28f))
                    drawRect(DeepSlate, Offset(w * 0.16f, h * 0.34f), Size(w * 0.12f, h * 0.40f))
                    drawRect(DeepSlate, Offset(w * 0.72f, h * 0.34f), Size(w * 0.12f, h * 0.40f))
                    drawLine(AntiqueGold.copy(alpha = 0.6f), Offset(w * 0.28f, h * 0.62f), Offset(w * 0.72f, h * 0.62f), 3.dp.toPx())
                }
                5 -> {
                    // Truth Matrix Altar
                    drawRoundRect(
                        color = DeepSlate,
                        topLeft = Offset(w * 0.36f, h * 0.46f),
                        size = Size(w * 0.28f, h * 0.28f),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    drawRoundRect(
                        color = AntiqueGold.copy(alpha = 0.7f),
                        topLeft = Offset(w * 0.36f, h * 0.46f),
                        size = Size(w * 0.28f, h * 0.28f),
                        cornerRadius = CornerRadius(8f, 8f),
                        style = Stroke(1.6.dp.toPx())
                    )
                }
                6 -> {
                    // Bookshelf columns
                    for (bx in listOf(0.10f, 0.72f)) {
                        drawRect(Color(0xFF2C1E1A), Offset(w * bx, h * 0.18f), Size(w * 0.18f, h * 0.54f))
                        for (row in 1..4) {
                            val sy = h * (0.18f + row * 0.11f)
                            drawLine(OutlineGoldMuted, Offset(w * bx, sy), Offset(w * (bx + 0.18f), sy), 1.5.dp.toPx())
                        }
                    }
                }
                7 -> {
                    // Red String Evidence Board
                    drawRect(Color(0xFF271D1A), Offset(w * 0.14f, h * 0.22f), Size(w * 0.72f, h * 0.36f))
                    drawLine(CrimsonSeal, Offset(w * 0.25f, h * 0.32f), Offset(w * 0.52f, h * 0.46f), 2.dp.toPx())
                    drawLine(CrimsonSeal, Offset(w * 0.52f, h * 0.46f), Offset(w * 0.74f, h * 0.30f), 2.dp.toPx())
                    drawLine(AntiqueGold, Offset(w * 0.25f, h * 0.48f), Offset(w * 0.74f, h * 0.44f), 1.5.dp.toPx())
                }
                8 -> {
                    // Grand Crystal Pedestal & Dome Glow
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(AntiqueGold.copy(alpha = 0.38f), Color.Transparent),
                            center = Offset(w * 0.50f, h * 0.36f),
                            radius = w * 0.28f
                        ),
                        radius = w * 0.28f,
                        center = Offset(w * 0.50f, h * 0.36f)
                    )
                    drawRect(DeepSlate, Offset(w * 0.42f, h * 0.52f), Size(w * 0.16f, h * 0.22f))
                }
            }

            // Ambient Candle / Lantern Glows
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(AntiqueGold.copy(alpha = 0.20f), Color.Transparent),
                    center = Offset(w * 0.12f, h * 0.22f),
                    radius = w * 0.15f
                ),
                radius = w * 0.15f,
                center = Offset(w * 0.12f, h * 0.22f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(AntiqueGold.copy(alpha = 0.20f), Color.Transparent),
                    center = Offset(w * 0.88f, h * 0.22f),
                    radius = w * 0.15f
                ),
                radius = w * 0.15f,
                center = Offset(w * 0.88f, h * 0.22f)
            )
        }

        // Top-left Scene Caption Chip
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(10.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(CharcoalBlack.copy(alpha = 0.78f))
                .border(1.dp, OutlineGoldMuted, RoundedCornerShape(8.dp))
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(
                text = "Ketuk titik emas (${discoveredHotspotIds.size}/${hotspots.size} diperiksa)",
                style = MaterialTheme.typography.labelSmall,
                color = SoftGold
            )
        }

        // Interactive Hotspot Markers (48dp touch targets!)
        hotspots.forEach { hotspot ->
            val discovered = discoveredHotspotIds.contains(hotspot.id)
            val markerSizePx = with(androidx.compose.ui.platform.LocalDensity.current) { 52.dp.toPx() }
            val xOffset = (hotspot.relX * boxWidthPx - markerSizePx / 2f).roundToInt()
            val yOffset = (hotspot.relY * boxHeightPx - markerSizePx / 2f).roundToInt()

            Box(
                modifier = Modifier
                    .offset { IntOffset(xOffset, yOffset) }
                    .size(52.dp)
                    .clip(CircleShape)
                    .clickable { onHotspotClick(hotspot) }
                    .testTag("hotspot_${hotspot.id}"),
                contentAlignment = Alignment.Center
            ) {
                val ringScale = if (discovered) 1f else pulseScale
                Box(
                    modifier = Modifier
                        .size((40 * ringScale).dp)
                        .clip(CircleShape)
                        .background(
                            if (discovered) EmeraldLogic.copy(alpha = 0.88f)
                            else Burgundy.copy(alpha = 0.90f)
                        )
                        .border(
                            width = 2.dp,
                            color = if (discovered) IvoryWhite else SoftGold,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (discovered) Icons.Default.Check else hotspotVector(hotspot.iconType),
                        contentDescription = hotspot.title,
                        tint = if (discovered) IvoryWhite else SoftGold,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

private fun hotspotVector(type: HotspotIconType) = when (type) {
    HotspotIconType.DOCUMENT -> Icons.Default.Description
    HotspotIconType.LOCK -> Icons.Default.Lock
    HotspotIconType.BOOK -> Icons.Default.MenuBook
    HotspotIconType.LAMP -> Icons.Default.Lightbulb
    HotspotIconType.TERMINAL -> Icons.Default.Terminal
    HotspotIconType.CRYSTAL -> Icons.Default.AutoAwesome
    HotspotIconType.ARCHIVE -> Icons.Default.Inventory2
    HotspotIconType.SCALE -> Icons.Default.Balance
}
