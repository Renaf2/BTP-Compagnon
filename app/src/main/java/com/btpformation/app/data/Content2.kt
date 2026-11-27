package com.btpformation.app.data

/** Conduite d'engins */
object ContentEngins {
    val categorie = Categorie(
        id = "engins",
        nom = "Conduite d'engins",
        description = "Pelle, chargeuse, tombereau, compacteur, chariots",
        emoji = "🚜",
        couleur = 0xFF2E7D32,
        fiches = listOf(
            Fiche(
                id = "autorisation-conduite",
                titre = "Autorisation de conduite et CACES",
                resume = "Ce que demande la réglementation avant de monter sur un engin.",
                sections = listOf(
                    savoir(
                        "Ce qu'il faut savoir",
                        "La conduite d'engins de chantier ou de levage exige une formation adaptée et une autorisation de conduite délivrée par l'employeur.",
                        "Cette autorisation s'appuie sur trois éléments : un examen d'aptitude (le CACES en est la référence), l'aptitude médicale établie par le médecin du travail, et la connaissance des lieux et des consignes du site.",
                        "Le CACES n'est pas imposé par la loi, mais il est la référence usuelle. Il est limité dans le temps et doit être renouvelé.",
                        "Principales recommandations : R 482 (engins de chantier), R 483 (grues mobiles), R 484 (ponts roulants), R 486 (nacelles), R 487 (grues à tour), R 489 (chariots à conducteur porté), R 490 (grues de chargement)."
                    ),
                    avant(
                        "Avoir son autorisation de conduite avec soi et ne conduire que les engins pour lesquels on est autorisé.",
                        "Prendre connaissance du plan de circulation et des consignes du chantier.",
                        "Ne jamais conduire sous l'emprise d'alcool, de drogues ou de médicaments qui altèrent la vigilance."
                    ),
                    interdits(
                        "Prêter son engin à une personne non autorisée.",
                        "Conduire un nouveau type d'engin ou d'accessoire sans formation ni familiarisation."
                    )
                ),
                reference = "Code du travail, art. R4323-55 et suivants ; recommandations CNAM."
            ),
            Fiche(
                id = "ronde-engin",
                titre = "Ronde avant la prise de poste",
                resume = "Les contrôles à faire chaque jour avant de démarrer.",
                sections = listOf(
                    verifs(
                        "Niveaux : huile moteur, huile hydraulique, liquide de refroidissement, carburant.",
                        "Fuites sous l'engin ou sur les flexibles ; flexibles ou vérins abîmés.",
                        "Pneus (pression, coupures) ou chenilles (tension, usure), boulons de roues.",
                        "Éclairage, gyrophare, avertisseur, alarme de recul ; rétroviseurs et caméra propres.",
                        "Cabine : siège, ceinture, vitres, commandes sans jeu, frein de parc, extincteur, issues de secours.",
                        "Godet ou accessoire : dents, goupilles et verrouillage de l'attache rapide.",
                        "Consulter le carnet de bord et y noter toute anomalie."
                    ),
                    pendant(
                        "Au démarrage, tester freins, direction et avertisseurs à vitesse lente.",
                        "Anomalie de sécurité : ne pas utiliser l'engin, le signaler et le consigner."
                    )
                )
            ),
            Fiche(
                id = "pelle-hydraulique",
                titre = "Pelle hydraulique",
                resume = "Terrain, bords de fouille, déplacements, levage et arrêt.",
                sections = listOf(
                    savoir(
                        "Fouilles et tranchées : quand et comment protéger",
                        "Avant de creuser : DT-DICT faite, réseaux repérés et piquetés ; conducteur titulaire de l'AIPR. À proximité d'un réseau, on dégage à la main ou selon les consignes de l'exploitant, jamais à la dent.",
                        "Tranchée profonde et étroite : à partir de 1,30 m de profondeur, si la largeur ne dépasse pas les deux tiers de la profondeur et si les parois sont verticales, la tranchée doit être blindée (boîtes, panneaux, étais) avant que quelqu'un y descende.",
                        "Tranchée large ou fouille en grande masse : on ne blinde pas toujours, on réalise des talus, c'est-à-dire des parois inclinées. Plus le sol est meuble, humide ou gelé, plus la pente est douce ; elle est fixée par l'étude de sol ou le chef de chantier.",
                        "Le gel ne permet jamais d'alléger la protection.",
                        "Si personne n'a à descendre dans la fouille, les bords dangereux restent quand même balisés et signalés.",
                        "Le blindage se pose au fur et à mesure du creusement. Les boîtes et panneaux se manipulent à la pelle seulement avec l'accessoire et l'élingage prévus ; personne entre le blindage et la paroi pendant la manœuvre."
                    ),
                    savoir(
                        "Autour de la fouille",
                        "Déblais à au moins 0,60 m du bord (davantage en sol meuble), en tas pas trop hauts.",
                        "Engins et camions éloignés du bord ; une butte ou un merlon retient les roues.",
                        "Passage au-dessus de la fouille par une passerelle avec garde-corps ; descente par une échelle qui dépasse d'un mètre.",
                        "Personne dans le rayon d'action de la pelle, ni sous le godet, ni entre la pelle et la paroi.",
                        "Ne pas travailler seul : un surveillant en surface, en contact visuel avec la pelle.",
                        "Après la pluie, un gel-dégel, une vibration ou un choc : on regarde de nouveau les parois avant de redescendre.",
                        "À la moindre fissure, chute de terre ou arrivée d'eau : on arrête et on sort tout le monde."
                    ),
                    savoir(
                        "Transporter et changer d'outil",
                        "Chargement sur porte-engins : sol plat, rampes en bon état, montée dans l'axe, guidage par un signaleur ; godet posé sur le plateau, engin calé et arrimé.",
                        "Attache rapide : verrouillage vérifié des deux côtés, goupille de sécurité en place, godet posé au sol pour le contrôle.",
                        "Brise-roche, grappin, pince : utilisation selon la notice, zone dégagée autour à cause des projections, jamais pour tirer ou faire levier.",
                        "Sur la route : respecter le gabarit, la signalisation et les règles de circulation ; se faire aider d'un convoi si besoin."
                    ),
                    avant(
                        "Reconnaître le terrain : portance, pente, talus, fouilles ; réseaux enterrés (DT-DICT) et lignes aériennes.",
                        "Baliser la zone d'évolution (rayon de rotation plus une marge) et interdire l'accès aux piétons.",
                        "Ne pas utiliser la pelle en levage sans les équipements prévus (anneau de levage, clapets de sécurité sur vérins, tableau de charges)."
                    ),
                    pendant(
                        "Dans une pente, circuler dans le sens de la plus grande pente, godet près du sol (environ 30 à 40 cm), jamais en travers.",
                        "Rester à bonne distance des bords de fouille ; utiliser des butées ou des merlons.",
                        "Charger les camions sans passer au-dessus de la cabine ; attendre le feu vert et que le chauffeur soit en sécurité.",
                        "Respecter les distances aux lignes aériennes : 3 m (moins de 50 kV) ou 5 m (50 kV et plus).",
                        "Ceinture de sécurité attachée en permanence.",
                        "Utiliser un guide, une caméra ou des aides à la vision : ne jamais manœuvrer à l'aveugle."
                    ),
                    apres(
                        "Poser le godet au sol, verrouiller les commandes hydrauliques (levier de sécurité), couper le moteur, retirer la clé.",
                        "Stationner sur sol plat, loin des fouilles et des talus.",
                        "Nettoyer vitres et marchepieds ; signaler les anomalies."
                    ),
                    interdits(
                        "Utiliser le godet comme nacelle ou lever des personnes.",
                        "Descendre de la cabine moteur tournant et godet levé.",
                        "Creuser en sapant le pied d'un talus ou sous l'engin.",
                        "Faire passer le godet au-dessus de personnes ou de cabines."
                    ),
                    urgence(
                        "Renversement : rester ceinturé, se caler, ne pas sauter, couper le moteur une fois immobile.",
                        "Contact avec une ligne électrique : rester dans la cabine, alerter et attendre la consignation. En cas d'incendie, sauter pieds joints loin de l'engin puis s'éloigner à petits pas."
                    ),
                    savoir(
                        "Si on trouve une anomalie",
                        "Ne pas démarrer l'engin : prévenir tout de suite le responsable et le noter sur le carnet ou la fiche de ronde.",
                        "Une fuite, un pneu abîmé, un flexible usé ou un avertisseur muet se réparent avant le poste, pas après.",
                        "On ne bricole pas les protections : elles se remplacent."
                    )
                ),
                reference = "CACES R 482 ; notice du constructeur."
            ),
            Fiche(
                id = "chargeuse",
                titre = "Chargeuse et chargeuse-pelleteuse",
                resume = "Godet bas, chargement équilibré, stabilisateurs.",
                sections = listOf(
                    avant(
                        "Faire le tour de l'engin avant de monter : angles morts, personnes, obstacles.",
                        "Vérifier l'équipement adapté (godet ou fourches) et le verrouillage de l'attache rapide."
                    ),
                    pendant(
                        "Se déplacer godet baissé (environ 30 à 40 cm du sol), bras de levage bas pour garder un centre de gravité bas.",
                        "Charger les camions de manière équilibrée, sans dépasser le gabarit, sans passer au-dessus de la cabine.",
                        "Dans les pentes, avec une charge : monter en marche avant, descendre en marche arrière, dans l'axe de la pente.",
                        "Chargeuse-pelleteuse : caler avec les stabilisateurs avant de travailler en pelle.",
                        "Respecter le diagramme de charges avec fourches ou accessoires."
                    ),
                    interdits(
                        "Transporter des passagers dans le godet ou sur les bras.",
                        "Travailler sous un front de stockage instable (tas trop hauts, surplombs).",
                        "Quitter l'engin godet levé."
                    ),
                    savoir(
                        "Près d'une fouille, d'un talus ou d'un tas",
                        "Garder une distance de sécurité avec le bord : sol portant, merlon ou butte de retenue, signaleur si besoin.",
                        "Ne pas attaquer un tas par le bas : on le prend de face, par couches, sans former de surplomb.",
                        "Godet bas et en pente, jamais en travers ; vitesse réduite en tournant."
                    ),
                    verifs(
                        "Pneus : état et pression ; attache rapide verrouillée.",
                        "Avertisseur de recul, gyrophare, rétroviseurs et caméra en état.",
                        "Ceinture et structure de protection de la cabine en bon état.",
                        "Niveaux, fuites, flexibles : rien ne coule sous l'engin."
                    ),
                    apres(
                        "Godet posé au sol, frein de parc serré, commandes verrouillées, moteur coupé, clé retirée.",
                        "Stationner hors des voies et loin des fouilles, sur sol plat.",
                        "Nettoyer vitres et marchepieds ; signaler toute anomalie."
                    ),
                    urgence(
                        "Renversement : rester ceinturé, se caler, ne pas sauter.",
                        "Contact avec une ligne électrique : rester dans la cabine, alerter, attendre la coupure."
                    )
                ),
                reference = "CACES R 482."
            ),
            Fiche(
                id = "tombereau-dumper",
                titre = "Tombereau et dumper",
                resume = "Pistes, chargement, benne et marche arrière.",
                sections = listOf(
                    avant(
                        "Faire la ronde : freins, frein de parc, benne et sa béquille de sécurité.",
                        "S'informer du plan de circulation : pistes, pentes, dos d'âne, signalisation."
                    ),
                    pendant(
                        "Charger sans dépasser la capacité ; répartir la charge pour ne pas déséquilibrer l'engin.",
                        "Adapter la vitesse à la piste, à la poussière, à l'humidité et à la visibilité.",
                        "Basculer sur sol plat et stable, loin des personnes et des lignes aériennes ; benne baissée avant de rouler.",
                        "Marche arrière : faire guider, utiliser la caméra et l'alarme de recul.",
                        "En descente, ne jamais rouler au point mort ; utiliser le frein moteur ou le ralentisseur."
                    ),
                    interdits(
                        "Rouler benne levée.",
                        "Transporter des passagers non prévus.",
                        "Basculer en pente ou en dévers.",
                        "Se placer sous une benne levée sans béquille de sécurité."
                    ),
                    savoir(
                        "Au bord d'une fouille ou d'un remblai",
                        "S'arrêter à distance du bord, butte de retenue obligatoire devant les roues, signaleur pour guider la marche arrière.",
                        "Basculer à l'arrêt, sur sol plan, jamais en dévers, ni sous une ligne électrique.",
                        "Personne derrière ni à côté de la benne pendant le déversement.",
                        "Benne baissée avant de repartir ; benne vide et propre au départ."
                    ),
                    verifs(
                        "Freins, frein de parc, direction.",
                        "Béquille de sécurité de la benne et verrouillage.",
                        "Arceau de sécurité, ceinture, alarme de recul, rétroviseurs."
                    ),
                    apres(
                        "Benne baissée, frein de parc serré, moteur coupé, clé retirée.",
                        "Stationner hors des pistes, loin des bords de fouille.",
                        "Nettoyer la cabine et signaler les anomalies."
                    ),
                    urgence(
                        "Renversement : rester ceinturé, ne pas sauter, couper le moteur.",
                        "Benne bloquée levée : ne pas passer dessous ; balisage et appel du responsable."
                    )
                ),
                reference = "CACES R 482."
            ),
            Fiche(
                id = "compacteur",
                titre = "Compacteurs et rouleaux",
                resume = "Vibration, bords, visibilité et exposition aux vibrations.",
                sections = listOf(
                    avant(
                        "Vérifier freins, arrosage, ceinture et structures de protection (cabine, arceau).",
                        "Évaluer le sol : stabilité des bords, remblais, talus, tranchées ; repérer les réseaux enterrés.",
                        "Prévenir les personnes aux alentours ; protections auditives si exposé au bruit."
                    ),
                    pendant(
                        "Vitesse régulière, démarrages et arrêts progressifs.",
                        "Couper la vibration à l'arrêt, au démarrage et près de bâtiments, réseaux ou ouvrages sensibles.",
                        "Garder une marge par rapport aux bords et talus ; éviter les pentes trop fortes.",
                        "Marche arrière : visibilité dégagée, aides à la manœuvre, personne dans la trajectoire.",
                        "Limiter la durée d'exposition aux vibrations ; siège suspendu bien réglé."
                    ),
                    interdits(
                        "Compacter au bord d'une zone instable.",
                        "Monter ou descendre en marche.",
                        "Travailler avec la vibration près de personnes à pied."
                    ),
                    savoir(
                        "Compactage près des tranchées et des ouvrages",
                        "Tranchée non blindée : aucune personne au fond pendant le compactage, aucun engin au bord sans étude.",
                        "Remblai en couches : l'épaisseur de chaque couche dépend de l'engin et de la notice ; on compacte couche par couche.",
                        "Murs et réseaux enterrés : couper la vibration ou passer au compacteur léger ou à la plaque.",
                        "Dans une pente : dans l'axe de la pente, jamais en travers."
                    ),
                    verifs(
                        "Freins, direction, arrosage.",
                        "Ceinture et arceau ou cabine en état.",
                        "Avertisseur de recul, rétroviseurs, signalisation lumineuse."
                    ),
                    apres(
                        "Rouleau posé à plat, frein de parc serré, vibration coupée, moteur coupé, clé retirée.",
                        "Stationner hors des pentes et des bords."
                    ),
                    urgence(
                        "Renversement : rester ceinturé, ne pas sauter.",
                        "Bord qui s'effondre : reculer lentement dans l'axe, alerter."
                    )
                ),
                reference = "CACES R 482."
            ),
            Fiche(
                id = "chariot-telescopique",
                titre = "Chariot élévateur et télescopique",
                resume = "Charge, fourches, stabilité et travail en hauteur.",
                sections = listOf(
                    avant(
                        "Conducteur formé et autorisé (CACES R 489 pour chariots à mât, R 482 pour télescopiques de chantier, selon le modèle).",
                        "Connaître la capacité selon la portée et l'accessoire (abaque dans la cabine) ; contrôler fourches, tablier et chaînes.",
                        "Vérifier la stabilité du sol : dévers, creux, sol meuble, pente maximale admissible."
                    ),
                    pendant(
                        "Se déplacer fourches basses (15 à 20 cm du sol), mât légèrement incliné vers l'arrière, avec une bonne visibilité. Si la charge masque la vue, rouler en marche arrière.",
                        "Charge centrée, calée, palette en bon état ; ne pas dépasser la charge nominale au centre de charge.",
                        "Lever ou déposer à l'arrêt, frein serré, face à l'emplacement.",
                        "Vitesse adaptée, avertisseur aux intersections, priorité aux piétons.",
                        "Télescopique : respecter l'abaque, ne pas sortir la flèche chargée en pente, mettre à niveau ou caler selon le modèle.",
                        "Travail en hauteur : uniquement avec une cage ou un panier homologué, fixé sur le tablier, portes verrouillées, harnais porté, opérateurs formés."
                    ),
                    interdits(
                        "Lever une personne sur les fourches ou sur une palette.",
                        "Transporter un passager.",
                        "Tourner en pente avec une charge ou dépasser la capacité.",
                        "Laisser une charge levée sans surveillance."
                    ),
                    verifs(
                        "Freins, direction, avertisseur, feux.",
                        "Mât, chaînes et vérins : fuites et usure.",
                        "Fourches : état, écartement, verrouillage de la plaque de charge.",
                        "Ceinture, retenue du conducteur, plaque de capacité lisible."
                    ),
                    apres(
                        "Fourches posées au sol, mât incliné en avant, frein de parc serré, moteur coupé, clé retirée.",
                        "Recharge : batterie dans un local ventilé sans flamme ni cigarette, avec gants et lunettes ; carburant moteur arrêté, sans flamme."
                    ),
                    urgence(
                        "Renversement : rester ceinturé, se caler, ne pas sauter.",
                        "Charge qui se déplace ou chute : s'arrêter, baliser, ne laisser personne dessous."
                    )
                ),
                reference = "CACES R 489 / R 482 ; notice du constructeur."
            ),
            Fiche(
                id = "circulation-chantier",
                titre = "Circulation et angles morts",
                resume = "Séparer les flux piétons et engins, ne pas manœuvrer à l'aveugle.",
                sections = listOf(
                    savoir(
                        "Le principe",
                        "Séparer les voies engins et les cheminements piétons ; sens de circulation, vitesses limitées et panneaux visibles.",
                        "Les angles morts causent de nombreux accidents graves. Règle d'or : si je ne vous vois pas, je ne bouge pas."
                    ),
                    pendant(
                        "Piétons : gilet haute visibilité, contact visuel avec le conducteur avant de passer à proximité.",
                        "Conducteurs : avertisseur, feux, gyrophare, caméras de recul, détection de présence.",
                        "Marche arrière : se faire guider par un signaleur placé en sécurité, hors de la trajectoire.",
                        "Pistes : sol compacté, arrosage contre la poussière, drainage pour éviter les ornières.",
                        "Stationnement : hors zone de travail, frein serré, godet posé au sol."
                    ),
                    interdits(
                        "Se tenir à l'arrière d'un engin sans être vu.",
                        "Utiliser son téléphone en conduisant.",
                        "Dépasser les vitesses fixées sur le chantier.",
                        "Circuler sans ceinture."
                    )
                )
            )
        )
    )
}

