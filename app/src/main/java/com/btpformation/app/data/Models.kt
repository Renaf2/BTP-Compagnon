package com.btpformation.app.data

import java.text.Normalizer

/** Type de bloc d'une fiche : détermine la couleur et l'icône d'affichage. */
enum class Kind { AVANT, PENDANT, APRES, VERIF, INTERDIT, URGENCE, INFO }

data class Section(
    val titre: String,
    val kind: Kind,
    val points: List<String>
)

data class Fiche(
    val id: String,
    val titre: String,
    val resume: String,
    val sections: List<Section>,
    val reference: String = ""
)

data class Categorie(
    val id: String,
    val nom: String,
    val description: String,
    val emoji: String,
    val couleur: Long,
    val fiches: List<Fiche>
)

// --- Petites fonctions pour écrire les fiches de façon lisible ---

fun avant(vararg p: String) = Section("Avant de commencer", Kind.AVANT, p.toList())
fun pendant(vararg p: String) = Section("Pendant le travail", Kind.PENDANT, p.toList())
fun apres(vararg p: String) = Section("Après / fin de poste", Kind.APRES, p.toList())
fun verifs(vararg p: String) = Section("Vérifications", Kind.VERIF, p.toList())
fun interdits(vararg p: String) = Section("À ne jamais faire", Kind.INTERDIT, p.toList())
fun urgence(vararg p: String) = Section("En cas d'incident", Kind.URGENCE, p.toList())
fun savoir(titre: String, vararg p: String) = Section(titre, Kind.INFO, p.toList())

/** Met en minuscules et retire les accents (pour la recherche). */
fun String.normalise(): String =
    Normalizer.normalize(this, Normalizer.Form.NFD)
        .replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
        .lowercase()
