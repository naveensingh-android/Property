package com.app.property.utils

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextPaint
import android.text.style.MetricAffectingSpan
import android.transition.TransitionManager
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.PopupWindow
import android.widget.TextView
import androidx.annotation.FontRes
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.res.ResourcesCompat
import androidx.core.graphics.drawable.toDrawable
import androidx.viewbinding.ViewBinding
import com.app.property.R
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale



fun View.showCustomXmlMenu(
    onRename: () -> Unit,
    onDelete: () -> Unit
) {
    val inflater = LayoutInflater.from(context)
    val popupView: View = inflater.inflate(R.layout.layout_favorite_popup, null)

    // Using exact measurements to lock the window sizing
    val popupWindow = PopupWindow(
        popupView,
        ViewGroup.LayoutParams.WRAP_CONTENT,
        ViewGroup.LayoutParams.WRAP_CONTENT,
        true
    )

    popupView.findViewById<View>(R.id.llRename)?.setOnClickListener {
        onRename()
        popupWindow.dismiss()
    }

    popupView.findViewById<View>(R.id.llDelete)?.setOnClickListener {
        onDelete()
        popupWindow.dismiss()
    }

    popupView.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED)

    // Shift left to align the right edge of the popup perfectly with the right edge of menuIV
    // Added an extra -8px tweak to account for the card elevation shadow offset
    val xOffset = -(popupView.measuredWidth - this.width) - 8
    val yOffset = 12

    popupWindow.showAsDropDown(this, xOffset, yOffset)
}

fun toggleSwitch(imageView: ImageView, isCurrentlyOn: Boolean): Boolean {
    val newState = !isCurrentlyOn
    imageView.setImageResource(
        if (newState) R.drawable.ic_switch_toggle_on
        else R.drawable.ic_switch_toggle_off
    )
    return newState
}

fun expandable(
    headerTitle: TextView,
    toggleIcon: ImageView,
    contentLayout: ConstraintLayout
) {
    val toggleListener = View.OnClickListener {
// Animate the parent layout change
        TransitionManager.beginDelayedTransition(contentLayout.parent as ViewGroup)

        val isVisible = contentLayout.visibility == View.VISIBLE

// Toggle visibility
        contentLayout.visibility = if (isVisible) View.GONE else View.VISIBLE

// Rotate icon
        toggleIcon.animate()
            .rotation(if (isVisible) 0f else 180f)
            .setDuration(300)
            .start()
    }

// Attach the listener
    headerTitle.setOnClickListener(toggleListener)
    toggleIcon.setOnClickListener(toggleListener)
}
class CustomTypefaceSpan(private val typeface: Typeface) : MetricAffectingSpan() {
    override fun updateDrawState(ds: TextPaint) { ds.typeface = typeface }
    override fun updateMeasureState(ms: TextPaint) { ms.typeface = typeface }
}
fun TextView.setTxt(text: String?){
    this.text = text ?: ""
}
fun TextView.setTxt(value: Int?){
    if(value == null || value == 0) {
        this.text = ""
    }else{
        this.text = value.toString()
    }
}


