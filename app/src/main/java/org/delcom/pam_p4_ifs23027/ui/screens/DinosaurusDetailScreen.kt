package org.delcom.pam_p4_ifs23027.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.navigation.NavHostController
import org.delcom.pam_p4_ifs23027.network.zaman_purba.service.ZamanPurbaRepository
import org.delcom.pam_p4_ifs23027.network.zaman_purba.container.ZamanPurbaAppContainer
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.Dinosaurus
import org.delcom.pam_p4_ifs23027.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23027.ui.components.TopAppBarComponent

@Composable
fun DinosaurusDetailScreen(dinosaurusId: String?, navController: NavHostController) {
    val appContainer = remember { ZamanPurbaAppContainer() }
    val repository = remember { ZamanPurbaRepository(appContainer.zamanPurbaApiService) }
    val dinosaurus = remember { mutableStateOf<Dinosaurus?>(null) }
    val isLoading = remember { mutableStateOf(true) }
    val errorMessage = remember { mutableStateOf<String?>(null) }
    
    LaunchedEffect(dinosaurusId) {
        try {
            isLoading.value = true
            errorMessage.value = null
            if (dinosaurusId != null) {
                dinosaurus.value = repository.getDinosaurusById(dinosaurusId)
                if (dinosaurus.value == null) {
                    errorMessage.value = "Dinosaurus tidak ditemukan"
                }
            } else {
                errorMessage.value = "ID dinosaurus tidak valid"
            }
        } catch (e: Exception) {
            errorMessage.value = "Error: ${e.message}"
        } finally {
            isLoading.value = false
        }
    }
    
    when {
        isLoading.value -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5E6D3)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(
                    color = Color(0xFFBF4A39),
                    modifier = Modifier.size(50.dp)
                )
                Text(
                    text = "Memuat data dinosaurus...",
                    modifier = Modifier.padding(top = 16.dp),
                    color = Color(0xFF6B4423)
                )
            }
        }
        errorMessage.value != null -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5E6D3)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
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
        dinosaurus.value != null -> {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5E6D3))
    ) {
        TopAppBarComponent(
            title = dinosaurus.value?.nama ?: "Detail",
            navController = navController
        )
        
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(bottom = 120.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                // Display dinosaur image
                AsyncImage(
                    model = dinosaurus.value?.gambar,
                    contentDescription = dinosaurus.value?.nama ?: "Dinosaurus",
                    modifier = Modifier
                        .fillMaxWidth()
                        .size(200.dp)
                        .background(
                            color = Color(0xFFE8D7CC),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentScale = ContentScale.Crop
                )
            }
            
            item {
                // Name and description
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = dinosaurus.value?.nama ?: "",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF000000)
                    )
                    Text(
                        text = dinosaurus.value?.namaLatin ?: "",
                        fontSize = 14.sp,
                        color = Color(0xFF999999),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    
                    Box(
                        modifier = Modifier
                            .padding(top = 12.dp)
                            .background(
                                color = Color(0xFFFFE8D7),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "era",
                                tint = Color(0xFFD4714E),
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = dinosaurus.value?.era ?: "",
                                fontSize = 12.sp,
                                color = Color(0xFFD4714E),
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
            
            item {
                // About section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color.White,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Tentang",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF000000)
                    )
                    Text(
                        text = dinosaurus.value?.tentang ?: "",
                        fontSize = 14.sp,
                        color = Color(0xFF666666),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
            
            item {
                // Characteristics section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color(0xFF7D6555),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Ciri-Ciri Khusus",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD4AF9E)
                    )
                    
                    Column(
                        modifier = Modifier
                            .padding(top = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        dinosaurus.value?.ciriCiri?.forEach { ciri ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "check",
                                    tint = Color(0xFFD4AF9E),
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = ciri,
                                    fontSize = 14.sp,
                                    color = Color(0xFFE8D7CC)
                                )
                            }
                        }
                    }
                }
            }
        }
        
        BottomNavComponent(navController = navController)
    }
        }
        else -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5E6D3)),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Tidak ada data",
                    color = Color(0xFF6B4423),
                    fontSize = 16.sp
                )
            }
        }
    }
}