/** Électricité */
object ContentElec {
    val categorie = Categorie(
        id = "elec",
        nom = "Habilitation électrique",
        description = "Titres B0/H0, consignation, chantier, réseaux",
        emoji = "⚡",
        couleur = 0xFFF9A825,
        fiches = listOf(
            Fiche(
                id = "habilitation-titres",
                titre = "Habilitation électrique : comprendre les titres",
                resume = "Ce que signifient les lettres et les chiffres (NF C 18-510).",
                sections = listOf(
                    savoir(
                        "Pourquoi une habilitation",
                        "C'est la reconnaissance par l'employeur de la capacité d'une personne à accomplir en sécurité des tâches précises vis-à-vis du risque électrique.",
                        "Elle est écrite, signée par l'employeur et acceptée par le salarié (titre d'habilitation), et suppose une formation et une aptitude médicale.",
                        "Un recyclage est recommandé tous les 3 ans, ou plus tôt en cas de changement de tâches ou d'installations.",
                        "Le symbole se lit ainsi : première lettre = domaine de tension (B pour basse tension, H pour haute tension), chiffre = nature de l'opération, lettres suivantes = type d'opération."
                    ),
                    savoir(
                        "Les principaux indices (basse tension)",
                        "B0 / H0 / H0V : non-électricien, travaux d'ordre non électrique ; V = en voisinage d'installations sous tension.",
                        "B1 / B1V : exécutant électricien, travaille hors tension sous les ordres.",
                        "B2 / B2V : chargé de travaux, organise et dirige les opérations.",
                        "BR : chargé d'intervention générale (dépannage, raccordement, remplacement).",
                        "BC : chargé de consignation.",
                        "BE (essai, mesure, vérification, manœuvre) : opérations spécifiques.",
                        "BS : intervention élémentaire (remplacer un fusible, une lampe, faire un raccordement simple).",
                        "Les habilitations H1, H2, HC, etc. suivent la même logique en haute tension."
                    ),
                    interdits(
                        "Intervenir sans titre d'habilitation adapté ou en dehors du périmètre prévu.",
                        "Utiliser l'habilitation délivrée par un autre employeur.",
                        "Continuer à intervenir si la formation ou l'aptitude médicale n'est plus valable."
                    ),
                    verifs(
                        "Plan de circulation affiché, connu de tous, avec les voies engins et les cheminements piétons.",
                        "Signalisation visible : sens, vitesses, interdits, passages piétons.",
                        "Feux, avertisseur, gyrophare et alarme de recul testés.",
                        "Zone de manœuvre dégagée, balisée et éclairée si besoin."
                    ),
                    urgence(
                        "Personne happée ou écrasée : arrêter l'engin, couper le moteur, ne pas déplacer l'engin, alerter les secours.",
                        "Engin renversé ou en panne sur la voie : baliser et signaler immédiatement."
                    )
                ),
                reference = "NF C 18-510 ; Code du travail, art. R4544-9 et suivants."
            ),
            Fiche(
                id = "non-electricien-b0",
                titre = "Non-électricien : B0 / H0 / H0V",
                resume = "Rester hors zone et suivre les consignes du chargé de travaux.",
                sections = listOf(
                    avant(
                        "Connaître les limites de la zone : à titre indicatif, voisinage à environ 0,30 m en basse tension et 3 m en haute tension (HTA) ; se renseigner auprès du chargé de travaux.",
                        "Connaître le nom du chargé de travaux et la zone délimitée, matérialisée par un balisage.",
                        "Repérer les installations sous tension, lignes aériennes et canalisations enterrées. Tout câble inconnu est considéré sous tension."
                    ),
                    pendant(
                        "Respecter strictement le balisage et ne jamais franchir la limite de la zone.",
                        "Utiliser un matériel électrique en bon état (rallonges, coffrets, outils de classe II).",
                        "Prévenir le chargé de travaux de toute anomalie : câble écorché, fil nu, odeur de brûlé.",
                        "Maintenir échelles, outils longs et éléments métalliques hors de la zone de voisinage.",
                        "Ne jamais réparer ni raccorder : ce n'est pas autorisé sans habilitation électrique."
                    ),
                    interdits(
                        "Entrer dans une zone délimitée sans y être autorisé.",
                        "Toucher un conducteur nu ou un câble endommagé, même supposé hors tension.",
                        "Utiliser un outil dont l'isolation est endommagée."
                    )
                ),
                reference = "NF C 18-510."
            ),
            Fiche(
                id = "consignation",
                titre = "Consignation : les 5 étapes",
                resume = "Séparer, condamner, identifier, vérifier l'absence de tension, mettre à la terre.",
                sections = listOf(
                    savoir(
                        "Les étapes dans l'ordre",
                        "1. Séparer : isoler la partie d'installation de toutes les sources d'énergie.",
                        "2. Condamner : empêcher toute remise sous tension (cadenas, verrouillage, étiquette).",
                        "3. Identifier : s'assurer qu'on intervient bien sur l'ouvrage concerné.",
                        "4. Vérifier l'absence de tension (VAT) : avec un appareil adapté, testé avant et après sur une source connue, sur tous les conducteurs.",
                        "5. Mettre à la terre et en court-circuit si un risque de tension de retour existe (obligatoire en haute tension, selon l'évaluation en basse tension)."
                    ),
                    pendant(
                        "La consignation est faite par du personnel habilité (BC, HC) ; il remet une attestation de consignation au chargé de travaux.",
                        "Aucune intervention ne commence sans l'attestation reçue.",
                        "À la fin des travaux : tout le monde a quitté l'ouvrage, outils retirés, avis de fin de travaux ; seul le chargé de consignation déconsigne."
                    ),
                    interdits(
                        "Se fier à un interrupteur sur « arrêt » sans vérifier l'absence de tension.",
                        "Retirer le cadenas ou l'étiquette d'un autre intervenant.",
                        "Remettre sous tension avant le retour de toutes les attestations."
                    )
                ),
                reference = "NF C 18-510."
            ),
            Fiche(
                id = "elec-chantier",
                titre = "Électricité de chantier",
                resume = "Coffrets, câbles, différentiels et très basse tension.",
                sections = listOf(
                    verifs(
                        "Coffrets de chantier conformes, fermés à clé, fixés et protégés des chocs et de l'eau.",
                        "Prises protégées par un différentiel 30 mA ; tester le bouton de test régulièrement.",
                        "Câbles : gaine intacte, sans réparation de fortune ; câbles adaptés à l'extérieur (type caoutchouc).",
                        "Prises et fiches étanches ; pas de multiprises domestiques sur chantier."
                    ),
                    pendant(
                        "Câbles hors des zones de passage ou protégés (passe-câbles, aériens), jamais dans l'eau ni sur des arêtes vives.",
                        "Utiliser la très basse tension de sécurité (12 ou 24 V) dans les endroits mouillés ou exigus (cuves, gaines).",
                        "Utiliser de préférence des outils de classe II (double isolation) ; dérouler entièrement les enrouleurs en forte puissance.",
                        "Respecter les calibres des disjoncteurs ; ne pas surcharger.",
                        "Signaler et mettre hors service tout matériel défectueux."
                    ),
                    interdits(
                        "Réparer un appareil sous tension ou sans habilitation.",
                        "Débrancher en tirant sur le câble.",
                        "Utiliser un câble endommagé ou le réparer avec du ruban adhésif.",
                        "Neutraliser un différentiel."
                    )
                ),
                reference = "NF C 15-100 ; NF C 18-510 ; Code du travail."
            ),
            Fiche(
                id = "proximite-reseaux",
                titre = "Travaux près des lignes et des réseaux",
                resume = "DT-DICT, AIPR, sondages et distances de sécurité.",
                sections = listOf(
                    avant(
                        "Avant les travaux : DT par le maître d'ouvrage et DICT par l'exécutant, via le guichet unique des réseaux.",
                        "Disposer des récépissés et du marquage-piquetage des réseaux ; repérer les réseaux sensibles.",
                        "AIPR (autorisation d'intervention à proximité des réseaux) requise pour les conducteurs d'engins, encadrants et concepteurs.",
                        "Lignes aériennes : prendre contact avec l'exploitant ; respecter au moins 3 m (moins de 50 kV) ou 5 m (50 kV et plus), ou la distance plus grande imposée."
                    ),
                    pendant(
                        "Dans la zone d'incertitude : sondages préalables, puis terrassement manuel ou aspiration, sans godet à dents.",
                        "Un réseau mis à jour doit être protégé et soutenu ; ne jamais s'y accrocher ni le forcer.",
                        "Fuite de gaz : arrêter, évacuer, appeler le numéro d'urgence gaz (0 800 47 33 33) ou le 18 ou le 112."
                    ),
                    urgence(
                        "Réseau touché : arrêter immédiatement, ne pas reboucher, ne pas tirer sur le câble, éloigner les personnes, prévenir l'exploitant et les secours."
                    ),
                    savoir(
                        "Avant de creuser",
                        "DT et DICT faites avant le chantier ; plans lus et réseaux repérés sur le terrain.",
                        "Piquetage ou marquage des réseaux visible ; conducteur d'engin titulaire de l'AIPR.",
                        "À proximité d'un réseau : dégager à la main ou selon les consignes de l'exploitant.",
                        "Réseau endommagé : arrêter, ne rien toucher, alerter l'exploitant et les secours, écarter tout le monde."
                    )
                ),
                reference = "Code de l'environnement (réforme DT-DICT) ; Code du travail, art. R4534-107 et suivants."
            ),
            Fiche(
                id = "accident-electrique",
                titre = "Accident d'origine électrique",
                resume = "Les bons réflexes avant de toucher la victime.",
                sections = listOf(
                    urgence(
                        "Ne jamais toucher la victime avant d'avoir coupé le courant : on risque de s'électriser à son tour.",
                        "Couper l'alimentation (disjoncteur, arrêt d'urgence). Si c'est impossible en basse tension, écarter la victime avec un objet isolant et sec.",
                        "Haute tension ou ligne tombée : ne pas approcher, s'éloigner à petits pas, alerter les secours.",
                        "Alerter : 15, 18 ou 112 en donnant l'adresse précise et la nature de l'accident.",
                        "Victime inconsciente qui respire : position latérale de sécurité. Elle ne respire pas : massage cardiaque et défibrillateur.",
                        "Brûlures : arroser à l'eau pendant au moins 10 minutes, ne pas retirer les vêtements collés.",
                        "Toute personne ayant reçu une décharge, même sans symptôme, doit être examinée par un médecin."
                    ),
                    savoir(
                        "Premiers gestes",
                        "Ne jamais toucher la victime tant que le courant n'est pas coupé.",
                        "Couper le courant ou, si c'est impossible, écarter la victime avec un objet sec et non conducteur, en basse tension seulement.",
                        "Haute tension : rester à distance, appeler les secours et attendre la coupure par le gestionnaire.",
                        "Alerter : 15, 18 ou 112 ; pratiquer les gestes de secours.",
                        "Toute personne électrisée voit un médecin, même si elle paraît bien."
                    )
                )
            )
        )
    )
}
