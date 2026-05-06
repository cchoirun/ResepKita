package com.tugas.resepkita.data

import androidx.compose.runtime.mutableStateListOf
import com.tugas.resepkita.R

enum class Kategori {
    MAKANAN, MINUMAN, CAMILAN
}

data class Resep(
    val id: Int,
    val nama: String,
    val deskripsiSingkat: String,
    val bahan: String,
    val langkah: String,
    val gambarResId: Int,
    val kategori: Kategori,
    val tags: List<String> = emptyList(),
    var isFavorite: Boolean = false
)

val daftarResep = mutableStateListOf(
    Resep(1, "Seblak Suweng", "Seblak pedas khas Bandung.", "Kerupuk, kencur, cabai.", "Rebus kerupuk, tumis bumbu.", R.drawable.seblak_suweng, Kategori.MAKANAN, listOf("Pedas", "Berkuah")),
    Resep(2, "Ayam Geprek", "Ayam goreng tepung sambal bawang.", "Ayam, tepung, cabai.", "Goreng ayam, ulek sambal.", R.drawable.ayam_geprek_krispi, Kategori.MAKANAN, listOf("Pedas", "Goreng")),
    Resep(3, "Nasi Goreng Mawut", "Nasi goreng campur mie.", "Nasi, mie, kecap.", "Tumis bumbu, campur nasi mie.", R.drawable.nasi_goreng_mawut, Kategori.MAKANAN, listOf("Nasi", "Mie")),
    Resep(4, "Sate Ayam Madura", "Sate ayam bumbu kacang kental.", "Ayam, kacang tanah, kecap.", "Bakar sate, buat bumbu kacang.", R.drawable.sate_ayam_madura, Kategori.MAKANAN, listOf("Bakar", "Kacang")),
    Resep(5, "Rendang Daging", "Daging sapi masak santan lama.", "Daging sapi, santan, rempah.", "Masak daging dengan bumbu santan.", R.drawable.rendang_daging, Kategori.MAKANAN, listOf("Daging", "Rempah")),
    Resep(6, "Gado-Gado", "Salad sayur bumbu kacang.", "Sayuran, tahu, tempe, kacang.", "Rebus sayur, siram bumbu kacang.", R.drawable.gado_gado, Kategori.MAKANAN, listOf("Sayur", "Kacang")),
    Resep(7, "Soto Betawi", "Soto daging kuah santan/susu.", "Daging, santan, susu, kentang.", "Rebus daging, buat kuah santan.", R.drawable.soto_betawi, Kategori.MAKANAN, listOf("Berkuah", "Sapi")),
    Resep(8, "Bakso Malang", "Bakso lengkap dengan pangsit.", "Daging, tepung, pangsit, tahu.", "Buat bakso dan kuah kaldu.", R.drawable.bakso_malang, Kategori.MAKANAN, listOf("Berkuah", "Lengkap")),
    Resep(9, "Mie Ayam Bakso", "Mie kuning ayam kecap.", "Mie, ayam, kecap, bakso.", "Rebus mie, beri topping ayam.", R.drawable.mie_ayam_bakso, Kategori.MAKANAN, listOf("Mie", "Ayam")),
    Resep(10, "Pempek Palembang", "Olahan ikan dengan cuko.", "Ikan tenggiri, sagu, cuka.", "Rebus pempek, buat cuko.", R.drawable.pempek_palembang, Kategori.MAKANAN, listOf("Ikan", "Pedas")),
    Resep(11, "Es Teh Tarik", "Teh susu ditarik berbusa.", "Teh hitam, susu kental.", "Seduh teh, campur susu, tarik.", R.drawable.es_teh_tarik, Kategori.MINUMAN, listOf("Manis", "Susu")),
    Resep(12, "Es Kelapa Muda", "Air kelapa segar.", "Kelapa, sirup, es.", "Campur air kelapa dan es.", R.drawable.es_kelapa_muda, Kategori.MINUMAN, listOf("Segar", "Dingin")),
    Resep(13, "Jus Alpukat", "Jus kental manis cokelat.", "Alpukat, susu, cokelat.", "Blender alpukat, beri cokelat.", R.drawable.jus_alpukat, Kategori.MINUMAN, listOf("Buah", "Manis")),
    Resep(14, "Wedang Jahe", "Minuman hangat jahe.", "Jahe, gula merah, air.", "Rebus jahe dan gula merah.", R.drawable.wedang_jahe, Kategori.MINUMAN, listOf("Hangat", "Sehat")),
    Resep(15, "Es Campur", "Aneka buah dan sirup.", "Buah, jelly, sirup, es.", "Tata bahan, beri sirup dan es.", R.drawable.es_doger, Kategori.MINUMAN, listOf("Manis", "Dingin")),
    Resep(16, "Kopi Tubruk", "Kopi hitam tradisional.", "Kopi bubuk, gula, air.", "Seduh kopi dengan air panas.", R.drawable.kopi_tubruk, Kategori.MINUMAN, listOf("Pahit", "Hangat")),
    Resep(17, "Es Jeruk Peras", "Jeruk segar peras.", "Jeruk, gula, air, es.", "Peras jeruk, campur gula es.", R.drawable.es_jeruk_peras, Kategori.MINUMAN, listOf("Segar", "Asam")),
    Resep(18, "Bandrek", "Minuman rempah hangat.", "Jahe, kayu manis, kelapa.", "Rebus rempah, sajikan hangat.", R.drawable.bandrek, Kategori.MINUMAN, listOf("Hangat", "Rempah")),
    Resep(19, "Es Doger", "Es serut santan.", "Santan, ketan, tape, es.", "Campur santan dan es serut.", R.drawable.es_doger, Kategori.MINUMAN, listOf("Tradisional", "Manis")),
    Resep(20, "Soda Gembira", "Soda campur susu sirup.", "Soda, susu, sirup cocopandan.", "Campur soda, susu, dan sirup.", R.drawable.soda_gembira, Kategori.MINUMAN, listOf("Segar", "Manis")),
    Resep(21, "Cireng Rujak", "Aci goreng bumbu rujak.", "Tapioka, cabai, gula jawa.", "Goreng cireng, buat sambal.", R.drawable.cireng_rujak, Kategori.CAMILAN, listOf("Goreng", "Kenyal")),
    Resep(22, "Martabak Manis", "Terang bulan topping cokelat.", "Tepung, telur, cokelat, keju.", "Panggang adonan, beri topping.", R.drawable.martabak_manis, Kategori.CAMILAN, listOf("Manis", "Kenyang")),
    Resep(23, "Bakwan Sayur", "Gorengan sayur renyah.", "Wortel, kol, tepung.", "Campur sayur tepung, goreng.", R.drawable.bakwan_sayur, Kategori.CAMILAN, listOf("Goreng", "Gurih")),
    Resep(24, "Pisang Goreng", "Pisang goreng tepung.", "Pisang, tepung, gula.", "Balur pisang tepung, goreng.", R.drawable.pisang_goreng, Kategori.CAMILAN, listOf("Goreng", "Manis")),
    Resep(25, "Batagor", "Bakso tahu goreng.", "Tahu, ikan, bumbu kacang.", "Goreng tahu isi ikan, siram kacang.", R.drawable.batagor, Kategori.CAMILAN, listOf("Goreng", "Kacang")),
    Resep(26, "Lumpia Semarang", "Rebung isi ayam.", "Rebung, ayam, kulit lumpia.", "Tumis isi, gulung kulit, goreng.", R.drawable.lumpia_semarang, Kategori.CAMILAN, listOf("Gurih", "Rebung")),
    Resep(27, "Klepon", "Bola ketan isi gula merah.", "Tepung ketan, gula merah, kelapa.", "Rebus bola ketan, guling kelapa.", R.drawable.klepom, Kategori.CAMILAN, listOf("Manis", "Kukus")),
    Resep(28, "Tahu Gejrot", "Tahu goreng kuah pedas.", "Tahu pong, cabai, gula merah.", "Ulek bumbu, siram ke tahu.", R.drawable.tahu_gejrot, Kategori.CAMILAN, listOf("Pedas", "Asam")),
    Resep(29, "Otak-Otak", "Olahan ikan bakar.", "Ikan tenggiri, santan, daun pisang.", "Bungkus adonan daun, bakar.", R.drawable.otak_otak, Kategori.CAMILAN, listOf("Bakar", "Ikan")),
    Resep(30, "Mendoan", "Tempe goreng setengah matang.", "Tempe, tepung, daun bawang.", "Goreng tempe tepung sebentar.", R.drawable.mendoan, Kategori.CAMILAN, listOf("Goreng", "Gurih")),
    Resep(31, "Siomay Bandung", "Aneka kukusan ikan.", "Ikan, pare, kentang, kacang.", "Kukus bahan, siram bumbu kacang.", R.drawable.siomay_bandung, Kategori.MAKANAN, listOf("Ikan", "Kacang")),
    Resep(32, "Karedok", "Salad mentah bumbu kacang.", "Sayuran mentah, kacang.", "Ulek bumbu, campur sayur.", R.drawable.karedok, Kategori.MAKANAN, listOf("Sayur", "Kacang")),
    Resep(33, "Soto Ayam", "Soto ayam kuning segar.", "Ayam, kunyit, soun.", "Rebus ayam bumbu kuning.", R.drawable.soto_ayam, Kategori.MAKANAN, listOf("Berkuah", "Ayam")),
    Resep(34, "Tongseng Kambing", "Daging kambing masak santan.", "Kambing, santan, kecap, kol.", "Tumis daging rempah santan.", R.drawable.tongseng_kambing, Kategori.MAKANAN, listOf("Daging", "Santan")),
    Resep(35, "Pepes Ikan", "Ikan bumbu bungkus daun.", "Ikan, bumbu halus, daun pisang.", "Bungkus ikan bumbu, kukus.", R.drawable.pepes_ikan, Kategori.MAKANAN, listOf("Ikan", "Sehat"))
)
