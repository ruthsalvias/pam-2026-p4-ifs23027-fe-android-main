package org.delcom.pam_p4_ifs23027.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import org.delcom.pam_p4_ifs23027.network.zaman_purba.container.ZamanPurbaAppContainer
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.TumbuhanPurba
import org.delcom.pam_p4_ifs23027.network.zaman_purba.service.ZamanPurbaRepository
import org.delcom.pam_p4_ifs23027.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23027.ui.components.TopAppBarComponent
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.time.Duration.Companion.seconds

@Composable
fun EditTumbuhanPurbaScreen(tumbuhangId: String?, navController: NavHostController) {
    val appContainer = remember { ZamanPurbaAppContainer() }
    val repository = remember { ZamanPurbaRepository(appContainer.zamanPurbaApiService) }
    val scope = rememberCoroutineScope()
    
    // Form states
    val nama = remember { mutableStateOf("") }
    val namaLatin = remember { mutableStateOf("") }
    val era = remember { mutableStateOf("") }
    val deskripsi = remember { mutableStateOf("") }
    val tentang = remember { mutableStateOf("") }
    val ciriCiriList = remember { mutableStateOf(mutableListOf<String>()) }
    val ciriInput = remember { mutableStateOf("") }
    
    // UI states
    val isLoading = remember { mutableStateOf(true) }
    val isSaving = remember { mutableStateOf(false) }
    val successMessage = remember { mutableStateOf<String?>(null) }
    val errorMessage = remember { mutableStateOf<String?>(null) }
    
    LaunchedEffect(tumbuhangId) {
        try {
            if (tumbuhangId != null) {
                val data = withTimeoutOrNull(10.seconds) {
                    repository.getTumbuhanPurbaById(tumbuhangId)
                }
                if (data != null) {
                    nama.value = data.nama
                    namaLatin.value = data.namaLatin
                    era.value = data.era
                    deskripsi.value = data.deskripsi
                    tentang.value = data.tentang
                    ciriCiriList.value = data.ciriCiri?.toMutableList() ?: mutableListOf()
                } else {
                    errorMessage.value = "Data tidak ditemukan atau timeout"
                }
            } else {
                errorMessage.value = "ID tidak valid"
            }
        } catch (e: Exception) {
            errorMessage.value = "Error: ${e.message}"
        } finally {
            isLoading.value = false
        }
    }
    
    if (isLoading.value) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5E6D3)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color(0xFFBF4A39))
        }
        return
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5E6D3))
    ) {
        TopAppBarComponent(
            title = "Edit Tumbuhan Purba",
            navController = navController,
            containerColorOverride = Color(0xFF3D2817)
        )
        
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(bottom = 70.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(12.dp, 8.dp, 12.dp, 8.dp)
        ) {
            // Success/Error Messages
            if (successMessage.value != null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
                    ) {
                        Text(
                            text = successMessage.value ?: "",
                            modifier = Modifier.padding(12.dp),
                            color = Color(0xFF2E7D32),
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
            
            if (errorMessage.value != null) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE))
                    ) {
                        Text(
                            text = errorMessage.value ?: "",
                            modifier = Modifier.padding(12.dp),
                            color = Color.Red,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
            
            // Form Fields
            item {
                CustomTextField(
                    label = "Nama",
                    value = nama.value,
                    onValueChange = { nama.value = it },
                    placeholder = "Contoh: Cycad"
                )
            }
            
            item {
                CustomTextField(
                    label = "Nama Latin",
                    value = namaLatin.value,
                    onValueChange = { namaLatin.value = it },
                    placeholder = "Contoh: Cycadophyta"
                )
            }
            
            item {
                CustomTextField(
                    label = "Era",
                    value = era.value,
                    onValueChange = { era.value = it },
                    placeholder = "Contoh: Permian"
                )
            }
            
            item {
                CustomTextField(
                    label = "Deskripsi Singkat",
                    value = deskripsi.value,
                    onValueChange = { deskripsi.value = it },
                    placeholder = "Deskripsi singkat",
                    maxLines = 2
                )
            }
            
            item {
                CustomTextField(
                    label = "Tentang",
                    value = tentang.value,
                    onValueChange = { tentang.value = it },
                    placeholder = "Penjelasan detail tentang tumbuhan",
                    maxLines = 4
                )
            }
            
            // Ciri-Ciri Section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color.White.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(10.dp)
                ) {
                    Text(
                        text = "Ciri-Ciri Khusus",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3D2817),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    
                    // Input field for new ciri
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(36.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextField(
                            value = ciriInput.value,
                            onValueChange = { ciriInput.value = it },
                            placeholder = { Text("Tambah ciri...", fontSize = 11.sp) },
                            modifier = Modifier
                                .weight(1f)
                                .height(36.dp),
                            singleLine = true,
                            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 11.sp),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedIndicatorColor = Color(0xFFBF4A39),
                                unfocusedIndicatorColor = Color.LightGray
                            )
                        )
                        
                        Button(
                            onClick = {
                                if (ciriInput.value.isNotBlank()) {
                                    ciriCiriList.value.add(ciriInput.value)
                                    ciriCiriList.value = ciriCiriList.value.toMutableList()
                                    ciriInput.value = ""
                                }
                            },
                            modifier = Modifier.size(36.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Add", modifier = Modifier.size(18.dp))
                        }
                    }
                    
                    // Display added ciri-ciri
                    if (ciriCiriList.value.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            var rowItems = mutableListOf<Pair<Int, String>>()
                            ciriCiriList.value.forEachIndexed { index, ciri ->
                                rowItems.add(index to ciri)
                                if (rowItems.size == 2 || index == ciriCiriList.value.size - 1) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        rowItems.forEach { (idx, ciriItem) ->
                                            Card(
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .height(32.dp),
                                                colors = CardDefaults.cardColors(containerColor = Color(0xFFBF4A39))
                                            ) {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxSize()
                                                        .padding(horizontal = 8.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text(
                                                        text = ciriItem,
                                                        fontSize = 11.sp,
                                                        color = Color.White,
                                                        fontWeight = FontWeight.Medium,
                                                        modifier = Modifier.weight(1f)
                                                    )
                                                    Icon(
                                                        Icons.Default.Close,
                                                        contentDescription = "Remove",
                                                        modifier = Modifier
                                                            .size(16.dp)
                                                            .clickable {
                                                                ciriCiriList.value.removeAt(idx)
                                                                ciriCiriList.value = ciriCiriList.value.toMutableList()
                                                            },
                                                        tint = Color.White
                                                    )
                                                }
                                            }
                                        }
                                        if (rowItems.size == 1) {
                                            Spacer(modifier = Modifier.weight(1f))
                                        }
                                    }
                                    rowItems = mutableListOf()
                                }
                            }
                        }
                    }
                }
            }
            
            // Save Button
            item {
                Button(
                    onClick = {
                        scope.launch {
                            isSaving.value = true
                            try {
                                val updated = repository.updateTumbuhanPurba(
                                    tumbuhangId!!,
                                    TumbuhanPurba(
                                        id = tumbuhangId,
                                        nama = nama.value,
                                        namaLatin = namaLatin.value,
                                        era = era.value,
                                        deskripsi = deskripsi.value,
                                        tentang = tentang.value,
                                        ciriCiri = ciriCiriList.value.toList(),
                                        gambar = ""
                                    )
                                )
                                if (updated != null) {
                                    successMessage.value = "✅ Data berhasil diperbarui!"
                                    android.util.Log.d("EditTumbuhan", "Update successful")
                                    kotlinx.coroutines.delay(1000)
                                    navController.popBackStack()
                                } else {
                                    errorMessage.value = "❌ Gagal memperbarui data"
                                }
                            } catch (e: Exception) {
                                errorMessage.value = "❌ Error: ${e.message}"
                            } finally {
                                isSaving.value = false
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp),
                    enabled = !isSaving.value,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFBF4A39),
                        disabledContainerColor = Color.Gray
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    if (isSaving.value) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(
                        text = if (isSaving.value) "Menyimpan..." else "Simpan Perubahan",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            item {
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
        
        BottomNavComponent(navController = navController)
    }
}

@Composable
private fun CustomTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String = "",
    maxLines: Int = 1
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3D2817),
            modifier = Modifier.padding(bottom = 3.dp)
        )
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, fontSize = 11.sp) },
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(6.dp)
                ),
            maxLines = maxLines,
            singleLine = maxLines == 1,
            textStyle = androidx.compose.ui.text.TextStyle(fontSize = 12.sp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color(0xFFBF4A39),
                unfocusedIndicatorColor = Color.LightGray,
                disabledContainerColor = Color.White
            )
        )
    }
}
