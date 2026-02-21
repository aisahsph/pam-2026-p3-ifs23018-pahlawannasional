package org.delcom.pam_2026_p3_ifs23018_pahlawannasional.data

/**
 * Data class untuk merepresentasikan informasi Pahlawan Nasional.
 * Properti diubah agar relevan dengan konteks sejarah.
 */
data class PahlawanData(
    val nama: String,
    val asalDaerah: String, // Lebih relevan daripada 'manfaat'
    val gambar: Int,
    val deskripsi: String,
    val perjuanganUtama: String, // Menggantikan 'manfaat'
    val masaHidup: String // Menggantikan 'efekSamping'
)