package com.example.shoelutionist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OrderAdapter(private var list: List<Order>) :
    RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvId: TextView      = view.findViewById(R.id.tvOrderId)
        val tvShoe: TextView    = view.findViewById(R.id.tvShoeName)
        val tvService: TextView = view.findViewById(R.id.tvService)
        val tvStatus: TextView  = view.findViewById(R.id.tvStatus)
        val tvPrice: TextView   = view.findViewById(R.id.tvPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = list[position]
        holder.tvId.text      = "#${order.id}"
        holder.tvShoe.text    = order.shoeName
        holder.tvService.text = order.service
        holder.tvStatus.text  = order.status
        holder.tvPrice.text   = "Rp ${"%,d".format(order.price)}"
    }

    override fun getItemCount() = list.size

    fun updateList(newList: List<Order>) {
        list = newList
        notifyDataSetChanged()
    }
}