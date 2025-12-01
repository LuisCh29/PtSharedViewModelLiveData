package com.luisdam.ptsharedviewmodellivedata.model

data class Alumne(val nom: String, val curs: String, val notes: MutableList<Nota> = mutableListOf())