inline fun SpannableStringBuilder.withSpan(
    span: Any,
    action: SpannableStringBuilder.() -> Unit
): SpannableStringBuilder {
    val start = length
    action()
    setSpan(span, start, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
    return this
}
fun Context.getAppFont(@FontRes fontRes: Int): Typeface? {
    return ResourcesCompat.getFont(this, fontRes)
}



//safe click listener
fun View.setSafeOnClickListener(onSafeClick: (View) -> Unit) {
    val safeClickListener = SafeClickListener {
        onSafeClick(it)
    }
    setOnClickListener(safeClickListener)
}

fun TextView.showTimePicker(context: Context, pattern: String = "hh:mm a") {
    val calendar = Calendar.getInstance()
    val hour = calendar.get(Calendar.HOUR_OF_DAY)
    val minute = calendar.get(Calendar.MINUTE)

    val timePickerDialog = TimePickerDialog(
        context, { _, selectedHour, selectedMinute ->
            val selectedCalendar = Calendar.getInstance()
            selectedCalendar.set(Calendar.HOUR_OF_DAY, selectedHour)
            selectedCalendar.set(Calendar.MINUTE, selectedMinute)

            val simpleDateFormat = SimpleDateFormat(pattern, Locale.getDefault())
            this.text = simpleDateFormat.format(selectedCalendar.time)
        }, hour, minute, false // 'false' ensures 12-hour format with AM/PM
    )
    timePickerDialog.show()
}



fun TextView.showDatePicker(context: Context, pattern: String = "dd MMM yyyy") {
    val calendar = Calendar.getInstance()

    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    val datePickerDialog = DatePickerDialog(
        context,
        { _, selectedYear, selectedMonth, selectedDay ->

            val selectedCalendar = Calendar.getInstance()
            selectedCalendar.set(selectedYear, selectedMonth, selectedDay)

            val format = SimpleDateFormat(pattern, Locale.getDefault())
            this.text = format.format(selectedCalendar.time)

        },
        year,
        month,
        day
    )

    datePickerDialog.show()
}



inline fun <T : ViewBinding> showBottomSheetDialog(
    context: Context,
    crossinline bindingInflater: (LayoutInflater) -> T,
    cancelable: Boolean = true,
    crossinline onBind: (T, BottomSheetDialog) -> Unit
) {
    val dialog = BottomSheetDialog(context)
    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

    val binding = bindingInflater(LayoutInflater.from(context))
    dialog.setContentView(binding.root)

    dialog.setCanceledOnTouchOutside(cancelable)
    dialog.setCancelable(cancelable)
    dialog.window?.setBackgroundDrawable(Color.TRANSPARENT.toDrawable())

// 🔹 Force full expansion4
    dialog.setOnShowListener { d ->
        val bottomSheet = (d as BottomSheetDialog).findViewById<FrameLayout>(
            com.google.android.material.R.id.design_bottom_sheet
        )
        bottomSheet?.let {
            val behavior = BottomSheetBehavior.from(it)
            behavior.state = BottomSheetBehavior.STATE_EXPANDED
            behavior.skipCollapsed = true
            it.layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT
            it.requestLayout()
        }
    }

    onBind(binding, dialog)
    dialog.show()
}



inline fun <T : ViewBinding> showBottomSheetDialog3(
    context: Context,
    crossinline bindingInflater: (LayoutInflater) -> T,
    cancelable: Boolean = true,
    halfRatio: Float = 0.5f, // 👈 50% height (change if needed)
    crossinline onBind: (T, BottomSheetDialog) -> Unit
) {
    val dialog = BottomSheetDialog(
        context,
        com.google.android.material.R.style.Theme_Design_BottomSheetDialog
    )

    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

    val binding = bindingInflater(LayoutInflater.from(context))
    dialog.setContentView(binding.root)

    dialog.setCanceledOnTouchOutside(cancelable)
    dialog.setCancelable(cancelable)
    dialog.window?.setBackgroundDrawable(Color.TRANSPARENT.toDrawable())

    dialog.setOnShowListener { d ->
        val bottomSheet = (d as BottomSheetDialog).findViewById<FrameLayout>(
            com.google.android.material.R.id.design_bottom_sheet
        )

        bottomSheet?.let {
            val behavior = BottomSheetBehavior.from(it)

            behavior.isFitToContents = false // 🔥 REQUIRED
            behavior.halfExpandedRatio = halfRatio // 0.4–0.6 recommended
            behavior.state = BottomSheetBehavior.STATE_HALF_EXPANDED
            behavior.skipCollapsed = false // allow drag down
        }
    }

    onBind(binding, dialog)
    dialog.show()
}


inline fun <T : ViewBinding> showBottomSheetDialog1(
    context: Context,
    crossinline bindingInflater: (LayoutInflater) -> T,
    cancelable: Boolean = true,
    crossinline onBind: (T, BottomSheetDialog) -> Unit
) {
    val dialog = BottomSheetDialog(context)
    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

    val binding = bindingInflater(LayoutInflater.from(context))
    dialog.setContentView(binding.root)

    dialog.setCanceledOnTouchOutside(cancelable)
    dialog.setCancelable(cancelable)
    dialog.window?.setBackgroundDrawable(Color.TRANSPARENT.toDrawable())
    onBind(binding, dialog)
    dialog.show()
}


inline fun <T : ViewBinding> showBottomSheetDialogFullScreen(
    context: Context,
    crossinline bindingInflater: (LayoutInflater) -> T,
    cancelable: Boolean = true,
    crossinline onBind: (T, BottomSheetDialog) -> Unit
) {
    val dialog = BottomSheetDialog(context)
    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

    val binding = bindingInflater(LayoutInflater.from(context))
    dialog.setContentView(binding.root)

    dialog.setCanceledOnTouchOutside(cancelable)
    dialog.setCancelable(cancelable)
    dialog.window?.setBackgroundDrawable(Color.TRANSPARENT.toDrawable())

    dialog.setOnShowListener { d ->
        val bottomSheetDialog = d as BottomSheetDialog
        val bottomSheet =
            bottomSheetDialog.findViewById<FrameLayout>(com.google.android.material.R.id.design_bottom_sheet)
        bottomSheet?.let {
            val behavior = BottomSheetBehavior.from(it)

// ✅ Set full height
            val layoutParams = it.layoutParams
            layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT
            it.layoutParams = layoutParams

// ✅ Force full expansion
            behavior.state = BottomSheetBehavior.STATE_EXPANDED
            behavior.skipCollapsed = true

// ✅ Ensure the background goes edge-to-edge
            it.setBackgroundColor(Color.TRANSPARENT)
        }

// ✅ Make sure the window uses the full height of the screen
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
        dialog.window?.setGravity(Gravity.BOTTOM)
    }

    onBind(binding, dialog)
    dialog.show()
}

