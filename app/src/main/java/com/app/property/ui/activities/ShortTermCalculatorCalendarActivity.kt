package com.app.property.ui.activities

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.app.property.R
import com.app.property.databinding.ActivityShortTermCalculatorCalendarBinding
import com.app.property.utils.DotDecorator
import com.app.property.utils.SelectionDecorator
import com.app.property.utils.setSafeOnClickListener
import com.prolificinteractive.materialcalendarview.CalendarDay
import com.prolificinteractive.materialcalendarview.MaterialCalendarView

class ShortTermCalculatorCalendarActivity : AppCompatActivity() {

    private val binding: ActivityShortTermCalculatorCalendarBinding by lazy {
        ActivityShortTermCalculatorCalendarBinding.inflate(layoutInflater)
    }

    private var selectedDate: CalendarDay? = null
    private val datesWithDots: MutableSet<CalendarDay> = mutableSetOf<CalendarDay>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        setupClicks()
        setupCalendarLogic()
    }

    private fun setupCalendarLogic() = with(binding) {
        calendarView.selectionMode = MaterialCalendarView.SELECTION_MODE_SINGLE

        calendarView.selectionColor = Color.TRANSPARENT

        calendarView.setOnDateChangedListener { _, date, selected ->
            if (selectedDate == date) {
                if (datesWithDots.contains(date)) {
                    datesWithDots.remove(date)
                } else {
                    datesWithDots.add(date)
                }
            }

            selectedDate = date
            refreshDecorators()
        }
    }

    private fun refreshDecorators() {
        binding.calendarView.removeDecorators()

        selectedDate?.let { day ->
            binding.calendarView.addDecorator(
                SelectionDecorator(this@ShortTermCalculatorCalendarActivity, day)
            )
        }

        for (dotDate: CalendarDay in datesWithDots) {
            val dotColor = ContextCompat.getColor(this@ShortTermCalculatorCalendarActivity, R.color.white)
            binding.calendarView.addDecorator(
                DotDecorator(dotColor, dotDate)
            )
        }
    }

    private fun setupClicks() = with(binding) {

        backIV.setOnClickListener {
            finish()
        }
    }
}