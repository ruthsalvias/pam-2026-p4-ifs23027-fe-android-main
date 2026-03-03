package org.delcom.pam_p4_ifs23027.network.zaman_purba.data

data class Dinosaurus(
    val id: String,
    val nama: String,
    val namaLatin: String,
    val era: String,
    val deskripsi: String,
    val tentang: String,
    val ciriCiri: List<String>,
    val gambar: String? = null  // Server returns URL after upload
)

data class TumbuhanPurba(
    val id: String,
    val nama: String,
    val namaLatin: String,
    val era: String,
    val deskripsi: String,
    val tentang: String,
    val ciriCiri: List<String>,
    val gambar: String? = null  // Server returns URL after upload
)

data class BuahPurba(
    val id: String,
    val nama: String,
    val namaLatin: String,
    val era: String,
    val deskripsi: String,
    val tentang: String,
    val ciriCiri: List<String>,
    val gambar: String? = null  // Server returns URL after upload
)

// DTO untuk upload file - client side
data class DinosaurusUploadRequest(
    val nama: String,
    val namaLatin: String,
    val era: String,
    val deskripsi: String,
    val tentang: String,
    val ciriCiri: String  // JSON string: ["ciri1", "ciri2"]
)

data class TumbuhanPurbaUploadRequest(
    val nama: String,
    val namaLatin: String,
    val era: String,
    val deskripsi: String,
    val tentang: String,
    val ciriCiri: String  // JSON string: ["ciri1", "ciri2"]
)

data class BuahPurbaUploadRequest(
    val nama: String,
    val namaLatin: String,
    val era: String,
    val deskripsi: String,
    val tentang: String,
    val ciriCiri: String  // JSON string: ["ciri1", "ciri2"]
)
