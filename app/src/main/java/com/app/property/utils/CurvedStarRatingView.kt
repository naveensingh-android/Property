package com.app.property.utils

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.core.content.ContextCompat
import com.app.property.R
import com.google.android.material.card.MaterialCardView

class CurvedStarRatingView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : MaterialCardView(context, attrs, defStyleAttr) {

    private var starCount = 5
    private var rating = 0f
    private var starSize = 0f
    private var starSpacing = 0f

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val starPath = Path()

    private var emptyStarColor = ContextCompat.getColor(context, R.color.sky_white1)
    private var filledStarColor = ContextCompat.getColor(context, R.color.yellow_color)

    private var onRatingChangeListener: ((Float) -> Unit)? = null

    init {
        setCardBackgroundColor(Color.TRANSPARENT)
        cardElevation = 0f
        radius = 0f
        setWillNotDraw(false)
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val desiredHeight = MeasureSpec.getSize(heightMeasureSpec)
        val desiredWidth = desiredHeight * starCount

        val widthMode = MeasureSpec.getMode(widthMeasureSpec)
        val widthSize = MeasureSpec.getSize(widthMeasureSpec)

        val finalWidth = when (widthMode) {
            MeasureSpec.EXACTLY -> widthSize
            MeasureSpec.AT_MOST -> Math.min(desiredWidth, widthSize)
            else -> desiredWidth
        }

        setMeasuredDimension(finalWidth, desiredHeight)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        starSize = h.toFloat()
        createRoundedStarPath()
    }

    private fun createRoundedStarPath() {
        starPath.reset()

        val outerRadius = starSize / 2f
        // 0.40f keeps the inner vertices deep enough to prevent bloating
        val innerRadius = outerRadius * 0.40f
        val centerX = starSize / 2f
        val centerY = starSize / 2f

        val points = 5
        val totalPoints = points * 2
        val angleStep = Math.PI / points

        val xPoints = FloatArray(totalPoints)
        val yPoints = FloatArray(totalPoints)

        // Step 1: Calculate core points
        for (i in 0 until totalPoints) {
            val r = if (i % 2 == 0) outerRadius else innerRadius
            val angle = i * angleStep - Math.PI / 2
            xPoints[i] = centerX + r * Math.cos(angle).toFloat()
            yPoints[i] = centerY + r * Math.sin(angle).toFloat()
        }

        // Step 2: Draw the path.
        // Outer tips (even indices) get smooth curves.
        // Inner valleys (odd indices) remain sharp to protect the star structural look.
        for (i in 0 until totalPoints) {
            val cx = xPoints[i]
            val cy = yPoints[i]

            if (i == 0) {
                // Start midway before the first outer tip to smoothly transition into it
                val prevX = xPoints[totalPoints - 1]
                val prevY = yPoints[totalPoints - 1]
                val startX = prevX + (cx - prevX) * 0.5f
                val startY = prevY + (cy - prevY) * 0.5f
                starPath.moveTo(startX, startY)
            }

            if (i % 2 == 0) {
                // This is an outer tip. Curve over it smoothly to the next segment midpoint.
                val nextX = xPoints[(i + 1) % totalPoints]
                val nextY = yPoints[(i + 1) % totalPoints]

                val midX = cx + (nextX - cx) * 0.5f
                val midY = cy + (nextY - cy) * 0.5f

                starPath.quadTo(cx, cy, midX, midY)
            } else {
                // This is an inner valley point. Draw straight to it to keep it clean,
                // then line halfway up to the next outer point.
                starPath.lineTo(cx, cy)

                val nextX = xPoints[(i + 1) % totalPoints]
                val nextY = yPoints[(i + 1) % totalPoints]
                val midX = cx + (nextX - cx) * 0.5f
                val midY = cy + (nextY - cy) * 0.5f

                starPath.lineTo(midX, midY)
            }
        }

        starPath.close()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val totalRenderWidth = starSize * starCount
        val startOffset = (width - totalRenderWidth) / 2f

        for (i in 0 until starCount) {
            val starX = startOffset + (i * starSize)
            val starY = 0f

            canvas.save()
            canvas.translate(starX, starY)

            val starValue = i + 1f

            paint.color = emptyStarColor
            canvas.drawPath(starPath, paint)

            val fillPercent = when {
                rating >= starValue -> 1f
                rating > i -> rating - i
                else -> 0f
            }

            if (fillPercent > 0f) {
                canvas.save()
                canvas.clipRect(0f, 0f, starSize * fillPercent, starSize)
                paint.color = filledStarColor
                canvas.drawPath(starPath, paint)
                canvas.restore()
            }

            canvas.restore()
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN || event.action == MotionEvent.ACTION_MOVE) {
            val totalRenderWidth = starSize * starCount
            val startOffset = (width - totalRenderWidth) / 2f

            val relativeX = event.x - startOffset
            var newRating = (relativeX / starSize) + 0.5f

            newRating = Math.round(newRating * 2) / 2.0f
            newRating = newRating.coerceIn(0f, starCount.toFloat())

            if (rating != newRating) {
                rating = newRating
                invalidate()
                onRatingChangeListener?.invoke(rating)
            }
            parent.requestDisallowInterceptTouchEvent(true)
            return true
        }
        return super.onTouchEvent(event)
    }

    fun setRating(value: Float) {
        rating = value.coerceIn(0f, starCount.toFloat())
        invalidate()
    }

    fun setColors(emptyColor: Int, filledColor: Int) {
        emptyStarColor = emptyColor
        filledStarColor = filledColor
        invalidate()
    }

    fun setOnRatingChangeListener(listener: (Float) -> Unit) {
        onRatingChangeListener = listener
    }
}