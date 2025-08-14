package com.cabify.aplicacion.access



import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.cabify.aplicacion.util.AppBus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AccessReadService : AccessibilityService() {

    private val scope = CoroutineScope(Dispatchers.Default)

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.packageName?.toString() != "com.cabify.aplicacion") return
        val root = rootInActiveWindow ?: return

        val lines = mutableListOf<String>()
        traverse(root) { node ->
            node.text?.toString()?.takeIf { it.isNotBlank() }?.let { lines += it.trim() }
            node.contentDescription?.toString()?.takeIf { it.isNotBlank() }?.let { lines += it.trim() }
        }

        if (lines.isNotEmpty()) {
            scope.launch { AppBus.emitUiLines(lines) }
        }
    }

    override fun onInterrupt() { /* no-op */ }

    private fun traverse(node: AccessibilityNodeInfo?, onNode: (AccessibilityNodeInfo) -> Unit) {
        if (node == null) return
        onNode(node)
        for (i in 0 until node.childCount) traverse(node.getChild(i), onNode)
    }
}
