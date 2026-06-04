package com.example.shoelutionist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TrackingAdapter(private var list: List<Order>) :
    RecyclerView.Adapter<TrackingAdapter.TrackingViewHolder>() {

    // Status timeline urutan
    private val statusSteps = listOf(
        "Order Masuk",
        "Dijemput",
        "Dicuci",
        "Quality Check",
        "Selesai",
        "Diantar"
    )

    inner class TrackingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvOrderId   : TextView = view.findViewById(R.id.tvTrackingOrderId)
        val tvShoeName  : TextView = view.findViewById(R.id.tvTrackingShoeName)
        val tvService   : TextView = view.findViewById(R.id.tvTrackingService)
        val tvStatus    : TextView = view.findViewById(R.id.tvTrackingStatus)
        val tvDate      : TextView = view.findViewById(R.id.tvTrackingDate)
        val tvStep1     : TextView = view.findViewById(R.id.tvStep1)
        val tvStep2     : TextView = view.findViewById(R.id.tvStep2)
        val tvStep3     : TextView = view.findViewById(R.id.tvStep3)
        val tvStep4     : TextView = view.findViewById(R.id.tvStep4)
        val tvStep5     : TextView = view.findViewById(R.id.tvStep5)
        val tvStep6     : TextView = view.findViewById(R.id.tvStep6)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrackingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tracking, parent, false)
        return TrackingViewHolder(view)
    }

    override fun onBindViewHolder(holder: TrackingViewHolder, position: Int) {
        val order = list[position]

        holder.tvOrderId.text  = "#${order.id}"
        holder.tvShoeName.text = order.shoeName
        holder.tvService.text  = order.service
        holder.tvStatus.text   = order.status
        holder.tvDate.text     = order.date

        val stepViews = listOf(
            holder.tvStep1,
            holder.tvStep2,
            holder.tvStep3,
            holder.tvStep4,
            holder.tvStep5,
            holder.tvStep6
        )

        val currentIndex = statusSteps.indexOf(order.status)

        stepViews.forEachIndexed { index, textView ->
            textView.text = statusSteps[index]
            when {
                index < currentIndex  -> {
                    // Sudah lewat
                    textView.setTextColor(0xFF6C63FF.toInt())
                    textView.alpha = 1f
                }
                index == currentIndex -> {
                    // Status sekarang
                    textView.setTextColor(0xFFFF6B35.toInt())
                    textView.alpha = 1f
                }
                else -> {
                    // Belum
                    textView.setTextColor(0xFFAAAAAA.toInt())
                    textView.alpha = 0.5f
                }
            }
        }
    }

    override fun getItemCount() = list.size

    fun updateList(newList: List<Order>) {
        list = newList
        notifyDataSetChanged()
    }
}