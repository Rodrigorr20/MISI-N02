package com.example.reservascupos

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ReservasViewModel : ViewModel() {

    private val _cupos = MutableLiveData(20)

    val cupos: LiveData<Int>get()= _cupos

    fun reservar(){
        val actuales = _cupos.value ?: return
        if (actuales > 0) {
            _cupos.value = actuales - 1
        }
    }
}