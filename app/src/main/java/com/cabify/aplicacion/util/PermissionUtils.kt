package com.cabify.aplicacion.util

import android.content.Context
import android.provider.Settings
import android.text.TextUtils
import androidx.core.app.NotificationManagerCompat

object PermissionUtils {

    // serviceId: "com.tu.paquete/.access.AccessReadService"
    fun isAccessibilityEnabled(context: Context, serviceId: String): Boolean {
        val enabled = Settings.Secure.getInt(
            context.contentResolver,
            Settings.Secure.ACCESSIBILITY_ENABLED, 0
        ) == 1
        if (!enabled) return false
        val settingValue = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: return false
        val splitter = TextUtils.SimpleStringSplitter(':')
        splitter.setString(settingValue)
        while (splitter.hasNext()) {
            val s = splitter.next()
            if (s.equals(serviceId, ignoreCase = true)) return true
        }
        return false
    }

    fun isNotificationListenerEnabled(context: Context): Boolean {
        val enabledPkgs = NotificationManagerCompat.getEnabledListenerPackages(context)
        return enabledPkgs.contains(context.packageName)
    }
}
