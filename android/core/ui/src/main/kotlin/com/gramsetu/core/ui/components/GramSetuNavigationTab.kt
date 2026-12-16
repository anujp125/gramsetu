package com.gramsetu.core.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.gramsetu.core.ui.theme.GramSetuTheme

@Immutable
data class GramSetuNavigationTab(
    val route: String,
    val label: String,
    val vectorIcon: ImageVector? = null,
    val painterIcon: Painter? = null,
) {
    init {
        require((vectorIcon == null) != (painterIcon == null)) {
            "A navigation tab must have exactly one icon."
        }
    }
}

@Composable
fun GramSetuBottomNavigationBar(
    tabs: List<GramSetuNavigationTab>,
    currentRoute: String?,
    onSelectRoute: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    NavigationBar(
        modifier = modifier,
        containerColor = scheme.surfaceContainerLow,
        tonalElevation = GramSetuTheme.elevation.stickyBar,
    ) {
        tabs.forEach { tab ->
            NavigationBarItem(
                selected = currentRoute == tab.route,
                onClick = { onSelectRoute(tab.route) },
                alwaysShowLabel = false,
                colors =
                    NavigationBarItemDefaults.colors(
                        selectedIconColor = scheme.onPrimaryContainer,
                        selectedTextColor = scheme.primary,
                        indicatorColor = scheme.primaryContainer,
                        unselectedIconColor = scheme.onSurfaceVariant,
                        unselectedTextColor = scheme.onSurfaceVariant,
                    ),
                icon = {
                    when {
                        tab.vectorIcon != null ->
                            Icon(
                                imageVector = tab.vectorIcon,
                                contentDescription = tab.label,
                                modifier = Modifier.size(24.dp),
                            )
                        tab.painterIcon != null ->
                            Icon(
                                painter = tab.painterIcon,
                                contentDescription = tab.label,
                                modifier = Modifier.size(24.dp),
                            )
                        else -> error("A navigation tab must have exactly one icon.")
                    }
                },
                label = {
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
            )
        }
    }
}
