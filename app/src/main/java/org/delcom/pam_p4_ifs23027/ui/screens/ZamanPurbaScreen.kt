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
import androidx.compose.foundation.Image
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.time.Duration.Companion.seconds
import org.delcom.pam_p4_ifs23027.R
import org.delcom.pam_p4_ifs23027.helper.ConstHelper
import org.delcom.pam_p4_ifs23027.helper.RouteHelper
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.BuahPurba
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.Dinosaurus
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.TumbuhanPurba
import org.delcom.pam_p4_ifs23027.network.zaman_purba.service.ZamanPurbaRepository
import org.delcom.pam_p4_ifs23027.network.zaman_purba.container.ZamanPurbaAppContainer
import org.delcom.pam_p4_ifs23027.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23027.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23027.ui.theme.DelcomTheme

@Composable
fun ZamanPurbaScreen(navController: NavHostController) {
    val appContainer = remember { ZamanPurbaAppContainer() }
    val repository = remember { ZamanPurbaRepository(appContainer.zamanPurbaApiService) }
    val dinosaurus = remember { mutableStateOf(emptyList<Dinosaurus>()) }
    val tumbuhan = remember { mutableStateOf(emptyList<TumbuhanPurba>()) }
    val buah = remember { mutableStateOf(emptyList<BuahPurba>()) }
    val isLoading = remember { mutableStateOf(true) }
    val errorMessage = remember { mutableStateOf<String?>(null) }
    
    LaunchedEffect(Unit) {
        try {
            isLoading.value = true
            errorMessage.value = null
            android.util.Log.d("ZamanPurbaScreen", "🔄 Loading data with timeout...")
            
            // Load with timeouts to prevent hanging
            dinosaurus.value = withTimeoutOrNull(5.seconds) {
                repository.getAllDinosaurus()
            } ?: repository.getAllDinosaurus()  // Fallback if timeout
            
            tumbuhan.value = withTimeoutOrNull(5.seconds) {
                repository.getTumbuhanPurba()
            } ?: repository.getTumbuhanPurba()  // Fallback if timeout
            
            buah.value = withTimeoutOrNull(5.seconds) {
                repository.getBuahPurba()
            } ?: repository.getBuahPurba()  // Fallback if timeout
            
            android.util.Log.d("ZamanPurbaScreen", "✅ Data loaded: ${dinosaurus.value.size} dino, ${tumbuhan.value.size} tumb, ${buah.value.size} buah")
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaScreen", "❌ Error: ${e.message}", e)
            errorMessage.value = "Menggunakan data offline: ${e.message}"
            // Use fallback even if error
            try {
                dinosaurus.value = repository.getAllDinosaurus()
                tumbuhan.value = repository.getTumbuhanPurba()
                buah.value = repository.getBuahPurba()
            } catch (e2: Exception) {
                android.util.Log.e("ZamanPurbaScreen", "❌ Fallback also failed: ${e2.message}")
            }
        } finally {
            isLoading.value = false
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF5E6D3),
                        Color(0xFFF0DEC5),
                        Color(0xFFE8D5C0)
                    )
                )
            )
    ) {
        // Simple Clean Header with Logo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFFF5E6D3),
                    shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
                )
                .shadow(
                    elevation = 4.dp,
                    shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
                )
                .padding(vertical = 12.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_purba),
                    contentDescription = "Logo Zaman Purba",
                    modifier = Modifier.height(48.dp),
                    contentScale = ContentScale.Inside
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "ZAMAN PURBA",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3D2817),
                    letterSpacing = 1.5.sp
                )
            }
        }
        
        TopAppBarComponent(
            title = "Jelajahi Dunia Purba",
            navController = navController,
            containerColorOverride = Color(0xFF3D2817)
        )
        
        // Add Data Button
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF3D2817))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            Button(
                onClick = {
                    RouteHelper.to(
                        navController,
                        ConstHelper.RouteNames.ZamanPurbaAddData.path,
                        false
                    )
                },
                modifier = Modifier.height(36.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBF4A39)),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add", modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Tambah Data", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
        
            if (isLoading.value) {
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
        } else if (errorMessage.value != null) {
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
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 20.dp, bottom = 140.dp)
            ) {
            item {
                // Dinosaurus Card
                CategoryCard(
                    title = "🦕 Dinosaurus",
                    count = "${dinosaurus.value.size}",
                    description = "Predator Legendaris Era Mesozoik",
                    detail = "Jelajahi makhluk paling menakjubkan yang pernah menghuni Bumi dengan ukuran raksasa dan kekuatan tak tertandingi",
                    imageUrl = dinosaurus.value.firstOrNull()?.gambar,
                    primaryColor = Color(0xFFBF4A39),
                    secondaryColor = Color(0xFF8B3428),
                    onClick = {
                        RouteHelper.to(
                            navController,
                            "${ConstHelper.RouteNames.ZamanPurba.path}/dinosaurus_list",
                            false
                        )
                    }
                )
            }
            
            item {
                // Tumbuhan Purba Card
                CategoryCard(
                    title = "🌿 Tumbuhan Purba",
                    count = "${tumbuhan.value.size}",
                    description = "Flora Kuno yang Langka",
                    detail = "Temukan kehidupan botani purba yang mendominasi planet sebelum era modern dengan bentuk unik dan aneh",
                    imageUrl = tumbuhan.value.firstOrNull()?.gambar,
                    primaryColor = Color(0xFF4A7C59),
                    secondaryColor = Color(0xFF2F5233),
                    onClick = {
                        RouteHelper.to(
                            navController,
                            "${ConstHelper.RouteNames.ZamanPurba.path}/tumbuhan_list",
                            false
                        )
                    }
                )
            }
            
            item {
                // Buah Purba Card
                CategoryCard(
                    title = "🍎 Buah Purba",
                    count = "${buah.value.size}",
                    description = "Buah Eksotis Zaman Dulu",
                    detail = "Pelajari buah-buahan unik dari era primordial yang menakjubkan dengan rasa dan bentuk yang berbeda",
                    imageUrl = buah.value.firstOrNull()?.gambar,
                    primaryColor = Color(0xFFD4852C),
                    secondaryColor = Color(0xFF9B5F1B),
                    onClick = {
                        RouteHelper.to(
                            navController,
                            "${ConstHelper.RouteNames.ZamanPurba.path}/buah_list",
                            false
                        )
                    }
                )
            }
            
            // Extra space at bottom
            item {
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
        }
        
        BottomNavComponent(navController = navController)
    }
}

