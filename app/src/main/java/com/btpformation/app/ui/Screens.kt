@file:OptIn(ExperimentalMaterial3Api::class)

package com.btpformation.app.ui

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.btpformation.app.data.Catalogue
import com.btpformation.app.data.Categorie
import com.btpformation.app.data.Fiche
import com.btpformation.app.data.Illustrations
import com.btpformation.app.data.FavoritesStore
import com.btpformation.app.data.Kind
import com.btpformation.app.data.Section
import com.btpformation.app.ui.theme.SafetyYellow

// ---------------------------------------------------------------------------
// Navigation : une pile de routes stockée dans une chaîne ("home|cat:levage|fiche:x")
// ---------------------------------------------------------------------------

@Composable
fun BtpApp(store: FavoritesStore) {
    var stack by rememberSaveable { mutableStateOf("home") }
    var query by rememberSaveable { mutableStateOf("") }
    var showUrgence by rememberSaveable { mutableStateOf(false) }
    var favs by remember { mutableStateOf(store.load()) }

    val current = stack.substringAfterLast("|")

    BackHandler(enabled = stack.contains("|")) {
        stack = stack.substringBeforeLast("|")
    }

    val push: (String) -> Unit = { route -> stack = stack + "|" + route }
    val pop: () -> Unit = {
        if (stack.contains("|")) stack = stack.substringBeforeLast("|")
    }
    val toggleFav: (String) -> Unit = { id ->
        favs = if (favs.contains(id)) favs - id else favs + id
        store.save(favs)
    }

    val cat = if (current.startsWith("cat:")) Catalogue.categorie(current.removePrefix("cat:")) else null
    val fiche = if (current.startsWith("fiche:")) Catalogue.fiche(current.removePrefix("fiche:")) else null

    when {
        cat != null -> CategoryScreen(
            cat = cat,
            favs = favs,
            onFiche = { push("fiche:$it") },
            onBack = pop
        )
        fiche != null -> FicheScreen(
            fiche = fiche,
            isFav = favs.contains(fiche.id),
            onToggleFav = { toggleFav(fiche.id) },
            onBack = pop
        )
        current == "about" -> AboutScreen(onBack = pop)
        current == "favs" -> FavoritesScreen(
            favs = favs,
            onFiche = { push("fiche:$it") },
            onBack = pop
        )
        else -> HomeScreen(
            query = query,
            onQuery = { query = it },
            favs = favs,
            onCat = { push("cat:$it") },
            onFiche = { push("fiche:$it") },
            onFavs = { push("favs") },
            onUrgence = { showUrgence = true },
            onAbout = { push("about") }
        )
    }

    if (showUrgence) {
        UrgenceDialog(onDismiss = { showUrgence = false })
    }
}

// ---------------------------------------------------------------------------
// Accueil
// ---------------------------------------------------------------------------

