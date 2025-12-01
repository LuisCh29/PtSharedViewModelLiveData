package com.luisdam.ptsharedviewmodellivedata.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.luisdam.ptsharedviewmodellivedata.model.Alumne
import com.luisdam.ptsharedviewmodellivedata.model.Nota

class SharedViewModel : ViewModel() {

    private val _alumnes = MutableLiveData<List<Alumne>>()
    val alumnes: LiveData<List<Alumne>> = _alumnes

    private val _alumneSeleccionat = MutableLiveData<Alumne?>()
    val alumneSeleccionat: LiveData<Alumne?> = _alumneSeleccionat

    init {
        _alumnes.value = listOf(
            Alumne("Maria", "1 DAM"),
            Alumne("Pau", "2 DAM"),
            Alumne("Sara", "1 ASIX")
        )
    }

    fun seleccionarAlumne(alumne: Alumne) {
        _alumneSeleccionat.value = alumne
    }

    fun afegirNota(modul: String, nota: Double) {
        _alumneSeleccionat.value?.let {
            it.notes.add(Nota(modul, nota))
            _alumneSeleccionat.value = it
        }
    }

    fun buscarNotesPerNom(nom: String): List<Nota> {
        val alumne = _alumnes.value?.find { it.nom.equals(nom, true) }
        return alumne?.notes ?: emptyList()
    }
}