@Composable
private fun CategoryCard(
    title: String,
    count: String,
    description: String,
    detail: String,
    imageUrl: String?,
    primaryColor: Color,
    secondaryColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .shadow(
                elevation = 20.dp,
                shape = RoundedCornerShape(28.dp),
                ambientColor = primaryColor.copy(alpha = 0.3f),
                spotColor = primaryColor.copy(alpha = 0.4f)
            ),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Image Section with Premium Gradient Overlay & Corner Badge
            if (!imageUrl.isNullOrEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .background(
                            color = Color(0xFF2B1B10),
                            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                            .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)),
                        contentScale = ContentScale.Crop
                    )
                    // Premium Gradient Overlay
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                            .background(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0x00000000),
                                        Color(0x50000000),
                                        Color(0xA0000000)
                                    ),
                                    startY = 0f,
                                    endY = Float.POSITIVE_INFINITY
                                ),
                                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                            )
                    )
                    
                    // Top-Right Star with Color Ring
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(16.dp)
                            .size(48.dp)
                            .background(
                                color = primaryColor.copy(alpha = 0.9f),
                                shape = RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = "Premium",
                            modifier = Modifier.size(28.dp),
                            tint = Color.White
                        )
                    }
                    
                    // Bottom-Left Decorative Shape
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(16.dp)
                            .size(12.dp)
                            .background(
                                color = primaryColor.copy(alpha = 0.7f),
                                shape = RoundedCornerShape(4.dp)
                            )
                    )
                }
            }

            // Content Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp)
            ) {
                // Top Accent Line
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.4f)
                        .height(3.dp)
                        .background(
                            color = primaryColor,
                            shape = RoundedCornerShape(2.dp)
                        )
                )
                
                Spacer(modifier = Modifier.height(16.dp))

                // Title with Count Badge
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF2B1B10),
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 12.dp),
                        letterSpacing = (-0.5).sp
                    )

                    // Count Badge - Category Color
                    Box(
                        modifier = Modifier
                            .background(
                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        primaryColor,
                                        secondaryColor
                                    )
                                ),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = count,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            letterSpacing = 0.5.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Description (category subtitle)
                Text(
                    text = description,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = primaryColor,
                    letterSpacing = 0.5.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Detail Text
                Text(
                    text = detail,
                    fontSize = 15.sp,
                    color = Color(0xFF6B4423),
                    lineHeight = 23.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(22.dp))

                // Premium Button with Category Color
                Row(
                    modifier = Modifier
                        .align(Alignment.End)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    primaryColor,
                                    secondaryColor
                                )
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(16.dp),
                            ambientColor = primaryColor.copy(alpha = 0.25f)
                        )
                        .padding(horizontal = 24.dp, vertical = 13.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Jelajahi",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.5.sp
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "arrow",
                        tint = Color.White,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
        }
    }
}
