package com.hr.ui.insights

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalDensity
import com.hr.ui.theme.InsightsColors
import kotlin.math.*

// ═══════════════════════════════════════════════════════════════════════════
//  1 ▸ STABILITY SUMMARY CARD
// ═══════════════════════════════════════════════════════════════════════════

@Composable
fun StabilitySummaryCard(modifier: Modifier = Modifier) {
    InsightCard(modifier = modifier) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                "Based on your recent logs and symptom patterns.",
                fontSize = 13.sp,
                color = InsightsColors.TextSecondary,
                lineHeight = 18.sp
            )
            Spacer(Modifier.height(16.dp))
            Text(
                "Stability Score",
                fontSize = 13.sp,
                color = InsightsColors.TextPrimary
            )
            Text(
                "78%",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = InsightsColors.TextPrimary
            )
            Spacer(Modifier.height(24.dp))
            // Spline Area Chart with Y-axis and Tooltip
            StabilityAreaChart(
                points   = InsightsDummyData.stabilityPoints,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            )
        }
    }
}

@Composable
private fun StabilityAreaChart(
    points: List<StabilityPoint>,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val labelPaint = remember(density) {
        android.graphics.Paint().apply {
            color = android.graphics.Color.parseColor("#7C6F8E")
            textAlign = android.graphics.Paint.Align.LEFT
            textSize = with(density) { 10.sp.toPx() }
            isAntiAlias = true
        }
    }

    val purplePrimary = InsightsColors.PurplePrimary
    val purpleChart = InsightsColors.PurpleChart
    val gridLineColor = InsightsColors.ChartGridLine.copy(alpha = 0.6f)
    val indicatorColor = InsightsColors.GreenIndicator

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val leftPadding = 45.dp.toPx()
            val bottomPadding = 30.dp.toPx()
            val chartW = w - leftPadding
            val chartH = h - bottomPadding

            if (chartW <= 0f || chartH <= 0f || points.size < 2) return@Canvas

            val n = points.size
            val xs = List(n) { i -> leftPadding + chartW * i / (n - 1) }
            
            // Generate three sets of Y values for the layered area effect
            val ysMiddle = points.map { p -> chartH * (1f - (p.score * 0.5f + 0.2f)) }
            val ysTop = points.mapIndexed { i, p -> ysMiddle[i] - 15.dp.toPx() * (1f + i * 0.2f) }
            val ysBottom = points.mapIndexed { i, p -> ysMiddle[i] + 10.dp.toPx() * (1f - i * 0.1f) }

            // Y-axis labels and horizontal dashed lines
            val yLabels = listOf("24d", "28d", "32d")
            yLabels.forEachIndexed { i, label ->
                val y = chartH * (1f - i / 2f)
                drawLine(
                    color = gridLineColor,
                    start = Offset(leftPadding, y),
                    end = Offset(w, y),
                    strokeWidth = 1.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
                )
                drawContext.canvas.nativeCanvas.drawText(label, 0f, y + 4.dp.toPx(), labelPaint)
            }

            // Build spline paths for all layers
            val middlePath = buildSplinePath(xs, ysMiddle)
            val topPath = buildSplinePath(xs, ysTop)
            val bottomPath = buildSplinePath(xs, ysBottom)

            // Order matters for overlapping areas
            // 1. Top layer (Lightest lavender)
            val topFillPath = Path().apply {
                addPath(topPath)
                lineTo(xs.last(), chartH)
                lineTo(xs.first(), chartH)
                close()
            }
            drawPath(topFillPath, color = Color(0xFFF2F0FA))

            // 2. Middle layer (Medium lavender)
            val middleFillPath = Path().apply {
                addPath(middlePath)
                lineTo(xs.last(), chartH)
                lineTo(xs.first(), chartH)
                close()
            }
            drawPath(middleFillPath, color = Color(0xFFE8E5F6))

            // 3. Bottom layer (Darkest lavender)
            val bottomFillPath = Path().apply {
                addPath(bottomPath)
                lineTo(xs.last(), chartH)
                lineTo(xs.first(), chartH)
                close()
            }
            drawPath(bottomFillPath, color = Color(0xFFDDD9F2))

            // Focus index for "Mar"
            val focusIdx = 2 
            if (focusIdx < points.size) {
                val dotX = xs[focusIdx]
                val dotY = ysTop[focusIdx] 
                
                val sageGreen = Color(0xFF86998E) // Refined sage green

                // Dashed vertical line
                drawLine(
                    color = sageGreen.copy(alpha = 0.6f),
                    start = Offset(dotX, dotY),
                    end = Offset(dotX, chartH),
                    strokeWidth = 1.5.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                )

                // Solid Circle Marker
                drawCircle(
                    color = sageGreen,
                    radius = 7.5.dp.toPx(),
                    center = Offset(dotX, dotY)
                )
            }

            // X-axis labels
            val labelY = chartH + 20.dp.toPx()
            points.forEachIndexed { i, p ->
                labelPaint.textAlign = android.graphics.Paint.Align.CENTER
                val isSelected = (p.month == "Mar")
                labelPaint.isFakeBoldText = isSelected
                labelPaint.color = if (isSelected) android.graphics.Color.BLACK else android.graphics.Color.parseColor("#ADA0BB")
                drawContext.canvas.nativeCanvas.drawText(p.month, xs[i], labelY, labelPaint)
            }
        }

        // Floating Tooltip Badge - Aligned with March
        TooltipBadge(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(x = 28.dp, y = 2.dp)
        )
    }
}

