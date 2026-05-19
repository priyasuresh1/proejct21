package com.devarakaadu.sentinel

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.devarakaadu.sentinel.data.Grove
import com.devarakaadu.sentinel.data.GroveRepository
import com.devarakaadu.sentinel.data.SpeciesResult
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DevaraKaaduApp() }
    }
}

private val forestGreen = Color(0xFF214431)
private val moss = Color(0xFF5F7C45)
private val leaf = Color(0xFF2E6B4F)
private val bark = Color(0xFF6D4C35)
private val turmeric = Color(0xFFD9A441)
private val paper = Color(0xFFF7F1E5)
private val ink = Color(0xFF1F2A24)

@Composable
fun DevaraKaaduApp() {
    val scheme = lightColorScheme(
        primary = forestGreen,
        secondary = moss,
        tertiary = turmeric,
        background = paper,
        surface = Color(0xFFFFFBF1),
        onPrimary = Color.White,
        onSecondary = Color.White,
        onSurface = ink,
        onBackground = ink
    )

    MaterialTheme(colorScheme = scheme) {
        var tab by remember { mutableIntStateOf(0) }
        val tabs = listOf("Groves", "Scan", "Myths", "Report")
        Surface(Modifier.fillMaxSize(), color = paper) {
            Scaffold(
                bottomBar = {
                    NavigationBar(containerColor = Color(0xFFFFFBF1)) {
                        tabs.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = tab == index,
                                onClick = { tab = index },
                                icon = { Text(navSymbol(index), fontWeight = FontWeight.Bold) },
                                label = { Text(label, maxLines = 1) }
                            )
                        }
                    }
                }
            ) { padding ->
                Column(
                    Modifier
                        .padding(padding)
                        .fillMaxSize()
                ) {
                    HeroHeader()
                    when (tab) {
                        0 -> GroveDirectory()
                        1 -> SpeciesScan()
                        2 -> MythAndScience()
                        else -> ConservationReport()
                    }
                }
            }
        }
    }
}

private fun navSymbol(index: Int): String = when (index) {
    0 -> "G"
    1 -> "S"
    2 -> "M"
    else -> "!"
}

