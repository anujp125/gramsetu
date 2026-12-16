package com.gramsetu.core.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val forestPrimary = Color(0xFF145C43)
private val forestContainer = Color(0xFFE0F0E7)
private val amberPrimary = Color(0xFF82501A)
private val amberContainer = Color(0xFFF6EBDD)
private val slateBluePrimary = Color(0xFF315C7A)
private val slateBlueContainer = Color(0xFFE8EEF4)

internal val GramSetuLightColors: ColorScheme =
    lightColorScheme(
        primary = forestPrimary,
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = forestContainer,
        onPrimaryContainer = Color(0xFF15392B),
        secondary = amberPrimary,
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = amberContainer,
        onSecondaryContainer = Color(0xFF4A2F10),
        tertiary = slateBluePrimary,
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = slateBlueContainer,
        onTertiaryContainer = Color(0xFF1D3445),
        background = Color(0xFFF8FAF8),
        onBackground = Color(0xFF171B18),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF171B18),
        surfaceVariant = Color(0xFFEDF1EE),
        onSurfaceVariant = Color(0xFF414B45),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF3F6F3),
        surfaceContainer = Color(0xFFEBF0EC),
        surfaceContainerHigh = Color(0xFFE4EAE6),
        surfaceContainerHighest = Color(0xFFDDE4DF),
        surfaceDim = Color(0xFFD8DFDA),
        surfaceBright = Color(0xFFFFFFFF),
        outline = Color(0xFF69756E),
        outlineVariant = Color(0xFFC7D0CA),
        error = Color(0xFFB3261E),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFADAD8),
        onErrorContainer = Color(0xFF5A0E09),
        scrim = Color(0xFF000000),
    )

internal val DefaultGramSetuSemanticColors =
    GramSetuSemanticColors(
        success = Color(0xFF17613B),
        onSuccess = Color(0xFFFFFFFF),
        successContainer = Color(0xFFE0F0E5),
        onSuccessContainer = Color(0xFF173B27),
        warning = Color(0xFF7A4A0C),
        onWarning = Color(0xFFFFFFFF),
        warningContainer = Color(0xFFF7EBDD),
        onWarningContainer = Color(0xFF4A2F10),
        info = slateBluePrimary,
        onInfo = Color(0xFFFFFFFF),
        infoContainer = Color(0xFFE8EEF4),
        onInfoContainer = Color(0xFF1D3445),
        voiceActive = forestPrimary,
        onVoiceActive = Color(0xFFFFFFFF),
        voiceContainer = Color(0xFFDCEFE5),
        onVoiceContainer = Color(0xFF15392B),
        categoryWater = slateBluePrimary,
        categorySanitation = forestPrimary,
        categoryRoads = Color(0xFF5C4D3C),
        categoryPower = amberPrimary,
        categoryHealth = Color(0xFFB3261E),
        categoryAuto = Color(0xFF4758B8),
    )

val LocalGramSetuColors = staticCompositionLocalOf { DefaultGramSetuSemanticColors }