@Composable
private fun TooltipBadge(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .background(Color.Black, RoundedCornerShape(14.dp))
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Stability",
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = 0.5.sp
            )
            Text(
                "Improving",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
        // Small triangle at the bottom
        Canvas(modifier = Modifier.size(16.dp, 8.dp)) {
            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width / 2f, size.height)
                close()
            }
            drawPath(path, Color.Black)
        }
    }
}

private fun buildSplinePath(xs: List<Float>, ys: List<Float>): Path {
    val path = Path()
    if (xs.size < 2) return path
    path.moveTo(xs[0], ys[0])
    for (i in 0 until xs.size - 1) {
        val x1 = (xs[i] + xs[i + 1]) / 2f
        path.cubicTo(x1, ys[i], x1, ys[i + 1], xs[i + 1], ys[i + 1])
    }
    return path
}

private fun List<StabilityPoint>.indexOfMax(): Int {
    if (isEmpty()) return -1
    var maxIdx = 0
    var maxVal = this[0].score
    for (i in 1 until size) {
        if (this[i].score > maxVal) {
            maxVal = this[i].score
            maxIdx = i
        }
    }
    return maxIdx
}

// ═══════════════════════════════════════════════════════════════════════════
//  2 ▸ CYCLE TRENDS CARD
// ═══════════════════════════════════════════════════════════════════════════

