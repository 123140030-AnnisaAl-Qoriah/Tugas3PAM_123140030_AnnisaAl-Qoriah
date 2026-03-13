package ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen() {
    // State untuk bonus AnimatedVisibility
    var showPortfolio by remember { mutableStateOf(false) }

    // Box digunakan sebagai container utama (Stack) untuk background dan konten
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F4F6))
    ) {
        // Bagian atas background aksen warna (Stacking di bawah konten utama)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
        )

        // Column untuk susunan vertikal konten utama
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(100.dp))

            // 1. Reusable Composable: Profile Header
            ProfileHeader(
                name = "Annisa Al-Qoriah",
                bio = "Mahasiswa Teknik Informatika Semester 6\nInstitut Teknologi Sumatera (ITERA)",
                role = "Web Developer | Himpunan Mahasiswa Informatika"
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 2. Reusable Composable: Profile Card berisi List Informasi
            ProfileCard {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Contact Information",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Divider(color = Color.LightGray, thickness = 1.dp)

                    // 3. Reusable Composable: Info Item
                    InfoItem(icon = Icons.Default.Email, text = "annisaalqoriah06@gmail.com")
                    InfoItem(icon = Icons.Default.Phone, text = "+62 812-3456-7890")
                    InfoItem(icon = Icons.Default.LocationOn, text = "Bandar Lampung, Indonesia")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Tombol Interaktif dengan State
//            Button(
//                onClick = { showPortfolio = !showPortfolio },
//                modifier = Modifier.fillMaxWidth().height(50.dp),
//                shape = RoundedCornerShape(12.dp)
//            ) {
//                Text(
//                    text = if (showPortfolio) "Sembunyikan Portofolio" else "Lihat Portofolio",
//                    fontSize = 16.sp,
//                    fontWeight = FontWeight.Bold
//                )
//            }

            Spacer(modifier = Modifier.height(16.dp))

            // BONUS: AnimatedVisibility untuk menampilkan detail tambahan
            AnimatedVisibility(visible = showPortfolio) {
                ProfileCard {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Project Experience",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Divider(color = Color.LightGray, thickness = 1.dp)
                        InfoItem(icon = Icons.Default.CheckCircle, text = "Website Pengaduan Masyarakat ATR/BPN Musi Banyuasin (PHP)")
                        //InfoItem(icon = Icons.Default.CheckCircle, text = "Website PPLK ITERA 2025 (Head of IMTEK)")
                        InfoItem(icon = Icons.Default.CheckCircle, text = "Practicum Assistant - Pengantar Komputer & Software 1 & 2 (C++, Word, Excel)")
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

// --- REUSABLE COMPOSABLES ---

@Composable
fun ProfileHeader(name: String, bio: String, role: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Circular Avatar menggunakan Box dan Icon (Bisa diganti dengan Image painterResource nanti)
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color.White)
                .border(4.dp, Color.White, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile Picture",
                modifier = Modifier.size(80.dp),
                tint = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = name,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Text(
            text = role,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 4.dp)
        )
        Text(
            text = bio,
            fontSize = 14.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp, start = 16.dp, end = 16.dp)
        )
    }
}

@Composable
fun ProfileCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        content()
    }
}

@Composable
fun InfoItem(icon: ImageVector, text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            fontSize = 15.sp,
            color = Color.DarkGray
        )
    }
}