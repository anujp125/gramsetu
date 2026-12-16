package com.gramsetu.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertHeightIsAtLeast
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.gramsetu.core.domain.model.SyncStatus
import com.gramsetu.core.ui.components.GramSetuAvatar
import com.gramsetu.core.ui.components.GramSetuBottomNavigationBar
import com.gramsetu.core.ui.components.GramSetuBrandMark
import com.gramsetu.core.ui.components.GramSetuCategoryBadge
import com.gramsetu.core.ui.components.GramSetuDashboardTile
import com.gramsetu.core.ui.components.GramSetuDestructiveButton
import com.gramsetu.core.ui.components.GramSetuEmptyStateCard
import com.gramsetu.core.ui.components.GramSetuIconActionButton
import com.gramsetu.core.ui.components.GramSetuNavigationTab
import com.gramsetu.core.ui.components.GramSetuSecondaryButton
import com.gramsetu.core.ui.components.GramSetuStatusPill
import com.gramsetu.core.ui.components.GramSetuStepIndicator
import com.gramsetu.core.ui.components.GramSetuTextField
import com.gramsetu.core.ui.components.GramSetuTileSpec
import com.gramsetu.core.ui.components.GramSetuTimelineItem
import com.gramsetu.core.ui.components.GramSetuTimelineStyle
import com.gramsetu.core.ui.components.GramSetuTonalButton
import com.gramsetu.core.ui.components.GramSetuTone
import com.gramsetu.core.ui.components.GramSetuTopHeader
import com.gramsetu.core.ui.components.GramSetuVoiceButtonState
import com.gramsetu.core.ui.components.GramSetuVoicePushToTalkButton
import com.gramsetu.core.ui.components.LargeActionButton
import com.gramsetu.core.ui.components.SyncStatusBadge
import com.gramsetu.core.ui.theme.GramSetuTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.math.pow

@RunWith(RobolectricTestRunner::class)
class GramSetuThemeAndComponentsTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `theme exposes distinct typography hierarchy and spacing tokens`() {
        var bodyLargeSp = 0f
        var bodyMediumSp = 0f
        var touchMinDp = 0f
        var primaryMinDp = 0f

        composeRule.setContent {
            GramSetuTheme {
                bodyLargeSp = MaterialTheme.typography.bodyLarge.fontSize.value
                bodyMediumSp = MaterialTheme.typography.bodyMedium.fontSize.value
                touchMinDp = GramSetuTheme.spacing.touchTargetMin.value
                primaryMinDp = GramSetuTheme.spacing.primaryButtonMin.value
                Text(text = "Rampur GP")
            }
        }

