package org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.data.DummyData
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.data.PahlawanData
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.helper.RouteHelper
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.components.BottomNavComponent
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.components.TopAppBarComponent
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.theme.DelcomTheme

@Composable
fun PahlawanScreen(
    navController: NavHostController,
) {
    var listPahlawan by remember { mutableStateOf(DummyData.getPahlawanData()) }
    var searchQuery by remember { mutableStateOf("") }

    fun onOpen(pahlawanName: String) {
        RouteHelper.to(
            navController = navController,
            destination = "plants/${pahlawanName}"
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(
            navController = navController,
            title = "Tokoh Bangsa",
            showBackButton = false,
            withSearch = true,
            searchQuery = searchQuery,
            onSearchQueryChange = { query ->
                searchQuery = query
                listPahlawan = DummyData.getPahlawanData().filter {
                    it.nama.lowercase().contains(query.lowercase()) ||
                            it.asalDaerah.lowercase().contains(query.lowercase())
                }
            }
        )

        Box(modifier = Modifier.weight(1f)) {
            PahlawanUI(
                listPahlawan = listPahlawan,
                onOpen = ::onOpen
            )
        }

        BottomNavComponent(navController = navController)
    }
}

@Composable
fun PahlawanUI(
    listPahlawan: List<PahlawanData>,
    onOpen: (String) -> Unit
) {
    if (listPahlawan.isEmpty()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.SearchOff,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.outline
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Tokoh tidak ditemukan",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.outline
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(listPahlawan) { pahlawan ->
                PahlawanItemUI(pahlawan, onOpen)
            }
        }
    }
}

@Composable
fun PahlawanItemUI(
    pahlawan: PahlawanData,
    onOpen: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpen(pahlawan.nama) },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder() // Memberikan garis tepi tipis agar lebih rapi
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Foto Tokoh dengan Frame
            Surface(
                modifier = Modifier
                    .size(85.dp)
                    .clip(RoundedCornerShape(8.dp)),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Image(
                    painter = painterResource(id = pahlawan.gambar),
                    contentDescription = pahlawan.nama,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = pahlawan.nama,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FontFamily.Serif, // Menggunakan font Serif yang sudah kita set
                        fontSize = 18.sp
                    ),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = pahlawan.asalDaerah,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = pahlawan.deskripsi,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 18.sp
                )
            }

            // Ikon Panah Kecil untuk indikasi klik
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                modifier = Modifier.size(16.dp).padding(start = 4.dp),
                tint = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPahlawanUI() {
    DelcomTheme {
        PahlawanUI(
            listPahlawan = DummyData.getPahlawanData(),
            onOpen = {}
        )
    }
}