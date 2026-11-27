package com.btpformation.app.data

/** Plomberie, chauffage, gaz */
object ContentPlomberie {
    val categorie = Categorie(
        id = "plomberie",
        nom = "Plomberie & chauffage",
        description = "Brasage, gaz, sanitaire",
        emoji = "🔧",
        couleur = 0xFF283593,
        fiches = listOf(
            Fiche(
                id = "brasage",
                titre = "Brasage de tuyauteries",
                resume = "Permis de feu, protection des parois, fumées.",
                sections = listOf(
                    avant(
                        "Permis de feu si le travail a lieu dans un bâtiment ou près de combustibles ; extincteur à portée.",
                        "Contrôler le matériel : chalumeau, détendeur, flexibles, clapets anti-retour, état de la bouteille.",
                        "Vidanger et nettoyer la tuyauterie ; aucun fluide inflammable ni humidité.",
                        "Ventiler ou aspirer les fumées ; masque si nécessaire.",
                        "EPI : lunettes teintées, gants, tablier, vêtements non synthétiques."
                    ),
                    pendant(
                        "Protéger les parois proches avec des écrans ignifuges ; éloigner tout combustible.",
                        "Chauffer la pièce plutôt que le métal d'apport ; éviter la surchauffe.",
                        "Surveiller les zones cachées après travaux (doublages, planchers bois).",
                        "Ne jamais laisser un chalumeau allumé sans surveillance."
                    ),
                    interdits(
                        "Braser sur un circuit sous pression ou contenant un fluide.",
                        "Utiliser un flexible vieilli ou fendillé.",
                        "Toucher un raccord chaud à mains nues."
                    )
                )
            ),
            Fiche(
                id = "gaz",
                titre = "Installations gaz : règles essentielles",
                resume = "Qualification, étanchéité et conduite à tenir en cas de fuite.",
                sections = listOf(
                    avant(
                        "L'intervention sur une installation de gaz combustible exige une qualification : ne pas intervenir sans compétence.",
                        "Repérer le robinet de coupure et le compteur ; informer l'occupant.",
                        "Écarter toute source d'ignition ; ventiler."
                    ),
                    pendant(
                        "Contrôler l'étanchéité avec un produit moussant adapté, jamais avec une flamme.",
                        "Utiliser des raccords et flexibles conformes, datés, bien fixés.",
                        "Après l'intervention : essai d'étanchéité, ventilation, vérification de l'évacuation des produits de combustion.",
                        "Respecter les règles de l'art (DTU 61.1) ; remettre l'attestation de conformité."
                    ),
                    urgence(
                        "Odeur de gaz : ne pas actionner d'interrupteur, ne pas téléphoner dans le local. Fermer le robinet de gaz, ouvrir les fenêtres, évacuer, appeler depuis l'extérieur le numéro d'urgence gaz (0 800 47 33 33) ou le 18 ou le 112.",
                        "Intoxication au monoxyde de carbone (maux de tête, nausées, malaise) : aérer, évacuer, appeler le 15, le 18 ou le 112."
                    ),
                    verifs(
                        "Contrôle d'étanchéité après toute intervention, avec un produit moussant ou un appareil adapté.",
                        "Ventilation de la pièce et évacuation des produits de combustion.",
                        "Pas de flamme, d'étincelle ni de téléphone près d'une fuite suspectée."
                    )
                ),
                reference = "DTU 61.1 ; réglementation gaz en vigueur."
            ),
            Fiche(
                id = "plomberie-sanitaire",
                titre = "Plomberie sanitaire",
                resume = "Couper l'eau, repérer les réseaux, essais en pression.",
                sections = listOf(
                    avant(
                        "Couper l'eau et purger avant d'intervenir ; fermer les vannes d'arrêt.",
                        "Repérer eau, gaz et électricité avant un percement ou une saignée (détecteur).",
                        "Planifier les cheminements et prévoir des moyens de levage pour les appareils lourds (baignoire, chaudière)."
                    ),
                    pendant(
                        "Couper avec un coupe-tube et ébavurer les extrémités.",
                        "Respecter pentes d'évacuation, diamètres et ventilations.",
                        "Éviter les couples de métaux incompatibles (corrosion) ; isoler les canalisations d'eau froide.",
                        "Percer avec lunettes et masque ; manutention à deux ou avec aide mécanique."
                    ),
                    verifs(
                        "Essai en pression avant fermeture des cloisons.",
                        "Contrôle visuel de toutes les étanchéités ; rinçage de l'installation."
                    ),
                    urgence(
                        "Fuite importante : couper l'arrivée d'eau, couper l'électricité si l'eau approche des prises, protéger.",
                        "Brûlure par eau chaude : refroidir sous l'eau tempérée, appeler le 15 si étendue."
                    )
                ),
                reference = "DTU 60.1 et 60.11."
            )
        )
    )
}

