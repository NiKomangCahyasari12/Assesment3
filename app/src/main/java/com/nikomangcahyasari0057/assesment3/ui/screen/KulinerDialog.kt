package com.nikomangcahyasari0057.assesment3.ui.screen

import android.content.res.Configuration
import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.nikomangcahyasari0057.assesment3.R
import com.nikomangcahyasari0057.assesment3.ui.theme.Assesment3Theme

@Composable
fun KulinerDialog(
    bitmap: Bitmap?,
    initialNama: String = "",
    initialDaerah: String = "",
    onDismissRequest: () -> Unit,
    onConfirmation: (String, String) -> Unit
) {

    var namaMakanan by remember(initialNama) {
        mutableStateOf(initialNama)
    }

    var asalDaerah by remember(initialDaerah) {
        mutableStateOf(initialDaerah)
    }

    Dialog(
        onDismissRequest = {
            onDismissRequest()
        }
    ) {

        Card(
            modifier = Modifier.padding(16.dp)
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                bitmap?.let {

                    Image(
                        bitmap = it.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                    )
                }

                OutlinedTextField(
                    value = namaMakanan,
                    onValueChange = {
                        namaMakanan = it
                    },
                    label = {
                        Text(
                            stringResource(
                                R.string.nama_makanan
                            )
                        )
                    },
                    modifier = Modifier.padding(top = 8.dp)
                )

                OutlinedTextField(
                    value = asalDaerah,
                    onValueChange = {
                        asalDaerah = it
                    },
                    label = {
                        Text(
                            stringResource(
                                R.string.asal_daerah
                            )
                        )
                    },
                    modifier = Modifier.padding(top = 8.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {

                    OutlinedButton(
                        onClick = {
                            onDismissRequest()
                        },
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Text(
                            stringResource(
                                R.string.batal
                            )
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            onConfirmation(
                                namaMakanan,
                                asalDaerah
                            )
                        },
                        enabled =
                            namaMakanan.isNotEmpty() &&
                                    asalDaerah.isNotEmpty(),
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Text(
                            stringResource(
                                R.string.simpan
                            )
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Preview(
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
fun KulinerDialogPreview() {
    Assesment3Theme {
        KulinerDialog(
            bitmap = null,
            onDismissRequest = {},
            onConfirmation = { _, _ -> }
        )
    }
}