@Composable
private fun HeroHeader() {
    Box(
        Modifier
            .fillMaxWidth()
            .height(166.dp)
            .background(
                Brush.verticalGradient(
                    listOf(forestGreen, leaf, Color(0xFF9DAA68))
                )
            )
            .padding(20.dp),
        contentAlignment = Alignment.BottomStart
    ) {
        Column {
            Text("Devara-Kaadu", color = Color.White, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Sacred Grove Sentinel", color = Color(0xFFECE6C9), style = MaterialTheme.typography.titleMedium)
            Text("Guardians of the Green Temple", color = Color.White, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun GroveDirectory() {
    val context = LocalContext.current
    val groves = remember { GroveRepository.groves() }
    var selected by remember { mutableStateOf(groves.first()) }
    var locationText by remember { mutableStateOf("GPS proximity not checked") }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        locationText = if (granted) nearestGroveText(context, groves) else "Location permission denied"
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle("Grove Directory")
            MapPanel(groves, selected)
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = {
                    if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                        locationText = nearestGroveText(context, groves)
                    } else {
                        launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Check nearby sacred grove") }
            Text(locationText, Modifier.padding(top = 8.dp), style = MaterialTheme.typography.bodyMedium, color = bark)
        }
        items(groves) { grove ->
            GroveCard(grove, selected.name == grove.name) { selected = grove }
        }
        item {
            DetailPanel(selected)
        }
    }
}

@Composable
private fun MapPanel(groves: List<Grove>, selected: Grove) {
    Box(
        Modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Brush.linearGradient(listOf(Color(0xFFE6E1BC), Color(0xFF98B27E), Color(0xFF4D8061))))
            .padding(16.dp)
    ) {
        groves.forEachIndexed { index, grove ->
            val x = listOf(34, 244, 192, 78, 282)[index].dp
            val y = listOf(38, 52, 124, 112, 94)[index].dp
            Column(Modifier.padding(start = x, top = y), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    Modifier
                        .size(if (grove.name == selected.name) 22.dp else 15.dp)
                        .clip(CircleShape)
                        .background(if (grove.name == selected.name) turmeric else forestGreen)
                )
                Text(grove.district.take(5), color = Color.White, style = MaterialTheme.typography.labelSmall)
            }
        }
        Text("Karnataka grove map", color = Color.White, modifier = Modifier.align(Alignment.BottomStart), fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun GroveCard(grove: Grove, selected: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = if (selected) Color(0xFFE7E0B8) else Color(0xFFFFFBF1)),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(12.dp).clip(CircleShape).background(if (selected) turmeric else moss))
                Spacer(Modifier.width(10.dp))
                Text(grove.name, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Text("${grove.type} in ${grove.district}", color = bark, style = MaterialTheme.typography.bodyMedium)
            Text(grove.biodiversity, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun DetailPanel(grove: Grove) {
    InfoBlock("Traditional Beliefs", grove.traditionalBelief)
    InfoBlock("Scientific Facts", grove.scientificFact)
    InfoBlock("Conservation Need", grove.conservationNeed)
}

@Composable
private fun SpeciesScan() {
    val species = remember { GroveRepository.species() }
    var result by remember { mutableStateOf(species.first()) }
    var scans by remember { mutableIntStateOf(1) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle("Species Scan")
            Text("Simulated AI identification for classroom review and field practice.", color = bark)
            Spacer(Modifier.height(10.dp))
            Button(
                onClick = {
                    result = species[scans % species.size]
                    scans += 1
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Run simulated plant scan") }
        }
        item { SpeciesResultCard(result) }
        item {
            InfoBlock("Recommendation", result.recommendation)
        }
    }
}

@Composable
private fun SpeciesResultCard(result: SpeciesResult) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBF1)), shape = RoundedCornerShape(8.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(result.commonName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(result.scientificName, color = leaf, fontWeight = FontWeight.Bold)
            Text(result.classification)
            Text(result.ecologicalImportance, color = bark)
        }
    }
}

@Composable
private fun MythAndScience() {
    val groves = remember { GroveRepository.groves() }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { SectionTitle("Myth & Legend") }
        items(groves) { grove ->
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBF1)), shape = RoundedCornerShape(8.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(grove.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    InfoBlock("Traditional Beliefs", grove.traditionalBelief, compact = true)
                    InfoBlock("Scientific Facts", grove.scientificFact, compact = true)
                }
            }
        }
    }
}

@Composable
private fun ConservationReport() {
    var issue by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var sent by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle("Conservation Alert")
            Text("Report waste dumping, tree cutting, blocked water channels, fire marks, or boundary damage.", color = bark)
        }
        item {
            OutlinedTextField(issue, { issue = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Issue observed") })
        }
        item {
            OutlinedTextField(location, { location = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Location or grove name") })
        }
        item {
            OutlinedTextField(note, { note = it }, modifier = Modifier.fillMaxWidth(), minLines = 4, label = { Text("Evidence notes") })
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = { note = "Image evidence marked for upload. $note" }) {
                    Text("Add image evidence")
                }
                Button(onClick = { sent = true }, enabled = issue.isNotBlank() && location.isNotBlank()) {
                    Text("Submit alert")
                }
            }
        }
    }

    if (sent) {
        AlertDialog(
            onDismissRequest = { sent = false },
            confirmButton = { TextButton(onClick = { sent = false }) { Text("Done") } },
            title = { Text("Alert saved") },
            text = { Text("Your report is stored in this demo flow and ready for Firebase or SQLite integration.") }
        )
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.headlineSmall, color = forestGreen, fontWeight = FontWeight.Bold)
}

@Composable
private fun InfoBlock(title: String, body: String, compact: Boolean = false) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(if (compact) Color(0xFFF3EDD9) else Color(0xFFFFFBF1))
            .padding(if (compact) 10.dp else 14.dp)
    ) {
        Text(title, color = forestGreen, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(body, color = ink, style = MaterialTheme.typography.bodyMedium)
    }
}

private fun nearestGroveText(context: Context, groves: List<Grove>): String {
    val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    val location = runCatching {
        locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
            ?: locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
    }.getOrNull()

    if (location == null) {
        return "Waiting for live GPS. Demo nearest grove: ${groves.first().name}"
    }

    val nearest = groves.minBy { grove ->
        val result = FloatArray(1)
        Location.distanceBetween(location.latitude, location.longitude, grove.latitude, grove.longitude, result)
        result[0]
    }
    val meters = FloatArray(1)
    Location.distanceBetween(location.latitude, location.longitude, nearest.latitude, nearest.longitude, meters)
    val km = (meters[0] / 1000.0).roundToInt()
    return "Nearest grove: ${nearest.name}, about $km km away"
}
