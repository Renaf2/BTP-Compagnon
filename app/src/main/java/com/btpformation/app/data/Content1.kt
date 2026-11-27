package com.btpformation.app.data

/** Levage & élingage */
object ContentLevage {
    val categorie = Categorie(
        id = "levage",
        nom = "Levage & élingage",
        description = "Élingage, grues, ponts roulants, nacelles",
        emoji = "🏗️",
        couleur = 0xFFEF6C00,
        fiches = listOf(
            Fiche(
                id = "elingage-bases",
                titre = "Élingage : les fondamentaux",
                resume = "Préparer, accrocher et lever une charge en sécurité.",
                sections = listOf(
                    avant(
                        "Connaître la masse de la charge (plaque, bordereau, plan) : ne jamais l'estimer au jugé.",
                        "Repérer le centre de gravité et les points d'accroche prévus par le fabricant (anneaux, boucles, œillets).",
                        "Choisir un accessoire dont la CMU (charge maximale d'utilisation) marquée est supérieure à la charge, selon le mode d'élingage.",
                        "Dégager et baliser la zone de manœuvre, le chemin de transport et la zone de dépose.",
                        "S'accorder avec le grutier ou le conducteur sur les signaux (gestes ou radio) avant le premier levage."
                    ),
                    pendant(
                        "Raccorder l'élingue à un crochet à linguet de sécurité, linguet fermé.",
                        "Tendre progressivement les brins puis soulever la charge de quelques centimètres : contrôler l'équilibre, l'assiette et le serrage.",
                        "Garder les mains et les pieds loin des points de pincement et se placer hors de la trajectoire de la charge.",
                        "Guider avec une corde de guidage ou une gaffe, jamais à la main sous la charge.",
                        "Protéger les élingues des arêtes vives (cornières, manchons de protection).",
                        "Limiter l'angle au sommet entre les brins : au-delà de 90° la capacité diminue fortement ; ne jamais dépasser 120°."
                    ),
                    apres(
                        "Décrocher uniquement quand la charge est posée, stable et calée, brins détendus.",
                        "Ranger les accessoires sur un râtelier, au sec, à l'abri des intempéries.",
                        "Mettre de côté et signaler tout accessoire douteux."
                    ),
                    interdits(
                        "Passer ou stationner sous une charge suspendue.",
                        "Faire un nœud dans une élingue ou la rallonger avec des moyens de fortune.",
                        "Dégager une élingue coincée sous la charge en la tirant avec l'engin.",
                        "Laisser une charge suspendue sans surveillance.",
                        "Lever une charge coincée, collée ou non libre de ses mouvements."
                    )
                ),
                reference = "Code du travail (équipements de travail servant au levage) ; arrêté du 1er mars 2004 ; recommandations CNAM."
            ),
            Fiche(
                id = "accessoires-levage",
                titre = "Accessoires de levage : choisir et contrôler",
                resume = "Élingues câble, chaîne, sangles, manilles, crochets : ce qu'il faut vérifier avant chaque emploi.",
                sections = listOf(
                    verifs(
                        "Élingue câble : fils cassés, torons écrasés, coques, nœuds, corrosion, brûlures. Au moindre doute, réforme.",
                        "Élingue chaîne : maillons allongés, tordus, entaillés ou usés ; soudures fissurées. Réforme.",
                        "Sangle ou élingue ronde textile : coupures, abrasion, brûlures, produits chimiques, fils tirés ; étiquette lisible.",
                        "Crochet : ouverture déformée, fissures, linguet de sécurité qui se ferme seul.",
                        "Manille, anneau : axe d'origine bien serré, aucune déformation.",
                        "Marquage lisible : CMU, identification. Sans marquage, on n'utilise pas."
                    ),
                    savoir(
                        "Bien choisir",
                        "Les CMU varient selon le mode d'élingage (en direct, en panier, en étranglement) : se référer au tableau ou à l'étiquette.",
                        "Avec plusieurs brins, la capacité dépend de l'angle ; sur une charge rigide à 4 brins, on considère en pratique que 2 brins seulement portent.",
                        "Les sangles textiles sont adaptées aux surfaces fragiles ou peintes, mais jamais en contact direct avec des arêtes vives sans protection.",
                        "Une vérification générale périodique (en principe tous les 12 mois) par une personne compétente est consignée au registre de sécurité."
                    ),
                    interdits(
                        "Utiliser un accessoire non marqué ou au-delà de sa CMU.",
                        "Réparer soi-même une élingue (soudure, épissure, nœud).",
                        "Exposer une sangle textile à la chaleur, aux étincelles de meulage ou à des produits agressifs."
                    ),
                    apres(
                        "Stocker les accessoires propres, suspendus, au sec, hors du sol.",
                        "Retirer du service et signaler tout accessoire réformé pour qu'il ne soit pas réutilisé."
                    )
                ),
                reference = "Arrêté du 1er mars 2004 ; notices et marquage du fabricant."
            ),
            Fiche(
                id = "guidage-signaux",
                titre = "Guidage de charge et signaux",
                resume = "Un seul guide, des ordres clairs, une position sûre.",
                sections = listOf(
                    avant(
                        "Désigner un seul guide (chef de manœuvre ou élingueur) qui donne les ordres.",
                        "Vérifier la visibilité entre le guide et l'opérateur ; sinon utiliser une radio ou un signaleur relais.",
                        "Convenir du vocabulaire et des signaux gestuels normalisés avant de commencer."
                    ),
                    pendant(
                        "Un seul interlocuteur pour l'opérateur. Un signal d'arrêt est obéi quel que soit celui qui le donne.",
                        "Ordres courts, un mouvement à la fois ; annoncer chaque montée, descente ou rotation.",
                        "Se placer en vue de l'opérateur, hors trajectoire, jamais entre la charge et un obstacle fixe.",
                        "À la dépose : accompagner avec une corde de guidage, caler avant de décrocher."
                    ),
                    interdits(
                        "Plusieurs personnes qui donnent des ordres en même temps.",
                        "Rester dans un angle mort de l'opérateur.",
                        "Faire passer la charge au-dessus de personnes ou d'un poste de travail occupé."
                    )
                )
            ),
            Fiche(
                id = "grue-a-tour",
                titre = "Grue à tour",
                resume = "Contrôles, limites d'utilisation, vent et fin de poste.",
                sections = listOf(
                    avant(
                        "Conducteur autorisé par l'employeur (formation, aptitude médicale, CACES R 487 recommandé).",
                        "Consulter le carnet de bord et les derniers rapports de vérification (mise en service, périodiques).",
                        "Contrôler limiteurs de charge et de moment, fins de course, avertisseur, anémomètre, éclairage.",
                        "Connaître les zones de survol interdites et le dispositif anticollision avec les autres grues.",
                        "Connaître la vitesse de vent limite fixée par le constructeur."
                    ),
                    pendant(
                        "Lever à l'aplomb de la charge, sans traînage ni arrachement ; mouvements progressifs, sans à-coups.",
                        "Respecter la charge admissible pour la portée (abaque de charges).",
                        "Ne jamais survoler de personnes, la voie publique ou des zones non protégées.",
                        "Anomalie, bruit ou comportement anormal : arrêt immédiat et signalement.",
                        "Arrêter les manœuvres quand le vent atteint la limite et mettre la flèche en girouette selon la notice."
                    ),
                    apres(
                        "Crochet remonté, chariot ramené selon la notice, flèche en girouette, alimentation coupée.",
                        "Noter les défauts au carnet de bord et prévenir la maintenance."
                    ),
                    interdits(
                        "Tirer en biais, arracher ou traîner une charge.",
                        "Neutraliser un limiteur ou un fin de course.",
                        "Lever sans visibilité suffisante et sans guidage."
                    ),
                    savoir(
                        "Qui guide, et comment",
                        "Une seule personne guide le conducteur : désignée, formée, vue de lui.",
                        "Le signaleur se place en sécurité, hors de la trajectoire de l'engin et de la charge.",
                        "Gestes ou radio convenus avant le début du travail, connus des deux.",
                        "Si le conducteur perd le signaleur de vue : arrêt immédiat."
                    ),
                    verifs(
                        "Gilet haute visibilité propre et visible.",
                        "Radio testée avant de commencer, canal réservé à l'opération."
                    )
                ),
                reference = "CACES R 487 ; notice du constructeur ; arrêté du 1er mars 2004."
            ),
            Fiche(
                id = "grue-mobile-auxiliaire",
                titre = "Grue mobile et grue auxiliaire de chargement",
                resume = "Sol, stabilisateurs, abaque et lignes électriques.",
                sections = listOf(
                    avant(
                        "Contrôler la portance du sol : réseaux enterrés, fouilles, talus, remblais. Utiliser des plaques de répartition.",
                        "Déployer entièrement les stabilisateurs selon la notice, caler et mettre à niveau.",
                        "Lignes électriques aériennes : respecter au moins 3 m (moins de 50 kV) ou 5 m (50 kV et plus), ou la distance imposée par l'exploitant. Faire consigner si nécessaire.",
                        "Consulter l'abaque de charges de la configuration réelle (portée, flèche, stabilisateurs)."
                    ),
                    pendant(
                        "Ne lever que dans les configurations autorisées par l'abaque.",
                        "Surveiller le vent et l'état du sol (pluie, remblai).",
                        "Interdire l'accès à la zone de rotation et au contrepoids.",
                        "Grue de camion : manœuvrer depuis un poste de commande avec vue sur la charge."
                    ),
                    interdits(
                        "Déplacer l'engin avec une charge suspendue (sauf si le constructeur le prévoit).",
                        "Dépasser la capacité en forçant : la charge admissible dépend de la portée.",
                        "Manœuvrer près d'une ligne électrique sans consigne."
                    ),
                    urgence(
                        "Contact avec une ligne : rester à bord, alerter, ne laisser personne approcher. Si incendie : sauter pieds joints loin de l'engin sans toucher l'engin et le sol en même temps, puis s'éloigner à petits pas."
                    )
                ),
                reference = "CACES R 483 (grues mobiles) et R 490 (grues de chargement) ; Code du travail, art. R4534-107 et suivants (lignes électriques)."
            ),
            Fiche(
                id = "pont-roulant-palan",
                titre = "Pont roulant et palan",
                resume = "Contrôles, déplacements et commande depuis le sol.",
                sections = listOf(
                    avant(
                        "Vérifier freins, fins de course, arrêt d'urgence, état du câble ou de la chaîne et du crochet.",
                        "Vérifier avertisseur sonore et lumineux, et zone de passage dégagée.",
                        "Utilisation réservée aux personnes formées et autorisées (CACES R 484 recommandé)."
                    ),
                    pendant(
                        "Transporter la charge au plus bas pour dégager les obstacles ; déplacements lents, sans balancement.",
                        "Commande depuis le sol : rester à distance, avoir la charge en vue, hors de sa trajectoire.",
                        "Crochet à vide remonté lorsque l'appareil n'est pas utilisé."
                    ),
                    interdits(
                        "Tirer en biais ou arracher une charge.",
                        "Dépasser la CMU marquée sur l'appareil.",
                        "Utiliser la chaîne ou le câble de levage comme élingue en l'enroulant autour de la charge.",
                        "Faire un nœud dans la chaîne ou le câble."
                    )
                )
            ),
            Fiche(
                id = "pemp-nacelle",
                titre = "Nacelle élévatrice (PEMP)",
                resume = "Sol, vent, harnais, garde-corps et secours.",
                sections = listOf(
                    avant(
                        "Conducteur formé et autorisé (CACES R 486 recommandé ; catégories 1A, 1B, 3A, 3B).",
                        "Vérification quotidienne : pneus, fuites, commandes au sol et en plateforme, arrêt d'urgence, descente de secours, alarmes.",
                        "Contrôler le sol : portance, pente admissible, trous, tampons, trappes.",
                        "Connaître la charge utile, le nombre de personnes autorisées et le vent maximal (en général environ 12,5 m/s, soit 45 km/h, selon la notice).",
                        "Prévoir le plan de secours avant l'élévation."
                    ),
                    pendant(
                        "Porter le harnais avec une longe courte attachée au point d'ancrage de la plateforme (obligatoire sur nacelles à flèche).",
                        "Garde-corps toujours fermé, pieds sur le plancher : ne jamais monter sur le garde-corps.",
                        "Baliser la zone au sol ; respecter les distances aux lignes électriques et obstacles aériens.",
                        "Ne translater plateforme levée que si la catégorie de la machine le permet."
                    ),
                    interdits(
                        "Utiliser la nacelle comme grue ou ascenseur de matériaux au-delà de la charge nominale.",
                        "Ajouter panneaux ou surfaces qui augmentent la prise au vent.",
                        "Quitter la plateforme en hauteur autrement que par la descente ou les secours."
                    ),
                    urgence(
                        "Si la nacelle ne répond plus : commande de secours depuis le sol par une personne formée, selon le plan de sauvetage prévu."
                    ),
                    verifs(
                        "Crochet : linguet en bon état, pas d'ouverture ni d'usure excessive.",
                        "Câble ou chaîne : fils cassés, écrasement, corrosion, maillons déformés.",
                        "Fins de course et arrêt d'urgence testés à vide.",
                        "Vérification périodique à jour (registre ou rapport disponible)."
                    ),
                    apres(
                        "Crochet remonté hors de portée, aucune charge laissée suspendue.",
                        "Commande rangée, alimentation coupée."
                    ),
                    urgence(
                        "Charge bloquée ou panne : arrêt d'urgence, balisage, ne passer sous aucune charge, appeler le responsable."
                    )
                ),
                reference = "CACES R 486 ; notice du constructeur."
            )
        )
    )
}

