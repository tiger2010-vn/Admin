package com.carter.aimlab

import android.app.Activity
import android.os.Bundle
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.view.MotionEvent
import android.view.View
import android.os.Handler
import android.os.Looper
import kotlin.math.hypot
import kotlin.random.Random

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        setContentView(AimView())
    }
}

private class AimView : View {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val handler = Handler(Looper.getMainLooper())
    private var targetX = 300f
    private var targetY = 250f
    private var vx = 7f
    private var vy = 5f
    private var radius = 42f
    private var shots = 0
    private var hits = 0
    private var running = true
    private var startedAt = System.currentTimeMillis()

    constructor(context: android.content.Context) : super(context) {
        setBackgroundColor(Color.rgb(12, 14, 22))
        post(object : Runnable {
            override fun run() {
                if (running) {
                    val w = width.toFloat().coerceAtLeast(1f)
                    val h = height.toFloat().coerceAtLeast(1f)
                    targetX += vx
                    targetY += vy
                    if (targetX < radius || targetX > w - radius) vx = -vx
                    if (targetY < 100f + radius || targetY > h - radius) vy = -vy
                    targetX = targetX.coerceIn(radius, (w - radius).coerceAtLeast(radius))
                    targetY = targetY.coerceIn(100f + radius, (h - radius).coerceAtLeast(100f + radius))
                    invalidate()
                }
                handler.postDelayed(this, 16)
            }
        })
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()

        paint.color = Color.rgb(235, 45, 65)
        paint.textSize = 34f
        paint.typeface = android.graphics.Typeface.create("sans-serif-black", android.graphics.Typeface.BOLD)
        canvas.drawText("CART3R  /  AIM LAB", 28f, 48f, paint)

        paint.color = Color.LTGRAY
        paint.textSize = 20f
        paint.typeface = android.graphics.Typeface.DEFAULT
        val accuracy = if (shots == 0) 0 else hits * 100 / shots
        canvas.drawText("ĐIỂM: $hits     LƯỢT BẮN: $shots     CHÍNH XÁC: $accuracy%", 30f, 82f, paint)

        paint.color = Color.rgb(28, 34, 48)
        canvas.drawRoundRect(20f, 100f, w - 20f, h - 20f, 22f, 22f, paint)

        paint.color = Color.rgb(25, 220, 160)
        canvas.drawCircle(targetX, targetY, radius, paint)
        paint.color = Color.WHITE
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 5f
        canvas.drawCircle(targetX, targetY, radius * 0.62f, paint)
        canvas.drawCircle(targetX, targetY, radius * 0.25f, paint)
        paint.style = Paint.Style.FILL

        paint.color = Color.GRAY
        paint.textSize = 17f
        canvas.drawText("CHẠM VÀO MỤC TIÊU ĐỂ LUYỆN NGẮM  •  CHẠM GÓC TRÊN PHẢI ĐỂ ĐẶT LẠI", 28f, h - 28f, paint)
        paint.color = Color.rgb(235, 45, 65)
        canvas.drawCircle(w - 44f, 42f, 22f, paint)
        paint.color = Color.WHITE
        paint.textSize = 22f
        canvas.drawText("R", w - 51f, 50f, paint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            val x = event.x
            val y = event.y
            if (x > width - 85f && y < 90f) {
                shots = 0
                hits = 0
                startedAt = System.currentTimeMillis()
                invalidate()
                return true
            }
            if (y > 100f) {
                shots++
                if (hypot(x - targetX, y - targetY) <= radius) {
                    hits++
                    targetX = Random.nextFloat() * (width - 2 * radius) + radius
                    targetY = Random.nextFloat() * (height - 220f) + 150f
                }
                invalidate()
            }
            return true
        }
        return true
    }
}
