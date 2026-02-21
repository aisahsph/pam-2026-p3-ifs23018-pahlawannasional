package org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.data.DummyData
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.data.PahlawanData
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.helper.RouteHelper
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.components.BottomNavComponent
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.components.LoadingUI
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.components.TopAppBarComponent
import org.delcom.pam_2026_p3_ifs23018_pahlawannasional.ui.theme.DelcomTheme

@Composable
fun PahlawanDetailScreen(
    navController: NavHostController,
    pahlawanName: String
) {
    var pahlawan by remember { mutableStateOf<PahlawanData?>(null) }

    LaunchedEffect(Unit) {
        pahlawan = DummyData.getPahlawanData().find { it.nama == pahlawanName }
        if (pahlawan == null) {
            RouteHelper.back(navController)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (pahlawan != null) {
            TopAppBarComponent(navController = navController, title = "Detail Tokoh", true)

            Box(modifier = Modifier.weight(1f)) {
                PahlawanDetailUI(pahlawan = pahlawan!!)
            }

            BottomNavComponent(navController = navController)
        } else {
            LoadingUI()
        }
    }
}

@Composable
fun PahlawanDetailUI(pahlawan: PahlawanData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Bagian Foto Pahlawan dengan Card agar ada Shadow-nya
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Image(
                painter = painterResource(id = pahlawan.gambar),
                contentDescription = pahlawan.nama,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentScale = ContentScale.Fit
            )
        }

        // Nama & Masa Hidup
        Text(
            text = pahlawan.nama,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Surface(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 8.dp, bottom = 24.dp),
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = RoundedCornerShape(50.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = pahlawan.masaHidup,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        // Info Cards dengan Ikon
        InfoCard(
            title = "Asal Daerah",
            content = pahlawan.asalDaerah,
            icon = Icons.Default.LocationOn
        )

        InfoCard(
            title = "Tentang Tokoh",
            content = pahlawan.deskripsi,
            icon = Icons.Default.Info
        )

        InfoCard(
            title = "Perjuangan Utama",
            content = pahlawan.perjuanganUtama,
            icon = Icons.Default.MilitaryTech
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun InfoCard(title: String, content: String, icon: ImageVector) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                thickness = 0.5.dp,
                color = MaterialTheme.colorScheme.outlineVariant
            )

            Text(
                text = content,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 24.sp,
                textAlign = TextAlign.Justify
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPahlawanDetailUI() {
    DelcomTheme {
        PahlawanDetailUI(pahlawan = DummyData.getPahlawanData()[0])
    }
}