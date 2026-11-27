package com.btpformation.app.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import com.btpformation.app.data.Illustration
import com.btpformation.app.data.Shape

/** Carte affichant un schéma (dessiné en vectoriel) avec son titre et sa légende. */
@Composable
fun IllustrationCard(ill: Illustration) {
    val measurer = rememberTextMeasurer()
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column {
            Text(
                ill.titre,
                modifier = Modifier.padding(start = 16.dp, top = 14.dp, end = 16.dp, bottom = 10.dp),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            // Le schéma est dessiné sur fond blanc dans les deux thèmes (couleurs conçues pour cela).
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(ill.w / ill.h)
                    .background(Color.White)
            ) {
                val scale = size.width / ill.w
                for (shape in ill.shapes) {
                    dessiner(shape, scale, measurer)
                }
            }
            Text(
                ill.legende,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun degrade(c1: Color, c2: Color, haut: Float, bas: Float): Brush =
    Brush.verticalGradient(
        colors = listOf(c1, c2),
        startY = haut,
        endY = if (bas > haut) bas else haut + 1f
    )

private fun DrawScope.dessiner(s: Shape, sc: Float, measurer: TextMeasurer) {
    when (s) {
        is Shape.Line -> drawLine(
            color = s.color,
            start = Offset(s.x1 * sc, s.y1 * sc),
            end = Offset(s.x2 * sc, s.y2 * sc),
            strokeWidth = s.width * sc,
            cap = StrokeCap.Round,
            pathEffect = if (s.dash) PathEffect.dashPathEffect(floatArrayOf(6f * sc, 5f * sc)) else null
        )

        is Shape.Rect -> {
            val topLeft = Offset(s.x * sc, s.y * sc)
            val taille = Size(s.w * sc, s.h * sc)
            val coin = CornerRadius(s.radius * sc)
            val c1 = s.fill
            if (c1 != null) {
                val c2 = s.fill2
                if (c2 != null) {
                    drawRoundRect(
                        brush = degrade(c1, c2, topLeft.y, topLeft.y + taille.height),
                        topLeft = topLeft, size = taille, cornerRadius = coin
                    )
                } else {
                    drawRoundRect(color = c1, topLeft = topLeft, size = taille, cornerRadius = coin)
                }
            }
            val trait = s.stroke
            if (trait != null && s.strokeWidth > 0f) {
                drawRoundRect(
                    color = trait, topLeft = topLeft, size = taille, cornerRadius = coin,
                    style = Stroke(width = s.strokeWidth * sc)
                )
            }
        }

        is Shape.Circ -> {
            val centre = Offset(s.cx * sc, s.cy * sc)
            val rayon = s.r * sc
            val c1 = s.fill
            if (c1 != null) {
                val c2 = s.fill2
                if (c2 != null) {
                    drawCircle(
                        brush = degrade(c1, c2, centre.y - rayon, centre.y + rayon),
                        radius = rayon, center = centre
                    )
                } else {
                    drawCircle(color = c1, radius = rayon, center = centre)
                }
            }
            val trait = s.stroke
            if (trait != null && s.strokeWidth > 0f) {
                drawCircle(
                    color = trait, radius = rayon, center = centre,
                    style = Stroke(width = s.strokeWidth * sc)
                )
            }
        }

        is Shape.Poly -> {
            val p = s.pts
            if (p.size >= 4) {
                val chemin = Path()
                chemin.moveTo(p[0] * sc, p[1] * sc)
                var i = 2
                while (i + 1 < p.size) {
                    chemin.lineTo(p[i] * sc, p[i + 1] * sc)
                    i += 2
                }
                if (s.closed) chemin.close()
                remplirEtTracer(chemin, s.fill, s.fill2, s.stroke, s.strokeWidth * sc)
            }
        }

        is Shape.Curve -> {
            val chemin = Path()
            val t = s.tokens
            var i = 0
            while (i < t.size) {
                val cmd = t[i] as? String
                if (cmd == null) {
                    i++
                    continue
                }
                i++
                when (cmd) {
                    "M" -> if (i + 1 < t.size) {
                        chemin.moveTo(num(t[i]) * sc, num(t[i + 1]) * sc); i += 2
                    }
                    "L" -> if (i + 1 < t.size) {
                        chemin.lineTo(num(t[i]) * sc, num(t[i + 1]) * sc); i += 2
                    }
                    "Q" -> if (i + 3 < t.size) {
                        chemin.quadraticBezierTo(
                            num(t[i]) * sc, num(t[i + 1]) * sc, num(t[i + 2]) * sc, num(t[i + 3]) * sc
                        ); i += 4
                    }
                    "C" -> if (i + 5 < t.size) {
                        chemin.cubicTo(
                            num(t[i]) * sc, num(t[i + 1]) * sc, num(t[i + 2]) * sc,
                            num(t[i + 3]) * sc, num(t[i + 4]) * sc, num(t[i + 5]) * sc
                        ); i += 6
                    }
                    "Z" -> chemin.close()
                }
            }
            remplirEtTracer(chemin, s.fill, s.fill2, s.stroke, s.strokeWidth * sc)
        }

        is Shape.Txt -> {
            val style = TextStyle(
                color = s.color,
                fontSize = (s.size * sc).toSp(),
                fontWeight = if (s.bold) FontWeight.Bold else FontWeight.Normal
            )
            val mesure = measurer.measure(text = s.text, style = style)
            val x = s.x * sc - mesure.size.width * s.anchor / 2f
            drawText(mesure, topLeft = Offset(x, s.y * sc - mesure.firstBaseline))
        }
    }
}

private fun num(v: Any): Float = (v as? Float) ?: 0f

private fun DrawScope.remplirEtTracer(chemin: Path, c1: Color?, c2: Color?, trait: Color?, epaisseur: Float) {
    if (c1 != null) {
        if (c2 != null) {
            val b = chemin.getBounds()
            drawPath(path = chemin, brush = degrade(c1, c2, b.top, b.bottom))
        } else {
            drawPath(path = chemin, color = c1)
        }
    }
    if (trait != null && epaisseur > 0f) {
        drawPath(
            path = chemin, color = trait,
            style = Stroke(width = epaisseur, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}
