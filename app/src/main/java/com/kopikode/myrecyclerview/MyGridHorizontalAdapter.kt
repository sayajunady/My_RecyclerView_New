package com.kopikode.myrecyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MyGridHorizontalAdapter(private val dataList: List<String>) :
    RecyclerView.Adapter<MyGridHorizontalAdapter.MyViewHolder>() {

    inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // Sesuaikan ID dengan layout baru: item_grid_horizontal_layout.xml
        val textView: TextView = itemView.findViewById(R.id.grid_item_text)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context)
            // 👈 KEY: Menggunakan layout item yang berbeda
            .inflate(R.layout.item_grid_horizontal_layout, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val currentItem = dataList[position]
        holder.textView.text = currentItem
    }

    override fun getItemCount() = dataList.size
}