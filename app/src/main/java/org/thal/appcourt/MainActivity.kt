package org.thal.appcourt
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.layout.Column
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.thal.appcourt.ui.theme.AppCourtTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.HorizontalDivider
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Alignment
import androidx.compose.foundation.clickable
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.drawable.toBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.FilterChip
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.horizontalScroll
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.core.tween
import org.thal.appcourt.ui.theme.AppPalette
import org.thal.appcourt.ui.theme.ThemeMode
import android.os.Build
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowCompat
import androidx.compose.material3.IconButton
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Radar
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Security
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val preferences = getSharedPreferences("appcourt_theme_preferences", MODE_PRIVATE)

        val savedMode = runCatching {
            ThemeMode.valueOf(
                preferences.getString("theme_mode", "System") ?: "System"
            )
        }.getOrDefault(ThemeMode.System)

        val savedPalette = runCatching {
            AppPalette.valueOf(
                preferences.getString("theme_palette", "Aurora") ?: "Aurora"
            )
        }.getOrDefault(AppPalette.Aurora)

        setContent {
            var selectedMode by remember {
                mutableStateOf(savedMode)
            }

            var selectedPalette by remember {
                mutableStateOf(savedPalette)
            }

            val systemDark = androidx.compose.foundation.isSystemInDarkTheme()

            val darkTheme = when (selectedMode) {
                ThemeMode.System -> systemDark
                ThemeMode.Light -> false
                ThemeMode.Dark -> true
            }

            LaunchedEffect(selectedMode) {
                preferences.edit()
                    .putString("theme_mode", selectedMode.name)
                    .apply()
            }

            LaunchedEffect(selectedPalette) {
                preferences.edit()
                    .putString("theme_palette", selectedPalette.name)
                    .apply()
            }

            AppCourtTheme(
                palette = selectedPalette,
                darkTheme = darkTheme
            ) {
                val navigationBarColor = MaterialTheme.colorScheme.background.toArgb()

                SideEffect {
                    window.navigationBarColor = navigationBarColor

                    WindowCompat.getInsetsController(window, window.decorView)
                        .isAppearanceLightNavigationBars = !darkTheme

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        window.isNavigationBarContrastEnforced = false
                    }
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(
                        modifier = Modifier.padding(innerPadding),
                        selectedMode = selectedMode,
                        selectedPalette = selectedPalette,
                        onModeChange = { selectedMode = it },
                        onPaletteChange = { selectedPalette = it }
                    )
                }
            }
        }
    }

}

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onApplicationsClick: () -> Unit = {},
    onAppearanceClick: () -> Unit = {}
) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(start = 16.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "AppCourt",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = onAppearanceClick
            ) {
                Icon(
                    imageVector = Icons.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        Text(
            text = "Understand your apps. Know your exposure.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        )
        HorizontalDivider()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .clickable(onClick = onApplicationsClick)
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Apps,
                    contentDescription = "Applications",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Applications",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Explore installed apps and their privacy footprint.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
        }
        Row(
            Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .clickable { /* keep the existing action */ }
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Radar,
                    contentDescription = "Trackers",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Trackers",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Discover tracking technologies found in your apps.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
        }
        Row(
            Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .clickable { /* keep the existing action */ }
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Public,
                    contentDescription = "GAFAM Exposure",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "GAFAM Exposure",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Understand the presence of major technology companies on your device.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
        }
        Row(
            Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .clickable { /* keep the existing action */ }
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Security,
                    contentDescription = "Privacy Guide",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Privacy Guide",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    text = "Learn practical ways to improve your digital privacy.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
        }
        HorizontalDivider()
    }
}

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    selectedMode: ThemeMode,
    selectedPalette: AppPalette,
    onModeChange: (ThemeMode) -> Unit,
    onPaletteChange: (AppPalette) -> Unit
) {
    val navController = rememberNavController()

    var selectedApp by remember {
        mutableStateOf<AppInfo?>(null)
    }

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier,
        enterTransition = {
            fadeIn(tween(220)) +
                    slideInHorizontally(
                        initialOffsetX = { it / 14 },
                        animationSpec = tween(220)
                    )
        },
        exitTransition = {
            fadeOut(tween(180)) +
                    slideOutHorizontally(
                        targetOffsetX = { -it / 14 },
                        animationSpec = tween(180)
                    )
        },
        popEnterTransition = {
            fadeIn(tween(220)) +
                    slideInHorizontally(
                        initialOffsetX = { -it / 14 },
                        animationSpec = tween(220)
                    )
        },
        popExitTransition = {
            fadeOut(tween(180)) +
                    slideOutHorizontally(
                        targetOffsetX = { it / 14 },
                        animationSpec = tween(180)
                    )
        }
    ) {
        composable("home") {
            HomeScreen(
                onApplicationsClick = {
                    navController.navigate("applications")
                },
                onAppearanceClick = {
                    navController.navigate("appearance")
                }
            )
        }

        composable("appearance") {
            AppearanceScreen(
                selectedMode = selectedMode,
                selectedPalette = selectedPalette,
                onModeChange = onModeChange,
                onPaletteChange = onPaletteChange,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("applications") {
            ApplicationsScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onAppClick = { app ->
                    selectedApp = app
                    navController.navigate("app-details")
                }
            )
        }

        composable("app-details") {
            selectedApp?.let { app ->
                AppDetailsScreen(
                    app = app,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}


@Composable
fun ApplicationsScreen(
    onBackClick: () -> Unit = {},
    onAppClick: (AppInfo) -> Unit = {}
) {
    val context = LocalContext.current

    var apps by remember {
        mutableStateOf<List<AppInfo>>(emptyList())
    }

    var searchQuery by remember {
        mutableStateOf("")
    }

    val preferences = remember {
        context.getSharedPreferences("appcourt_preferences", 0)
    }

    var selectedFilter by remember {
        mutableStateOf(
            preferences.getString("applications_filter", "All") ?: "All"
        )
    }

    LaunchedEffect(selectedFilter) {
        preferences.edit()
            .putString("applications_filter", selectedFilter)
            .apply()
    }

    LaunchedEffect(Unit) {
        apps = withContext(Dispatchers.IO) {
            AppRepository(context).getInstalledApps()
        }
    }

    val filteredApps = apps.filter { app ->
        val matchesSearch =
            app.appName.contains(searchQuery, ignoreCase = true) ||
                    app.packageName.contains(searchQuery, ignoreCase = true)

        val matchesFilter = when (selectedFilter) {
            "System" -> app.isSystemApp
            "User" -> !app.isSystemApp
            else -> true
        }

        matchesSearch && matchesFilter
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onBackClick)
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                        imageVector = Icons.Rounded.ArrowBack,
                        contentDescription = "Back"
                    )
                Text(
                    text = "Back",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        item {
            Text(
                text = "Applications",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.shapes.medium
                    )
                    .padding(16.dp)
            )
        }

        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "${apps.size} applications found",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                HorizontalDivider()
            }
        }

        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Search applications") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary
                )
            )
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("All", "System", "User").forEach { filter ->
                    FilterChip(
                        selected = selectedFilter == filter,
                        onClick = {
                            selectedFilter = filter
                        },
                        label = {
                            Text(filter)
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }

        items(filteredApps) { app ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable {
                        onAppClick(app)
                    }
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val iconBitmap = remember(app.appIcon) {
                    app.appIcon.toBitmap().asImageBitmap()
                }

                Image(
                    bitmap = iconBitmap,
                    contentDescription = app.appName,
                    modifier = Modifier.size(48.dp)
                )

                Column {
                    Text(
                        text = app.appName,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = app.packageName,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}


@Composable
fun AppDetailsScreen(
    app: AppInfo,
    onBackClick: () -> Unit = {}
) {
    val totalPermissions = app.permissions.size

    val grantedPermissions = app.permissions.count {
        it.isGranted
    }

    val deniedPermissions = totalPermissions - grantedPermissions

    val dangerousPermissions = app.permissions.count {
        getProtectionLabel(it.protectionLevel) == "Dangerous"
    }

    val grantedDangerousPermissions = app.permissions.count {
        getProtectionLabel(it.protectionLevel) == "Dangerous" &&
                it.isGranted
    }

    val context = LocalContext.current

    val preferences = remember {
        context.getSharedPreferences("appcourt_preferences", 0)
    }

    var selectedPermissionFilter by remember(app.packageName) {
        mutableStateOf(
            preferences.getString(
                "permission_filter_${app.packageName}",
                "All"
            ) ?: "All"
        )
    }

    var collapsedCategories by remember(app.packageName) {
        mutableStateOf(
            preferences.getStringSet(
                "collapsed_categories_${app.packageName}",
                emptySet()
            )?.toSet() ?: emptySet()
        )
    }

    LaunchedEffect(app.packageName, collapsedCategories) {
        preferences.edit()
            .putStringSet(
                "collapsed_categories_${app.packageName}",
                collapsedCategories
            )
            .apply()
    }

    LaunchedEffect(app.packageName, selectedPermissionFilter) {
        preferences.edit()
            .putString(
                "permission_filter_${app.packageName}",
                selectedPermissionFilter
            )
            .apply()
    }

    val filteredPermissions = when (selectedPermissionFilter) {
        "Granted" -> app.permissions.filter {
            it.isGranted
        }

        "Not granted" -> app.permissions.filter {
            !it.isGranted
        }

        "Dangerous" -> app.permissions.filter {
            getProtectionLabel(it.protectionLevel) == "Dangerous"
        }

        "Granted Dangerous" -> app.permissions.filter {
            getProtectionLabel(it.protectionLevel) == "Dangerous" &&
                    it.isGranted
        }

        else -> app.permissions
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onBackClick)
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.ArrowBack,
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Back",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        val iconBitmap = remember(app.appIcon) {
            app.appIcon.toBitmap().asImageBitmap()
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.large)
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                bitmap = iconBitmap,
                contentDescription = app.appName,
                modifier = Modifier.size(64.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = app.appName,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )

                Text(
                    text = if (app.isSystemApp) "System application" else "User application",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        HorizontalDivider()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.large)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Package Information",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            HorizontalDivider()

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Package name",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = app.packageName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Version",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = app.versionName ?: "Unknown",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        HorizontalDivider()

        Text(
            text = "Privacy Analysis",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .padding(16.dp)
        )

        Text(
            text = "Permission Overview",
            style = MaterialTheme.typography.titleMedium
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PermissionStatCard(
                    title = "Declared",
                    count = totalPermissions,
                    modifier = Modifier.weight(1f)
                )

                PermissionStatCard(
                    title = "Granted",
                    count = grantedPermissions,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PermissionStatCard(
                    title = "Not granted",
                    count = deniedPermissions,
                    modifier = Modifier.weight(1f)
                )

                PermissionStatCard(
                    title = "Dangerous",
                    count = dangerousPermissions,
                    modifier = Modifier.weight(1f),
                    accentColor = MaterialTheme.colorScheme.error
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PermissionStatCard(
                    title = "Granted dangerous",
                    count = grantedDangerousPermissions,
                    modifier = Modifier.weight(1f),
                    accentColor = MaterialTheme.colorScheme.error
                )

                Spacer(modifier = Modifier.weight(1f))
            }
        }

        Text(
            text = "Filter Permissions",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(
                "All",
                "Granted",
                "Not granted",
                "Dangerous",
                "Granted Dangerous"
            ).forEach { filter ->
                FilterChip(
                    selected = selectedPermissionFilter == filter,
                    onClick = {
                        selectedPermissionFilter = filter
                    },
                    label = {
                        Text(filter)
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            filteredPermissions
                .groupBy { getPermissionCategory(it.name) }
                .toSortedMap()
                .forEach { (category, permissions) ->

                    val isExpanded = category !in collapsedCategories

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.medium)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable {
                                collapsedCategories = if (isExpanded) {
                                    collapsedCategories + category
                                } else {
                                    collapsedCategories - category
                                }
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "$category (${permissions.size})",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Icon(
                            imageVector = if (isExpanded) {
                                Icons.Rounded.ExpandMore
                            } else {
                                Icons.Rounded.ChevronRight
                            },
                            contentDescription = if (isExpanded) "Collapse category" else "Expand category",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    if (isExpanded) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            permissions.forEach { permission ->
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(MaterialTheme.shapes.medium)
                                        .background(MaterialTheme.colorScheme.surface)
                                        .padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = permission.name.substringAfterLast("."),
                                        style = MaterialTheme.typography.titleSmall
                                    )

                                    Text(
                                        text = permission.name,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )

                                    Text(
                                        text = if (permission.isGranted) "Granted" else "Not granted",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (permission.isGranted) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.error
                                        }
                                    )

                                    Text(
                                        text = "Protection: ${getProtectionLabel(permission.protectionLevel)}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }
                    }
                }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.large)
                    .background(MaterialTheme.colorScheme.secondaryContainer)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                )

                Text(
                    text = "Privacy information for this application will appear here.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }
    }
}

@Composable
fun PermissionStatCard(
    title: String,
    count: Int,
    modifier: Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.primary
) {
    Column(
        modifier = modifier
            .clip(MaterialTheme.shapes.large)
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = count.toString(),
            style = MaterialTheme.typography.headlineMedium,
            color = accentColor
        )

        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppCourtTheme {
        HomeScreen()
    }
}