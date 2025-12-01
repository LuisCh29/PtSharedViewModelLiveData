package com.luisdam.ptsharedviewmodellivedata

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.luisdam.ptsharedviewmodellivedata.viewModel.SharedViewModel
import com.luisdam.ptsharedviewmodellivedata.databinding.FragmentNotesBinding
import com.luisdam.ptsharedviewmodellivedata.model.NotaAdapter

class NotesFragment : Fragment() {

    private lateinit var binding: FragmentNotesBinding
    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.btnBuscar.setOnClickListener {
            val nom = binding.inputNom.text.toString()

            val notes = sharedViewModel.buscarNotesPerNom(nom)

            binding.recyclerNotes.layoutManager = LinearLayoutManager(requireContext())
            binding.recyclerNotes.adapter = NotaAdapter(notes)
        }
    }
}
