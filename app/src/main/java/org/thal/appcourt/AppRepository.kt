package org.thal.appcourt

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

class AppRepository(private val context: Context) {

    fun getInstalledApps(): List<org.thal.appcourt.AppInfo> {
        val packageManager = context.packageManager

        val installedApplications = if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
        ) {
            packageManager.getInstalledApplications(
                PackageManager.ApplicationInfoFlags.of(0)
            )
        } else {
            @Suppress("DEPRECATION")
            packageManager.getInstalledApplications(0)
        }

        return installedApplications.map { applicationInfo ->

            @Suppress("DEPRECATION")
            val packageInfo = if (
                Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU
            ) {
                packageManager.getPackageInfo(
                    applicationInfo.packageName,
                    PackageManager.PackageInfoFlags.of(
                        PackageManager.GET_PERMISSIONS.toLong()
                    )
                )
            } else {
                @Suppress("DEPRECATION")
                packageManager.getPackageInfo(
                    applicationInfo.packageName,
                    PackageManager.GET_PERMISSIONS
                )
            }

            val versionName = packageInfo.versionName
            val permissions = packageInfo.requestedPermissions?.toList() ?: emptyList()
            val permissionDetails = permissions.mapIndexed { index, permissionName ->

                val protectionLevel = try {
                    val permissionInfo = packageManager.getPermissionInfo(permissionName, 0)

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                        permissionInfo.getProtection()
                    } else {
                        @Suppress("DEPRECATION")
                        permissionInfo.protectionLevel
                    }
                } catch (_: PackageManager.NameNotFoundException) {
                    null
                }

                PermissionInfo(
                    name = permissionName,
                    isGranted = packageManager.checkPermission(
                        permissionName,
                        applicationInfo.packageName
                    ) == PackageManager.PERMISSION_GRANTED,
                    protectionLevel = protectionLevel
                )
            }

            AppInfo(
                appName = packageManager.getApplicationLabel(applicationInfo).toString(),
                packageName = applicationInfo.packageName,
                appIcon = packageManager.getApplicationIcon(applicationInfo) ,
                isSystemApp = (
                    applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_SYSTEM
                ) != 0,
                versionName = versionName,
                permissions = permissionDetails
            )
        }.sortedBy { it.appName.lowercase() }
    }
}