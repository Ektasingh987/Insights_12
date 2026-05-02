package com.hr.ui.insights

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hr.ui.theme.InsightsColors

// ─── Bottom Nav Data ─────────────────────────────────────────────────────────

data class NavItem(
    val label    : String,
    val icon     : ImageVector,
    val selectedIcon: ImageVector = icon
)

val bottomNavItems = listOf(
    NavItem("Home",     Icons.Outlined.Home,       Icons.Filled.Home),
    NavItem("Cycle",    Icons.Outlined.FavoriteBorder, Icons.Filled.Favorite),
    NavItem("Insights", Icons.Outlined.BarChart,   Icons.Filled.BarChart),
    NavItem("Profile",  Icons.Outlined.Person,     Icons.Filled.Person),
)

// ─── Bottom Navigation Bar ───────────────────────────────────────────────────

@Composable
fun InsightsBottomNav(
    selectedIndex  : Int,
    onItemSelected : (Int) -> Unit,
    onFabClick     : () -> Unit,
    modifier       : Modifier = Modifier
) {
    Box(
        modifier          = modifier.fillMaxWidth(),
        contentAlignment  = Alignment.BottomCenter
    ) {
        // Nav bar background
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .shadow(12.dp, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .background(
                    color = InsightsColors.NavBackground,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                )
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            // Items split around center FAB space
            val leftItems  = bottomNavItems.take(2)
            val rightItems = bottomNavItems.drop(2)

            leftItems.forEachIndexed { index, item ->
                NavIconButton(
                    item       = item,
                    selected   = selectedIndex == index,
                    onClick    = { onItemSelected(index) },
                    modifier   = Modifier.weight(1f)
                )
            }

            // FAB spacer
            Spacer(Modifier.weight(1f))

            rightItems.forEachIndexed { index, item ->
                NavIconButton(
                    item     = item,
                    selected = selectedIndex == index + 2,
                    onClick  = { onItemSelected(index + 2) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Floating Action Button centered above nav
        FloatingActionButton(
            onClick            = onFabClick,
            modifier           = Modifier
                .size(52.dp)
                .align(Alignment.TopCenter)
                .offset(y = (-12).dp),
            shape              = CircleShape,
            containerColor     = InsightsColors.FabBackground,
            contentColor       = Color.White,
            elevation          = FloatingActionButtonDefaults.elevation(6.dp, 8.dp)
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Add", modifier = Modifier.size(24.dp))
        }
    }
}

@Composable
private fun NavIconButton(
    item     : NavItem,
    selected : Boolean,
    onClick  : () -> Unit,
    modifier : Modifier = Modifier
) {
    Column(
        modifier              = modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 6.dp),
        horizontalAlignment   = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector       = if (selected) item.selectedIcon else item.icon,
            contentDescription= item.label,
            tint              = if (selected) InsightsColors.NavSelected else InsightsColors.NavUnselected,
            modifier          = Modifier.size(22.dp)
        )
        Spacer(Modifier.height(3.dp))
        Text(
            text       = item.label,
            fontSize   = 9.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            color      = if (selected) InsightsColors.NavSelected else InsightsColors.NavUnselected
        )
    }
}