/** Santé et sécurité générale */
object ContentSecurite {
    val categorie = Categorie(
        id = "securite",
        nom = "Santé & sécurité",
        description = "EPI, bruit, poussières, incendie, secours",
        emoji = "🦺",
        couleur = 0xFF37474F,
        fiches = listOf(
            Fiche(
                id = "epi",
                titre = "Équipements de protection individuelle (EPI)",
                resume = "Le dernier rempart : bien les choisir, les porter, les contrôler.",
                sections = listOf(
                    savoir(
                        "Rappel",
                        "On commence par supprimer ou réduire le risque (protection collective) ; l'EPI protège ensuite la personne.",
                        "L'employeur fournit les EPI adaptés (marquage CE), forme à leur emploi et assure leur entretien. Le salarié les porte, en prend soin et signale tout défaut."
                    ),
                    verifs(
                        "Casque : coque sans fissure, harnais intact, date de fabrication ; à remplacer après un choc violent.",
                        "Chaussures : coquille de sécurité, semelle anti-perforation, usure.",
                        "Gants : adaptés au risque (mécanique, chimique, chaleur, froid).",
                        "Lunettes ou écran : propres, non rayés, adaptés au risque.",
                        "Protections auditives : adaptées à l'exposition et bien mises.",
                        "Protection respiratoire : FFP2 ou FFP3, cartouches adaptées ; bien ajusté au visage, pas de barbe qui empêche l'étanchéité.",
                        "Vêtements haute visibilité adaptés ; vêtements ajustés près des machines tournantes."
                    ),
                    interdits(
                        "Utiliser un EPI endommagé, périmé ou non adapté.",
                        "Porter bijoux ou cheveux longs libres près de machines tournantes.",
                        "Prêter son masque ou ses protections respiratoires."
                    )
                )
            ),
            Fiche(
                id = "manutention-manuelle",
                titre = "Manutention manuelle et gestes et postures",
                resume = "Réduire les charges, bien se placer, éviter les torsions.",
                sections = listOf(
                    avant(
                        "Évaluer la charge : poids, forme, prises, distance ; privilégier l'aide mécanique (diable, chariot, transpalette, grue).",
                        "Dégager le chemin, vérifier le sol et l'éclairage."
                    ),
                    pendant(
                        "Se placer près de la charge, pieds écartés, dos droit, jambes fléchies ; charge près du corps.",
                        "Lever avec les jambes, sans à-coup ni torsion ; pivoter avec les pieds.",
                        "Charges lourdes ou encombrantes : à deux, en se mettant d'accord sur les gestes.",
                        "Alterner les tâches, faire des pauses ; éviter les positions prolongées à genoux ou bras levés.",
                        "Repère INRS : viser environ 25 kg maximum pour un port occasionnel dans de bonnes conditions ; au-delà, utiliser une aide."
                    ),
                    interdits(
                        "Ramasser une charge en gardant les jambes tendues.",
                        "Porter une charge qui masque la visibilité.",
                        "Se tordre avec une charge dans les mains."
                    )
                ),
                reference = "Code du travail, art. R4541-1 et suivants ; INRS."
            ),
            Fiche(
                id = "bruit",
                titre = "Bruit sur chantier",
                resume = "Seuils d'exposition et protections auditives.",
                sections = listOf(
                    savoir(
                        "Repères réglementaires (exposition sur 8 heures)",
                        "80 dB(A) : seuil d'action, protections auditives mises à disposition, information et formation.",
                        "85 dB(A) : port obligatoire des protections, signalisation, suivi médical renforcé.",
                        "87 dB(A) : valeur limite, à ne pas dépasser en tenant compte de l'atténuation du protecteur."
                    ),
                    pendant(
                        "Choisir l'outil ou la machine la moins bruyante ; entretien, capotage, silencieux.",
                        "Éloigner les postes bruyants et limiter la durée d'exposition.",
                        "Porter bouchons ou casque en permanence quand on est exposé : un port partiel annule la protection.",
                        "Signaler gêne auditive ou acouphènes au médecin du travail."
                    ),
                    interdits(
                        "Retirer sa protection « juste un instant ».",
                        "Remplacer un EPI auditif par des écouteurs de musique."
                    )
                ),
                reference = "Code du travail, art. R4431-1 et suivants."
            ),
            Fiche(
                id = "poussieres-amiante",
                titre = "Poussières, silice et amiante",
                resume = "Captage à la source, protection respiratoire, repérage amiante.",
                sections = listOf(
                    savoir(
                        "Pourquoi c'est grave",
                        "La silice cristalline (béton, pierre, brique, carrelage) provoque silicose et cancers.",
                        "L'amiante est interdit en France depuis 1997, mais il reste présent dans de nombreux bâtiments anciens et provoque des cancers."
                    ),
                    avant(
                        "Avant d'intervenir sur un bâtiment construit avant juillet 1997 : disposer du repérage amiante avant travaux.",
                        "Suspicion d'amiante : arrêter, ne pas toucher, prévenir le responsable. Seules des entreprises formées et certifiées traitent l'amiante.",
                        "Prévoir captage à la source : aspiration, arrosage, outils avec dépoussiéreur."
                    ),
                    pendant(
                        "Nettoyer à l'aspirateur à filtre H, pas au balai ni à la soufflette.",
                        "Porter un masque FFP3 pour les travaux très poussiéreux et des vêtements jetables si nécessaire.",
                        "Se changer et se doucher avant de quitter le chantier ; ne pas ramener les vêtements poussiéreux chez soi."
                    ),
                    interdits(
                        "Découper, percer ou poncer à sec sans captage.",
                        "Souffler les poussières à l'air comprimé.",
                        "Intervenir sur un flocage, un calorifugeage ou des plaques ondulées suspects sans procédure amiante."
                    )
                ),
                reference = "Code du travail (risque amiante, silice) ; INRS."
            ),
            Fiche(
                id = "incendie-permis-feu",
                titre = "Prévention incendie et permis de feu",
                resume = "Combustibles, extincteurs, travaux par point chaud et évacuation.",
                sections = listOf(
                    avant(
                        "Identifier les risques : combustibles, gaz, produits inflammables, points chauds ; connaître le plan d'évacuation et le point de rassemblement.",
                        "Savoir où sont les extincteurs et de quel type (eau, poudre, CO2) ; accès non encombré.",
                        "Permis de feu pour les travaux par point chaud (soudage, meulage, découpe, chalumeau) en zone à risque."
                    ),
                    pendant(
                        "Ranger les déchets et chiffons gras ; stocker les produits inflammables en armoire ventilée, loin des sources de chaleur.",
                        "Ne pas fumer dans les zones à risque.",
                        "Après point chaud : surveiller (en général au moins 2 heures) et contrôler les zones cachées.",
                        "Bouteilles de gaz : debout, fixées, capuchon en place, hors des passages ; oxygène et gaz combustible séparés."
                    ),
                    urgence(
                        "Alerter (18 ou 112), déclencher l'alarme, évacuer, ne pas retourner dans le bâtiment.",
                        "Extincteur : uniquement sur un début de feu et sans risque ; viser la base des flammes, balayer, garder une sortie derrière soi."
                    )
                )
            ),
            Fiche(
                id = "secourisme",
                titre = "Secourisme : conduite à tenir",
                resume = "Protéger, alerter, secourir. Ne remplace pas la formation SST.",
                sections = listOf(
                    savoir(
                        "Protéger, alerter, secourir",
                        "Protéger : éviter le sur-accident (couper l'énergie, baliser).",
                        "Alerter : 15 (SAMU), 18 (pompiers) ou 112 ; le 114 par SMS pour les personnes sourdes ou malentendantes.",
                        "Secourir : gestes adaptés, sans prendre de risque."
                    ),
                    urgence(
                        "Pour alerter : adresse précise, nature de l'accident, nombre de victimes, état, numéro de téléphone ; ne pas raccrocher le premier.",
                        "Hémorragie : compression directe avec les mains ou un tampon, puis pansement compressif.",
                        "Inconscient qui respire : position latérale de sécurité. Ne respire pas : massage cardiaque, défibrillateur dès que possible.",
                        "Étouffement : 5 claques dans le dos puis 5 compressions abdominales.",
                        "Brûlure : eau pendant au moins 10 minutes ; ne pas percer les cloques.",
                        "Chute de hauteur ou traumatisme du dos : ne pas déplacer la victime, sauf danger immédiat.",
                        "Connaître sur le chantier les sauveteurs secouristes du travail, les trousses de secours et le défibrillateur."
                    )
                )
            ),
            Fiche(
                id = "chaleur-froid",
                titre = "Fortes chaleurs et grand froid",
                resume = "Hydratation, pauses, signes d'alerte.",
                sections = listOf(
                    savoir(
                        "Fortes chaleurs",
                        "Boire régulièrement de l'eau fraîche, même sans soif.",
                        "Faire des pauses à l'ombre ; déplacer les tâches lourdes aux heures fraîches.",
                        "Vêtements légers et clairs, couvre-nuque, crème solaire.",
                        "Surveiller les collègues : crampes, maux de tête, nausées, confusion. Le coup de chaleur est une urgence vitale : appeler le 15 et refroidir la personne."
                    ),
                    savoir(
                        "Grand froid",
                        "Superposer les couches, protéger les extrémités (gants, bonnet).",
                        "Boissons chaudes, pauses au chaud.",
                        "Vigilance au verglas sur échafaudages, toitures et pistes ; arrêter les travaux exposés en cas de gel ou de vent violent."
                    )
                )
            ),
            Fiche(
                id = "espaces-confines",
                titre = "Espaces confinés",
                resume = "Cuves, regards, fosses : atmosphère, surveillant et secours.",
                sections = listOf(
                    avant(
                        "Procédure et permis d'intervention obligatoires, avec évaluation des risques : manque d'oxygène, gaz toxiques ou explosifs, noyade, ensevelissement.",
                        "Mesurer l'atmosphère (oxygène, gaz explosifs, H2S, CO) avant l'entrée et en continu ; ventiler.",
                        "Surveillant à l'extérieur en permanence, moyens de communication et moyens de secours (trépied, treuil, appareil respiratoire).",
                        "Formation spécifique obligatoire."
                    ),
                    pendant(
                        "Ne jamais entrer seul ; matériel adapté (éclairage et outils pour atmosphère explosive, très basse tension).",
                        "Détecteur multigaz porté en permanence ; alarme = évacuation immédiate.",
                        "Sortir immédiatement en cas de malaise, d'odeur anormale ou d'alarme."
                    ),
                    urgence(
                        "Victime dans un espace confiné : ne jamais entrer sans protection respiratoire adaptée (risque de seconde victime). Alerter le 18 ou le 112 et extraire depuis l'extérieur si possible."
                    )
                )
            ),
            Fiche(
                id = "produits-chimiques",
                titre = "Produits chimiques : étiquettes et FDS",
                resume = "Savoir lire les pictogrammes et la fiche de données de sécurité.",
                sections = listOf(
                    savoir(
                        "Lire l'étiquette",
                        "Les pictogrammes en losange rouge indiquent le danger : inflammable, corrosif, toxique, nocif, dangereux pour l'environnement, comburant, explosif.",
                        "Les mentions de danger (H) et les conseils de prudence (P) précisent les risques et les précautions.",
                        "La fiche de données de sécurité (FDS) doit être disponible et lue avant l'usage."
                    ),
                    pendant(
                        "Porter les EPI préconisés ; ventiler ; refermer les récipients après usage.",
                        "Ne jamais transvaser dans un contenant sans étiquette ; séparer les produits incompatibles (acides et bases, oxydants et inflammables).",
                        "Se laver les mains avant de manger, boire ou fumer."
                    ),
                    urgence(
                        "Projection dans l'œil : rincer abondamment à l'eau pendant 15 minutes.",
                        "Ingestion : ne pas faire vomir, appeler le 15."
                    )
                )
            )
        )
    )
}

