package com.app.property.ui.activities

import android.content.Intent
import android.graphics.Canvas
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.app.property.R
import com.app.property.adapter.agentFlowAdapter.YourListedPropertyAdapter
import com.app.property.databinding.ActivityYourListedPropertiesViewBinding
import com.google.android.material.card.MaterialCardView
import com.google.android.material.shape.CornerFamily

class YourListedPropertiesViewActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityYourListedPropertiesViewBinding.inflate(layoutInflater)
    }

    private val propertyAdapter: YourListedPropertyAdapter by lazy {
        YourListedPropertyAdapter(
            onItemClick = { clickedItem ->
                val intent = Intent(this, RequestServiceActivity::class.java)
                startActivity(intent)
            },
            onDeleteClick = { itemToDelete ->
                propertyAdapter.removeItem(itemToDelete)
            }
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        setupRecyclerView()
        setupClicks()
    }

    private fun setupRecyclerView() = with(binding) {
        urListedPropertyRV.layoutManager = LinearLayoutManager(this@YourListedPropertiesViewActivity)
        urListedPropertyRV.adapter = propertyAdapter

        val swipeHelperCallback = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {

            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    if (direction == ItemTouchHelper.LEFT) {
                        propertyAdapter.setSwipedItem(position)
                    } else if (direction == ItemTouchHelper.RIGHT) {
                        if (position == propertyAdapter.getSwipedPosition()) {
                            propertyAdapter.closeAnySwipedItem()
                        }
                    }
                    propertyAdapter.notifyItemChanged(position)
                }
            }

            override fun onChildDraw(
                c: Canvas,
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                dX: Float,
                dY: Float,
                actionState: Int,
                isCurrentlyActive: Boolean
            ) {
                if (actionState == ItemTouchHelper.ACTION_STATE_SWIPE) {
                    val itemView = viewHolder.itemView
                    val maxSwipeWidth = itemView.width * 0.28f
                    val position = viewHolder.bindingAdapterPosition

                    val translationX = if (position == propertyAdapter.getSwipedPosition()) {
                        if (dX > 0) {
                            Math.min(dX - maxSwipeWidth, 0f)
                        } else {
                            Math.max(dX - maxSwipeWidth, -maxSwipeWidth)
                        }
                    } else {
                        if (dX < 0) {
                            Math.max(dX, -maxSwipeWidth)
                        } else {
                            0f
                        }
                    }

                    val foregroundView = itemView.findViewById<MaterialCardView>(R.id.foregroundCard)
                    foregroundView?.translationX = translationX

                    // Resolve sdp layout resources dynamic identifier safely
                    val resId = itemView.context.resources.getIdentifier("_15sdp", "dimen", itemView.context.packageName)
                    val defaultRadius = if (resId != 0) itemView.context.resources.getDimension(resId) else (foregroundView?.radius ?: 0f)

                    if (translationX < 0) {
                        foregroundView?.shapeAppearanceModel = foregroundView?.shapeAppearanceModel
                            ?.toBuilder()
                            ?.setTopLeftCorner(CornerFamily.ROUNDED, defaultRadius)
                            ?.setBottomLeftCorner(CornerFamily.ROUNDED, defaultRadius)
                            ?.setTopRightCorner(CornerFamily.ROUNDED, 0f)
                            ?.setBottomRightCorner(CornerFamily.ROUNDED, 0f)
                            ?.build()!!
                    } else if (translationX == 0f && position != propertyAdapter.getSwipedPosition()) {
                        foregroundView?.shapeAppearanceModel = foregroundView?.shapeAppearanceModel
                            ?.toBuilder()
                            ?.setAllCorners(CornerFamily.ROUNDED, defaultRadius)
                            ?.build()!!
                    }
                } else {
                    super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive)
                }
            }

            override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
                super.clearView(recyclerView, viewHolder)
                val position = viewHolder.bindingAdapterPosition
                val foregroundView = viewHolder.itemView.findViewById<MaterialCardView>(R.id.foregroundCard)

                val resId = viewHolder.itemView.context.resources.getIdentifier("_15sdp", "dimen", viewHolder.itemView.context.packageName)
                val defaultRadius = if (resId != 0) viewHolder.itemView.context.resources.getDimension(resId) else (foregroundView?.radius ?: 0f)

                if (position != propertyAdapter.getSwipedPosition()) {
                    foregroundView?.translationX = 0f
                    foregroundView?.shapeAppearanceModel = foregroundView?.shapeAppearanceModel
                        ?.toBuilder()
                        ?.setAllCorners(CornerFamily.ROUNDED, defaultRadius)
                        ?.build()!!
                }
            }
        }

        ItemTouchHelper(swipeHelperCallback).attachToRecyclerView(urListedPropertyRV)
    }

    private fun setupClicks() = with(binding) {
        backIV.setOnClickListener {
            finish()
        }
    }
}