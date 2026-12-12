package com.sanctuaryn.service

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.FrameLayout
import android.graphics.Color

/**
 * Minimal edge-handle service scaffold.
 * Start only after the user explicitly grants overlay permission.
 */
class OverlayService : Service() {
    private var windowManager: WindowManager? = null
    private var edgeHandle: FrameLayout? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        addEdgeHandle()
    }

    private fun addEdgeHandle() {
        val handle = FrameLayout(this).apply {
            setBackgroundColor(Color.rgb(255, 36, 56))
            alpha = 0.9f
            contentDescription = "sanctuaryn overlay edge handle"
            setOnClickListener {
                // TODO: attach an accessible in-app overlay panel.
            }
        }

        val params = WindowManager.LayoutParams(
            dp(5), dp(112),
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.CENTER_VERTICAL or Gravity.LEFT
        }

        windowManager?.addView(handle, params)
        edgeHandle = handle
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    override fun onDestroy() {
        edgeHandle?.let { view ->
            runCatching { windowManager?.removeView(view) }
        }
        edgeHandle = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
