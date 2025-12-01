package com.luisdam.ptsharedviewmodellivedata.model

class AlumneProvider {
    companion object {
        fun loadAlumnes(): List<Alumne> {
            return listOf<Alumne>(
                Alumne("Piter", "2 DAM"),
                Alumne("Manel", "1 DAM"),
                Alumne("Txus", "4 ESO"),
                Alumne("Lauri", "2 DAM"),
                Alumne("Razvan", "1 ESO"),
                Alumne("Joe", "1 DAM")
            )
        }
    }
}