package com.app.property.utils

import android.graphics.Canvas
import android.graphics.Paint
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class GridVerticalDividerItemDecoration(
    color: Int,
    private val widthInPx: Int
) : RecyclerView.ItemDecoration() {

    private val paint = Paint().apply {
        this.color = color
        style = Paint.Style.STROKE
        strokeWidth = widthInPx.toFloat()
    }

    override fun onDraw(c: Canvas, parent: RecyclerView, state: RecyclerView.State) {
        // We only draw the line if there are 2 columns and at least one item
        if (parent.childCount <= 0) return

        // Calculate the exact horizontal middle of the RecyclerView
        val midX = (parent.left + parent.right) / 2f

        // Get the top of the first item and bottom of the last item
        var top = Float.MAX_VALUE
        var bottom = 0f

        for (i in 0 until parent.childCount) {
            val child: View = parent.getChildAt(i)
            if (child.top < top) top = child.top.toFloat()
            if (child.bottom > bottom) bottom = child.bottom.toFloat()
        }

        // Draw the vertical center line
        c.drawLine(midX, top, midX, bottom, paint)
    }
}