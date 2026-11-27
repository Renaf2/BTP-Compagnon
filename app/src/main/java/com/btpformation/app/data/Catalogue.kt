package com.btpformation.app.data

import android.content.Context

/** Regroupe toutes les catégories et fournit recherche et accès par identifiant. */
object Catalogue {

    val categories: List<Categorie> = listOf(
        ContentLevage.categorie,
        ContentHauteur.categorie,
        ContentEngins.categorie,
        ContentElec.categorie,
        ContentGrosOeuvre.categorie,
        ContentSecondOeuvre.categorie,
        ContentToiture.categorie,
        ContentPlomberie.categorie,
        ContentSoudage.categorie,
        ContentSecurite.categorie,
        ContentOrga.categorie
    )

    val toutesLesFiches: List<Fiche> = categories.flatMap { it.fiches }

    private val fichesParId: Map<String, Fiche> = toutesLesFiches.associateBy { it.id }

    private val categorieParFiche: Map<String, Categorie> =
        categories.flatMap { cat -> cat.fiches.map { it.id to cat } }.toMap()

    /** Texte normalisé de chaque fiche, pour la recherche. */
    private val index: List<Pair<Fiche, String>> = toutesLesFiches.map { f ->
        val texte = buildString {
            append(f.titre).append(' ')
            append(f.resume).append(' ')
            f.sections.forEach { s ->
                append(s.titre).append(' ')
                s.points.forEach { append(it).append(' ') }
            }
        }
        f to texte.normalise()
    }

    fun fiche(id: String): Fiche? = fichesParId[id]

    fun categorie(id: String): Categorie? = categories.firstOrNull { it.id == id }

    fun categorieDe(ficheId: String): Categorie? = categorieParFiche[ficheId]

    fun search(query: String): List<Fiche> {
        val mots = query.normalise().trim().split(" ").filter { it.length >= 2 }
        if (mots.isEmpty()) return emptyList()
        return index
            .filter { (_, texte) -> mots.all { texte.contains(it) } }
            .map { it.first }
            .sortedByDescending { f ->
                // Les fiches dont le titre contient les mots passent en premier.
                val titre = f.titre.normalise()
                mots.count { titre.contains(it) }
            }
    }
}

/** Mémorise les fiches favorites dans les préférences de l'application. */
class FavoritesStore(context: Context) {
    private val prefs = context.getSharedPreferences("btp_formation_prefs", Context.MODE_PRIVATE)

    fun load(): Set<String> = prefs.getStringSet("favoris", emptySet())?.toSet() ?: emptySet()

    fun save(ids: Set<String>) {
        prefs.edit().putStringSet("favoris", HashSet(ids)).apply()
    }
}
