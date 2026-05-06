package com.tugas.resepkita

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.tugas.resepkita.data.Kategori
import com.tugas.resepkita.data.Resep
import com.tugas.resepkita.data.daftarResep
import com.tugas.resepkita.ui.theme.ResepKitaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ResepKitaTheme {
                MainContainer()
            }
        }
    }
}

@Composable
fun MainContainer() {
    var currentTab by remember { mutableStateOf("HOME") }
    var currentScreen by remember { mutableStateOf("LIST") }
    var selectedResep by remember { mutableStateOf<Resep?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    var resepToEdit by remember { mutableStateOf<Resep?>(null) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentTab == "HOME",
                    onClick = { 
                        currentTab = "HOME"
                        currentScreen = "LIST"
                    },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Beranda") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { showAddDialog = true },
                    icon = { 
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Tambah", tint = Color.White, modifier = Modifier.padding(8.dp))
                        }
                    },
                    label = { Text("Tambah") }
                )
                NavigationBarItem(
                    selected = currentTab == "COLLECTION",
                    onClick = { 
                        currentTab = "COLLECTION"
                        currentScreen = "LIST"
                    },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Koleksi") },
                    label = { Text("Koleksi") }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            if (currentScreen == "LIST") {
                val listToShow = if (currentTab == "HOME") {
                    daftarResep
                } else {
                    daftarResep.filter { it.isFavorite }
                }
                
                DaftarResepScreen(
                    title = if (currentTab == "HOME") "ResepKita" else "Koleksi Saya",
                    resepList = listToShow,
                    onResepClick = { resep ->
                        selectedResep = resep
                        currentScreen = "DETAIL"
                    }
                )
            } else {
                selectedResep?.let { resep ->
                    DetailResepScreen(
                        resep = resep,
                        onBackClick = { currentScreen = "LIST" },
                        onFavoriteClick = {
                            val index = daftarResep.indexOf(resep)
                            if (index != -1) {
                                daftarResep[index] = resep.copy(isFavorite = !resep.isFavorite)
                                selectedResep = daftarResep[index]
                            }
                        },
                        onDeleteClick = {
                            daftarResep.remove(resep)
                            currentScreen = "LIST"
                        },
                        onEditClick = {
                            resepToEdit = resep
                            showAddDialog = true
                        }
                    )
                }
            }

            if (showAddDialog) {
                ResepDialog(
                    resepToEdit = resepToEdit,
                    onDismiss = { 
                        showAddDialog = false
                        resepToEdit = null
                    },
                    onConfirm = { newOrEditedResep ->
                        if (resepToEdit != null) {
                            val index = daftarResep.indexOfFirst { it.id == resepToEdit!!.id }
                            if (index != -1) daftarResep[index] = newOrEditedResep
                            selectedResep = newOrEditedResep
                        } else {
                            daftarResep.add(newOrEditedResep)
                        }
                        showAddDialog = false
                        resepToEdit = null
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DaftarResepScreen(title: String, resepList: List<Resep>, onResepClick: (Resep) -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedKategori by remember { mutableStateOf<Kategori?>(null) }

    val filteredList = resepList.filter {
        val matchesSearch = it.nama.contains(searchQuery, ignoreCase = true) ||
                it.tags.any { tag -> tag.contains(searchQuery, ignoreCase = true) }
        val matchesKategori = selectedKategori == null || it.kategori == selectedKategori
        matchesSearch && matchesKategori
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(text = title, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(16.dp))
        OutlinedTextField(
            value = searchQuery, onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            placeholder = { Text("Cari resep atau tag...") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            shape = RoundedCornerShape(12.dp), singleLine = true
        )
        LazyRow(modifier = Modifier.padding(vertical = 12.dp), contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item { FilterChip(selected = selectedKategori == null, onClick = { selectedKategori = null }, label = { Text("Semua") }) }
            items(Kategori.entries.toTypedArray()) { kat -> 
                FilterChip(
                    selected = selectedKategori == kat, 
                    onClick = { selectedKategori = kat }, 
                    label = { Text(kat.name.lowercase().replaceFirstChar { it.uppercase() }) }
                ) 
            }
        }
        LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(filteredList) { resep -> KartuResep(resep, onClick = { onResepClick(resep) }) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KartuResep(resep: Resep, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().clickable { onClick() }) {
        Row(modifier = Modifier.padding(12.dp)) {
            Image(painter = painterResource(resep.gambarResId), null, Modifier.size(80.dp).clip(RoundedCornerShape(8.dp)), contentScale = ContentScale.Crop)
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(resep.nama, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    if (resep.isFavorite) Icon(Icons.Default.Favorite, null, tint = Color.Red, modifier = Modifier.size(16.dp))
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    resep.tags.take(2).forEach { tag -> SuggestionChip(onClick = {}, label = { Text(tag, style = MaterialTheme.typography.labelSmall) }) }
                }
                Text(resep.deskripsiSingkat, style = MaterialTheme.typography.bodySmall, color = Color.Gray, maxLines = 1)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DetailResepScreen(resep: Resep, onBackClick: () -> Unit, onFavoriteClick: () -> Unit, onDeleteClick: () -> Unit, onEditClick: () -> Unit) {
    var showMenu by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Detail") },
            navigationIcon = { IconButton(onClick = onBackClick) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
            actions = {
                IconButton(onClick = onFavoriteClick) { Icon(if (resep.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder, null, tint = if (resep.isFavorite) Color.Red else LocalContentColor.current) }
                IconButton(onClick = { showMenu = true }) { Icon(Icons.Default.MoreVert, null) }
                DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                    DropdownMenuItem(text = { Text("Edit") }, onClick = { showMenu = false; onEditClick() }, leadingIcon = { Icon(Icons.Default.Edit, null) })
                    DropdownMenuItem(text = { Text("Hapus") }, onClick = { showMenu = false; onDeleteClick() }, leadingIcon = { Icon(Icons.Default.Delete, null, tint = Color.Red) })
                }
            }
        )
        Column(Modifier.verticalScroll(rememberScrollState())) {
            Image(painterResource(resep.gambarResId), null, Modifier.fillMaxWidth().height(220.dp), contentScale = ContentScale.Crop)
            Column(Modifier.padding(20.dp)) {
                Text(resep.nama, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                FlowRow(Modifier.padding(vertical = 8.dp), Arrangement.spacedBy(6.dp)) {
                    AssistChip(onClick = {}, label = { Text(resep.kategori.name) })
                    resep.tags.forEach { tag -> AssistChip(onClick = {}, label = { Text(tag) }) }
                }
                Text(resep.deskripsiSingkat, style = MaterialTheme.typography.bodyLarge)
                HorizontalDivider(Modifier.padding(vertical = 16.dp))
                Text("Bahan", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(resep.bahan, Modifier.padding(vertical = 8.dp))
                Text("Langkah", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(resep.langkah, Modifier.padding(vertical = 8.dp))
            }
        }
    }
}

@Composable
fun ResepDialog(resepToEdit: Resep?, onDismiss: () -> Unit, onConfirm: (Resep) -> Unit) {
    var nama by remember { mutableStateOf(resepToEdit?.nama ?: "") }
    var deskripsi by remember { mutableStateOf(resepToEdit?.deskripsiSingkat ?: "") }
    var bahan by remember { mutableStateOf(resepToEdit?.bahan ?: "") }
    var langkah by remember { mutableStateOf(resepToEdit?.langkah ?: "") }
    var kategori by remember { mutableStateOf(resepToEdit?.kategori ?: Kategori.MAKANAN) }

    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth().padding(16.dp), shape = RoundedCornerShape(16.dp)) {
            Column(Modifier.padding(16.dp).verticalScroll(rememberScrollState())) {
                Text(if (resepToEdit != null) "Edit Resep" else "Tambah Resep", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                OutlinedTextField(nama, { nama = it }, label = { Text("Nama") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(deskripsi, { deskripsi = it }, label = { Text("Deskripsi") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(bahan, { bahan = it }, label = { Text("Bahan") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
                OutlinedTextField(langkah, { langkah = it }, label = { Text("Langkah") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
                Text("Kategori", Modifier.padding(top = 8.dp))
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceEvenly) {
                    Kategori.entries.forEach { kat -> FilterChip(selected = kategori == kat, onClick = { kategori = kat }, label = { Text(kat.name) }) }
                }
                Row(Modifier.fillMaxWidth().padding(top = 16.dp), Arrangement.End) {
                    TextButton(onDismiss) { Text("Batal") }
                    Button(onClick = {
                        if (nama.isNotBlank()) onConfirm(Resep(resepToEdit?.id ?: (daftarResep.maxOfOrNull { it.id } ?: 0) + 1, nama, deskripsi, bahan, langkah, resepToEdit?.gambarResId ?: R.drawable.ic_launcher_background, kategori, resepToEdit?.tags ?: listOf("Kustom"), resepToEdit?.isFavorite ?: false))
                    }) { Text("Simpan") }
                }
            }
        }
    }
}