@Composable
fun CycleTrendsCard(modifier: Modifier = Modifier) {
    InsightCard(modifier = modifier) {
        Box(modifier = Modifier.padding(20.dp), contentAlignment = Alignment.Center) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left Arrow
                IconButton(onClick = {}, modifier = Modifier.size(32.dp).border(1.dp, InsightsColors.PurpleLight, CircleShape)) {
                    Icon(Icons.Filled.ChevronLeft, contentDescription = null, tint = InsightsColors.PurplePrimary, modifier = Modifier.size(20.dp))
                }
                
                // Bars
                Row(
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
                    val values = listOf(28, 30, 28, 32, 28, 28)
                    months.forEachIndexed { i, m ->
                        TripleColorBar(month = m, value = values[i], modifier = Modifier.weight(1f))
                    }
                }

                // Right Arrow
                IconButton(onClick = {}, modifier = Modifier.size(32.dp).border(1.dp, InsightsColors.PurpleLight, CircleShape)) {
                    Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = InsightsColors.PurplePrimary, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
private fun TripleColorBar(month: String, value: Int, modifier: Modifier = Modifier) {
    val totalHeight = 160.dp
    Column(
        modifier = modifier.padding(horizontal = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        // Value Text
        Text(value.toString(), fontSize = 11.sp, fontWeight = FontWeight.Bold, color = InsightsColors.TextPrimary)
        Spacer(Modifier.height(6.dp))
        
        // Stacked bar
        Column(
            modifier = Modifier
                .width(18.dp)
                .height(totalHeight)
                .clip(RoundedCornerShape(10.dp))
                .background(InsightsColors.PurpleLight)
        ) {
            // Purple top (remaining space)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(InsightsColors.PurpleSoft)
            )
            
            // Green middle
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(InsightsColors.GreenAccent),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.AccessTime, null, tint = Color.White.copy(alpha = 0.7f), modifier = Modifier.size(12.dp))
            }
            
            // Red/Pink bottom
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .background(InsightsColors.PinkAccent),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.WaterDrop, null, tint = Color.White.copy(alpha = 0.7f), modifier = Modifier.size(12.dp))
            }
        }
        Spacer(Modifier.height(8.dp))
        // Month
        Text(month, fontSize = 10.sp, color = InsightsColors.TextSecondary)
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  3 ▸ BODY & METABOLIC TRENDS CARD
// ═══════════════════════════════════════════════════════════════════════════

// BodyMetabolicTrendsCard and ToggleSwitch live in InsightsScreen.kt
// (stateful version wired to InsightsViewModel)

@Composable
internal fun LineChart(points: List<BodyTrendPoint>, modifier: Modifier = Modifier) {
    val density = LocalDensity.current
    val labelPaint = remember(density) {
        android.graphics.Paint().apply {
            color = android.graphics.Color.parseColor("#8E8E93")
            textAlign = android.graphics.Paint.Align.LEFT
            textSize = with(density) { 10.sp.toPx() }
        }
    }

    val pinkAccent = InsightsColors.PinkAccent
    val gridLineColor = InsightsColors.ChartGridLine.copy(alpha = 0.5f)

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val leftPadding = 35.dp.toPx()
        val bottomPadding = 30.dp.toPx()
        val chartW = w - leftPadding
        val chartH = h - bottomPadding

        if (chartW <= 0f || chartH <= 0f || points.size < 2) return@Canvas

        // Define scale (25 to 75 based on screenshot)
        val minVal = 25f
        val maxVal = 75f
        val range = maxVal - minVal

        val xs = List(points.size) { i -> leftPadding + chartW * i / (points.size - 1) }
        val ys = points.map { p -> chartH * (1f - (p.value - minVal) / range) }

        // Y-axis labels and dashed lines
        val yLabels = listOf("25", "50", "75")
        yLabels.forEachIndexed { i, label ->
            val y = chartH * (1f - i / 2f)
            drawLine(
                color = gridLineColor,
                start = Offset(leftPadding, y),
                end = Offset(w, y),
                strokeWidth = 1.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
            )
            drawContext.canvas.nativeCanvas.drawText(label, 0f, y + 4.dp.toPx(), labelPaint)
        }

        val linePath = buildLineSplinePath(xs, ys)
        val fillPath = Path().apply {
            addPath(linePath)
            lineTo(xs.last(), chartH)
            lineTo(xs.first(), chartH)
            close()
        }

        // Area Gradient
        drawPath(
            fillPath,
            brush = Brush.verticalGradient(
                listOf(pinkAccent.copy(alpha = 0.3f), Color.Transparent),
                startY = 0f, endY = chartH
            )
        )
        
        // Main Stroke
        drawPath(
            linePath,
            color = pinkAccent,
            style = Stroke(3.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )

        // Halo Dots
        xs.zip(ys).forEach { (x, y) ->
            // Outer Halo
            drawCircle(pinkAccent.copy(alpha = 0.2f), 8.dp.toPx(), Offset(x, y))
            // Main Dot
            drawCircle(pinkAccent, 4.dp.toPx(), Offset(x, y))
            // Inner White
            drawCircle(Color.White, 2.dp.toPx(), Offset(x, y))
        }

        // X labels
        val labelY = chartH + 20.dp.toPx()
        points.forEachIndexed { i, p ->
            labelPaint.textAlign = android.graphics.Paint.Align.CENTER
            drawContext.canvas.nativeCanvas.drawText(p.label, xs[i], labelY, labelPaint)
        }
    }
}

private fun buildLineSplinePath(xs: List<Float>, ys: List<Float>): Path {
    val path = Path()
    if (xs.size < 2) return path
    path.moveTo(xs[0], ys[0])
    for (i in 0 until xs.size - 1) {
        val cpX = (xs[i] + xs[i + 1]) / 2f
        path.cubicTo(cpX, ys[i], cpX, ys[i + 1], xs[i + 1], ys[i + 1])
    }
    return path
}

// ═══════════════════════════════════════════════════════════════════════════
//  4 ▸ BODY SIGNALS CARD  (Donut chart)
// ═══════════════════════════════════════════════════════════════════════════

@Composable
fun BodySignalsCard(modifier: Modifier = Modifier) {
    InsightCard(modifier = modifier) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp)) {
                Text(
                    "Symptom Trends",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = InsightsColors.TextPrimary
                )
                Text(
                    "Compared to last cycle",
                    fontSize = 14.sp,
                    color = InsightsColors.TextSecondary
                )
            }
            
            DonutChart(
                segments = InsightsDummyData.donutSegments,
                modifier = Modifier.size(240.dp)
            )
        }
    }
}

