package com.luisdam.ptsharedviewmodellivedata.model

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.luisdam.ptsharedviewmodellivedata.databinding.ItemAlumneBinding

class AlumneAdapter(
    private val context: Context,
    private var dataset: List<Alumne>,
    private val onItemClick: (Alumne) -> Unit
) : RecyclerView.Adapter<AlumneAdapter.AlumneViewHolder>() {

    inner class AlumneViewHolder(val binding: ItemAlumneBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(alumne: Alumne) {
            binding.textViewNomAlumne.text = alumne.nom
            binding.textViewCursAlumne.text = alumne.curs

            binding.root.setOnClickListener {
                onItemClick(alumne)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlumneViewHolder {
        val binding = ItemAlumneBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return AlumneViewHolder(binding)
    }

    override fun getItemCount(): Int = dataset.size

    override fun onBindViewHolder(holder: AlumneViewHolder, position: Int) {
        holder.bind(dataset[position])
    }

    fun updateList(newList: List<Alumne>) {
        dataset = newList
        notifyDataSetChanged()
    }
}
