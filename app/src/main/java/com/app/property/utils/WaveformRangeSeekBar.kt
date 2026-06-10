package com.app.property.utils

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

class WaveformRangeSeekBar @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var sampleData = floatArrayOf(
        0.1f, 0.2f, 0.15f, 0.3f, 0.25f, 0.4f, 0.35f, 0.6f, 0.45f, 0.7f,
        0.5f, 0.8f, 0.55f, 0.6f, 0.4f, 0.5f, 0.35f, 0.55f, 0.45f, 0.38f,
        0.42f, 0.9f, 0.5f, 0.65f, 0.55f, 0.48f, 0.35f, 0.25f, 0.5f, 0.3f,
        0.4f, 0.55f, 0.35f, 0.45f, 0.2f, 0.1f
    )

    var leftProgress = 0.0f
        set(value) { field = max(0.0f, min(value, rightProgress - 0.05f)); invalidate() }

    var rightProgress = 0.7f
        set(value) { field = max(leftProgress + 0.05f, min(value, 1.0f)); invalidate() }

    private val activeColor = Color.parseColor("#00D1C1")
    private val inactiveColor = Color.parseColor("#E0E0E0")
    private val thumbRadius = 30f
    private val barPadding = 4f

    private val wavePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val thumbPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE; style = Paint.Style.FILL }
    private val thumbStrokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = activeColor; style = Paint.Style.STROKE; strokeWidth = 6f }
    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { strokeWidth = 6f; strokeCap = Paint.Cap.ROUND }

    private var activeThumb = 0

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val viewWidth = width.toFloat()
        val viewHeight = height.toFloat()
        val padding = thumbRadius
        val usableWidth = viewWidth - (padding * 2)
        val centerY = viewHeight - thumbRadius - 10f

        val leftThumbX = padding + (leftProgress * usableWidth)
        val rightThumbX = padding + (rightProgress * usableWidth)

        // Draw Baseline
        linePaint.color = inactiveColor
        canvas.drawLine(padding, centerY, viewWidth - padding, centerY, linePaint)
        linePaint.color = activeColor
        canvas.drawLine(leftThumbX, centerY, rightThumbX, centerY, linePaint)

        // Draw Waveform Bars
        if (sampleData.isNotEmpty()) {
            val totalBars = sampleData.size
            val barWidth = ((usableWidth - (barPadding * (totalBars - 1))) / totalBars) * 0.7f
            val maxWaveHeight = centerY - 30f

            // Adjust this offset to close the gap at the front selector
            val startOffset = thumbRadius * 0.2f

            for (i in sampleData.indices) {
                val barX = padding + startOffset + (i * (barWidth + barPadding)) + (barWidth / 2f)
                val barHeight = sampleData[i] * maxWaveHeight

                val lineStrokeWidth = linePaint.strokeWidth / 2f
                val left = barX - (barWidth / 2f)
                val right = barX + (barWidth / 2f)
                val bottom = centerY - lineStrokeWidth
                val top = bottom - barHeight

                wavePaint.color = if (barX in leftThumbX..rightThumbX) activeColor else inactiveColor

                // Draw rounded top, flat bottom
                canvas.drawRoundRect(left, top, right, bottom + (barWidth / 2f), barWidth / 2f, barWidth / 2f, wavePaint)
                canvas.drawRect(left, bottom - (barWidth / 2f), right, bottom, wavePaint)
            }
        }

        // Draw Thumbs
        canvas.drawCircle(leftThumbX, centerY, thumbRadius, thumbPaint)
        canvas.drawCircle(leftThumbX, centerY, thumbRadius, thumbStrokePaint)
        canvas.drawCircle(rightThumbX, centerY, thumbRadius, thumbPaint)
        canvas.drawCircle(rightThumbX, centerY, thumbRadius, thumbStrokePaint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val viewWidth = width.toFloat()
        val padding = thumbRadius
        val usableWidth = viewWidth - (padding * 2)
        val touchX = event.x
        val relativeProgress = max(0.0f, min((touchX - padding) / usableWidth, 1.0f))

        val leftThumbX = padding + (leftProgress * usableWidth)
        val rightThumbX = padding + (rightProgress * usableWidth)

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                val distL = abs(touchX - leftThumbX)
                val distR = abs(touchX - rightThumbX)
                activeThumb = if (distL < distR && distL < 100f) 1 else if (distR < distL && distR < 100f) 2 else 0
            }
            MotionEvent.ACTION_MOVE -> {
                if (activeThumb == 1) leftProgress = relativeProgress
                else if (activeThumb == 2) rightProgress = relativeProgress
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> activeThumb = 0
        }
        return true
    }
}