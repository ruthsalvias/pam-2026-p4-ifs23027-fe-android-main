package org.delcom.pam_p4_ifs23027.network.zaman_purba.service

import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.BuahPurba
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.Dinosaurus
import org.delcom.pam_p4_ifs23027.network.zaman_purba.data.TumbuhanPurba
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody

class ZamanPurbaRepository(private val apiService: ZamanPurbaApiService) {
    
    fun getDinosaurusKategori(): List<String> {
        return listOf("Semua", "Herbivora", "Karnivora", "Omnivora")
    }
    
    fun getTumbuhanKategori(): List<String> {
        return listOf("Semua", "Pohon", "Semak", "Rumput")
    }
    
    fun getBuahKategori(): List<String> {
        return listOf("Semua", "Tropis", "Temperat", "Kering")
    }
    
    suspend fun getAllDinosaurus(): List<Dinosaurus> {
        android.util.Log.d("ZamanPurbaRepo", "🦕 getAllDinosaurus() called")
        return try {
            val response = apiService.getAllDinosaurus()
            val data = response.data ?: getAllDinosaurusData()
            android.util.Log.d("ZamanPurbaRepo", "✅ Got ${data.size} dinosaurs from API")
            data
        } catch (e: Exception) {
            android.util.Log.w("ZamanPurbaRepo", "⚠️ API failed (${e.javaClass.simpleName}), using fallback data")
            getAllDinosaurusData()
        }
    }
    