/** Soudage et métallerie */
object ContentSoudage {
    val categorie = Categorie(
        id = "soudage",
        nom = "Soudage & métallerie",
        description = "Soudage à l'arc, oxycoupage, meulage",
        emoji = "🔥",
        couleur = 0xFF8E24AA,
        fiches = listOf(
            Fiche(
                id = "soudage-arc",
                titre = "Soudage à l'arc",
                resume = "Poste, fumées, protection des yeux et du feu.",
                sections = listOf(
                    avant(
                        "Dégager la zone ; permis de feu ; extincteur à proximité.",
                        "Vérifier le poste, les câbles, la pince de masse, la torche et les connexions.",
                        "Ventiler ou aspirer les fumées à la source ; masque si nécessaire.",
                        "EPI : masque de soudeur de teinte adaptée, gants, veste ou tablier en cuir, chaussures montantes.",
                        "Protéger l'entourage avec des écrans ou rideaux anti-UV."
                    ),
                    pendant(
                        "Ne pas souder sur des réservoirs ayant contenu des produits inflammables ni sur pièces peintes ou galvanisées sans précautions (fumées toxiques).",
                        "Pince de masse sur la pièce, près de la soudure ; câbles dégagés des passages.",
                        "Rester hors du panache de fumées.",
                        "Après soudage : signaler les pièces chaudes et surveiller l'incendie."
                    ),
                    interdits(
                        "Souder dans un espace confiné sans procédure.",
                        "Regarder l'arc sans protection (coup d'arc).",
                        "Souder sur une capacité fermée ou sous pression."
                    )
                )
            ),
            Fiche(
                id = "oxycoupage",
                titre = "Oxycoupage et chalumeau oxyacétylénique",
                resume = "Bouteilles, flexibles, retour de flamme.",
                sections = listOf(
                    avant(
                        "Bouteilles fixées, verticales ; détendeurs et manomètres vérifiés ; clapets anti-retour et pare-flammes en place ; flexibles datés.",
                        "Aucune graisse ni huile sur les raccords d'oxygène : risque d'explosion.",
                        "Permis de feu, extincteur, ventilation.",
                        "Séparer les bouteilles d'oxygène et d'acétylène."
                    ),
                    pendant(
                        "Allumage et extinction : suivre la procédure de la notice.",
                        "En cas de retour de flamme : fermer les robinets du chalumeau selon la notice, puis ceux des bouteilles, et laisser refroidir.",
                        "Fin de poste : fermer les robinets des bouteilles et purger les flexibles."
                    ),
                    interdits(
                        "Utiliser l'oxygène pour dépoussiérer ou rafraîchir.",
                        "Chercher une fuite avec une flamme.",
                        "Utiliser une bouteille d'acétylène couchée."
                    )
                )
            ),
            Fiche(
                id = "meuleuse-disque",
                titre = "Meuleuse et tronçonneuse à disque",
                resume = "Disque adapté, carter, deux mains, projections.",
                sections = listOf(
                    avant(
                        "Disque adapté au matériau et à la machine, vitesse maximale du disque supérieure à celle de la machine, sans fissure.",
                        "Carter de protection en place, poignée latérale montée.",
                        "Câble en bon état, protection différentielle 30 mA.",
                        "EPI : lunettes ou écran facial, gants adaptés, protection auditive, masque anti-poussières, vêtements ajustés."
                    ),
                    pendant(
                        "Fixer la pièce (étau, serre-joint) ; travailler au bon angle, sans effort excessif.",
                        "Laisser le disque atteindre sa vitesse avant le contact ; deux mains sur la machine ; ne pas bloquer le disque.",
                        "Éloigner les étincelles des matériaux inflammables et des personnes.",
                        "Attendre l'arrêt complet avant de poser la machine ; débrancher pour changer le disque."
                    ),
                    interdits(
                        "Retirer le carter de protection.",
                        "Utiliser un disque à tronçonner en meulage latéral.",
                        "Utiliser la machine d'une seule main ou en position instable.",
                        "Changer le disque sans débrancher."
                    )
                )
            )
        )
    )
}

