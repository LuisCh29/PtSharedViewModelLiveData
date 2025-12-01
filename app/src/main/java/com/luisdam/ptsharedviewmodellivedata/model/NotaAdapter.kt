package com.luisdam.ptsharedviewmodellivedata.model

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.luisdam.ptsharedviewmodellivedata.databinding.ItemNotaBinding

class NotaAdapter(
    private val notes: List<Nota>
) : RecyclerView.Adapter<NotaAdapter.NotaViewHolder>() {

    class NotaViewHolder(val binding: ItemNotaBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotaViewHolder {
        val binding = ItemNotaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return NotaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotaViewHolder, position: Int) {
        val nota = notes[position]
        holder.binding.textModul.text = nota.modul
        holder.binding.textNota.text = nota.nota.toString()
    }

    override fun getItemCount(): Int = notes.size
}