    private fun getAllDinosaurusData(): List<Dinosaurus> {
        return listOf(
            Dinosaurus(id="1", nama="Tyrannosaurus Rex", namaLatin="Tyrannosaurus rex", era="Cretaceous (66 juta tahun lalu)", deskripsi="Jelajahi predator terbesar yang pernah menghuni Bumi", tentang="T-Rex adalah predator tertinggi di era Cretaceous akhir, mencapai panjang 12-13 meter dan berat hingga 9 ton. Dengan kekuatan gigitan 13,000 Newton, T-Rex adalah pembunuh puncak yang tak tertandingi di masanya.", ciriCiri=listOf("Panjang: 12-13 meter", "Berat: 9 ton", "Gigitan: 13,000 N", "Predator Alpha"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/tyrannosaurus_rex"),
            Dinosaurus(id="2", nama="Triceratops", namaLatin="Triceratops horridus", era="Cretaceous (68-66 juta tahun lalu)", deskripsi="Dinosaurus bertanduk dengan pertahanan yang mengesankan", tentang="Triceratops adalah dinosaurus herbivora besar dengan tiga tanduk yang menakjubkan dan kerah tulang yang kokoh. Tanduk depannya dapat mencapai 1 meter panjangnya.", ciriCiri=listOf("Panjang: 9 meter", "Berat: 6-8 ton", "3 Tanduk", "Herbivora Besar"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/triceratops"),
            Dinosaurus(id="3", nama="Stegosaurus", namaLatin="Stegosaurus stenops", era="Jurassic (156-140 juta tahun lalu)", deskripsi="Dinosaurus dengan punggung berlapis plat ikonik", tentang="Stegosaurus dikenal dengan deretan pelat besar di sepanjang punggungnya yang fungsinya masih menjadi misteri - apakah untuk regulasi suhu atau pertahanan. Ekornya memiliki duri tajam yang dapat digunakan sebagai senjata.", ciriCiri=listOf("Panjang: 9 meter", "Berat: 4-5 ton", "Pelat di Punggung", "Duri di Ekor"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/stegosaurus"),
            Dinosaurus(id="4", nama="Brachiosaurus", namaLatin="Brachiosaurus altithorax", era="Jurassic (156-140 juta tahun lalu)", deskripsi="Dinosaurus terpanjang yang pernah ada di Bumi", tentang="Brachiosaurus adalah salah satu dinosaurus terbesar dengan leher yang sangat panjang untuk mencapai daun pohon tinggi. Struktur tulang beliakangnya dirancang untuk mendukung berat lebih dari 30 ton.", ciriCiri=listOf("Panjang: 25-30 meter", "Berat: 30-60 ton", "Leher Panjang", "Herbivora"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/brachiosaurus"),
            Dinosaurus(id="5", nama="Allosaurus", namaLatin="Allosaurus fragilis", era="Jurassic (155-145 juta tahun lalu)", deskripsi="Predator yang lebih kecil namun lebih gesit dari T-Rex", tentang="Allosaurus adalah predator besar dari era Jurassic yang berburu dengan cara berkelompok. Meskipun lebih kecil dari T-Rex, Allosaurus memiliki kecepatan dan kelincahan yang lebih baik untuk mengejar mangsanya.", ciriCiri=listOf("Panjang: 8-10 meter", "Berat: 2-2.5 ton", "Tangan Berkuku", "Pemburu Kelompok"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/allosaurus"),
            Dinosaurus(id="6", nama="Ankylosaurus", namaLatin="Ankylosaurus magniventris", era="Cretaceous (66 juta tahun lalu)", deskripsi="Dinosaurus berlapis baja dengan pertahanan tak tertandingi", tentang="Ankylosaurus adalah dinosaurus herbivora yang sepenuhnya dilindungi oleh plat tulang yang saling terhubung dan duri tajam di seluruh tubuhnya. Ekornya memiliki klubnya yang dapat mengayun dengan kekuatan dahsyat.", ciriCiri=listOf("Panjang: 10-11 meter", "Berat: 4-8 ton", "Leher Berkubah", "Ekor Klub"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/ankylosaurus"),
            Dinosaurus(id="7", nama="Diplodocus", namaLatin="Diplodocus longus", era="Jurassic (156-146 juta tahun lalu)", deskripsi="Dinosaurus dengan leher paling panjang di antara semua makhluk", tentang="Diplodocus adalah sauropod besar dengan leher sangat panjang dan ekor berdetak yang dapat digunakan sebagai cambuk. Meski massif, struktur tulangnya yang berongga membuat tubuhnya relatif ringan untuk ukurannya.", ciriCiri=listOf("Panjang: 27-35 meter", "Berat: 15-20 ton", "Leher Ultra Panjang", "Ekor Cambuk"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/diplodocus"),
            Dinosaurus(id="8", nama="Parasaurolophus", namaLatin="Parasaurolophus walkeri", era="Cretaceous (76-74 juta tahun lalu)", deskripsi="Dinosaurus dengan helm tanduk berbentuk unik", tentang="Parasaurolophus adalah dinosaurus herbivora yang dikenal dengan tonjolan berbentuk tabung di kepalanya. Tonjolan ini mungkin digunakan untuk komunikasi suara atau menarik perhatian pasangan.", ciriCiri=listOf("Panjang: 10 meter", "Berat: 2.5-3 ton", "Helm Tanduk", "Herbivora Sosial"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/parasaurolophus"),
            Dinosaurus(id="9", nama="Spinosaurus", namaLatin="Spinosaurus aegyptiacus", era="Cretaceous (112-93 juta tahun lalu)", deskripsi="Predator semi-aquatik dengan layar punggung spektakuler", tentang="Spinosaurus adalah predator yang lebih besar dari T-Rex dengan layar punggung yang mengesankan. Uniknya, Spinosaurus adalah dinosaurus predator yang bisa berenang dan berburu di air.", ciriCiri=listOf("Panjang: 14-17 meter", "Berat: 6-7 ton", "Layar Punggung", "Semi-Aquatik"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/spinosaurus"),
            Dinosaurus(id="10", nama="Velociraptor", namaLatin="Velociraptor mongoliensis", era="Cretaceous (85-80 juta tahun lalu)", deskripsi="Dinosaurus cerdas dengan kejar-kejaran yang luar biasa cepat", tentang="Velociraptor adalah dinosaurus berukuran kecil namun sangat berbahaya dengan cakar bengkok yang tajam di kaki belakangnya. Mereka adalah pemburu kelompok yang terkoordinasi dan memiliki level kecerdasan yang tinggi.", ciriCiri=listOf("Panjang: 1.8-2.2 meter", "Berat: 15 kg", "Cakar Bengkok", "Pemburu Terkoordinasi"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/velociraptor")
        )
    }
    
    suspend fun getTumbuhanPurba(): List<TumbuhanPurba> {
        android.util.Log.d("ZamanPurbaRepo", "🌿 getTumbuhanPurba() called")
        return try {
            val response = apiService.getTumbuhanPurba()
            val data = response.data ?: getTumbuhanPurbaData()
            android.util.Log.d("ZamanPurbaRepo", "✅ Got ${data.size} tumbuhan from API")
            data
        } catch (e: Exception) {
            android.util.Log.w("ZamanPurbaRepo", "⚠️ API failed (${e.javaClass.simpleName}), using fallback data")
            getTumbuhanPurbaData()
        }
    }
    
    suspend fun getBuahPurba(): List<BuahPurba> {
        android.util.Log.d("ZamanPurbaRepo", "🍌 getBuahPurba() called")
        return try {
            val response = apiService.getBuahPurba()
            val data = response.data ?: getBuahPurbaData()
            android.util.Log.d("ZamanPurbaRepo", "✅ Got ${data.size} buah from API")
            data
        } catch (e: Exception) {
            android.util.Log.w("ZamanPurbaRepo", "⚠️ API failed (${e.javaClass.simpleName}), using fallback data")
            getBuahPurbaData()
        }
    }
    
    suspend fun getDinosaurusById(id: String): Dinosaurus? {
        return try {
            val response = apiService.getDinosaurusById(id)
            response.data
        } catch (e: Exception) {
            null
        }
    }
    
    suspend fun getTumbuhanPurbaById(id: String): TumbuhanPurba? {
        return try {
            val response = apiService.getTumbuhanPurbaById(id)
            response.data
        } catch (e: Exception) {
            null
        }
    }
    
    suspend fun getBuahPurbaById(id: String): BuahPurba? {
        return try {
            val response = apiService.getBuahPurbaById(id)
            response.data
        } catch (e: Exception) {
            null
        }
    }
    
    // Keep the old function for fallback
    private fun getTumbuhanPurbaData(): List<TumbuhanPurba> {
        return listOf(
            TumbuhanPurba(id="1", nama="Cycad", namaLatin="Cycadophyta", era="Permian (300 juta tahun lalu)", deskripsi="Tumbuhan purba yang mendominasi zaman Dinosaurus", tentang="Cycad adalah tumbuhan purba yang masih hidup hingga sekarang, mendominasi era Mesozoik. Dengan daun majemuk yang besar, Cycad menjadi salah satu sumber makanan utama dinosaurus herbivora.", ciriCiri=listOf("Daun Majemuk", "Buah Berbiji", "Masih Hidup", "Tropis"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/cycads"),
            TumbuhanPurba(id="2", nama="Ginkgo Biloba", namaLatin="Ginkgo biloba", era="Permian (250 juta tahun lalu)", deskripsi="Living fossil yang bertahan hingga zaman modern", tentang="Ginkgo adalah salah satu tumbuhan tertua yang masih berkembang biak dengan cara yang sama seperti saat era dinosaurus. Unik karena memiliki dua tipe daun yang berbeda pada individu jantan dan betina.", ciriCiri=listOf("Daun Kipas", "Buah Berbau", "Living Fossil", "Tahan Lama"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/ginkgo_biloba"),
            TumbuhanPurba(id="3", nama="Araucaria", namaLatin="Araucaria", era="Triassic (250 juta tahun lalu)", deskripsi="Pohon raksasa dari era purba yang masih ada", tentang="Araucaria adalah pohon kerucut raksasa yang berkembang di era Triassic dan sekarang masih ditemukan di hemisfer selatan. Pohon ini memiliki struktur yang sempurna untuk bertahan dari predator.", ciriCiri=listOf("Pohon Kerucut", "Daun Tebal", "Pohon Raksasa", "Hemisfer Selatan"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/araucaria"),
            TumbuhanPurba(id="4", nama="Calamites", namaLatin="Calamites", era="Carboniferous (350 juta tahun lalu)", deskripsi="Tanaman pohon rumput purba yang mencapai tinggi pohon", tentang="Calamites adalah tanaman yang menyerupai rumput tetapi mencapai tinggi seperti pohon modern, mencapai 30 meter. Tanaman ini mendominasi rawa dan lahan basah di era Carboniferous.", ciriCiri=listOf("Pohon Rumput", "Tinggi Hingga 30 meter", "Lahan Basah", "Beruas-Ruas"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/calamites"),
            TumbuhanPurba(id="5", nama="Cooksonia", namaLatin="Cooksonia", era="Silurian (430 juta tahun lalu)", deskripsi="Tumbuhan darat tertua yang pernah ditemukan", tentang="Cooksonia adalah tumbuhan darat tertua yang pernah ditemukan, menandai transisi tanaman dari laut ke darat. Meskipun sangat sederhana, Cooksonia membuka jalan bagi evolusi tumbuhan darat modern.", ciriCiri=listOf("Tumbuhan Tertua Darat", "Simpel", "Pelopor Perkembangan", "Sangat Kecil"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/cooksonia"),
            TumbuhanPurba(id="6", nama="Lepidodendron", namaLatin="Lepidodendron", era="Carboniferous (350 juta tahun lalu)", deskripsi="Pohon fosil besar dari era Carboniferous", tentang="Lepidodendron adalah pohon besar dengan batang bersisik yang mendominasi hutan purba. Fosil Lepidodendron banyak ditemukan dalam endapan batu bara, menunjukkan kelimpahan tanaman ini di masa lalu.", ciriCiri=listOf("Pohon Bersisik", "Tinggi Hingga 40 meter", "Dukungan Hutan Purba", "Fosil di Batu Bara"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/lepidodendron"),
            TumbuhanPurba(id="7", nama="Sigillaria", namaLatin="Sigillaria", era="Carboniferous (350 juta tahun lalu)", deskripsi="Pohon berkerak dengan pola tanda liar di batangnya", tentang="Sigillaria adalah pohon kuno yang mirip dengan Lepidodendron tetapi memiliki pola tanda yang lebih khas pada batangnya. Tanaman ini adalah bagian penting dari ekosistem hutan Carboniferous.", ciriCiri=listOf("Pola Tanda Khas", "Pohon Besar", "Berkerak", "Era Karbon"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/sigillaria"),
            TumbuhanPurba(id="8", nama="Archaeopteris", namaLatin="Archaeopteris", era="Devonian (380 juta tahun lalu)", deskripsi="Pohon purba dengan struktur daun yang kompleks", tentang="Archaeopteris adalah pohon primitif yang merupakan peralihan antara pakis dan tumbuhan berbiji. Pohon ini memiliki struktur akar yang canggih dan daun yang kompleks untuk zaman itu.", ciriCiri=listOf("Struktur Daun Kompleks", "Peralihan Evolusi", "Akar Canggih", "Era Devon"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/archaeopteris"),
            TumbuhanPurba(id="9", nama="Glossopteris", namaLatin="Glossopteris", era="Permian (300-250 juta tahun lalu)", deskripsi="Tumbuhan penyebar Gondwana di dunia purba", tentang="Glossopteris adalah tumbuhan yang mendominasi di superbenua Gondwana, menyebar di seluruh benua selatan kuno. Kehadiran fosil Glossopteris di berbagai benua membuktikan adanya Gondwana.", ciriCiri=listOf("Indikator Gondwana", "Daun Lidah", "Penyebar Benua", "Paleozoik"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/glossopteris"),
            TumbuhanPurba(id="10", nama="Williamsonia", namaLatin="Williamsonia", era="Triassic-Jurassic (250-200 juta tahun lalu)", deskripsi="Tanaman bunga purba sebelum bunga modern muncul", tentang="Williamsonia adalah tanaman yang memiliki struktur menyerupai bunga tetapi bukan bunga sejati. Tanaman ini mendahului munculnya bunga modern dan beradaptasi dengan baik di era Mesozoik awal.", ciriCiri=listOf("Bunga Primitif", "Struktur Unik", "Pelopor Bunga", "Mesozoik"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/williamsonia")
        )
    }
    
    private fun getBuahPurbaData(): List<BuahPurba> {
        return listOf(
            BuahPurba(id="1", nama="Alpukat Purba", namaLatin="Persea ancestralis", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Nenek moyang dari alpukat modern yang ada saat ini", tentang="Alpukat purba adalah leluhur dari alpukat modern. Buah ini memiliki bentuk yang lebih kecil dan tekstur kulit yang berbeda dibanding alpukat modern, tetapi sudah memiliki nutrisi yang sama tingginya.", ciriCiri=listOf("Buah Hijau", "Biji Besar", "Nenek Moyang", "Nutrisi Tinggi"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/alpukatpurba"),
            BuahPurba(id="2", nama="Apel Purba", namaLatin="Malus ancestra", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Buah apel kuno dari zaman purba yang hambar", tentang="Apel purba adalah buah yang menjadi benih dari apel modern. Buah ini memiliki rasa yang lebih asam dan struktur yang lebih keras daripada apel modern, tetapi merupakan sumber utama evolusi buah apel.", ciriCiri=listOf("Buah Merah", "Rasa Asam", "Struktur Keras", "Sumber Evolusi"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/apelbupurba"),
            BuahPurba(id="3", nama="Jagung Purba", namaLatin="Zea mays ancestral", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Nenek moyang jagung yang jauh lebih kecil", tentang="Jagung purba adalah bentuk primitif dari jagung modern yang disebut teosinte. Jagung purba memiliki butiran yang lebih kecil dan tersebar dalam spikelet yang kompleks dibanding jagung modern.", ciriCiri=listOf("Butiran Kecil", "Bentuk Primitif", "Teosinte", "Sumber Jagung Modern"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/jagungpurba"),
            BuahPurba(id="4", nama="Jeruk Purba", namaLatin="Citrus ancestralis", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Buah jeruk kuno sebelum jeruk modern berkembang", tentang="Jeruk purba adalah buah asli yang menjadi nenek moyang jeruk modern. Buah ini memiliki kulit yang lebih tebal, daging yang lebih asam, dan biji yang lebih banyak dibanding jeruk modern.", ciriCiri=listOf("Kulit Tebal", "Rasa Sangat Asam", "Biji Banyak", "Nenek Moyang Jeruk"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/jerukpurba"),
            BuahPurba(id="5", nama="Kakao Purba", namaLatin="Theobroma ancestral", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Buah kakao dari masa ketika coklat belum dikenal dunia", tentang="Kakao purba adalah bentuk primitif dari pohon kakao. Buah ini lebih kecil dan memiliki rasa yang lebih pahit dibanding kakao modern, tetapi sudah mengandung alkaloid yang sama seperti kakao hari ini.", ciriCiri=listOf("Buah Kecil", "Rasa Sangat Pahit", "Biji Besar", "Leluhur Coklat"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/kakaopurba"),
            BuahPurba(id="6", nama="Kurma Purba", namaLatin="Phoenix ancestral", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Kurma kuno yang berkembang di gurun Sahara purba", tentang="Kurma purba adalah buah dari pohon kurma ancestral yang berkembang di padang pasir purba. Buah ini memiliki daging lebih tipis dan biji lebih besar dibanding kurma modern, tetapi sudah manis dan tahan lama.", ciriCiri=listOf("Buah Manis", "Biji Besar", "Tahan Lama", "Dari Gurun Purba"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/kurmapurba"),
            BuahPurba(id="7", nama="Persik Purba", namaLatin="Prunus ancestralis", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Buah persik asli dari Asia purba sebelum ekspansi global", tentang="Persik purba adalah bentuk awal dari buah persik yang berasal dari Asia Timur. Buah ini memiliki tekstur yang lebih keras dan rasa yang kurang manis dibanding persik modern yang telah didomestikasi.", ciriCiri=listOf("Buah Keras", "Rasa Kurang Manis", "Asal Asia", "Proses Domestikasi"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/persik_purba"),
            BuahPurba(id="8", nama="Stroberi Liar Purba", namaLatin="Fragaria ancestral", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Stroberi liar dari zaman sebelum budidaya dimulai", tentang="Stroberi liar purba adalah bentuk liar dari stroberi yang masih tumbuh di hutan-hutan purba. Buah ini jauh lebih kecil dari stroberi modern tetapi memiliki rasa yang lebih manis dan intens.", ciriCiri=listOf("Sangat Kecil", "Rasa Manis Intens", "Tumbuh Liar", "Sumber Stroberi Modern"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/stroberiliarpurba"),
            BuahPurba(id="9", nama="Terong Purba", namaLatin="Solanum ancestral", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Terong liar dari Asia Selatan zaman dahulu", tentang="Terong purba adalah bentuk liar dari terong yang berasal dari Asia Selatan. Buah ini lebih kecil dan memiliki rasa yang lebih pahit dibanding terong modern, dengan biji yang jauh lebih banyak.", ciriCiri=listOf("Buah Kecil", "Rasa Pahit", "Biji Banyak", "Dari Asia Selatan"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/terongpurba"),
            BuahPurba(id="10", nama="Tomat Purba", namaLatin="Solanum ancestral lycopersicum", era="Paleogene (66-23 juta tahun lalu)", deskripsi="Tomat liar purba dari Amerika Selatan kuno", tentang="Tomat purba adalah bentuk liar dari tomat yang berasal dari Amerika Selatan. Buah ini sangat kecil, hampir seukuran kacang, dan memiliki rasa yang lebih asam daripada tomat modern, tetapi sangat bergizi.", ciriCiri=listOf("Buah Sangat Kecil", "Rasa Asam", "Asal Amerika Selatan", "Sangat Bergizi"), gambar="android.resource://org.delcom.pam_p4_ifs23027/drawable/tomatpurba")
        )
    }
    
    // Async versions for suspend/coroutine support
    suspend fun uploadDinosaurusAsync(
        nama: okhttp3.RequestBody,
        namaLatin: okhttp3.RequestBody,
        era: okhttp3.RequestBody,
        deskripsi: okhttp3.RequestBody,
        tentang: okhttp3.RequestBody,
        ciriCiri: okhttp3.RequestBody,
        gambar: okhttp3.MultipartBody.Part
    ): Dinosaurus? {
        return try {
            val response = apiService.uploadDinosaurus(nama, namaLatin, era, deskripsi, tentang, ciriCiri, gambar)
            android.util.Log.d("ZamanPurbaRepo", "Upload Response Status: ${response.status}")
            android.util.Log.d("ZamanPurbaRepo", "Upload Response Message: ${response.message}")
            android.util.Log.d("ZamanPurbaRepo", "Upload Response Data: ${response.data}")
            android.util.Log.d("ZamanPurbaRepo", "Upload Response Data ID: ${response.data?.id}")
            android.util.Log.d("ZamanPurbaRepo", "Upload Response Data Nama: ${response.data?.nama}")
            response.data
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "API Exception: ${e.message}")
            android.util.Log.e("ZamanPurbaRepo", "Exception Class: ${e.javaClass.name}")
            e.printStackTrace()
            null
        }
    }
    
    suspend fun uploadTumbuhanPurbaAsync(
        nama: okhttp3.RequestBody,
        namaLatin: okhttp3.RequestBody,
        era: okhttp3.RequestBody,
        deskripsi: okhttp3.RequestBody,
        tentang: okhttp3.RequestBody,
        ciriCiri: okhttp3.RequestBody,
        gambar: okhttp3.MultipartBody.Part
    ): TumbuhanPurba? {
        return try {
            val response = apiService.uploadTumbuhanPurba(nama, namaLatin, era, deskripsi, tentang, ciriCiri, gambar)
            android.util.Log.d("ZamanPurbaRepo", "Upload TumbuhanPurba Response: ${response.status} - ${response.message}")
            response.data
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "Upload TumbuhanPurba Error: ${e.message}", e)
            null
        }
    }
    
    suspend fun uploadBuahPurbaAsync(
        nama: okhttp3.RequestBody,
        namaLatin: okhttp3.RequestBody,
        era: okhttp3.RequestBody,
        deskripsi: okhttp3.RequestBody,
        tentang: okhttp3.RequestBody,
        ciriCiri: okhttp3.RequestBody,
        gambar: okhttp3.MultipartBody.Part
    ): BuahPurba? {
        return try {
            val response = apiService.uploadBuahPurba(nama, namaLatin, era, deskripsi, tentang, ciriCiri, gambar)
            android.util.Log.d("ZamanPurbaRepo", "Upload BuahPurba Response: ${response.status} - ${response.message}")
            response.data
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "Upload BuahPurba Error: ${e.message}", e)
            null
        }
    }
    
    // UPDATE Methods (using Multipart PUT)
    suspend fun updateDinosaurus(id: String, dinosaurus: Dinosaurus): Dinosaurus? {
        return try {
            val nama = dinosaurus.nama.toRequestBody("text/plain".toMediaType())
            val namaLatin = dinosaurus.namaLatin.toRequestBody("text/plain".toMediaType())
            val era = dinosaurus.era.toRequestBody("text/plain".toMediaType())
            val deskripsi = dinosaurus.deskripsi.toRequestBody("text/plain".toMediaType())
            val tentang = dinosaurus.tentang.toRequestBody("text/plain".toMediaType())
            val ciriCiriJson = com.google.gson.Gson().toJson(dinosaurus.ciriCiri)
            val ciriCiri = ciriCiriJson.toRequestBody("application/json".toMediaType())
            
            val response = apiService.updateDinosaurusMultipart(
                id, nama, namaLatin, era, deskripsi, tentang, ciriCiri, null
            )
            android.util.Log.d("ZamanPurbaRepo", "Update Dinosaurus Success: ${response.status}")
            response.data
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "Update Dinosaurus Error: ${e.message}", e)
            e.printStackTrace()
            null
        }
    }
    
    suspend fun updateTumbuhanPurba(id: String, tumbuhan: TumbuhanPurba): TumbuhanPurba? {
        return try {
            val nama = tumbuhan.nama.toRequestBody("text/plain".toMediaType())
            val namaLatin = tumbuhan.namaLatin.toRequestBody("text/plain".toMediaType())
            val era = tumbuhan.era.toRequestBody("text/plain".toMediaType())
            val deskripsi = tumbuhan.deskripsi.toRequestBody("text/plain".toMediaType())
            val tentang = tumbuhan.tentang.toRequestBody("text/plain".toMediaType())
            val ciriCiriJson = com.google.gson.Gson().toJson(tumbuhan.ciriCiri)
            val ciriCiri = ciriCiriJson.toRequestBody("application/json".toMediaType())
            
            val response = apiService.updateTumbuhanPurbaMultipart(
                id, nama, namaLatin, era, deskripsi, tentang, ciriCiri, null
            )
            android.util.Log.d("ZamanPurbaRepo", "Update Tumbuhan Success: ${response.status}")
            response.data
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "Update Tumbuhan Error: ${e.message}", e)
            e.printStackTrace()
            null
        }
    }
    
    suspend fun updateBuahPurba(id: String, buah: BuahPurba): BuahPurba? {
        return try {
            val nama = buah.nama.toRequestBody("text/plain".toMediaType())
            val namaLatin = buah.namaLatin.toRequestBody("text/plain".toMediaType())
            val era = buah.era.toRequestBody("text/plain".toMediaType())
            val deskripsi = buah.deskripsi.toRequestBody("text/plain".toMediaType())
            val tentang = buah.tentang.toRequestBody("text/plain".toMediaType())
            val ciriCiriJson = com.google.gson.Gson().toJson(buah.ciriCiri)
            val ciriCiri = ciriCiriJson.toRequestBody("application/json".toMediaType())
            
            val response = apiService.updateBuahPurbaMultipart(
                id, nama, namaLatin, era, deskripsi, tentang, ciriCiri, null
            )
            android.util.Log.d("ZamanPurbaRepo", "Update Buah Success: ${response.status}")
            response.data
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "Update Buah Error: ${e.message}", e)
            e.printStackTrace()
            null
        }
    }
    
    // DELETE Methods
    suspend fun deleteDinosaurus(id: String): Boolean {
        return try {
            val response = apiService.deleteDinosaurus(id)
            android.util.Log.d("ZamanPurbaRepo", "Delete Dinosaurus Success: ${response.status}")
            response.status == "success"
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "Delete Dinosaurus Error: ${e.message}", e)
            false
        }
    }
    
    suspend fun deleteTumbuhanPurba(id: String): Boolean {
        return try {
            val response = apiService.deleteTumbuhanPurba(id)
            android.util.Log.d("ZamanPurbaRepo", "Delete Tumbuhan Success: ${response.status}")
            response.status == "success"
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "Delete Tumbuhan Error: ${e.message}", e)
            false
        }
    }
    
    suspend fun deleteBuahPurba(id: String): Boolean {
        return try {
            val response = apiService.deleteBuahPurba(id)
            android.util.Log.d("ZamanPurbaRepo", "Delete Buah Success: ${response.status}")
            response.status == "success"
        } catch (e: Exception) {
            android.util.Log.e("ZamanPurbaRepo", "Delete Buah Error: ${e.message}", e)
            false
        }
    }
}
