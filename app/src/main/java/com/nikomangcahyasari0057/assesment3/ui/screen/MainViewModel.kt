package com.nikomangcahyasari0057.assesment3.ui.screen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nikomangcahyasari0057.assesment3.network.KulinerApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    init {
        retrieveData()
    }
    private fun retrieveData() {

        viewModelScope.launch(Dispatchers.IO) {

            try {

                val result =
                    KulinerApi.service.getKuliner()

                Log.d(
                    "MainViewModel",
                    "Success: $result"
                )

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