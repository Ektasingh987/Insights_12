package com.hr.ui.insights

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hr.ui.theme.InsightsColors
import kotlin.math.cos
import kotlin.math.sin

// ─── Data Models ────────────────────────────────────────────────────────────

data class StabilityPoint(val month: String, val score: Float)
data class CycleTrendBar(val day: String, val date: String, val purpleRatio: Float, val pinkRatio: Float)
data class BodyTrendPoint(val label: String, val value: Float)
data class DonutSegment(val label: String, val percentage: Int, val color: Color)
data class LifestyleRow(val label: String, val cells: List<Float>)

// ─── Dummy Data ──────────────────────────────────────────────────────────────

object InsightsDummyData {
    val stabilityPoints = listOf(
        StabilityPoint("Jan", 0.15f),
        StabilityPoint("Feb", 0.35f),
        StabilityPoint("Mar", 0.65f),
        StabilityPoint("Apr", 0.78f),
    )

    val cycleBarData = listOf(
        CycleTrendBar("M", "26", 0.6f, 0.4f),
        CycleTrendBar("T", "23", 0.5f, 0.5f),
        CycleTrendBar("W", "24", 0.7f, 0.3f),
        CycleTrendBar("T", "25", 0.45f, 0.55f),
        CycleTrendBar("F", "26", 0.6f, 0.4f),
        CycleTrendBar("S", "27", 0.55f, 0.45f),
        CycleTrendBar("S", "28", 0.4f, 0.6f),
    )

    val bodyTrendMonthly = listOf(
        BodyTrendPoint("Jan", 32f),
        BodyTrendPoint("Feb", 42f),
        BodyTrendPoint("Mar", 38f),
        BodyTrendPoint("Apr", 72f),
        BodyTrendPoint("May", 58f),
    )

    val donutSegments = listOf(
        DonutSegment("Mood",     30, InsightsColors.DonutPeach),
        DonutSegment("Bloating", 31, InsightsColors.DonutPurple),
        DonutSegment("Fatigue",  21, InsightsColors.DonutPink),
        DonutSegment("Acne",     17, InsightsColors.DonutGreen),
    )

    val lifestyleRows = listOf(
        LifestyleRow("Sleep",    listOf(0.2f, 0.5f, 0.8f, 0.4f, 0.6f)),
        LifestyleRow("Exercise", listOf(0.4f, 0.3f, 0.6f, 0.7f, 0.5f)),
        LifestyleRow("Diet",     listOf(0.6f, 0.8f, 0.4f, 0.3f, 0.7f)),
        LifestyleRow("Stress",   listOf(0.8f, 0.6f, 0.3f, 0.5f, 0.4f)),
        LifestyleRow("Hydration",listOf(0.3f, 0.4f, 0.7f, 0.8f, 0.6f)),
    )

    val lifestyleColumnHeaders = listOf("Mood", "Sleep", "Energy", "Pain", "Mood")
}
