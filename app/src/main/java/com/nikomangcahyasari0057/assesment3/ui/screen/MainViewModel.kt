package com.nikomangcahyasari0057.assesment3.ui.screen

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nikomangcahyasari0057.assesment3.model.Kuliner
import com.nikomangcahyasari0057.assesment3.network.ApiStatus
import com.nikomangcahyasari0057.assesment3.network.KulinerApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    var data = mutableStateOf(
        emptyList<Kuliner>()
    )
        private set

    var status = MutableStateFlow(
        ApiStatus.LOADING
    )
        private set

    init {
        retrieveData()
    }
    fun retrieveData() {

        viewModelScope.launch(Dispatchers.IO) {

            status.value = ApiStatus.LOADING

            try {

                data.value =
                    KulinerApi.service.getKuliner()

                status.value =
                    ApiStatus.SUCCESS

            } catch (e: Exception) {
                status.value = ApiStatus.FAILED
                Log.e(
                    "MainViewModel",
                    "Failure",
                    e
                )
            }
        }
    }
}