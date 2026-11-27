package com.btpformation.app.data

import android.content.Context
import androidx.compose.ui.graphics.Color
import org.json.JSONArray
import org.json.JSONObject

/** Formes vectorielles, lues depuis assets/illustrations.json. fill2 = couleur du bas d'un dégradé vertical. */
sealed class Shape {
    class Line(
        val x1: Float, val y1: Float, val x2: Float, val y2: Float,
        val color: Color, val width: Float, val dash: Boolean
    ) : Shape()

    class Rect(
        val x: Float, val y: Float, val w: Float, val h: Float,
        val fill: Color?, val fill2: Color?, val stroke: Color?, val strokeWidth: Float, val radius: Float
    ) : Shape()

    class Circ(
        val cx: Float, val cy: Float, val r: Float,
        val fill: Color?, val fill2: Color?, val stroke: Color?, val strokeWidth: Float
    ) : Shape()

    class Poly(
        val pts: FloatArray, val fill: Color?, val fill2: Color?, val stroke: Color?,
        val strokeWidth: Float, val closed: Boolean
    ) : Shape()

    /** Courbes : jetons "M" x y, "L" x y, "C" x1 y1 x2 y2 x y, "Q" x1 y1 x y, "Z" (lettres = String, nombres = Float). */
    class Curve(
        val tokens: List<Any>, val fill: Color?, val fill2: Color?, val stroke: Color?, val strokeWidth: Float
    ) : Shape()

    class Txt(
        val x: Float, val y: Float, val text: String, val size: Float,
        val color: Color, val anchor: Int, val bold: Boolean
    ) : Shape()
}

class Illustration(
    val id: String,
    val titre: String,
    val legende: String,
    val fiches: List<String>,
    val w: Float,
    val h: Float,
    val shapes: List<Shape>
)

object Illustrations {

    private var cache: List<Illustration>? = null

    /** Schémas associés à une fiche (liste vide si aucun ou en cas d'erreur de lecture). */
    fun pour(context: Context, ficheId: String): List<Illustration> =
        try {
            charger(context).filter { it.fiches.contains(ficheId) }
        } catch (e: Exception) {
            emptyList()
        }

    @Synchronized
    private fun charger(context: Context): List<Illustration> {
        cache?.let { return it }
        val texte = context.assets.open("illustrations.json")
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }
        val racine = JSONObject(texte).getJSONArray("illustrations")
        val liste = ArrayList<Illustration>()
        for (i in 0 until racine.length()) {
            try {
                liste.add(lireIllustration(racine.getJSONObject(i)))
            } catch (e: Exception) {
                // un schéma illisible est ignoré, les autres restent affichés
            }
        }
        cache = liste
        return liste
    }

    private fun lireIllustration(o: JSONObject): Illustration {
        val fiches = ArrayList<String>()
        val fa = o.getJSONArray("fiches")
        for (i in 0 until fa.length()) fiches.add(fa.getString(i))

        val formes = ArrayList<Shape>()
        val sa = o.getJSONArray("s")
        for (i in 0 until sa.length()) {
            val a = sa.getJSONArray(i)
            when (a.getString(0)) {
                "l" -> formes.add(
                    Shape.Line(
                        f(a, 1), f(a, 2), f(a, 3), f(a, 4),
                        couleur(a.getString(5)) ?: Color.Black, f(a, 6), a.getInt(7) == 1
                    )
                )
                "r" -> {
                    val (c1, c2) = remplissage(a.getString(5))
                    formes.add(
                        Shape.Rect(
                            f(a, 1), f(a, 2), f(a, 3), f(a, 4),
                            c1, c2, couleur(a.getString(6)), f(a, 7), f(a, 8)
                        )
                    )
                }
                "c" -> {
                    val (c1, c2) = remplissage(a.getString(4))
                    formes.add(
                        Shape.Circ(
                            f(a, 1), f(a, 2), f(a, 3),
                            c1, c2, couleur(a.getString(5)), f(a, 6)
                        )
                    )
                }
                "p" -> {
                    val arr = a.getJSONArray(1)
                    val pts = FloatArray(arr.length()) { k -> arr.getDouble(k).toFloat() }
                    val (c1, c2) = remplissage(a.getString(2))
                    formes.add(
                        Shape.Poly(
                            pts, c1, c2, couleur(a.getString(3)),
                            f(a, 4), a.getInt(5) == 1
                        )
                    )
                }
                "b" -> {
                    val arr = a.getJSONArray(1)
                    val jetons = ArrayList<Any>()
                    for (k in 0 until arr.length()) {
                        val v = arr.get(k)
                        if (v is String) jetons.add(v) else jetons.add(arr.getDouble(k).toFloat())
                    }
                    val (c1, c2) = remplissage(a.getString(2))
                    formes.add(Shape.Curve(jetons, c1, c2, couleur(a.getString(3)), f(a, 4)))
                }
                "t" -> formes.add(
                    Shape.Txt(
                        f(a, 1), f(a, 2), a.getString(3), f(a, 4),
                        couleur(a.getString(5)) ?: Color.Black, a.getInt(6), a.getInt(7) == 1
                    )
                )
            }
        }
        return Illustration(
            id = o.getString("id"),
            titre = o.getString("titre"),
            legende = o.getString("legende"),
            fiches = fiches,
            w = o.getDouble("w").toFloat(),
            h = o.getDouble("h").toFloat(),
            shapes = formes
        )
    }

    private fun f(a: JSONArray, i: Int): Float = a.getDouble(i).toFloat()

    private fun couleur(s: String): Color? =
        if (s.isEmpty()) null else Color(android.graphics.Color.parseColor(s))

    /** "#RRGGBB" ou "#AARRGGBB", ou "haut|bas" pour un dégradé vertical. */
    private fun remplissage(s: String): Pair<Color?, Color?> {
        val i = s.indexOf('|')
        return if (i < 0) Pair(couleur(s), null) else Pair(couleur(s.substring(0, i)), couleur(s.substring(i + 1)))
    }
}
