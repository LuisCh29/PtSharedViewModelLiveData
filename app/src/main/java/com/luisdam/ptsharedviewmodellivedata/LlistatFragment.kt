package com.luisdam.ptsharedviewmodellivedata

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.luisdam.ptsharedviewmodellivedata.viewModel.SharedViewModel
import com.luisdam.ptsharedviewmodellivedata.databinding.FragmentLlistatBinding

class LlistatFragment : Fragment() {

    private lateinit var binding: FragmentLlistatBinding
    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLlistatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        sharedViewModel.alumneSeleccionat.observe(viewLifecycleOwner) { alumne ->
            if (alumne != null) {
                binding.textNom.text = alumne.nom
                binding.textCurs.text = alumne.curs
            }
        }

        binding.btnAfegir.setOnClickListener {
            val modul = binding.inputModul.text.toString()
            val nota = binding.inputNota.text.toString()

            if (modul.isBlank() || nota.isBlank()) {
                Toast.makeText(requireContext(), "Cal omplir tots els camps", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sharedViewModel.afegirNota(modul, nota.toDouble())
            Toast.makeText(requireContext(), "Nota afegida!", Toast.LENGTH_SHORT).show()

            binding.inputModul.setText("")
            binding.inputNota.setText("")
        }

        binding.btnAnarNotes.setOnClickListener {
            findNavController().navigate(R.id.action_llistat_to_notes)
        }

    }
}
