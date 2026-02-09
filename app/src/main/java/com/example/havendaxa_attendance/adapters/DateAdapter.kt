package com.example.havendaxa_attendance.Adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.havendaxa_attendance.R

class DateAdapter(
    private val dates: List<String>,
    private val onDateSelected: (String) -> Unit
) : RecyclerView.Adapter<DateAdapter.DateViewHolder>() {

    private var selectedPosition = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DateViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_date, parent, false)

        return DateViewHolder(view)
    }

    override fun onBindViewHolder(holder: DateViewHolder, @SuppressLint("RecyclerView") position: Int) {
        val date = dates[position]
        holder.bind(date, position == selectedPosition)

        holder.itemView.setOnClickListener {
            val previousPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(previousPosition)
            notifyItemChanged(position)
            onDateSelected(date)
        }
    }

    override fun getItemCount(): Int = dates.size

    inner class DateViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val tvDate: TextView = view.findViewById(R.id.date)
        private val datell: LinearLayout = view.findViewById(R.id.ll_date)
        private val days:TextView=view.findViewById(R.id.days)


        fun bind(date: String, isSelected: Boolean) {

            val parts = date.split(", ")
            days.text=parts[0]
            tvDate.text = parts[1]
            datell.setBackgroundResource(if (isSelected) R.drawable.bg_selected else R.drawable.bg_unselected)
        }
    }
}
