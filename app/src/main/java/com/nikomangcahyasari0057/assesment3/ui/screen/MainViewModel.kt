package com.nikomangcahyasari0057.assesment3.ui.screen

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nikomangcahyasari0057.assesment3.model.Kuliner
import com.nikomangcahyasari0057.assesment3.network.KulinerApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    var data = mutableStateOf(
        emptyList<Kuliner>()
    )
        private set

    init {
        retrieveData()
    }
    private fun retrieveData() {

        viewModelScope.launch(Dispatchers.IO) {

            try {

                data.value =
                    KulinerApi.service.getKuliner()

            } catch (e: Exception) {

                Log.e(
                    "MainViewModel",
                    "Failure",
                    e
                )
            }
        }
    }
}