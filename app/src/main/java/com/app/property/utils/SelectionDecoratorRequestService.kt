package com.app.property.utils

import android.content.Context
import androidx.core.content.ContextCompat
import com.app.property.R
import com.prolificinteractive.materialcalendarview.CalendarDay
import com.prolificinteractive.materialcalendarview.DayViewDecorator
import com.prolificinteractive.materialcalendarview.DayViewFacade

class SelectionDecoratorRequestService (context: Context, private val date: CalendarDay?) : DayViewDecorator {
    private val drawable = ContextCompat.getDrawable(context, R.drawable.bg_selected_date_square)

    override fun shouldDecorate(day: CalendarDay): Boolean {
        return date != null && day == date
    }

    override fun decorate(view: DayViewFacade) {
        if (drawable != null) {
            view.setSelectionDrawable(drawable)
        }
    }
}