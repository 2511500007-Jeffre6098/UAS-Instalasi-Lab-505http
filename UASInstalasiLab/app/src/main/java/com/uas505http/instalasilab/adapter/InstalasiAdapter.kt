package com.uas505http.instalasilab.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.uas505http.instalasilab.databinding.ItemInstalasiBinding
import com.uas505http.instalasilab.model.Instalasi

class InstalasiAdapter(
    private var items: List<Instalasi> = emptyList(),
    private val onItemClick: (Instalasi) -> Unit = {},
) : RecyclerView.Adapter<InstalasiAdapter.ViewHolder>() {

    inner class ViewHolder(
        private val binding: ItemInstalasiBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(i: Instalasi) {
            binding.tvMahasiswa.text = i.nm_mhs
            binding.tvSoftware.text = "Software: ${i.nm_sfwr}"
            binding.tvStatus.text = i.status
            binding.tvCreated.text = i.created

            binding.root.setOnClickListener { onItemClick(i) }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemInstalasiBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newData: List<Instalasi>) {
        items = newData
        notifyDataSetChanged()
    }
}