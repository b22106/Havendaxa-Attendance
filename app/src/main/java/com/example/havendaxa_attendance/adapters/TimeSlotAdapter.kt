package com.example.havendaxa_attendance.Adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.havendaxa_attendance.R

class TimeSlotAdapter(
    private val timeSlots: List<String>,
    private val onTimeSlotSelected: (String) -> Unit
) : RecyclerView.Adapter<TimeSlotAdapter.TimeSlotViewHolder>() {

    private var selectedPosition = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TimeSlotViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_time_slot, parent, false)
        return TimeSlotViewHolder(view)
    }

    override fun onBindViewHolder(holder: TimeSlotViewHolder, @SuppressLint("RecyclerView") position: Int) {
        val timeSlot = timeSlots[position]
        holder.bind(timeSlot, position == selectedPosition)

        holder.itemView.setOnClickListener {
            val previousPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(previousPosition)
            notifyItemChanged(position)
            onTimeSlotSelected(timeSlot)
        }
    }

    override fun getItemCount(): Int = timeSlots.size

    inner class TimeSlotViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvTimeSlot: TextView = view.findViewById(R.id.tv_time_slot)

        fun bind(timeSlot: String, isSelected: Boolean) {
            tvTimeSlot.text = timeSlot
            tvTimeSlot.setBackgroundResource(if (isSelected) R.drawable.bg_selected else R.drawable.bg_unselected)
        }
    }
}
