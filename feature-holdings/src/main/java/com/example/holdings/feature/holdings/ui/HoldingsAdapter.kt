package com.example.holdings.feature.holdings.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.holdings.domain.model.Holding
import com.example.holdings.feature.holdings.R

class HoldingsAdapter :
    ListAdapter<Holding, HoldingsAdapter.VH>(Diff()) {

    class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvSymbol: TextView = itemView.findViewById(R.id.tvSymbol)
        private val tvQty: TextView = itemView.findViewById(R.id.tvQty)
        private val tvLtp: TextView = itemView.findViewById(R.id.tvLtp)
        private val tvAvg: TextView = itemView.findViewById(R.id.tvAvg)
        private val tvClose: TextView = itemView.findViewById(R.id.tvClose)
        private val tvPnl: TextView = itemView.findViewById(R.id.tvPnl)

        fun bind(h: Holding) {
            tvSymbol.text = h.symbol
            tvQty.text   = "Qty: ${h.quantity}"
            tvLtp.text   = "LTP: ₹%,.2f".format(h.ltp)
            tvAvg.text   = "Avg: ₹%,.2f".format(h.avgPrice)
            tvClose.text = "Close: ₹%,.2f".format(h.close)

            val pnl = (h.ltp - h.avgPrice) * h.quantity
            tvPnl.text = "P&L: ₹%,.2f".format(pnl)
            tvPnl.setTextColor(if (pnl >= 0) 0xFF2E7D32.toInt() else 0xFFC62828.toInt())
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_holding, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))

    private class Diff : DiffUtil.ItemCallback<Holding>() {
        override fun areItemsTheSame(oldItem: Holding, newItem: Holding) = oldItem.symbol == newItem.symbol
        override fun areContentsTheSame(oldItem: Holding, newItem: Holding) = oldItem == newItem
    }
}
