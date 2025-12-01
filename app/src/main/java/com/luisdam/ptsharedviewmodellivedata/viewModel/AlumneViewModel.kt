package com.luisdam.ptsharedviewmodellivedata.viewModel


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.luisdam.ptsharedviewmodellivedata.model.Alumne
import com.luisdam.ptsharedviewmodellivedata.model.AlumneProvider

class AlumneViewModel: ViewModel() {
    private val _alumnes = MutableLiveData<List<Alumne>>()
    val alumnes: LiveData<List<Alumne>> = _alumnes

    fun getAlumnes(){
        _alumnes.value= AlumneProvider.loadAlumnes()
    }


}