@Composable
private fun DonutChart(segments: List<DonutSegment>, modifier: Modifier = Modifier) {
    val total = segments.sumOf { it.percentage }.toFloat()
    
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize().padding(40.dp)) {
            val stroke = 45.dp.toPx()
            val rect = Rect(Offset.Zero, size)
            var startAngle = -90f

            segments.forEach { seg ->
                val sweep = 360f * seg.percentage / total
                val midAngle = startAngle + sweep / 2f
                val angleRad = Math.toRadians(midAngle.toDouble())
                
                // Directional gradient for each segment to give "texture"
                val startOffset = Offset(
                    (size.width / 2 + (size.width / 2) * cos(angleRad - 0.2)).toFloat(),
                    (size.height / 2 + (size.height / 2) * sin(angleRad - 0.2)).toFloat()
                )
                val endOffset = Offset(
                    (size.width / 2 + (size.width / 2) * cos(angleRad + 0.2)).toFloat(),
                    (size.height / 2 + (size.height / 2) * sin(angleRad + 0.2)).toFloat()
                )

                drawArc(
                    brush = Brush.linearGradient(
                        colors = listOf(seg.color, seg.color.copy(alpha = 0.5f)),
                        start = startOffset,
                        end = endOffset
                    ),
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = false,
                    style = Stroke(stroke, cap = StrokeCap.Butt),
                    topLeft = rect.topLeft,
                    size = rect.size
                )
                startAngle += sweep
            }
        }

        // Floating Badges
        var currentAngle = -90f
        segments.forEach { seg ->
            val sweep = 360f * seg.percentage / total
            val midAngle = currentAngle + sweep / 2f
            
            // Calculate position for badge (radius is slightly larger than chart radius)
            val radiusDp = 100.dp
            val angleRad = Math.toRadians(midAngle.toDouble())
            val xOffset = (radiusDp.value * Math.cos(angleRad)).dp
            val yOffset = (radiusDp.value * Math.sin(angleRad)).dp

            SymptomBadge(
                segment = seg,
                modifier = Modifier.offset(x = xOffset, y = yOffset)
            )
            
            currentAngle += sweep
        }
    }
}

@Composable
private fun SymptomBadge(segment: DonutSegment, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.size(76.dp),
        shape = CircleShape,
        color = Color.White,
        shadowElevation = 6.dp
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "${segment.percentage}%",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                segment.label,
                fontSize = 11.sp,
                color = Color.Black
            )
        }
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  5 ▸ LIFESTYLE IMPACT CARD  (Grid / correlation)
// ═══════════════════════════════════════════════════════════════════════════

@Composable
fun LifestyleImpactCard(modifier: Modifier = Modifier) {
    InsightCard(modifier = modifier) {
        Column(modifier = Modifier.padding(24.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Correlation Strength",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = InsightsColors.TextPrimary
                )
                // Dropdown mock
                Row(
                    modifier = Modifier
                        .background(Color(0xFFF2F2F7), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("4 months", fontSize = 12.sp, color = Color(0xFF8E8E93))
                    Icon(Icons.Default.KeyboardArrowDown, null, tint = Color(0xFF8E8E93), modifier = Modifier.size(16.dp))
                }
            }
            
            Spacer(Modifier.height(24.dp))
            
            // Rows
            val rows = listOf(
                "Sleep" to InsightsColors.PurpleSoft,
                "Hydrate" to InsightsColors.PinkAccent,
                "Caffeine" to InsightsColors.GreenAccent,
                "Exercise" to Color(0xFFFFD1D1)
            )
            
            rows.forEach { (label, color) ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        label,
                        fontSize = 13.sp,
                        color = InsightsColors.TextPrimary,
                        modifier = Modifier.width(70.dp)
                    )
                    
                    Row(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        repeat(9) { i ->
                            val isFilled = i < (7 - i % 3) // Mocking filled pattern
                            Box(
                                modifier = Modifier
                                    .size(width = 28.dp, height = 32.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (isFilled) {
                                            Brush.verticalGradient(
                                                listOf(color, color.copy(alpha = 0.6f))
                                            )
                                        } else {
                                            Brush.verticalGradient(
                                                listOf(Color(0xFFF2F2F2), Color(0xFFE8E8E8))
                                            )
                                        }
                                    )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InsightsBottomNav(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.height(80.dp),
        shape = RoundedCornerShape(40.dp),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavItem(
                icon = Icons.Default.Home,
                label = "Home",
                selected = selectedIndex == 0,
                onClick = { onItemSelected(0) }
            )
            NavItem(
                icon = Icons.Default.AccessTime,
                label = "Track",
                selected = selectedIndex == 1,
                onClick = { onItemSelected(1) }
            )
            NavItem(
                icon = Icons.Default.BarChart,
                label = "Insights",
                selected = selectedIndex == 2,
                onClick = { onItemSelected(2) }
            )
        }
    }
}

@Composable
private fun NavItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) Color.Black else Color.LightGray,
            modifier = Modifier.size(28.dp)
        )
        Text(
            text = label,
            fontSize = 11.sp,
            color = if (selected) Color.Black else Color.LightGray,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  SHARED – Glass card container
// ═══════════════════════════════════════════════════════════════════════════

@Composable
fun InsightCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(24.dp), ambientColor = InsightsColors.PurpleLight),
        shape  = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = InsightsColors.SurfaceCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        content()
    }
}
