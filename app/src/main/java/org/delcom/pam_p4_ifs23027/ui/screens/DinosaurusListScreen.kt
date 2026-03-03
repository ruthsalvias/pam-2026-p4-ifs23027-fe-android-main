package org.delcom.pam_p4_ifs23027.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.time.Duration.Companion.seconds
import androidx.navigation.NavHostController
import org.delcom.pam_p4_ifs23027.helper.RouteHelper
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.Dinosaurus
import org.delcom.pam_p4_ifs23027.network.zaman_purba.service.ZamanPurbaRepository
import org.delcom.pam_p4_ifs23027.network.zaman_purba.container.ZamanPurbaAppContainer
import org.delcom.pam_p4_ifs23027.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23027.ui.components.TopAppBarComponent

@Composable
fun DinosaurusListScreen(navController: NavHostController) {
    val appContainer = remember { ZamanPurbaAppContainer() }
    val repository = remember { ZamanPurbaRepository(appContainer.zamanPurbaApiService) }
    val dinosaurus = remember { mutableStateOf(emptyList<Dinosaurus>()) }
    val isLoading = remember { mutableStateOf(true) }
    val errorMessage = remember { mutableStateOf<String?>(null) }
    val searchQuery = remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val data = repository.getAllDinosaurus()
                if (data.isNotEmpty()) {
                    dinosaurus.value = data
                    android.util.Log.d("DinosaurusListScreen", "Loaded ${data.size} dinosaurs")
                }
            } catch (e: Exception) {
                android.util.Log.e("DinosaurusListScreen", "Error: ${e.message}")
            } finally {
                isLoading.value = false
            }
        }
    }
    
    val filteredDinosaurs = dinosaurus.value
        .reversed() // Display newest first
        .filter { d ->
        d.nama.contains(searchQuery.value, ignoreCase = true) ||
        d.namaLatin.contains(searchQuery.value, ignoreCase = true) ||
        d.era.contains(searchQuery.value, ignoreCase = true) ||
        d.deskripsi.contains(searchQuery.value, ignoreCase = true)
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5E6D3))
    ) {
        TopAppBarComponent(
            title = "Dinosaurus",
            navController = navController
        )
        
        // Search Bar
        TextField(
            value = searchQuery.value,
            onValueChange = { searchQuery.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            placeholder = { Text("Cari dinosaurus...", color = Color.Gray, fontSize = 12.sp) },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = Color(0xFFBF4A39))
            },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
                when {
            isLoading.value -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color(0xFFBF4A39),
                        modifier = Modifier.size(50.dp)
                    )
                }
            }
            errorMessage.value != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = errorMessage.value ?: "Error",
                        color = Color.Red,
                        fontSize = 16.sp,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                        .padding(bottom = 120.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    if (filteredDinosaurs.isEmpty() && searchQuery.value.isNotEmpty()) {
                        item {
                            Text(
                                text = "Tidak ada hasil untuk \"${searchQuery.value}\"",
                                color = Color.Gray,
                                fontSize = 14.sp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                    items(filteredDinosaurs) { item ->
                        DinosaurusListItem(item, navController)
                    }
                }
            }
        }
        
        BottomNavComponent(navController = navController)
    }
}

@Composable
private fun DinosaurusListItem(dinosaurus: Dinosaurus, navController: NavHostController) {
    val showMenu = remember { mutableStateOf(false) }
    val showDeleteDialog = remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val appContainer = remember { ZamanPurbaAppContainer() }
    val repository = remember { ZamanPurbaRepository(appContainer.zamanPurbaApiService) }
    val isDeleting = remember { mutableStateOf(false) }
    
    if (showDeleteDialog.value) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog.value = false },
            title = { Text("Hapus Data") },
            text = { Text("Apakah Anda yakin ingin menghapus \"${dinosaurus.nama}\"?") },
            confirmButton = {
                Button(
                    onClick = {
                        scope.launch {
                            isDeleting.value = true
                            val success = repository.deleteDinosaurus(dinosaurus.id)
                            isDeleting.value = false
                            if (success) {
                                showDeleteDialog.value = false
                                navController.navigate("zaman_purba/dinosaurus_list") {
                                    popUpTo("zaman_purba/dinosaurus_list") { inclusive = true }
                                }
                            }
                        }
                    },
                    enabled = !isDeleting.value,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text(if (isDeleting.value) "Menghapus..." else "Hapus", color = Color.White)
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDeleteDialog.value = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("Batal", color = Color.White)
                }
            }
        )
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                RouteHelper.to(navController, "zaman_purba/dinosaurus_detail/${dinosaurus.id}", false)
            },
        colors = CardDefaults.cardColors(containerColor = Color(0xFF3D2817)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Image thumbnail
            AsyncImage(
                model = dinosaurus.gambar.orEmpty().ifEmpty { "android.resource://org.delcom.pam_p4_ifs23027/drawable/placeholder" },
                contentDescription = dinosaurus.nama,
                modifier = Modifier
                    .size(80.dp)
                    .background(
                        color = Color(0xFFE8D7CC),
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentScale = ContentScale.Crop
            )
            
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = dinosaurus.nama,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFD4A574),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = dinosaurus.namaLatin,
                    fontSize = 12.sp,
                    color = Color(0xFFFBF4F0),
                    modifier = Modifier.padding(top = 3.dp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Box(
                    modifier = Modifier
                        .padding(top = 6.dp)
                        .background(
                            color = Color(0xFF6B4423),
                            shape = RoundedCornerShape(4.dp)
                        )
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = dinosaurus.era,
                        fontSize = 10.sp,
                        color = Color(0xFFD4A574),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            
            // Action Menu
            Box {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "menu",
                    tint = Color(0xFFD4A574),
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { showMenu.value = true }
                )
                
                DropdownMenu(
                    expanded = showMenu.value,
                    onDismissRequest = { showMenu.value = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Edit") },
                        onClick = {
                            showMenu.value = false
                            RouteHelper.to(navController, "zaman_purba/dinosaurus_edit/${dinosaurus.id}", false)
                        },
                        leadingIcon = {
                            Icon(Icons.Default.Edit, contentDescription = "Edit")
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Hapus", color = Color.Red) },
                        onClick = {
                            showMenu.value = false
                            showDeleteDialog.value = true
                        },
                        leadingIcon = {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red)
                        }
                    )
                }
            }
        }
    }
}
