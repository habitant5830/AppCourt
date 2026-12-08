
package org.thal.appcourt

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.thal.appcourt.ui.theme.AppPalette
import org.thal.appcourt.ui.theme.ThemeMode

@Composable
fun AppearanceScreen(
    selectedMode: ThemeMode,
    selectedPalette: AppPalette,
    onModeChange: (ThemeMode) -> Unit,
    onPaletteChange: (AppPalette) -> Unit,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "‹",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.clickable(onClick = onBackClick)
            )

            Text(
                text = "Appearance",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        Text(
            text = "Theme mode",
            style = MaterialTheme.typography.titleLarge
        )

        ThemeMode.entries.forEach { mode ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium)
                    .background(
                        if (selectedMode == mode)
                            MaterialTheme.colorScheme.primaryContainer
                        else
                            MaterialTheme.colorScheme.surfaceVariant
                    )
                    .clickable { onModeChange(mode) }
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedMode == mode,
                    onClick = { onModeChange(mode) }
                )

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = mode.displayName,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        HorizontalDivider()

        Text(
            text = "Color palette",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "Choose the colors used throughout AppCourt.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        val paletteColors = mapOf(
            AppPalette.Aurora to Color(0xFF087F75),
            AppPalette.Amethyst to Color(0xFF7951A8),
            AppPalette.Coastal to Color(0xFF2868A5),
            AppPalette.Meadow to Color(0xFF547C36),
            AppPalette.Blossom to Color(0xFFB34F70),
            AppPalette.Sunrise to Color(0xFFAD642D)
        )

        AppPalette.entries.forEach { palette ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPaletteChange(palette) }
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selectedPalette == palette,
                    onClick = { onPaletteChange(palette) }
                )

                Spacer(modifier = Modifier.width(12.dp))

                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(paletteColors.getValue(palette))
                )

                Spacer(modifier = Modifier.width(14.dp))

                Text(
                    text = palette.displayName,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
