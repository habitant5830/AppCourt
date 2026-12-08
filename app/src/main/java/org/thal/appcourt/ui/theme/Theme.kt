
package org.thal.appcourt.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

private data class PaletteColors(
    val lightPrimary: Color,
    val lightSecondary: Color,
    val lightBackground: Color,
    val lightSurface: Color,
    val darkPrimary: Color,
    val darkSecondary: Color,
    val darkBackground: Color,
    val darkSurface: Color
)

private val palettes = mapOf(
    AppPalette.Aurora to PaletteColors(
        Color(0xFF087F75), Color(0xFF4B9D91),
        Color(0xFFF0F8F5), Color(0xFFE5F2ED),
        Color(0xFF72D5C2), Color(0xFF91BFB5),
        Color(0xFF102522), Color(0xFF19332F)
    ),
    AppPalette.Amethyst to PaletteColors(
        Color(0xFF7951A8), Color(0xFF9878BB),
        Color(0xFFF6F1FA), Color(0xFFEDE4F5),
        Color(0xFFC5A4EB), Color(0xFFBBA6D0),
        Color(0xFF241B30), Color(0xFF332641)
    ),
    AppPalette.Coastal to PaletteColors(
        Color(0xFF2868A5), Color(0xFF5C91C0),
        Color(0xFFF0F6FC), Color(0xFFE3EDF8),
        Color(0xFF8FC5F4), Color(0xFFA3BDD8),
        Color(0xFF152538), Color(0xFF20364D)
    ),
    AppPalette.Meadow to PaletteColors(
        Color(0xFF547C36), Color(0xFF819B5C),
        Color(0xFFF3F7ED), Color(0xFFE8F0DE),
        Color(0xFFAED080), Color(0xFFB6C59A),
        Color(0xFF20291A), Color(0xFF2C3923)
    ),
    AppPalette.Blossom to PaletteColors(
        Color(0xFFB34F70), Color(0xFFC77991),
        Color(0xFFFCF2F5), Color(0xFFF5E5EB),
        Color(0xFFF0A3BB), Color(0xFFD8A8B7),
        Color(0xFF301D26), Color(0xFF402632)
    ),
    AppPalette.Sunrise to PaletteColors(
        Color(0xFFAD642D), Color(0xFFC18A55),
        Color(0xFFFCF5ED), Color(0xFFF5E9D9),
        Color(0xFFF0B77F), Color(0xFFD6B18C),
        Color(0xFF302317), Color(0xFF403020)
    )
)

@Composable
fun AppCourtTheme(
    palette: AppPalette = AppPalette.Aurora,
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = palettes[palette] ?: palettes.getValue(AppPalette.Aurora)

    val lightPrimaryContainer = lerp(
        colors.lightBackground,
        colors.lightPrimary,
        0.14f
    )

    val darkPrimaryContainer = lerp(
        colors.darkBackground,
        colors.darkPrimary,
        0.24f
    )

    val lightSecondaryContainer = lerp(
        colors.lightBackground,
        colors.lightSecondary,
        0.12f
    )

    val darkSecondaryContainer = lerp(
        colors.darkBackground,
        colors.darkSecondary,
        0.20f
    )

    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = colors.darkPrimary,
            onPrimary = Color(0xFF14201D),
            secondary = colors.darkSecondary,
            onSecondary = Color(0xFF19211E),
            background = colors.darkBackground,
            onBackground = Color(0xFFE8F0EC),
            surface = colors.darkSurface,
            onSurface = Color(0xFFE8F0EC),
            surfaceVariant = lerp(
                colors.darkSurface,
                colors.darkSecondary,
                0.10f
            ),
            onSurfaceVariant = Color(0xFFC0CEC7),
            outline = Color(0xFF71847B),
            primaryContainer = darkPrimaryContainer,
            onPrimaryContainer = Color(0xFFE8F0EC),
            secondaryContainer = darkSecondaryContainer,
            onSecondaryContainer = Color(0xFFE8F0EC),
        )
    } else {
        lightColorScheme(
            primary = colors.lightPrimary,
            onPrimary = Color.White,
            secondary = colors.lightSecondary,
            onSecondary = Color.White,
            background = colors.lightBackground,
            onBackground = Color(0xFF202820),
            surface = colors.lightSurface,
            onSurface = Color(0xFF202820),
            surfaceVariant = lerp(
                colors.lightSurface,
                colors.lightSecondary,
                0.12f
            ),
            onSurfaceVariant = Color(0xFF536158),
            outline = Color(0xFF89968D),
            primaryContainer = lightPrimaryContainer,
            onPrimaryContainer = Color(0xFF202820),
            secondaryContainer = lightSecondaryContainer,
            onSecondaryContainer = Color(0xFF202820),
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
