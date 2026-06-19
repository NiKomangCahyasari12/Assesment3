package com.nikomangcahyasari0057.assesment3.ui.screen

import android.graphics.Bitmap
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
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.ByteArrayOutputStream

class MainViewModel : ViewModel() {

    var data = mutableStateOf(
        emptyList<Kuliner>()
    )
        private set

    var status = MutableStateFlow(
        ApiStatus.LOADING
    )
        private set

    var errorMessage = mutableStateOf<String?>(null)
        private set

    fun retrieveData(userId: String) {

        viewModelScope.launch(Dispatchers.IO) {

            status.value = ApiStatus.LOADING

            try {

                data.value =
                    KulinerApi.service.getKuliner(
                        "(user_email.eq.public,user_email.eq.$userId)"
                    )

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

    private fun Bitmap.toMultipartBody(): MultipartBody.Part {

        val stream = ByteArrayOutputStream()

        compress(
            Bitmap.CompressFormat.JPEG,
            80,
            stream
        )

        val byteArray = stream.toByteArray()

        val requestBody =
            byteArray.toRequestBody(
                "image/jpeg".toMediaTypeOrNull()
            )

        return MultipartBody.Part.createFormData(
            "file",
            "image.jpg",
            requestBody
        )
    }

    fun saveData(
        userId: String,
        nama: String,
        daerah: String,
        bitmap: Bitmap,
        email: String
    ) {

        viewModelScope.launch(Dispatchers.IO) {

            try {

                val fileName =
                    "${System.currentTimeMillis()}.jpg"


                KulinerApi.service.uploadImage(
                    fileName,
                    bitmap.toMultipartBody()
                )


                val kuliner = Kuliner(
                    nama_makanan = nama,
                    asal_daerah = daerah,
                    image_id = fileName,
                    user_email = email
                )


                KulinerApi.service.postKuliner(
                    kuliner
                )

                retrieveData(userId)

            } catch (e: Exception) {

                Log.e(
                    "MainViewModel",
                    "Failure",
                    e
                )

                errorMessage.value =
                    e.message ?: "Gagal menyimpan data"
            }
        }
    }

    fun deleteData(
        userId: String,
        kuliner: Kuliner
    ) {

        viewModelScope.launch(Dispatchers.IO) {

            try {

                KulinerApi.service.deleteKuliner(
                    "eq.${kuliner.id}"
                )

                retrieveData(userId)

            } catch (e: Exception) {

                Log.e(
                    "DELETE",
                    "Failure",
                    e
                )

                errorMessage.value =
                    e.message ?: "Gagal menghapus data"
            }
        }
    }

    fun updateData(
        userId: String,
        kuliner: Kuliner,
        nama: String,
        daerah: String
    ) {

        viewModelScope.launch(Dispatchers.IO) {

            try {

                val updatedKuliner = kuliner.copy(
                    nama_makanan = nama,
                    asal_daerah = daerah
                )

                KulinerApi.service.updateKuliner(
                    "eq.${kuliner.id}",
                    updatedKuliner
                )

                retrieveData(userId)

            } catch (e: Exception) {

                Log.e(
                    "UPDATE",
                    "Failure",
                    e
                )

                errorMessage.value =
                    e.message ?: "Gagal mengubah data"
            }
        }
    }
}
