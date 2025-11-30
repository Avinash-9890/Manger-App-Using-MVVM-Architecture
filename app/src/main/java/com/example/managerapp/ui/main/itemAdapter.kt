package com.example.managerapp.ui.main

import android.content.ClipData
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.managerapp.data.local.item
import android.widget.TextView
import com.example.managerapp.R


class itemAdapter : RecyclerView.Adapter<itemAdapter.ItemViewHolder>() {

        private var list: List<item> = listOf<item>()

    fun submitList(newList: List<item>?) {
        list = newList ?: emptyList()
        notifyDataSetChanged()
    }


    inner class ItemViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val name = view.findViewById<TextView>(R.id.tvName)
            val qty = view.findViewById<TextView>(R.id.tvQuantity)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
            ItemViewHolder(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_row, parent, false)
            )

        override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
            val item = list[position]
            holder.name.text = item.name
            holder.qty.text = "Qty: ${item.quantity}"
        }

        override fun getItemCount() = list.size
    }

