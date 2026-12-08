package org.thal.appcourt

import android.graphics.drawable.Drawable

data class AppInfo(
    val appName: String,
    val packageName: String,
    val appIcon: Drawable,
    val isSystemApp: Boolean,
    val versionName: String?,
    val permissions: List<org.thal.appcourt.PermissionInfo>
)