/** Travail en hauteur, échafaudages, étaiement */
object ContentHauteur {
    val categorie = Categorie(
        id = "hauteur",
        nom = "Hauteur, échafaudage & étaiement",
        description = "Échafaudages, tour d'étaiement, échelles, antichute",
        emoji = "🪜",
        couleur = 0xFF1565C0,
        fiches = listOf(
            Fiche(
                id = "echafaudage-montage",
                titre = "Échafaudage de pied : montage et démontage",
                resume = "Qui monte, avec quels documents, dans quel ordre.",
                sections = listOf(
                    avant(
                        "Monter et démonter uniquement avec une formation spécifique et l'autorisation de l'employeur, sous la direction d'une personne compétente.",
                        "Disposer de la notice du fabricant et d'un plan de montage, d'utilisation et de démontage adapté à la configuration réelle.",
                        "Contrôler le sol : portance, planéité, absence de réseaux ou de fouilles ; prévoir semelles de répartition et vérins de réglage.",
                        "Interdire l'accès à la zone de montage aux personnes étrangères au chantier.",
                        "Repérer les lignes électriques aériennes et appliquer les consignes avant de commencer."
                    ),
                    pendant(
                        "Respecter l'ordre de la notice : embases et vérins, montants, lisses, planchers, diagonales, ancrages.",
                        "Utiliser une protection contre les chutes pendant le montage (garde-corps montés par l'avant, longe antichute selon la notice).",
                        "Ancrer aux emplacements et à la fréquence prévus par la notice et le plan, et vérifier les ancrages.",
                        "Poser les diagonales (contreventement) en plan et en élévation.",
                        "Prévoir un accès sécurisé : escalier ou échelle intérieure avec trappe, jamais par l'extérieur.",
                        "Passer les éléments de main en main ou avec une corde et une poulie, sans les lancer.",
                        "Planchers complets, jointifs et verrouillés ; garde-corps à environ 1 m avec lisse intermédiaire et sous-lisse ; plinthes.",
                        "Signaler « échafaudage en cours de montage / démontage, accès interdit » tant qu'il n'est pas réceptionné."
                    ),
                    verifs(
                        "Réception avant mise en service par une personne compétente, matérialisée par un document ou une pancarte.",
                        "Contrôler verticalité, calage, ancrages, planchers, garde-corps, accès."
                    ),
                    interdits(
                        "Mélanger des éléments de systèmes différents ou utiliser un élément manquant ou déformé.",
                        "Utiliser un échafaudage non réceptionné.",
                        "Démonter des ancrages avant d'avoir démonté les niveaux supérieurs."
                    )
                ),
                reference = "Code du travail, art. R4323-69 et suivants ; recommandation CNAM R 408 ; notice du fabricant ; NF EN 12810 / 12811."
            ),
            Fiche(
                id = "echafaudage-utilisation",
                titre = "Échafaudage de pied : utilisation",
                resume = "Contrôles quotidiens, charges, accès et intempéries.",
                sections = listOf(
                    verifs(
                        "Chaque jour avant de monter : stabilité, calage, ancrages en place, garde-corps et plinthes complets, planchers sans jeu ni trappe ouverte.",
                        "Après intempéries (vent fort, pluie, gel) ou toute modification : nouvelle vérification.",
                        "Vérification périodique tous les 3 mois par une personne compétente, consignée."
                    ),
                    pendant(
                        "Respecter la classe de charge (kg/m²) : répartir les charges, ne pas stocker en excès.",
                        "Garder les planchers propres, dégagés et antidérapants (gel, boue, neige).",
                        "Monter et descendre par l'accès prévu, avec trois points d'appui ; refermer les trappes derrière soi.",
                        "Arrêter le travail et évacuer en cas de vent fort selon la notice. Filets et bâches augmentent la prise au vent.",
                        "Protéger le public : filets, auvent ou sas si on circule sous l'échafaudage."
                    ),
                    interdits(
                        "Retirer un garde-corps, une diagonale ou un ancrage sans autorisation.",
                        "Sauter sur les planchers ou y jeter des charges.",
                        "Grimper par l'extérieur ou les montants.",
                        "Utiliser l'échafaudage comme support de levage non prévu (poulie, treuil) sans validation du fabricant.",
                        "Surélever le poste de travail avec un escabeau, un tréteau ou des cales."
                    )
                ),
                reference = "Code du travail ; notice du fabricant ; recommandation CNAM R 408."
            ),
            Fiche(
                id = "echafaudage-roulant",
                titre = "Échafaudage roulant",
                resume = "Montage, stabilité, déplacement et hauteurs limites.",
                sections = listOf(
                    avant(
                        "Montage par une personne formée, conforme à la notice (NF EN 1004) ; tous les éléments doivent être du même système.",
                        "Sol plan, stable et résistant, sans trou ni pente ; sinon plaques, calage ou autre moyen.",
                        "Vérifier que les roues sont freinées et que les stabilisateurs requis sont montés."
                    ),
                    pendant(
                        "Freins bloqués et stabilisateurs déployés avant de monter.",
                        "Respecter la hauteur de plancher maximale de la notice (en général jusqu'à 12 m en intérieur et 8 m en extérieur selon NF EN 1004).",
                        "Monter par l'intérieur, avec l'échelle ou l'escalier intégré ; garde-corps complets et plinthes sur le plancher de travail.",
                        "Déplacer à vide, à la main, lentement et sur sol libre. Aucune personne ni matériel sur la plateforme.",
                        "Limiter les efforts horizontaux et la prise au vent."
                    ),
                    interdits(
                        "Se déplacer avec des personnes ou du matériel sur la plateforme.",
                        "Ajouter une échelle, un escabeau ou un rehaussement sur le plancher.",
                        "Utiliser par vent fort ou près de bords de fouille ou de trémies non protégées.",
                        "Sauter de l'échafaudage."
                    )
                ),
                reference = "NF EN 1004 ; notice du fabricant."
            ),
            Fiche(
                id = "tour-etaiement",
                titre = "Tour d'étaiement",
                resume = "Reprise de charges lourdes : implantation, montage, mise en charge et décintrement.",
                sections = listOf(
                    savoir(
                        "À quoi sert une tour d'étaiement",
                        "Elle reprend des charges verticales importantes (planchers, poutres, ouvrages d'art, coffrages) pendant la construction ou la reprise en sous-œuvre.",
                        "Ce n'est pas un échafaudage de travail : ses pieds, vérins, cadres et contreventements sont dimensionnés pour supporter de lourdes charges."
                    ),
                    avant(
                        "Respecter le plan d'implantation et la note de calcul du bureau d'études : emplacement, nombre de tours, hauteur, charges admissibles.",
                        "Contrôler la portance du sol et prévoir semelles ou madriers de répartition ; pas de remblai instable.",
                        "Trier le matériel : éléments identiques au système, sans déformation, vérins non faussés.",
                        "Monter avec du personnel formé, sous la direction d'une personne compétente."
                    ),
                    pendant(
                        "Mettre les vérins de pied à niveau, bien calés, sans dépasser l'extension maximale admissible.",
                        "Poser tous les contreventements (diagonales, croix) et liaisons prévus par la notice et le plan.",
                        "Mettre en charge progressivement, de façon répartie, sans charge ponctuelle excentrée.",
                        "Prévoir un accès sécurisé et des garde-corps pour le personnel aux niveaux de travail.",
                        "Surveiller pendant le coulage : tassement, déformation, bruit anormal, vérin qui se desserre. Dans ce cas, arrêter et alerter."
                    ),
                    apres(
                        "Décintrer seulement avec l'accord du responsable, après le délai de durcissement et la résistance du béton requise.",
                        "Desserrer les vérins progressivement selon le plan, puis démonter dans l'ordre inverse du montage.",
                        "Stocker les éléments propres et à plat."
                    ),
                    interdits(
                        "Retirer un étai ou un contreventement sans l'accord du bureau d'études.",
                        "Dépasser les charges ou hauteurs admissibles du constructeur.",
                        "Utiliser des éléments tordus, fissurés ou rouillés, ou de marques différentes."
                    )
                ),
                reference = "Notice du constructeur ; NF EN 12812 ; plan d'étaiement du bureau d'études."
            ),
            Fiche(
                id = "echelles-escabeaux",
                titre = "Échelles, escabeaux et marchepieds",
                resume = "Moyen d'accès ou poste occasionnel de courte durée, jamais le premier choix.",
                sections = listOf(
                    avant(
                        "Une échelle n'est un poste de travail que si le risque est faible, la durée courte et si aucun équipement plus sûr n'est possible.",
                        "Vérifier l'état : montants et barreaux non tordus ni fissurés, patins antidérapants, blocage des échelons, étiquette de charge lisible.",
                        "Choisir une échelle qui dépasse d'au moins 1 m le niveau à atteindre."
                    ),
                    pendant(
                        "Inclinaison : environ 1 pour 4 (la base est à 1 m du mur pour 4 m de hauteur).",
                        "Appui sur un support stable ; échelle calée ou fixée en haut ou en bas.",
                        "Trois points d'appui en permanence, face à l'échelle ; outils dans une sacoche, pas à la main.",
                        "Une seule personne à la fois, sauf modèle prévu ; ne pas se pencher hors des montants.",
                        "Escabeau : entièrement ouvert, tirants verrouillés, ne pas monter sur le dernier niveau sauf plateforme prévue."
                    ),
                    interdits(
                        "Utiliser une échelle devant une porte non verrouillée ou à proximité de lignes électriques.",
                        "Réparer une échelle ou la peindre pour masquer ses défauts.",
                        "L'installer sur un échafaudage ou une plateforme pour gagner de la hauteur.",
                        "L'installer sur sol glissant ou instable sans calage."
                    )
                ),
                reference = "Code du travail, art. R4323-63 et suivants."
            ),
            Fiche(
                id = "protections-collectives",
                titre = "Protections collectives contre les chutes",
                resume = "Garde-corps, trémies, rives de dalle et filets avant le harnais.",
                sections = listOf(
                    savoir(
                        "Principe",
                        "On privilégie toujours la protection collective (garde-corps, filets, plateformes) avant la protection individuelle (harnais).",
                        "Dès qu'il y a un risque de chute de hauteur (bord de dalle, trémie, toiture), une protection est requise."
                    ),
                    pendant(
                        "Garde-corps rigide : main courante vers 1 m, lisse intermédiaire, plinthe pleine, résistant aux efforts.",
                        "Trémies : fermer avec un plancher résistant fixé et signalé, ou garde-corps.",
                        "Filets de sécurité : posés par du personnel formé, tendus et contrôlés régulièrement (NF EN 1263).",
                        "Rives de dalle : garde-corps périphérique, filets ou protections de rive adaptées."
                    ),
                    interdits(
                        "Retirer une protection pour passer un matériau sans la remettre immédiatement ou sans protection de remplacement.",
                        "Considérer une rubalise ou un cône comme une protection suffisante.",
                        "Utiliser un garde-corps de fortune (planche sur tréteaux, barres improvisées)."
                    ),
                    verifs(
                        "Garde-corps complet : main courante, lisse intermédiaire et plinthe, solidement fixés.",
                        "Trémies et ouvertures : plancher solide fixé, ou garde-corps, et signalées.",
                        "Filets : en bon état, tendus, posés avant le travail.",
                        "Retrait d'une protection seulement sur ordre, avec une protection de remplacement, et remise en place immédiate."
                    )
                ),
                reference = "Code du travail, art. R4323-58 et suivants ; NF EN 13374 ; NF EN 1263."
            ),
            Fiche(
                id = "epi-antichute",
                titre = "Harnais et équipements antichute",
                resume = "Ancrage, contrôle, tirant d'air et secours.",
                sections = listOf(
                    avant(
                        "Être formé à l'utilisation des équipements antichute et connaître le plan de sauvetage du chantier.",
                        "Choisir un point d'ancrage conforme (NF EN 795), de préférence au-dessus de l'utilisateur.",
                        "Contrôle visuel avant chaque emploi : sangles (coupures, brûlures, effilochage), coutures, boucles, mousquetons, absorbeur non déclenché, étiquettes lisibles.",
                        "Vérification périodique par une personne compétente au moins tous les 12 mois."
                    ),
                    pendant(
                        "Harnais ajusté (cuisses et bretelles) ; mousqueton verrouillé.",
                        "Calculer le tirant d'air : longe, absorbeur, allongement et marge de sécurité sous les pieds.",
                        "Éviter un facteur de chute élevé : rester au-dessus de l'ancrage, longe peu lâche.",
                        "Une longe de maintien n'est pas une longe antichute avec absorbeur : ne pas confondre."
                    ),
                    interdits(
                        "Réutiliser un équipement qui a arrêté une chute avant contrôle du fabricant.",
                        "S'accrocher à un élément non prévu (garde-corps, tuyau, structure non vérifiée).",
                        "Modifier une longe (nœud, rallonge) ou raccourcir l'absorbeur.",
                        "Ranger l'équipement humide ou au contact de produits chimiques."
                    ),
                    urgence(
                        "Une personne suspendue inerte est en danger de mort en quelques minutes : activer immédiatement le plan de sauvetage et appeler le 15, le 18 ou le 112.",
                        "Après décrochage : allonger ou installer la victime selon les consignes des secours et ne jamais la laisser debout immobile."
                    )
                ),
                reference = "NF EN 361, NF EN 362, NF EN 355, NF EN 795 ; Code du travail."
            )
        )
    )
}
