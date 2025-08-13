// ui/obat/ObatReminderAdapter.kt
package edu.atamkartam.lansiacare.ui.obat

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import edu.atamkartam.lansiacare.databinding.ItemObatReminderBinding
import edu.atamkartam.lansiacare.domain.model.Obat

interface OnObatItemClickListener {
    fun onEditClick(obat: Obat)
    fun onDeleteClick(obatId: String)
}

class ObatReminderAdapter(private val listener: OnObatItemClickListener) :
    ListAdapter<Obat, ObatReminderAdapter.ObatViewHolder>(ObatDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ObatViewHolder {
        val binding = ItemObatReminderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ObatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ObatViewHolder, position: Int) {
        val obat = getItem(position)
        holder.bind(obat, listener)
    }

    class ObatViewHolder(private val binding: ItemObatReminderBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(obat: Obat, listener: OnObatItemClickListener) {
            binding.tvObatName.text = obat.name
            binding.tvObatDosage.text = obat.dosage
            binding.tvObatTime.text = obat.time

            binding.root.setOnClickListener {
                listener.onEditClick(obat)
            }

            binding.ivDeleteReminder.setOnClickListener {
                listener.onDeleteClick(obat.id)
            }
        }
    }
}

class ObatDiffCallback : DiffUtil.ItemCallback<Obat>() {
    override fun areItemsTheSame(oldItem: Obat, newItem: Obat): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Obat, newItem: Obat): Boolean {
        return oldItem == newItem
    }
}