/** Organisation de chantier et réglementation */
object ContentOrga {
    val categorie = Categorie(
        id = "organisation",
        nom = "Organisation & règles d'or",
        description = "PPSPS, vérifications, droits, règles d'or",
        emoji = "📋",
        couleur = 0xFF00695C,
        fiches = listOf(
            Fiche(
                id = "regles-or",
                titre = "Règles d'or du chantier",
                resume = "Dix réflexes à garder tous les jours.",
                sections = listOf(
                    savoir(
                        "À retenir",
                        "Je porte mes EPI en permanence (casque, chaussures, gilet).",
                        "Je ne passe jamais sous une charge suspendue.",
                        "Je n'utilise que du matériel vérifié, pour lequel je suis formé et autorisé.",
                        "Je n'interviens sur un réseau (électricité, gaz) qu'avec consignation ou consigne.",
                        "Je protège les bords, trémies et fouilles : pas de chute possible sans protection.",
                        "Je signale tout danger et tout presque-accident.",
                        "Je respecte les zones balisées et le plan de circulation.",
                        "Je ne travaille pas sous l'effet de l'alcool, de drogues ou de médicaments qui altèrent la vigilance.",
                        "Je connais le point de rassemblement, les extincteurs, les secouristes et les numéros d'urgence.",
                        "Je range mon poste et le nettoie en fin de journée."
                    )
                )
            ),
            Fiche(
                id = "ppsps-pgc",
                titre = "Qui fait quoi : PGC, PPSPS, plan de prévention",
                resume = "Les acteurs et les documents de la prévention sur chantier.",
                sections = listOf(
                    savoir(
                        "Les acteurs",
                        "Maître d'ouvrage : commanditaire du projet.",
                        "Maître d'œuvre : conçoit et dirige l'exécution.",
                        "Coordonnateur SPS : coordonne la prévention entre entreprises sur les chantiers concernés.",
                        "Chef de chantier, conducteur de travaux : organisent, planifient, font appliquer les consignes.",
                        "Salariés : respectent les consignes et signalent les dangers."
                    ),
                    savoir(
                        "Les documents",
                        "PGC (plan général de coordination) : établi par le coordonnateur SPS.",
                        "PPSPS : rédigé par chaque entreprise ; décrit modes opératoires, risques et mesures de prévention.",
                        "Plan de prévention : document écrit pour une entreprise extérieure intervenant dans un établissement existant.",
                        "Accueil sécurité : à l'arrivée, repérer consignes, accès, secours et zones interdites."
                    )
                )
            ),
            Fiche(
                id = "verifications-periodiques",
                titre = "Vérifications périodiques des équipements",
                resume = "Savoir contrôler qu'un matériel est à jour avant de l'utiliser.",
                sections = listOf(
                    savoir(
                        "Principe",
                        "Beaucoup d'équipements doivent être vérifiés périodiquement par une personne compétente ; les résultats sont consignés dans un registre de sécurité.",
                        "La fréquence est fixée pour chaque type d'équipement : à titre d'exemple, accessoires de levage tous les 12 mois, échafaudages tous les 3 mois, EPI antichute au moins tous les 12 mois, extincteurs chaque année. Toujours se référer au registre."
                    ),
                    avant(
                        "Avant d'utiliser un équipement, vérifier l'étiquette, la vignette de contrôle ou le registre.",
                        "Ne pas utiliser un équipement dont la vérification est périmée."
                    ),
                    interdits(
                        "Utiliser un équipement dont le rapport signale une non-conformité non levée."
                    )
                )
            ),
            Fiche(
                id = "alerte-retrait",
                titre = "Alerte, droit de retrait et obligations",
                resume = "Ce que dit le Code du travail sur danger grave et imminent.",
                sections = listOf(
                    savoir(
                        "Obligations",
                        "L'employeur évalue les risques, informe, forme et met à disposition équipements et EPI.",
                        "Le salarié prend soin de sa santé et de celle des autres, respecte les consignes et signale toute situation dangereuse."
                    ),
                    savoir(
                        "Droit d'alerte et de retrait",
                        "Un salarié qui a un motif raisonnable de penser qu'une situation présente un danger grave et imminent pour sa vie ou sa santé doit alerter l'employeur ou son représentant, et peut se retirer de cette situation.",
                        "Un retrait justifié ne peut donner lieu ni à sanction ni à retenue de salaire.",
                        "En pratique : prévenir immédiatement son responsable et les représentants du personnel, et noter les faits (photos, témoins)."
                    ),
                    verifs(
                        "Extincteur du bon type, à portée, accessible et vérifié.",
                        "Issues de secours dégagées ; plan d'évacuation et point de rassemblement connus.",
                        "Matériaux inflammables éloignés ou protégés par une couverture ignifugée.",
                        "Permis de feu signé avant tout travail par point chaud ; surveillance après le travail."
                    ),
                    savoir(
                        "Avant d'entrer",
                        "Autorisation d'entrée écrite, avec les consignes de sécurité.",
                        "Mesure de l'oxygène et des gaz dangereux avant d'entrer, puis en continu.",
                        "Un surveillant à l'extérieur en permanence, en liaison avec la personne à l'intérieur.",
                        "Moyens de secours prêts (appareil respiratoire isolant, treuil, harnais) ; personne ne descend secourir sans équipement."
                    ),
                    verifs(
                        "Rapports de vérification disponibles pour chaque appareil de levage, échafaudage et installation électrique.",
                        "Vérification avant mise en service, puis aux périodicités réglementaires, par une personne compétente.",
                        "Anomalies relevées : levées avant la remise en service."
                    )
                ),
                reference = "Code du travail, art. L4131-1 et suivants."
            )
        )
    )
}
