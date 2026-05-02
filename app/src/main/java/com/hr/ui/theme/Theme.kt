package com.hr.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ─── Palette ────────────────────────────────────────────────────────────────
object InsightsColors {
    val Background         = Color(0xFFF9F9FB) // Very light off-white/grey
    val SurfaceCard        = Color(0xFFFFFFFF)

    // Brand Colors (Sampled from Screenshot)
    val PurplePrimary      = Color(0xFF9082B6) // Main stroke purple
    val PurpleSoft         = Color(0xFFB9ACD9) // Bar top purple
    val PurpleLight        = Color(0xFFE8E4F4) // Bar background lavender
    val PurpleChart        = Color(0xFFC7BCE1) // Chart fill lilac

    val PinkAccent         = Color(0xFFE59595) // Bar bottom coral/red
    val GreenAccent        = Color(0xFF7D9B8E) // Bar middle sage green
    val GreenIndicator     = Color(0xFF7D9B8E) // Peak dot green

    // Text & UI
    val TextPrimary        = Color(0xFF000000) // "78%" and Headings
    val TextSecondary      = Color(0xFF7C6F8E) // Descriptions
    val TextHint           = Color(0xFFADA0BB) // Y-axis labels
    val TextWhite          = Color(0xFFFFFFFF)

    val ChartGridLine      = Color(0xFFE8E8E8)
    val TooltipBackground  = Color(0xFF121212)

    // Donut Segments
    val DonutPurple        = Color(0xFFB9ACD9)
    val DonutGreen         = Color(0xFF7D9B8E)
    val DonutPink          = Color(0xFFE59595)
    val DonutPeach         = Color(0xFFFBE8E8)

    // Lifestyle Grid (Green Gradient)
    val GridCellLow        = Color(0xFFF0F4F2)
    val GridCellMedLow     = Color(0xFFD9E2DE)
    val GridCellMed        = Color(0xFFB2C4BC)
    val GridCellMedHigh    = Color(0xFF8CAF9F)
    val GridCellHigh       = Color(0xFF7D9B8E)

    val NavBackground      = Color(0xFFFFFFFF)
    val NavSelected        = Color(0xFF9082B6)
    val NavUnselected      = Color(0xFFADA0BB)
    val FabBackground      = Color(0xFF121212)
}

// ─── Gradients (as stop lists — used in Canvas / Brush) ─────────────────────
object InsightsGradients {
    // Chart area fill gradient stops
    val stabilityAreaStops = listOf(
        0.0f to Color(0x55B8A9D9),
        1.0f to Color(0x00B8A9D9)
    )
    val lineChartAreaStops = listOf(
        0.0f to Color(0x55E8A4C0),
        1.0f to Color(0x00E8A4C0)
    )
}

// ─── Color Scheme ────────────────────────────────────────────────────────────
private val InsightsColorScheme = lightColorScheme(
    primary        = InsightsColors.PurplePrimary,
    secondary      = InsightsColors.PinkAccent,
    background     = InsightsColors.Background,
    surface        = InsightsColors.SurfaceCard,
    onPrimary      = InsightsColors.TextWhite,
    onBackground   = InsightsColors.TextPrimary,
    onSurface      = InsightsColors.TextPrimary,
)

// ─── Theme entry point ───────────────────────────────────────────────────────
@Composable
fun InsightsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = InsightsColorScheme,
        content     = content
    )
}