@Composable
fun HomeScreen(
    query: String,
    onQuery: (String) -> Unit,
    favs: Set<String>,
    onCat: (String) -> Unit,
    onFiche: (String) -> Unit,
    onFavs: () -> Unit,
    onUrgence: () -> Unit,
    onAbout: () -> Unit
) {
    Scaffold(containerColor = MaterialTheme.colorScheme.background) { inner ->
        LazyColumn(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { HeaderBanner() }
            item { SearchField(query, onQuery) }

            if (query.isBlank()) {
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        FilledTonalButton(
                            onClick = onUrgence,
                            modifier = Modifier.weight(1f)
                        ) { Text("🚨 Urgences") }
                        FilledTonalButton(
                            onClick = onFavs,
                            modifier = Modifier.weight(1f)
                        ) { Text("♥ Favoris (${favs.size})") }
                    }
                }
                item {
                    Text(
                        "Domaines",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(Catalogue.categories.chunked(2)) { pair ->
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        pair.forEach { c ->
                            CategoryCard(c, Modifier.weight(1f), onClick = { onCat(c.id) })
                        }
                        if (pair.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
                item { Disclaimer() }
                item {
                    TextButton(
                        onClick = onAbout,
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("ℹ️ À propos de BTP Compagnon") }
                }
            } else {
                val results = Catalogue.search(query)
                if (results.isEmpty()) {
                    item {
                        Text(
                            "Aucune fiche ne correspond à « $query ».",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                } else {
                    item {
                        Text(
                            "${results.size} fiche(s) trouvée(s)",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    items(results, key = { it.id }) { f ->
                        FicheRow(f, favs.contains(f.id)) { onFiche(f.id) }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeaderBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(SafetyYellow)
            .padding(20.dp)
    ) {
        Column {
            Text("👷 BTP Compagnon", fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1C1B17))
            Spacer(Modifier.height(4.dp))
            Text(
                "Rappel des bonnes pratiques par métier du bâtiment",
                fontSize = 15.sp,
                color = Color(0xFF3A3000)
            )
        }
    }
}

@Composable
private fun SearchField(query: String, onQuery: (String) -> Unit) {
    OutlinedTextField(
        value = query,
        onValueChange = onQuery,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        placeholder = { Text("Rechercher : élingue, harnais, consignation…") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQuery("") }) {
                    Icon(Icons.Filled.Clear, contentDescription = "Effacer la recherche")
                }
            }
        },
        shape = RoundedCornerShape(14.dp)
    )
}

@Composable
private fun CategoryCard(cat: Categorie, modifier: Modifier, onClick: () -> Unit) {
    val accent = Color(cat.couleur)
    Card(
        onClick = onClick,
        modifier = modifier.height(150.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.14f))
    ) {
        Column(Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.30f)),
                contentAlignment = Alignment.Center
            ) { Text(cat.emoji, fontSize = 22.sp) }
            Spacer(Modifier.height(8.dp))
            Text(
                cat.nom,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(2.dp))
            Text(
                "${cat.fiches.size} fiches",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun Disclaimer() {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Text(
            "Ces fiches sont des rappels de bonnes pratiques. Elles ne remplacent ni la formation, ni la notice du fabricant, ni les consignes de votre employeur, ni la réglementation en vigueur. En cas de doute : stop, mise en sécurité, et alerte du responsable.",
            modifier = Modifier.padding(14.dp),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// ---------------------------------------------------------------------------
// Liste d'une catégorie
// ---------------------------------------------------------------------------

@Composable
fun CategoryScreen(
    cat: Categorie,
    favs: Set<String>,
    onFiche: (String) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { BackBar(title = cat.nom, onBack = onBack) }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text(
                    "${cat.emoji}  ${cat.description}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            items(cat.fiches, key = { it.id }) { f ->
                FicheRow(f, favs.contains(f.id)) { onFiche(f.id) }
            }
        }
    }
}

@Composable
private fun FicheRow(f: Fiche, isFav: Boolean, onClick: () -> Unit) {
    val cat = Catalogue.categorieDe(f.id)
    val accent = Color(cat?.couleur ?: 0xFF607D8B)
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(Modifier.height(IntrinsicSize.Min)) {
            Box(
                Modifier
                    .width(6.dp)
                    .fillMaxHeight()
                    .background(accent)
            )
            Column(
                Modifier
                    .weight(1f)
                    .padding(14.dp)
            ) {
                Text(f.titre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(2.dp))
                Text(
                    f.resume,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (isFav) {
                Icon(
                    Icons.Filled.Favorite,
                    contentDescription = "Favori",
                    tint = Color(0xFFD32F2F),
                    modifier = Modifier
                        .padding(12.dp)
                        .size(20.dp)
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Fiche détaillée
// ---------------------------------------------------------------------------

@Composable
fun FicheScreen(
    fiche: Fiche,
    isFav: Boolean,
    onToggleFav: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val cat = Catalogue.categorieDe(fiche.id)
    val illustrations = remember(fiche.id) { Illustrations.pour(context, fiche.id) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            BackBar(
                title = cat?.nom ?: "Fiche",
                onBack = onBack,
                actions = {
                    IconButton(onClick = onToggleFav) {
                        Icon(
                            if (isFav) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = if (isFav) "Retirer des favoris" else "Ajouter aux favoris",
                            tint = if (isFav) Color(0xFFD32F2F) else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(onClick = {
                        val send = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, fiche.titre)
                            putExtra(Intent.EXTRA_TEXT, ficheEnTexte(fiche))
                        }
                        context.startActivity(Intent.createChooser(send, "Partager la fiche"))
                    }) {
                        Icon(Icons.Filled.Share, contentDescription = "Partager")
                    }
                }
            )
        }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(fiche.titre, fontSize = 24.sp, lineHeight = 30.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(4.dp))
                Text(
                    fiche.resume,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            items(illustrations, key = { "ill-" + it.id }) { ill -> IllustrationCard(ill) }
            items(fiche.sections) { s -> SectionCard(s) }
            if (fiche.reference.isNotBlank()) {
                item {
                    Text(
                        "Références : ${fiche.reference}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            item {
                Text(
                    "Rappel de bonnes pratiques : se référer aussi à la notice du fabricant et aux consignes de votre employeur.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private fun kindColor(k: Kind): Color = when (k) {
    Kind.AVANT -> Color(0xFF1E88E5)
    Kind.PENDANT -> Color(0xFF43A047)
    Kind.APRES -> Color(0xFF00897B)
    Kind.VERIF -> Color(0xFFF9A825)
    Kind.INTERDIT -> Color(0xFFD32F2F)
    Kind.URGENCE -> Color(0xFFAD1457)
    Kind.INFO -> Color(0xFF546E7A)
}

private fun kindEmoji(k: Kind): String = when (k) {
    Kind.AVANT -> "🧭"
    Kind.PENDANT -> "🛠️"
    Kind.APRES -> "🧹"
    Kind.VERIF -> "🔍"
    Kind.INTERDIT -> "⛔"
    Kind.URGENCE -> "🚑"
    Kind.INFO -> "💡"
}

private fun kindBullet(k: Kind): String = when (k) {
    Kind.INTERDIT -> "✕"
    Kind.URGENCE -> "!"
    Kind.VERIF -> "✓"
    else -> "•"
}

@Composable
private fun SectionCard(s: Section) {
    val accent = kindColor(s.kind)
    val bullet = kindBullet(s.kind)
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = accent.copy(alpha = 0.10f))
    ) {
        Row(Modifier.height(IntrinsicSize.Min)) {
            Box(
                Modifier
                    .width(6.dp)
                    .fillMaxHeight()
                    .background(accent)
            )
            Column(
                Modifier
                    .weight(1f)
                    .padding(16.dp)
            ) {
                Text(
                    "${kindEmoji(s.kind)}  ${s.titre}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                s.points.forEach { p ->
                    Row(Modifier.padding(vertical = 4.dp)) {
                        Text(
                            bullet,
                            color = accent,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            modifier = Modifier.width(22.dp)
                        )
                        Text(
                            p,
                            fontSize = 15.sp,
                            lineHeight = 22.sp,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

private fun ficheEnTexte(f: Fiche): String = buildString {
    appendLine(f.titre)
    appendLine(f.resume)
    f.sections.forEach { s ->
        appendLine()
        appendLine(s.titre.uppercase())
        s.points.forEach { appendLine("- $it") }
    }
    if (f.reference.isNotBlank()) {
        appendLine()
        appendLine("Références : ${f.reference}")
    }
    appendLine()
    append("Via l'application BTP Compagnon")
}

// ---------------------------------------------------------------------------
// Favoris
// ---------------------------------------------------------------------------

@Composable
fun FavoritesScreen(
    favs: Set<String>,
    onFiche: (String) -> Unit,
    onBack: () -> Unit
) {
    val liste = Catalogue.toutesLesFiches.filter { favs.contains(it.id) }
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { BackBar(title = "Mes favoris", onBack = onBack) }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (liste.isEmpty()) {
                item {
                    Text(
                        "Aucun favori pour l'instant. Ouvrez une fiche et touchez le cœur pour la retrouver ici.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                items(liste, key = { it.id }) { f ->
                    FicheRow(f, true) { onFiche(f.id) }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Urgences
// ---------------------------------------------------------------------------

private data class Numero(val libelle: String, val affiche: String, val composer: String?)

private val NUMEROS = listOf(
    Numero("SAMU (urgence médicale)", "15", "15"),
    Numero("Pompiers", "18", "18"),
    Numero("Police / Gendarmerie", "17", "17"),
    Numero("Numéro d'urgence européen", "112", "112"),
    Numero("Urgence gaz (GRDF)", "0 800 47 33 33", "0800473333"),
    Numero("Sourds et malentendants", "114 (SMS)", null)
)

@Composable
private fun UrgenceDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("🚨 Numéros d'urgence") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                NUMEROS.forEach { n ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(n.libelle, style = MaterialTheme.typography.bodyMedium)
                            Text(
                                n.affiche,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (n.composer != null) {
                            TextButton(onClick = {
                                val dial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + n.composer))
                                context.startActivity(dial)
                            }) { Text("Appeler") }
                        }
                    }
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    "Donnez l'adresse exacte, la nature de l'accident, le nombre de victimes, et ne raccrochez pas le premier.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text("Fermer") } }
    )
}

// ---------------------------------------------------------------------------
// Barre du haut avec retour
// ---------------------------------------------------------------------------

@Composable
private fun BackBar(
    title: String,
    onBack: () -> Unit,
    actions: @Composable androidx.compose.foundation.layout.RowScope.() -> Unit = {}
) {
    TopAppBar(
        title = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Retour")
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    )
}


// ---------------------------------------------------------------------------
// À propos
// ---------------------------------------------------------------------------

private const val URL_GITHUB = "https://github.com/Renaf2/BTP-Compagnon"

@Composable
fun AboutScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { BackBar(title = "À propos", onBack = onBack) }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                androidx.compose.foundation.Image(
                    painter = androidx.compose.ui.res.painterResource(com.btpformation.app.R.drawable.profil),
                    contentDescription = "Image de profil de Renaf2",
                    contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                    modifier = Modifier
                        .size(160.dp)
                        .clip(RoundedCornerShape(24.dp))
                )
            }
            item {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "BTP Compagnon",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        "Version 1.0",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Auteur", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Renaf2", style = MaterialTheme.typography.bodyLarge)
                        Text(
                            "Application de rappel des bonnes pratiques du bâtiment : levage et élingage, hauteur, engins, électricité, gros œuvre, second œuvre, dosages, santé et sécurité. Fonctionne hors ligne, sans compte.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            item {
                FilledTonalButton(
                    onClick = {
                        try {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(URL_GITHUB)))
                        } catch (e: Exception) {
                            // aucun navigateur disponible : on ne fait rien
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Code source sur GitHub : Renaf2/BTP-Compagnon") }
            }
            item {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Text(
                        "Contenu rédigé comme rappel général (Code du travail, INRS, CNAM/CARSAT, OPPBTP, normes usuelles). Ce n'est pas un document officiel, il n'est affilié à aucun organisme de formation et n'a pas été validé par des formateurs. Il ne remplace ni la formation, ni la notice du fabricant, ni les consignes de l'employeur, ni la réglementation en vigueur.",
                        modifier = Modifier.padding(14.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