        assertTrue(bodyLargeSp > bodyMediumSp)
        assertTrue(touchMinDp >= 48f)
        assertTrue(primaryMinDp >= 56f)
    }

    @Test
    fun `theme text and container color pairs meet WCAG AA contrast`() {
        var contrastRatios = emptyList<Pair<String, Float>>()

        composeRule.setContent {
            GramSetuTheme {
                val colors = MaterialTheme.colorScheme
                contrastRatios =
                    listOf(
                        "primary" to contrastRatio(colors.onPrimary, colors.primary),
                        "primary container" to contrastRatio(colors.onPrimaryContainer, colors.primaryContainer),
                        "secondary" to contrastRatio(colors.onSecondary, colors.secondary),
                        "secondary container" to contrastRatio(colors.onSecondaryContainer, colors.secondaryContainer),
                        "tertiary" to contrastRatio(colors.onTertiary, colors.tertiary),
                        "tertiary container" to contrastRatio(colors.onTertiaryContainer, colors.tertiaryContainer),
                        "surface" to contrastRatio(colors.onSurface, colors.surface),
                        "surface variant" to contrastRatio(colors.onSurfaceVariant, colors.surfaceVariant),
                    )
                Text(text = "Contrast check")
            }
        }

        contrastRatios.forEach { (role, ratio) ->
            assertTrue("$role text contrast must be at least 4.5:1", ratio >= 4.5f)
        }
    }

    @Test
    fun `dashboard tile stays compact and brand mark has an accessible description`() {
        var clicks = 0

        composeRule.setContent {
            GramSetuTheme {
                Column {
                    GramSetuBrandMark(contentDescription = "GramSetu logo", modifier = Modifier.testTag("brand_mark"))
                    GramSetuDashboardTile(
                        spec =
                            GramSetuTileSpec(
                                title = "Report a problem",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                vectorIcon = Icons.Filled.Home,
                            ),
                        onClick = { clicks += 1 },
                        modifier = Modifier.testTag("dashboard_tile"),
                    )
                }
            }
        }

        composeRule.onNodeWithContentDescription("GramSetu logo").assertIsDisplayed()
        composeRule.onNodeWithTag("dashboard_tile").assertHeightIsAtLeast(112.dp).performClick()
        assertEquals(1, clicks)
    }

    @Test
    fun `bottom navigation keeps tab labels accessible and routes selection`() {
        var selectedRoute: String? = null

        composeRule.setContent {
            GramSetuTheme {
                GramSetuBottomNavigationBar(
                    tabs =
                        listOf(
                            GramSetuNavigationTab("home", "Home", vectorIcon = Icons.Filled.Home),
                            GramSetuNavigationTab("hub", "Hub", vectorIcon = Icons.Filled.Info),
                        ),
                    currentRoute = "home",
                    onSelectRoute = { selectedRoute = it },
                )
            }
        }

        composeRule.onNodeWithText("Home").assertIsDisplayed()
        composeRule.onNodeWithContentDescription("Hub").assertHasClickAction().performClick()
        assertEquals("hub", selectedRoute)
    }

    @Test
    fun `all root theme buttons satisfy minimum accessible touch targets`() {
        var clicks = 0

        composeRule.setContent {
            GramSetuTheme {
                Column(verticalArrangement = Arrangement.spacedBy(GramSetuTheme.spacing.sm)) {
                    LargeActionButton(
                        text = "Submit",
                        onClick = { clicks += 1 },
                        modifier = Modifier.testTag("btn_primary"),
                    )
                    GramSetuTonalButton(
                        text = "Listen",
                        onClick = { clicks += 1 },
                        modifier = Modifier.testTag("btn_tonal"),
                    )
                    GramSetuSecondaryButton(
                        text = "Cancel",
                        onClick = { clicks += 1 },
                        modifier = Modifier.testTag("btn_secondary"),
                    )
                    GramSetuDestructiveButton(
                        text = "Erase",
                        icon = Icons.Default.Delete,
                        onClick = { clicks += 1 },
                        modifier = Modifier.testTag("btn_destructive"),
                    )
                    GramSetuIconActionButton(
                        onClick = { clicks += 1 },
                        contentDescription = "Info",
                        icon = Icons.Default.Info,
                        modifier = Modifier.testTag("btn_icon"),
                    )
                }
            }
        }

        composeRule.onNodeWithTag("btn_primary").assertHeightIsAtLeast(56.dp).performClick()
        composeRule.onNodeWithTag("btn_tonal").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithTag("btn_secondary").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithTag("btn_destructive").assertHeightIsAtLeast(48.dp).performClick()
        composeRule.onNodeWithTag("btn_icon").assertHeightIsAtLeast(48.dp).performClick()
        assertEquals(5, clicks)
    }

    @Test
    @Config(qualifiers = "hi")
    fun `core elements render cleanly in Hindi at 200 percent font scale`() {
        composeRule.setContent {
            val baseDensity = LocalDensity.current
            CompositionLocalProvider(LocalDensity provides Density(baseDensity.density, fontScale = 2.0f)) {
                GramSetuTheme {
                    DesignSystemShowcase()
                }
            }
        }

        composeRule.onNodeWithText("ग्रामसेतु").assertIsDisplayed()
        composeRule.onNodeWithText("पेयजल").assertIsDisplayed()
        composeRule.onNodeWithTag("voice_ptt").performScrollTo().assertIsDisplayed()
    }
}

private fun contrastRatio(
    first: Color,
    second: Color,
): Float {
    val firstLuminance = relativeLuminance(first)
    val secondLuminance = relativeLuminance(second)
    val lighter = maxOf(firstLuminance, secondLuminance)
    val darker = minOf(firstLuminance, secondLuminance)
    return (lighter + 0.05f) / (darker + 0.05f)
}

private fun relativeLuminance(color: Color): Float =
    0.2126f * linearize(color.red) +
        0.7152f * linearize(color.green) +
        0.0722f * linearize(color.blue)

private fun linearize(channel: Float): Float =
    if (channel <= 0.04045f) {
        channel / 12.92f
    } else {
        ((channel + 0.055f) / 1.055f).pow(2.4f)
    }

@Composable
private fun DesignSystemShowcase() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(GramSetuTheme.spacing.sm),
    ) {
        GramSetuTopHeader(title = "ग्रामसेतु", subtitle = "रामपुर पंचायत")
        GramSetuStepIndicator(
            steps = listOf("श्रेणी", "विवरण", "फोटो", "समीक्षा"),
            activeIndex = 1,
        )
        GramSetuCategoryBadge(categoryKey = "water", label = "पेयजल")
        GramSetuStatusPill(text = "सक्रिय", tone = GramSetuTone.SUCCESS, icon = Icons.Default.Check)
        SyncStatusBadge(status = SyncStatus.SERVER_ACKNOWLEDGED)
        GramSetuAvatar(displayName = "सीता देवी", isActive = true)
        GramSetuTextField(value = "", onValueChange = {}, label = "विवरण लिखें")
        GramSetuTimelineItem(
            title = "दर्ज की गई",
            timestamp = "16 Dec 2026",
            style = GramSetuTimelineStyle(isLast = true, isHighlighted = true),
        )
        GramSetuVoicePushToTalkButton(
            state = GramSetuVoiceButtonState.IDLE,
            onClick = {},
            modifier = Modifier.testTag("voice_ptt"),
        )
        GramSetuEmptyStateCard(title = "कोई सूचना नहीं", body = "अभी कोई सक्रिय सूचना नहीं है।")
    }
}
