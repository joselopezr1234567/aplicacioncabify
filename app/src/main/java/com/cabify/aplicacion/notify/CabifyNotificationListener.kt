package com.cabify.aplicacion.notify


import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import com.cabify.aplicacion.util.AppBus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CabifyNotificationListener : NotificationListenerService() {

    private val scope = CoroutineScope(Dispatchers.Default)

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val pkg = sbn?.packageName ?: return
        if (pkg != "com.cabify.aplicacion") return

        val extras = sbn.notification.extras
        val title = extras.getCharSequence("android.title")?.toString() ?: ""
        val text = extras.getCharSequence("android.text")?.toString() ?: ""

        scope.launch { AppBus.emitNotification(title, text) }
    }
}
