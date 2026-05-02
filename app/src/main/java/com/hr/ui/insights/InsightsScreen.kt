package com.hr.ui.insights

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hr.ui.theme.InsightsColors
import com.hr.ui.theme.InsightsTheme

// ═══════════════════════════════════════════════════════════════════════════
//  ROOT – wraps theme + screen
// ═══════════════════════════════════════════════════════════════════════════

@Composable
fun InsightsRoot(vm: InsightsViewModel = viewModel()) {
    InsightsTheme {
        val uiState by vm.uiState.collectAsStateWithLifecycle()
        InsightsScreen(
            uiState         = uiState,
            onNavSelected   = vm::onNavItemSelected,
            onBodyTabChange = vm::onBodyTabSelected,
        )
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  SCREEN
// ═══════════════════════════════════════════════════════════════════════════

@Composable
fun InsightsScreen(
    uiState         : InsightsUiState,
    onNavSelected   : (Int) -> Unit,
    onBodyTabChange : (BodyTab) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFF3F0FA),
                        Color(0xFFFAF8FC),
                        Color(0xFFF6F4F8),
                    )
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // ── Scrollable content ──────────────────────────────────────────
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp)
                    .padding(top = 16.dp, bottom = 90.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                TopHeader()

                // 1 ▸ Stability Summary
                Column {
                    Text(
                        "Stability Summary",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = InsightsColors.TextPrimary,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    AnimatedCard(delayMs = 0) {
                        StabilitySummaryCard()
                    }
                }

                // 2 ▸ Cycle Trends
                Column {
                    Text(
                        "Cycle Trends",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = InsightsColors.TextPrimary,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    AnimatedCard(delayMs = 80) {
                        CycleTrendsCard()
                    }
                }

                // 3 ▸ Body & Metabolic Trends
                Column {
                    Text(
                        "Body & Metabolic Trends",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = InsightsColors.TextPrimary,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    AnimatedCard(delayMs = 160) {
                        BodyMetabolicTrendsCardStateful(
                            points         = uiState.bodyTrendPoints,
                            selectedTab    = uiState.selectedBodyTab,
                            onTabSelected  = onBodyTabChange,
                        )
                    }
                }

                // 4 ▸ Symptom Trends
                Column {
                    Text(
                        "Body Signals",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = InsightsColors.TextPrimary,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    AnimatedCard(delayMs = 240) {
                        BodySignalsCard()
                    }
                }

                // 5 ▸ Lifestyle Impact
                Column {
                    Text(
                        "Lifestyle Impact",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = InsightsColors.TextPrimary,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    AnimatedCard(delayMs = 320) {
                        LifestyleImpactCard()
                    }
                }
            }

            // ── Bottom Nav (floating pill) ───────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp, start = 18.dp, end = 18.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    InsightsBottomNav(
                        selectedIndex  = uiState.selectedNavIndex,
                        onItemSelected = onNavSelected,
                        modifier       = Modifier.weight(1f)
                    )
                    
                    // FAB
                    Surface(
                        modifier = Modifier.size(64.dp),
                        shape = CircleShape,
                        color = Color.White,
                        shadowElevation = 8.dp,
                        onClick = { /* open log */ }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Default.Add,
                                contentDescription = null,
                                modifier = Modifier.size(32.dp),
                                tint = Color.LightGray
                            )
                        }
                    }
                }
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  TOP HEADER
// ═══════════════════════════════════════════════════════════════════════════

@Composable
private fun TopHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        // Left Icon (4 dots / Grid)
        Icon(
            imageVector = Icons.Filled.GridView,
            contentDescription = "Menu",
            tint = InsightsColors.PurplePrimary,
            modifier = Modifier
                .size(24.dp)
                .align(Alignment.CenterStart)
        )

        // Centered Title
        Text(
            "Insights",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = InsightsColors.TextPrimary
        )

        // Notification bell (right)
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(InsightsColors.SurfaceCard)
                .clickable { }
                .align(Alignment.CenterEnd),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Notifications,
                contentDescription = "Notifications",
                tint = InsightsColors.PurplePrimary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  STATEFUL WRAPPER – Body & Metabolic (accepts external state from VM)
// ═══════════════════════════════════════════════════════════════════════════

@Composable
private fun BodyMetabolicTrendsCardStateful(
    points        : List<BodyTrendPoint>,
    selectedTab   : BodyTab,
    onTabSelected : (BodyTab) -> Unit,
) {
    InsightCard {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Your weight",
                        fontWeight = FontWeight.Bold,
                        fontSize   = 18.sp,
                        color      = InsightsColors.TextPrimary
                    )
                    Text("in kg", fontSize = 14.sp, color = InsightsColors.TextSecondary)
                }
                // Pill toggle wired to VM
                PillToggle(
                    selected = selectedTab,
                    onSelect = onTabSelected
                )
            }
            Spacer(Modifier.height(16.dp))
            // Animate chart when tab changes
            AnimatedContent(
                targetState    = points,
                transitionSpec = {
                    (fadeIn(tween(300)) + slideInHorizontally { it / 3 })
                        .togetherWith(fadeOut(tween(200)) + slideOutHorizontally { -it / 3 })
                },
                label = "chartAnim"
            ) { pts ->
                LineChart(
                    points   = pts,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                )
            }
        }
    }
}

@Composable
private fun PillToggle(
    selected : BodyTab,
    onSelect : (BodyTab) -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    Row(
        modifier = Modifier
            .background(Color(0xFFF2F2F2), shape)
            .padding(2.dp)
    ) {
        BodyTab.values().forEach { tab ->
            val active = selected == tab
            Box(
                contentAlignment = Alignment.Center,
                modifier         = Modifier
                    .clip(shape)
                    .background(if (active) Color.Black else Color.Transparent)
                    .clickable { onSelect(tab) }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text       = tab.name,
                    fontSize   = 12.sp,
                    fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal,
                    color      = if (active) Color.White else Color(0xFF8E8E93)
                )
            }
        }
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  ANIMATED CARD ENTRANCE
// ═══════════════════════════════════════════════════════════════════════════

@Composable
private fun AnimatedCard(delayMs: Int, content: @Composable () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(delayMs.toLong())
        visible = true
    }
    AnimatedVisibility(
        visible      = visible,
        enter        = fadeIn(tween(400)) + slideInVertically(tween(400)) { it / 4 },
    ) {
        content()
    }
}
