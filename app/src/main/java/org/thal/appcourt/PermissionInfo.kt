package org.thal.appcourt

data class PermissionInfo(
    val name: String,
    val isGranted: Boolean,
    val protectionLevel: Int?
)

fun getProtectionLabel(protectionLevel: Int?): String {
    if (protectionLevel == null) return "Unknown"

    return when (
        protectionLevel and 0xF
    ) {
        android.content.pm.PermissionInfo.PROTECTION_NORMAL -> "Normal"
        android.content.pm.PermissionInfo.PROTECTION_DANGEROUS -> "Dangerous"
        android.content.pm.PermissionInfo.PROTECTION_SIGNATURE -> "Signature"
        android.content.pm.PermissionInfo.PROTECTION_INTERNAL -> "Internal"
        else -> "Other"
    }
}
fun getPermissionCategory(name: String): String {
    return when {
        name.contains("LOCATION") -> "Location"
        name.contains("CAMERA") -> "Camera"
        name.contains("RECORD_AUDIO") -> "Microphone"
        name.contains("CONTACTS") || name.contains("ACCOUNTS") -> "Contacts"
        name.contains("CALENDAR") -> "Calendar"
        name.contains("PHONE") || name.contains("CALL") -> "Phone"
        name.contains("SMS") || name.contains("MMS") -> "Messages"
        name.contains("STORAGE") || name.contains("MEDIA") -> "Storage & Media"
        name.contains("BLUETOOTH") ||
                name.contains("NEARBY") -> "Nearby Devices"
        name.contains("SENSORS") ||
                name.contains("ACTIVITY_RECOGNITION") -> "Sensors"
        name.contains("NETWORK") ||
                name.contains("INTERNET") -> "Network"
        name.contains("NOTIFICATION") -> "Notifications"
        else -> "Other"
    }
}