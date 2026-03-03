package org.delcom.pam_p4_ifs23027.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23027.network.zaman_purba.container.ZamanPurbaAppContainer
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.Dinosaurus
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.TumbuhanPurba
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.BuahPurba
import org.delcom.pam_p4_ifs23027.network.zaman_purba.service.ZamanPurbaRepository
import org.delcom.pam_p4_ifs23027.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23027.ui.components.TopAppBarComponent
import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody

@Composable
fun AddNewDataScreen(navController: NavHostController) {
    val appContainer = remember { ZamanPurbaAppContainer() }
    val repository = remember { ZamanPurbaRepository(appContainer.zamanPurbaApiService) }
    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()
    
    // Form state
    val categoria = remember { mutableStateOf("dinosaurus") }
    val nama = remember { mutableStateOf("") }
    val namaLatin = remember { mutableStateOf("") }
    val era = remember { mutableStateOf("") }
    val deskripsi = remember { mutableStateOf("") }
    val tentang = remember { mutableStateOf("") }
    val gambarUri = remember { mutableStateOf<Uri?>(null) }
    val ciriCiriList = remember { mutableStateOf(mutableListOf<String>()) }
    val ciriInput = remember { mutableStateOf("") }
    
    // UI state
    val isLoading = remember { mutableStateOf(false) }
    val successMessage = remember { mutableStateOf<String?>(null) }
    val errorMessage = remember { mutableStateOf<String?>(null) }
    
    // File picker launcher
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            gambarUri.value = uri
            android.util.Log.d("SubmitData", "📸 Image selected: $uri")
        } else {
            android.util.Log.d("SubmitData", "❌ No image selected")
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5E6D3))
    ) {
        TopAppBarComponent(
            title = "Tambah Data Baru",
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
            
            // Category Selection
            item {
                Text(
                    text = "Pilih Kategori",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3D2817)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "dinosaurus" to "🦕 Dinosaurus",
                        "tumbuhan" to "🌿 Tumbuhan",
                        "buah" to "🍌 Buah"
                    ).forEach { (value, label) ->
                        FilterChip(
                            selected = categoria.value == value,
                            onClick = { categoria.value = value },
                            label = { Text(label) }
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
                    placeholder = "Contoh: Tyrannosaurus Rex"
                )
            }
            
            item {
                CustomTextField(
                    label = "Nama Latin",
                    value = namaLatin.value,
                    onValueChange = { namaLatin.value = it },
                    placeholder = "Contoh: T. rex"
                )
            }
            
            item {
                CustomTextField(
                    label = "Era",
                    value = era.value,
                    onValueChange = { era.value = it },
                    placeholder = "Contoh: Cretaceous, Jurassic, Triassic"
                )
            }
            
            item {
                CustomTextField(
                    label = "Deskripsi Singkat",
                    value = deskripsi.value,
                    onValueChange = { deskripsi.value = it },
                    placeholder = "Deskripsi singkat tentang data",
                    maxLines = 2
                )
            }
            
            item {
                CustomTextField(
                    label = "Tentang (Penjelasan Detail)",
                    value = tentang.value,
                    onValueChange = { tentang.value = it },
                    placeholder = "Penjelasan lengkap...",
                    maxLines = 4
                )
            }
            
            // Image Upload Section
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
                        text = "Upload Gambar",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3D2817),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    
                    // Image Preview
                    if (gambarUri.value != null) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                                .background(
                                    color = Color(0xFFE8D7CC),
                                    shape = RoundedCornerShape(6.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            AsyncImage(
                                model = gambarUri.value,
                                contentDescription = "Preview gambar",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(6.dp)),
                                contentScale = ContentScale.Crop
                            )
                            
                            // Remove button
                            Button(
                                onClick = { gambarUri.value = null },
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(6.dp)
                                    .size(32.dp),
                                contentPadding = PaddingValues(0.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                            ) {
                                Icon(Icons.Default.Close, contentDescription = "Remove", modifier = Modifier.size(16.dp), tint = Color.White)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    
                    // Pick Image Button
                    Button(
                        onClick = {
                            imagePickerLauncher.launch("image/*")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A7C59)),
                        shape = RoundedCornerShape(6.dp),
                        contentPadding = PaddingValues(8.dp)
                    ) {
                        Icon(Icons.Default.Image, contentDescription = "Pick image", modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Pilih Gambar", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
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
                            .horizontalScroll(rememberScrollState()),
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
                                    ciriCiriList.value = ciriCiriList.value.toMutableList() // Force recomposition
                                    ciriInput.value = ""
                                    android.util.Log.d("CiriCiri", "Added: ${ciriCiriList.value}")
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
                            modifier = Modifier
                                .fillMaxWidth()
                                .wrapContentHeight(),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            var rowItems = mutableListOf<Pair<Int, String>>()
                            ciriCiriList.value.forEachIndexed { index, ciri ->
                                rowItems.add(index to ciri)
                                if (rowItems.size == 2 || index == ciriCiriList.value.size - 1) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .wrapContentHeight(),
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
                                                                ciriCiriList.value = ciriCiriList.value.toMutableList() // Force recomposition
                                                                android.util.Log.d("CiriCiri", "Removed at $idx: ${ciriCiriList.value}")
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
            
            // Submit Button
            item {
                Button(
                    onClick = {
                        // Validation
                        errorMessage.value = null
                        when {
                            nama.value.isBlank() -> {
                                errorMessage.value = "❌ Nama tidak boleh kosong!"
                            }
                            namaLatin.value.isBlank() -> {
                                errorMessage.value = "❌ Nama Latin tidak boleh kosong!"
                            }
                            era.value.isBlank() -> {
                                errorMessage.value = "❌ Era tidak boleh kosong!"
                            }
                            deskripsi.value.isBlank() -> {
                                errorMessage.value = "❌ Deskripsi tidak boleh kosong!"
                            }
                            tentang.value.isBlank() -> {
                                errorMessage.value = "❌ Tentang tidak boleh kosong!"
                            }
                            ciriCiriList.value.isEmpty() -> {
                                errorMessage.value = "❌ Ciri-Ciri Khusus tidak boleh kosong! Tambahkan minimal 1 ciri."
                                android.util.Log.w("AddNewDataScreen", "Validation failed: ciriCiri is empty")
                            }
                            gambarUri.value == null -> {
                                errorMessage.value = "❌ Pilih gambar terlebih dahulu!"
                            }
                            else -> {
                                scope.launch {
                                    submitData(
                                        categoria.value,
                                        nama.value,
                                        namaLatin.value,
                                        era.value,
                                        deskripsi.value,
                                        tentang.value,
                                        gambarUri.value,
                                        ciriCiriList.value.toList(),
                                        repository,
                                        isLoading,
                                        successMessage,
                                        errorMessage,
                                        context,
                                        navController,
                                        categoria,
                                        nama,
                                        namaLatin,
                                        era,
                                        deskripsi,
                                        tentang,
                                        gambarUri,
                                        ciriCiriList,
                                        ciriInput
                                    )
                                }
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp),
                    enabled = !isLoading.value,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFBF4A39),
                        disabledContainerColor = Color.Gray
                    ),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    if (isLoading.value) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            color = Color.White,
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                    }
                    Text(
                        text = if (isLoading.value) "Mengirim..." else "Tambah Data",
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

private suspend fun submitData(
    categoria: String,
    nama: String,
    namaLatin: String,
    era: String,
    deskripsi: String,
    tentang: String,
    gambarUri: Uri?,
    ciriCiri: List<String>,
    repository: ZamanPurbaRepository,
    isLoading: MutableState<Boolean>,
    successMessage: MutableState<String?>,
    errorMessage: MutableState<String?>,
    context: Context,
    navController: NavHostController,
    categoriaState: MutableState<String>,
    namaState: MutableState<String>,
    namaLatinState: MutableState<String>,
    eraState: MutableState<String>,
    deskripsiState: MutableState<String>,
    tentangState: MutableState<String>,
    gambarUriState: MutableState<Uri?>,
    ciriCiriListState: MutableState<MutableList<String>>,
    ciriInputState: MutableState<String>
) {
    // Log untuk debugging
    android.util.Log.d("SubmitData", "========== SUBMIT START ==========")
    android.util.Log.d("SubmitData", "Nama: $nama")
    android.util.Log.d("SubmitData", "NamaLatin: $namaLatin")
    android.util.Log.d("SubmitData", "Era: $era")
    android.util.Log.d("SubmitData", "CiriList: $ciriCiri, Size: ${ciriCiri.size}")
    android.util.Log.d("SubmitData", "GambarUri: $gambarUri")
    
    isLoading.value = true
    errorMessage.value = null
    successMessage.value = null
    
    try {
        // Check if image selected FIRST
        if (gambarUri == null) {
            android.util.Log.e("SubmitData", "❌ gambarUri is NULL - user didn't select image")
            errorMessage.value = "❌ Pilih gambar terlebih dahulu!"
            return
        }
        
        // Read file from URI
        android.util.Log.d("SubmitData", "Reading file from URI: $gambarUri")
        val contentResolver = context.contentResolver
        val inputStream = contentResolver.openInputStream(gambarUri) ?: run {
            android.util.Log.e("SubmitData", "❌ Cannot open input stream for file")
            throw Exception("Tidak bisa akses file")
        }
        
        val fileBytes = inputStream.readBytes()
        inputStream.close()
        
        android.util.Log.d("SubmitData", "✅ File read successfully. Size: ${fileBytes.size} bytes")
        
        if (fileBytes.isEmpty()) {
            android.util.Log.e("SubmitData", "❌ File is empty!")
            errorMessage.value = "❌ File gambar kosong!"
            return
        }
        
        val filename = gambarUri.lastPathSegment ?: "gambar_${System.currentTimeMillis()}.jpg"
        android.util.Log.d("SubmitData", "Filename: $filename")
        
        val fileBody = fileBytes.toRequestBody("image/*".toMediaType())
        val filePart = MultipartBody.Part.createFormData("gambar", filename, fileBody)
        
        android.util.Log.d("SubmitData", "✅ MultipartBody.Part created successfully")
        
        // Create RequestBody for text fields
        val namaBody = nama.toRequestBody("text/plain".toMediaType())
        val namaLatinBody = namaLatin.toRequestBody("text/plain".toMediaType())
        val eraBody = era.toRequestBody("text/plain".toMediaType())
        val deskripsiBody = deskripsi.toRequestBody("text/plain".toMediaType())
        val tentangBody = tentang.toRequestBody("text/plain".toMediaType())
        
        // Convert ciri-ciri list to comma-separated string
        val ciriCiriJson = ciriCiri.joinToString(", ")
        android.util.Log.d("SubmitData", "CiriCiri string: '$ciriCiriJson'")
        val ciriCiriBody = ciriCiriJson.toRequestBody("text/plain".toMediaType())
        
        android.util.Log.d("SubmitData", "Calling API for categoria: $categoria")
        
        var newDataId: String? = null
        
        // Call API based on categoria
        when (categoria) {
            "dinosaurus" -> {
                android.util.Log.d("SubmitData", "📤 Uploading Dinosaurus...")
                val response = repository.uploadDinosaurusAsync(
                    namaBody, namaLatinBody, eraBody, deskripsiBody, tentangBody, ciriCiriBody, filePart
                )
                if (response != null) {
                    newDataId = response.id
                    android.util.Log.d("SubmitData", "✅ Upload successful! ID: ${response.id}")
                    successMessage.value = "✅ Berhasil upload Dinosaurus!\nID: ${response.id}\nNama: ${response.nama}"
                } else {
                    android.util.Log.e("SubmitData", "❌ Upload failed - response is null")
                    errorMessage.value = "❌ Gagal upload ke server.\nPastikan:\n• Backend running :8080\n• Database PostgreSQL aktif\n• Koneksi jaringan OK"
                }
            }
            "tumbuhan" -> {
                android.util.Log.d("SubmitData", "📤 Uploading Tumbuhan Purba...")
                val response = repository.uploadTumbuhanPurbaAsync(
                    namaBody, namaLatinBody, eraBody, deskripsiBody, tentangBody, ciriCiriBody, filePart
                )
                if (response != null) {
                    newDataId = response.id
                    android.util.Log.d("SubmitData", "✅ Upload successful! ID: ${response.id}")
                    successMessage.value = "✅ Berhasil upload Tumbuhan!\nID: ${response.id}\nNama: ${response.nama}"
                } else {
                    android.util.Log.e("SubmitData", "❌ Upload failed - response is null")
                    errorMessage.value = "❌ Gagal upload ke server.\nPastikan:\n• Backend running :8080\n• Database PostgreSQL aktif\n• Koneksi jaringan OK"
                }
            }
            "buah" -> {
                android.util.Log.d("SubmitData", "📤 Uploading Buah Purba...")
                val response = repository.uploadBuahPurbaAsync(
                    namaBody, namaLatinBody, eraBody, deskripsiBody, tentangBody, ciriCiriBody, filePart
                )
                if (response != null) {
                    newDataId = response.id
                    android.util.Log.d("SubmitData", "✅ Upload successful! ID: ${response.id}\nNama: ${response.nama}")
                    successMessage.value = "✅ Berhasil upload Buah!\nID: ${response.id}\nNama: ${response.nama}"
                } else {
                    android.util.Log.e("SubmitData", "❌ Upload failed - response is null")
                    errorMessage.value = "❌ Gagal upload ke server.\nPastikan:\n• Backend running :8080\n• Database PostgreSQL aktif\n• Koneksi jaringan OK"
                }
            }
        }
        
        // If upload successful, clear form and navigate
        if (newDataId != null) {
            // Clear all form fields
            categoriaState.value = "dinosaurus"
            namaState.value = ""
            namaLatinState.value = ""
            eraState.value = ""
            deskripsiState.value = ""
            tentangState.value = ""
            gambarUriState.value = null
            ciriCiriListState.value = mutableListOf()
            ciriInputState.value = ""
            
            android.util.Log.d("SubmitData", "✅ Form cleared successfully")
            
            // Navigate to detail page with the new data ID
            android.util.Log.d("SubmitData", "🔄 Navigating to detail page with ID: $newDataId")
            navController.navigate("detail/${categoria.lowercase()}/$newDataId") {
                popUpTo("add_data") { inclusive = true }
            }
        }
    } catch (e: Exception) {
        android.util.Log.e("SubmitData", "❌ Exception occurred: ${e.message}", e)
        e.printStackTrace()
        errorMessage.value = "❌ Error: ${e.message ?: "Unknown error"}"
    } finally {
        android.util.Log.d("SubmitData", "========== SUBMIT END ==========")
        isLoading.value = false
    }
}
