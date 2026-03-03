# Panduan Menambahkan Gambar untuk Fitur Zaman Purba

## 3 Cara Menambahkan Gambar

### **Opsi 1: Gambar dari URL Online (Paling Mudah)**

Langkah-langkah:
1. Siapkan gambar dinosaurus, tumbuhan, dan buah purba
2. Upload ke server/cloud storage (Firebase Storage, ImgBB, GitHub, dll)
3. Copy URL gambar
4. Update di `ZamanPurbaRepository.kt`

**Contoh Kode Update:**

```kotlin
fun getAllDinosaurus(): List<Dinosaurus> {
    return listOf(
        Dinosaurus(
            id = 1,
            nama = "Tyrannosaurus Rex",
            namaLatin = "Tyrannosaurus rex",
            era = "Cretaceous (66 juta tahun lalu)",
            deskripsi = "Jelajahi predator terbesar yang pernah menghuni Bumi",
            tentang = "T-Rex adalah predator...",
            ciriCiri = listOf("Panjang: 12-13 meter", "Berat: 9 ton", "Gigitan: 13,000 N", "Predator Alpha"),
            gambar = "https://your-server.com/images/trex.jpg"  // <- Update URL di sini
        ),
        // ... dinosaurus lainnya
    )
}
```

### **Opsi 2: Gambar dari Firebase Storage**

1. Setup Firebase di project Android
2. Upload gambar ke Firebase Storage
3. Copy URL gambar
4. Gunakan format: `gs://bucket-name/folder/image.jpg`

### **Opsi 3: Gambar dari Drawable Resources (Local)**

1. Siapkan gambar PNG/JPG
2. Copy gambar ke folder `app/src/main/res/drawable/`
3. Beri nama file, contoh: `ic_trex.png`
4. Gunakan URI: `android.resource://org.delcom.pam_p4_ifs23027/drawable/ic_trex`

## File yang Perlu Diupdate

File: `network/zaman_purba/service/ZamanPurbaRepository.kt`

```kotlin
// Bagian getAllDinosaurus()
Dinosaurus(
    id = 1,
    nama = "Tyrannosaurus Rex",
    namaLatin = "Tyrannosaurus rex",
    era = "Cretaceous (66 juta tahun lalu)",
    deskripsi = "...",
    tentang = "...",
    ciriCiri = listOf(...),
    gambar = "https://example.com/trex.jpg"  // <- Update di sini
)

// Bagian getTumbuhanPurba()
TumbuhanPurba(
    id = 1,
    nama = "Cycad",
    namaLatin = "Cycadophyta",
    era = "...",
    deskripsi = "...",
    tentang = "...",
    ciriCiri = listOf(...),
    gambar = "https://example.com/cycad.jpg"  // <- Update di sini
)

// Bagian getBuahPurba()
BuahPurba(
    id = 1,
    nama = "Archaeopteris",
    namaLatin = "Archaeopteris",
    era = "...",
    deskripsi = "...",
    tentang = "...",
    ciriCiri = listOf(...),
    gambar = "https://example.com/archaeopteris.jpg"  // <- Update di sini
)
```

## Fitur yang Sudah Siap

✅ **ImageCard Component** - Composable untuk menampilkan gambar dengan:
- Loading progress indicator
- Error handling (jika gambar gagal load)
- Placeholder jika tidak ada URL
- Border radius 12dp dengan background coklat

✅ **Coil Library** - Sudah integrated untuk image loading dari URL

✅ **AsyncImage** - Otomatis cache gambar untuk performa lebih baik

## Langkah-Langkah Cepat

1. Buka file: `app/src/main/java/org/delcom/pam_p4_ifs23027/network/zaman_purba/service/ZamanPurbaRepository.kt`
2. Cari fungsi: `getAllDinosaurus()`, `getTumbuhanPurba()`, `getBuahPurba()`
3. Update parameter `gambar` dari `null` menjadi URL gambar
4. Simpan file
5. Klik **Build → Make Project** di Android Studio
6. Run aplikasi - gambar akan tampil otomatis di detail screen

## Contoh Services untuk Upload Gambar

- **ImgBB** (Free): https://imgbb.com/
- **Postimages** (Free): https://postimages.org/
- **Firebase Storage** (Gratis 5GB/bulan)
- **GitHub** (Raw content CDN)

## Support Multiple Image URLs

Jika ingin menambah lebih banyak field gambar:

```kotlin
data class Dinosaurus(
    val id: Int,
    val nama: String,
    val namaLatin: String,
    val era: String,
    val deskripsi: String,
    val tentang: String,
    val ciriCiri: List<String>,
    val gambar: String? = null,
    val gambarTambahan1: String? = null,  // <- Tambah field baru
    val gambarTambahan2: String? = null   // <- Tambah field baru
)
```

Selamat menambahkan gambar! 🎉
