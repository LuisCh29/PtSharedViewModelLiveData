package com.luisdam.ptsharedviewmodellivedata

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.luisdam.ptsharedviewmodellivedata.viewModel.SharedViewModel
import com.luisdam.ptsharedviewmodellivedata.databinding.FragmentAlumneBinding
import com.luisdam.ptsharedviewmodellivedata.model.AlumneAdapter

class AlumneFragment : Fragment() {

    private lateinit var binding: FragmentAlumneBinding
    private val sharedViewModel: SharedViewModel by activityViewModels()
    private lateinit var adapter: AlumneAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAlumneBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        adapter = AlumneAdapter(requireContext(), listOf()) { alumne ->
            sharedViewModel.seleccionarAlumne(alumne)
            findNavController().navigate(R.id.action_alumne_to_llistat)
        }

        binding.recyclerAlumnes.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerAlumnes.adapter = adapter

        sharedViewModel.alumnes.observe(viewLifecycleOwner) { llista ->
            adapter.updateList(llista)
        }
    }
}
