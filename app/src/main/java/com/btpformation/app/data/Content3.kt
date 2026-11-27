package com.btpformation.app.data

/** Gros œuvre */
object ContentGrosOeuvre {
    val categorie = Categorie(
        id = "gros-oeuvre",
        nom = "Gros œuvre",
        description = "Maçonnerie, dosages béton et mortier, coffrage, ferraillage, terrassement",
        emoji = "🧱",
        couleur = 0xFF6D4C41,
        fiches = listOf(
            Fiche(
                id = "dosage-beton",
                titre = "Dosage du béton (seaux et pelles)",
                resume = "1 sac de ciment : combien de seaux de sable, de gravier et d'eau. Toujours le même seau.",
                sections = listOf(
                    savoir(
                        "Ton outil : le seau de 10 litres",
                        "Prends un seul seau de maçon de 10 litres et garde-le toute la journée : c'est ton unité de mesure. Remplis-le à ras, jamais bombé.",
                        "Un seau se remplit en environ 3 à 4 pelletées bien pleines. Une brouette pleine fait à peu près 6 seaux.",
                        "Un sac de ciment de 35 kg = environ 2 seaux et demi de ciment."
                    ),
                    savoir(
                        "Béton courant : 1 sac de ciment (dalle, poteau, poutre, escalier)",
                        "1 sac de ciment de 35 kg.",
                        "4 seaux de sable.",
                        "8 seaux de gravier.",
                        "Environ 2 seaux d'eau, pas plus : on la verse petit à petit, le béton doit rester plastique, ni soupe ni sec.",
                        "Cela correspond à une bétonnière de 140 à 160 litres : 1 sac par gâchée, soit environ 100 litres de béton, un dixième de m³."
                    ),
                    savoir(
                        "Selon l'ouvrage : pour 1 sac de ciment",
                        "Béton de propreté, forme, remplissage : 7 seaux de sable, 14 seaux de gravier, 3 seaux d'eau.",
                        "Fondation non armée, dallage extérieur, muret : 5 seaux de sable, 9 seaux de gravier, 2 seaux d'eau.",
                        "Dalle, fondation armée, poteau, poutre, escalier : 4 seaux de sable, 8 seaux de gravier, un peu moins de 2 seaux d'eau.",
                        "Ouvrage très exposé (gel, eau, sels) : 3 à 4 seaux de sable, 7 seaux de gravier, un peu moins de 2 seaux d'eau, ou béton prêt à l'emploi.",
                        "Moins il y a de sable et de gravier pour un sac, plus le béton est riche en ciment, donc plus il est solide. Ce sont des repères : le plan ou le chef de chantier prime."
                    ),
                    savoir(
                        "Pour un volume plus gros",
                        "1 m³ de béton courant = 10 sacs de ciment, environ 40 seaux de sable et 80 seaux de gravier.",
                        "Pour une grosse quantité, commander du béton prêt à l'emploi (toupie) plutôt que de gâcher à la main."
                    ),
                    avant(
                        "Compter le nombre de sacs et de gâchées avant de commencer, pour avoir le sable et le gravier à portée.",
                        "Ne jamais dépasser la capacité de la bétonnière.",
                        "Sable mouillé (après la pluie) : il apporte déjà de l'eau, donc on en met un peu moins dans le mélange.",
                        "Marquer le seau (trait au feutre) si besoin, et le garder identique pour tout le chantier."
                    ),
                    pendant(
                        "Ordre dans la bétonnière : gravier et un peu d'eau, puis ciment, puis sable, puis le reste de l'eau petit à petit. Malaxer 2 à 3 minutes, jusqu'à un mélange de même couleur.",
                        "À la main : mélanger à sec sur une bâche ou une aire propre, faire un cratère, verser l'eau au centre petit à petit et retourner.",
                        "Test simple : le béton tient sur la pelle sans couler comme de l'eau.",
                        "Mettre en place dans l'heure environ après le malaxage ; protéger du gel et du soleil (arroser les jours chauds)."
                    ),
                    verifs(
                        "Ciment : sac sec, non grumeleux.",
                        "Sable et gravier propres, sans terre ni feuilles.",
                        "Eau propre."
                    ),
                    interdits(
                        "Rajouter de l'eau pour que ce soit plus facile à mettre en place.",
                        "Changer de seau en cours de route.",
                        "Réutiliser un béton qui a commencé à prendre.",
                        "Utiliser un ciment durci dans le sac."
                    )
                ),
                reference = "Repères de chantier ; NF EN 206/CN, DTU 21 et cahier des charges de l'ouvrage prévalent."
            ),
            Fiche(
                id = "dosage-mortier",
                titre = "Dosage des mortiers, enduits et chapes (seaux et pelles)",
                resume = "« 1 pour 3 », « 1 pour 4 », « 1 pour 5 » : ciment et sable au seau ou à la pelle.",
                sections = listOf(
                    savoir(
                        "Comment on dit sur chantier",
                        "« 1 pour 4 » veut dire : 1 seau (ou 1 pelle) de ciment pour 4 seaux (ou 4 pelles) de sable. Même outil pour le ciment et pour le sable, rempli à ras.",
                        "Plus il y a de ciment, plus le mortier est dur et accroche, mais plus il fissure et retire."
                    ),
                    savoir(
                        "Quel mélange pour quel travail",
                        "Gobetis d'accrochage, scellements : 1 pour 3, assez riche.",
                        "Hourdage (montage de briques, parpaings), corps d'enduit, chape : 1 pour 4.",
                        "Couche de finition : 1 pour 5.",
                        "Ce sont des repères : la fiche du produit ou le chef de chantier prime."
                    ),
                    savoir(
                        "À la gâchée, avec un sac de 35 kg",
                        "1 sac de ciment pour 10 seaux de sable : mortier courant (enduit, hourdage, chape).",
                        "1 sac pour 7 à 8 seaux de sable : mortier riche (scellement, gobetis).",
                        "1 sac pour 12 à 14 seaux de sable : mortier de finition.",
                        "L'eau se met petit à petit, jusqu'à la bonne texture : 2 à 2,5 seaux d'eau environ pour un sac et 10 seaux de sable, à ajuster selon l'humidité du sable."
                    ),
                    savoir(
                        "La bonne consistance",
                        "Maçonnerie et enduit : un mortier qui tient sur la truelle sans couler, comme une pâte épaisse.",
                        "Chape : « terre humide » : serré dans la main il fait une boule sans laisser couler d'eau.",
                        "Si c'est trop liquide, ajouter ciment et sable en gardant la proportion, jamais seulement du sable."
                    ),
                    pendant(
                        "Mélanger d'abord ciment et sable à sec, à la pelle, jusqu'à une couleur uniforme, puis ajouter l'eau petit à petit.",
                        "Grande quantité : utiliser la bétonnière.",
                        "Mortier prêt à l'emploi : respecter la quantité d'eau indiquée sur le sac, par exemple 4 à 5 litres pour un sac de 25 kg.",
                        "Ne préparer que ce qu'on peut utiliser dans la demi-journée environ."
                    ),
                    verifs(
                        "Sable propre, sans terre ni argile.",
                        "Support mouillé mais non ruisselant avant d'appliquer."
                    ),
                    interdits(
                        "Rajouter de l'eau sur un mortier qui a commencé à prendre.",
                        "Changer d'outil de mesure entre le ciment et le sable.",
                        "Travailler par gel ou pleine chaleur sans précaution."
                    )
                ),
                reference = "Repères de chantier ; DTU 20.1, 26.1 et 26.2 et fiche du produit prévalent."
            ),
            Fiche(
                id = "maconnerie",
                titre = "Maçonnerie",
                resume = "Poste de travail, manutention, poussières et ciment.",
                sections = listOf(
                    avant(
                        "Lire les plans : niveaux, charges, ordre d'exécution ; contrôler les matériaux.",
                        "Préparer le poste : échafaudage ou plateforme conforme, matériaux stockés à bonne hauteur, zone dégagée.",
                        "EPI : casque, chaussures de sécurité, gants adaptés au ciment, lunettes, protection auditive pour la coupe."
                    ),
                    pendant(
                        "Monter de niveau, au cordeau et au niveau à bulle ; contrôler l'aplomb régulièrement.",
                        "Charges lourdes : utiliser des aides mécaniques ou travailler à deux ; dos droit, jambes fléchies.",
                        "Couper à l'humide ou avec aspiration ; masque FFP3 si poussières de silice.",
                        "Contreventer les murs en cours d'élévation par vent ; ne pas monter trop haut en une journée.",
                        "Protéger la peau du ciment frais (brûlures chimiques) : gants, vêtements couvrants, rinçage immédiat à l'eau."
                    ),
                    interdits(
                        "Couper des parpaings à sec sans aspiration ni masque.",
                        "Se tenir sous un mur en cours de construction non étayé.",
                        "Stocker des palettes en rive d'étage ou sur un échafaudage non prévu pour cela."
                    )
                )
            ),
            Fiche(
                id = "coffrage",
                titre = "Coffrage et décoffrage",
                resume = "Étude, serrage, stabilité et décoffrage autorisé.",
                sections = listOf(
                    avant(
                        "Disposer des plans de coffrage et des notes de calcul (poussée du béton, étaiement) du bureau d'études.",
                        "Contrôler l'état des banches, du matériel de serrage et de l'huile de décoffrage.",
                        "Prévoir accès sécurisés et protections en rive pour les travaux en bord de dalle."
                    ),
                    pendant(
                        "Monter dans l'ordre prévu : calage, étais, contreventement, étanchéité des joints, entraxes d'étais respectés.",
                        "Garde-corps et passerelles conformes sur banches et consoles.",
                        "Manutention des banches à la grue avec élingage adapté ; stabilisation par butons.",
                        "Vérifier le serrage final (clés, tiges, clavettes) avant le coulage ; contrôle par le chef."
                    ),
                    apres(
                        "Décoffrer seulement avec l'accord du responsable et après le délai de durcissement requis, dans l'ordre prévu.",
                        "Retirer les étais progressivement.",
                        "Nettoyer, trier, mettre au rebut les pointes et clous ; stocker en bon ordre."
                    ),
                    interdits(
                        "Décoffrer trop tôt ou retirer des étais sans autorisation.",
                        "Laisser des clous ou des pointes apparents.",
                        "Utiliser des banches sans butons de stabilisation."
                    )
                )
            ),
            Fiche(
                id = "ferraillage",
                titre = "Ferraillage",
                resume = "Plans, enrobage, aciers en attente et manutention.",
                sections = listOf(
                    avant(
                        "Lire les plans de ferraillage : diamètres, espacements, enrobage, recouvrements, ancrages.",
                        "Stocker les aciers à plat, calés, sans empilement instable.",
                        "EPI : gants anticoupure, chaussures coquées, lunettes, casque."
                    ),
                    pendant(
                        "Respecter l'enrobage avec des cales ; ligatures solides aux croisements.",
                        "Protéger les aciers en attente avec des capuchons de protection pour éviter l'empalement en cas de chute.",
                        "Manutentionner les armatures par engin, élingage en deux points minimum, sans balancement.",
                        "Créer des cheminements (passerelles) pour ne pas marcher sur les nappes d'armatures."
                    ),
                    interdits(
                        "Laisser des aciers en attente sans protection.",
                        "Sauter sur les armatures.",
                        "Plier ou redresser à chaud des aciers sans consigne."
                    )
                )
            ),
            Fiche(
                id = "betonnage",
                titre = "Bétonnage et pompe à béton",
                resume = "Pompe, vibrations, coffrage sous surveillance, ciment frais.",
                sections = listOf(
                    avant(
                        "Contrôler coffrage, ferraillage, étaiement et accès ; obtenir l'accord du chef de chantier avant le coulage.",
                        "Prévoir le plan de circulation des toupies et de la pompe ; placer les stabilisateurs de la pompe sur un sol portant.",
                        "Repérer les lignes électriques aériennes à proximité de la flèche.",
                        "EPI : bottes, gants étanches, lunettes, vêtements couvrants."
                    ),
                    pendant(
                        "Pompe : flèche manœuvrée par un opérateur formé ; personne sous la flèche ni près du flexible terminal, qui doit être tenu fermement (risque de fouettement).",
                        "Couler par couches ; vibrer sans toucher les armatures ni surcharger le coffrage.",
                        "Éviter le contact prolongé avec le béton frais (brûlures chimiques) : ne pas rester à genoux dedans.",
                        "Surveiller coffrage et étaiement pendant le coulage ; arrêter en cas de déformation.",
                        "Toupie : marche arrière guidée, pas de basculement à proximité de talus."
                    ),
                    apres(
                        "Protéger le béton : cure, protection contre le gel et la dessiccation.",
                        "Laver le matériel en zone prévue et gérer les eaux de lavage (bassin de décantation)."
                    ),
                    interdits(
                        "Se placer sous le flexible ou près de l'embout au démarrage.",
                        "Débourrer un tuyau sous pression sans procédure.",
                        "Placer les stabilisateurs sur des fouilles ou remblais non compactés."
                    )
                )
            ),
            Fiche(
                id = "terrassement-tranchees",
                titre = "Terrassement et tranchées",
                resume = "Talutage, blindage, déblais et éboulement.",
                sections = listOf(
                    savoir(
                        "Trop profonde ou trop large : que faire ?",
                        "Tranchée profonde et étroite (plus de 1,30 m, largeur au plus égale aux deux tiers de la profondeur, parois verticales) : blindage, étrésillonnage ou étaiement obligatoire, en place avant que quiconque descende pour un autre travail que sa pose.",
                        "Tranchée large ou fouille en grande masse : talus avec une pente adaptée au terrain (sol meuble, humide, gelé ou chargé : pente plus douce), ou soutènement calculé. Dans le doute, on demande l'étude de sol.",
                        "Très grande profondeur, mauvais terrain, nappe d'eau, voisinage d'un bâtiment ou d'une route : blindage calculé par un bureau d'études, jamais improvisé.",
                        "Le gel ne permet pas d'alléger la protection.",
                        "Si personne ne descend, les bords restent balisés et signalés : barrière, grillage ou ruban solide, à distance du bord."
                    ),
                    savoir(
                        "Aux abords de la fouille",
                        "Déblais à au moins 0,60 m du bord (davantage en sol meuble), en tas pas trop hauts.",
                        "Engins et camions éloignés du bord ; butte ou merlon pour retenir les roues.",
                        "Passerelle avec garde-corps pour traverser ; échelle qui dépasse du bord d'au moins 1 m, à portée de main de chaque personne au fond.",
                        "Éclairage suffisant pour le travail de nuit ou en fond de fouille.",
                        "Eau : pomper, drainer et éloigner les eaux de pluie des bords."
                    ),
                    avant(
                        "Disposer de l'étude de sol et des DT-DICT ; repérer les réseaux.",
                        "Choisir la méthode : talutage (pente adaptée au sol) ou blindage. À partir d'environ 1,30 m de profondeur, prévoir une protection sauf étude spécifique.",
                        "Baliser la fouille et protéger les bords ; vérifier la présence de lignes aériennes."
                    ),
                    pendant(
                        "Blinder au fur et à mesure du creusement (boîtes, panneaux ou plaques).",
                        "Stocker les déblais à au moins 0,60 m du bord (davantage en sol meuble).",
                        "Prévoir un accès sécurisé : échelle qui dépasse du bord d'au moins 1 m.",
                        "Surveiller le sol : fissures, suintements, éboulements, vibrations. En cas de doute : évacuer.",
                        "Ne pas travailler seul au fond d'une fouille ; prévoir un surveillant en surface.",
                        "Pomper les eaux et gérer les nappes."
                    ),
                    interdits(
                        "Descendre dans une tranchée non blindée ni talutée au-delà de 1,30 m de profondeur.",
                        "Travailler sous un godet ou sous une charge.",
                        "Stocker des matériaux ou stationner des engins au bord sans étude.",
                        "Utiliser un étrésillon comme échelle."
                    ),
                    urgence(
                        "Éboulement : alerter immédiatement, appeler le 18 ou le 112 ; ne pas descendre secourir sans avoir sécurisé les parois, au risque d'un second éboulement."
                    ),
                    verifs(
                        "Étude de sol et DT-DICT disponibles ; réseaux repérés sur le terrain.",
                        "Blindage conforme à la notice du fabricant, propre, sans déformation.",
                        "Parois, talus et bords examinés avant chaque reprise, après la pluie, le gel-dégel ou une vibration.",
                        "Atmosphère : si odeur, gaz ou manque d'air possible (réseaux, sols pollués), appliquer la fiche Espaces confinés.",
                        "Accès, échelle, garde-corps, balisage en place."
                    ),
                    apres(
                        "Combler ou protéger la fouille en fin de poste : couverture solide, barrières, signalisation lumineuse.",
                        "Ne jamais laisser une fouille ouverte sans protection du public ni des collègues."
                    ),
                    verifs(
                        "Alignement, aplomb et niveau contrôlés à chaque assise.",
                        "Joints pleins, mortier de la bonne consistance.",
                        "Murs hauts ou frais : étayés ou protégés contre le vent et la pluie."
                    ),
                    savoir(
                        "Charges et stockage",
                        "Parpaings, briques et sacs lourds : se faire aider, utiliser un chariot ou un engin.",
                        "Palettes sur sol stable, hors des voies de circulation, jamais empilées trop haut.",
                        "Plateforme de travail à bonne hauteur : on ne monte pas sur un tas de matériaux."
                    ),
                    verifs(
                        "Étaiement et contreventement conformes aux plans avant le coulage.",
                        "Coffrage propre, huilé, étanche, solidement fixé.",
                        "Plancher de travail et garde-corps en place."
                    ),
                    urgence(
                        "Déformation, bruit ou flèche pendant le coulage : arrêter, évacuer, prévenir le responsable."
                    ),
                    verifs(
                        "Armatures conformes au plan : diamètres, espacements, recouvrements.",
                        "Cales posées pour respecter l'enrobage ; jamais de morceaux de bois ou de gravats.",
                        "Attentes protégées par des capuchons."
                    ),
                    urgence(
                        "Chute ou piqûre sur une armature : ne pas retirer l'objet, immobiliser, appeler le 15 ou le 18."
                    ),
                    savoir(
                        "Vibration, cure et décoffrage",
                        "Aiguille vibrante plongée verticalement et retirée lentement ; sans toucher les armatures ni le coffrage.",
                        "Cure : protéger du soleil, du vent et du gel (arrosage, bâche, produit de cure).",
                        "Décoffrage et désétaiement seulement sur ordre du responsable, selon le durcissement du béton."
                    )
                ),
                reference = "Code du travail ; recommandations INRS et OPPBTP."
            ),
            Fiche(
                id = "demolition",
                titre = "Démolition et dépose",
                resume = "Repérage amiante et plomb, étaiement et ordre des opérations.",
                sections = listOf(
                    avant(
                        "Repérage amiante avant travaux et diagnostic plomb obligatoires selon l'âge du bâtiment ; en cas de présence, travaux par des entreprises formées et certifiées.",
                        "Plan de démolition : ordre, étaiement, zones d'exclusion ; couper les réseaux (eau, gaz, électricité).",
                        "Protéger le public et les voisins : balisage, bâches, arrosage."
                    ),
                    pendant(
                        "Démolir du haut vers le bas, élément par élément.",
                        "Étayer les murs porteurs avant de retirer des éléments de structure.",
                        "Éviter l'accumulation de gravats sur les planchers ; évacuer par goulotte ou benne.",
                        "Limiter les poussières : arrosage, aspiration, masque FFP3.",
                        "Vérifier régulièrement la stabilité des structures voisines."
                    ),
                    interdits(
                        "Démolir sans diagnostic amiante et plomb.",
                        "Se tenir sous un élément en cours de démolition.",
                        "Travailler seul sans surveillance."
                    )
                )
            )
        )
    )
}

/** Second œuvre */
object ContentSecondOeuvre {
    val categorie = Categorie(
        id = "second-oeuvre",
        nom = "Second œuvre",
        description = "Plâtrerie, peinture, carrelage, menuiserie, isolation",
        emoji = "🎨",
        couleur = 0xFF00838F,
        fiches = listOf(
            Fiche(
                id = "dosage-platre-colle",
                titre = "Plâtre, colles et enduits : l'eau au seau",
                resume = "Eau d'abord, poudre ensuite, repos et temps d'emploi à respecter.",
                sections = listOf(
                    savoir(
                        "Repères au seau de 10 litres",
                        "Colle carrelage ou enduit de lissage (sac de 25 kg) : environ 3/4 de seau d'eau, soit 6 à 8 litres.",
                        "Plâtre (sac de 25 kg) : environ 1 seau et demi d'eau, soit 15 à 17 litres.",
                        "Un demi-sac = la moitié de l'eau. Écrit sur le sac : toujours suivre la quantité du fabricant, ce sont des repères.",
                        "Verre doseur ou bouteille d'eau de 1,5 litre pour les petites quantités."
                    ),
                    avant(
                        "Lire le sac : quantité d'eau, temps de repos, temps d'utilisation, température.",
                        "Utiliser un seau propre : un seau sale accélère la prise.",
                        "Préférer des sacs entiers ou des demi-sacs : on évite de doser à l'œil."
                    ),
                    pendant(
                        "Verser l'eau dans le seau d'abord, puis la poudre en pluie ; malaxer au malaxeur lent jusqu'à une pâte sans grumeaux.",
                        "Laisser reposer le temps indiqué, puis remalaxer brièvement.",
                        "Ne préparer que la quantité utilisable pendant le temps d'emploi."
                    ),
                    interdits(
                        "Rajouter de l'eau ou de la poudre à un mélange qui commence à durcir.",
                        "Mélanger des produits de marques ou de natures différentes.",
                        "Mettre plus d'eau pour que ce soit plus facile à étaler."
                    ),
                    verifs(
                        "Plan ou mode opératoire de démolition disponible.",
                        "Diagnostic amiante et plomb avant démolition ou perçage.",
                        "Réseaux (eau, gaz, électricité) coupés et condamnés."
                    ),
                    savoir(
                        "Ordre et stabilité",
                        "Démolir du haut vers le bas, sans jamais attaquer un élément porteur sans étude.",
                        "Étayer les éléments qui menacent de tomber.",
                        "Évacuer les gravats au fur et à mesure ; abattre les poussières à l'eau."
                    ),
                    urgence(
                        "Effondrement ou chute de matériaux : évacuer, alerter, ne pas retourner chercher quelqu'un sans sécurité."
                    )
                ),
                reference = "Repères de chantier ; fiches techniques des fabricants, DTU 52.2 (carrelage) et 25.1 (plâtre) prévalent."
            ),
            Fiche(
                id = "dosage-peinture",
                titre = "Peinture : dilution et quantités",
                resume = "Un litre de diluant pour un pot de 10 litres, au maximum. Compter les pots avant de commencer.",
                sections = listOf(
                    savoir(
                        "Dilution : repères",
                        "Pot de 10 litres : au plus 1 litre de diluant, soit une bouteille d'eau de 1 litre (10 %).",
                        "Pot de 5 litres : un demi-litre de diluant.",
                        "Sous-couche ou support très absorbant : jusqu'à 2 litres pour 10 litres de peinture, si la fiche le permet.",
                        "Diluant : de l'eau pour une peinture acrylique ; white-spirit ou diluant du fabricant pour une peinture solvantée. Jamais un mélange au hasard."
                    ),
                    savoir(
                        "Combien de pots ?",
                        "Une pièce d'environ 40 m² de murs en 2 couches demande environ 8 litres si le pot indique 10 m² par litre.",
                        "Règle simple : surface × nombre de couches, divisé par les m² par litre indiqués sur le pot.",
                        "Prévoir toujours un peu plus, et tout acheter avec le même numéro de lot."
                    ),
                    avant(
                        "Lire le pot : dilution, rendement, séchage, température.",
                        "Mesurer le diluant avec une bouteille graduée, pas à l'œil.",
                        "Grande surface : mélanger tous les pots dans un seau propre pour avoir une teinte identique."
                    ),
                    pendant(
                        "Teinter avec le colorant prévu et la dose prévue, jamais au jugé.",
                        "Remuer le fond du pot avant et pendant l'application."
                    ),
                    interdits(
                        "Diluer plus que ce qui est écrit sur le pot : la peinture couvre mal et ne tient pas.",
                        "Mélanger une peinture acrylique et une peinture solvantée.",
                        "Verser les restes ou les eaux de lavage à l'égout."
                    )
                ),
                reference = "Repères de chantier ; fiches techniques des fabricants et DTU 59.1 prévalent."
            ),
            Fiche(
                id = "resines-bicomposants",
                titre = "Résines, mastics et colles bi-composants",
                resume = "Un kit = un mélange complet. Pas de fraction à l'œil.",
                sections = listOf(
                    savoir(
                        "Le plus simple sur chantier",
                        "Un kit bi-composant se vend avec A et B déjà dosés : mélanger le pot A et le pot B en entier, sans en garder un morceau.",
                        "Ne fractionner qu'avec une balance de cuisine ou un doseur fourni : une moitié « à l'œil » ne marche pas.",
                        "Cartouche de scellement : le mélange se fait tout seul dans l'embout, ne pas le retirer."
                    ),
                    savoir(
                        "Pourquoi il ne faut pas tricher",
                        "Un mauvais rapport A/B ne se rattrape pas : le produit reste collant ou devient cassant. Plus de durcisseur ne fait pas durcir plus vite."
                    ),
                    avant(
                        "Lire la notice : temps de vie en pot, température d'emploi, temps de durcissement.",
                        "EPI : gants nitrile, lunettes, ventilation ; certains durcisseurs sont irritants."
                    ),
                    pendant(
                        "Mélanger le temps indiqué en raclant le fond et les parois, à vitesse lente.",
                        "Verser dans un 2ᵉ récipient et remélanger si la notice le demande.",
                        "Appliquer avant la fin du temps de vie en pot ; ne pas laisser un grand volume en masse (ça chauffe).",
                        "Cartouche : jeter les premiers centimètres jusqu'à une couleur uniforme."
                    ),
                    interdits(
                        "Doser à l'œil ou modifier le rapport.",
                        "Mélanger des composants de marques ou de lots différents."
                    )
                ),
                reference = "Notices techniques des fabricants."
            ),
            Fiche(
                id = "platrerie",
                titre = "Plâtrerie et plaques de plâtre",
                resume = "Manutention des plaques, poste en hauteur, poussières.",
                sections = listOf(
                    avant(
                        "Contrôler le support (planéité, humidité) et choisir les plaques et rails adaptés (zones humides).",
                        "Prévoir un poste de travail conforme : plateforme individuelle roulante ou échafaudage roulant, pas d'escabeau pour les travaux prolongés.",
                        "Prévoir des aides à la manutention : diable, chariot, monte-plaques ; à deux pour les grands formats.",
                        "EPI : lunettes, gants, masque anti-poussières pour le ponçage."
                    ),
                    pendant(
                        "Aligner les rails ; fixer avec des chevilles adaptées et respecter l'entraxe des montants.",
                        "Décaler les joints, appliquer bande et enduit, respecter les temps de séchage.",
                        "Poncer avec aspiration.",
                        "Stocker les plaques à plat, sur cales, au sec ; ne jamais les appuyer contre un mur."
                    ),
                    interdits(
                        "Porter seul des plaques lourdes ou de grande surface.",
                        "Poncer à sec sans aspiration ni masque."
                    )
                )
            ),
            Fiche(
                id = "peinture",
                titre = "Peinture et revêtements",
                resume = "Fiches de données de sécurité, plomb, solvants, airless.",
                sections = listOf(
                    avant(
                        "Lire l'étiquette et la fiche de données de sécurité ; préférer des produits à l'eau ou peu solvantés.",
                        "Bâtiments anciens : vérifier la présence de plomb avant tout ponçage ou décapage.",
                        "Aérer, ventiler ; écarter flammes et étincelles des solvants.",
                        "EPI : gants adaptés, lunettes, masque à cartouches adaptées au produit."
                    ),
                    pendant(
                        "Décaper et poncer en humide ou avec aspiration ; recueillir les poussières.",
                        "Pistolet airless : ne jamais le diriger vers soi, verrouiller la gâchette. Une injection sous la peau est une urgence médicale.",
                        "Travail en hauteur : plateforme roulante, échafaudage ou nacelle, pas d'escabeau mal calé.",
                        "Chiffons imbibés de produits : les ranger dans un récipient métallique fermé.",
                        "Stocker les produits dans une armoire ventilée, bidons fermés."
                    ),
                    interdits(
                        "Mélanger des produits sans connaître leur compatibilité.",
                        "Fumer ou souder près de solvants.",
                        "Verser les résidus dans les canalisations."
                    )
                )
            ),
            Fiche(
                id = "carrelage",
                titre = "Carrelage et chapes",
                resume = "Découpe, poussières, manutention et posture.",
                sections = listOf(
                    avant(
                        "Contrôler le support : planéité, siccité, résistance ; appliquer un primaire si nécessaire.",
                        "EPI : genouillères, gants, lunettes, protection auditive pour la coupe.",
                        "Vérifier la scie : disque diamant, carter, câble, arrosage."
                    ),
                    pendant(
                        "Couper à l'eau de préférence ; à sec seulement avec aspiration et masque FFP2 ou FFP3.",
                        "Respecter le dosage des colles et joints, les temps ouverts, la ventilation.",
                        "Manutention des cartons : lever avec les jambes, utiliser un diable ou un chariot.",
                        "Alterner les positions de travail ; faire des pauses.",
                        "Grands formats : ventouses et travail à deux."
                    ),
                    interdits(
                        "Découper à sec sans protection respiratoire.",
                        "Travailler longtemps à genoux sans protection."
                    )
                )
            ),
            Fiche(
                id = "menuiserie-vitrage",
                titre = "Menuiseries et vitrage",
                resume = "Manutention des baies, pose et verre.",
                sections = listOf(
                    avant(
                        "Contrôler dimensions et tolérances ; utiliser des moyens adaptés : diable, ventouses, chariot à vitres.",
                        "EPI : gants anticoupure, lunettes, chaussures de sécurité.",
                        "Protéger les arêtes du verre et marquer les vitrages posés."
                    ),
                    pendant(
                        "Poser de niveau et d'aplomb ; caler et fixer selon les règles de l'art ; mousse expansive en couche mince.",
                        "Châssis grands ou lourds : à deux au minimum ou avec un moyen de levage.",
                        "Pose en hauteur : plateforme conforme, protection contre les chutes, pas d'équilibre sur une échelle.",
                        "Vitrage : transport à la verticale, ventouses certifiées, gants anticoupure."
                    ),
                    interdits(
                        "Transporter du verre à plat sans support.",
                        "Tenter de rattraper une baie qui tombe.",
                        "Poser une baie lourde en hauteur depuis une échelle sans protection."
                    )
                )
            ),
            Fiche(
                id = "isolation",
                titre = "Isolation",
                resume = "Fibres, combles, protections et pose continue.",
                sections = listOf(
                    avant(
                        "Identifier le matériau (laine de verre ou de roche, polystyrène, polyuréthane, ouate) et lire la fiche de données de sécurité.",
                        "Ventiler la zone ; protéger les réseaux électriques ; respecter les distances avec spots encastrés et conduits.",
                        "EPI : combinaison à capuche, gants, lunettes étanches, masque FFP2 ou FFP3."
                    ),
                    pendant(
                        "Découper au couteau adapté ; ne pas écraser le matériau (perte de performance).",
                        "Poser jointif, sans compression ; pare-vapeur continu ; traiter les points singuliers.",
                        "Après exposition aux fibres : rincer à l'eau froide, se doucher en fin de poste.",
                        "Combles : poser des planches de circulation entre les solives."
                    ),
                    interdits(
                        "Travailler sans protection respiratoire dans des combles poussiéreux.",
                        "Marcher sur le plafond entre les solives."
                    )
                )
            )
        )
    )
}

/** Couverture, charpente, étanchéité */
object ContentToiture {
    val categorie = Categorie(
        id = "toiture",
        nom = "Couverture & charpente",
        description = "Toiture, charpente, étanchéité",
        emoji = "🏠",
        couleur = 0xFFC62828,
        fiches = listOf(
            Fiche(
                id = "toiture-protection",
                titre = "Travaux en toiture : protections",
                resume = "Protections collectives, toits fragiles, météo et accès.",
                sections = listOf(
                    avant(
                        "Mettre en place des protections collectives : garde-corps périphérique, échafaudage, filets sous toiture.",
                        "Vérifier la résistance de la couverture : plaques fibrociment, éclairantes, bacs acier. Si doute, plateformes et chemins de circulation.",
                        "Surveiller la météo : pas de travail par pluie, vent fort, gel ou verglas.",
                        "Prévoir un accès sécurisé : échafaudage avec escalier ou nacelle ; une échelle doit être fixée et dépasser d'au moins 1 m."
                    ),
                    pendant(
                        "Circuler uniquement sur chemins de circulation ou plateformes prévus.",
                        "Utiliser un harnais avec points d'ancrage conformes en complément si les protections collectives ne suffisent pas.",
                        "Monter les matériaux par monte-matériaux, palan ou grue ; ne pas les lancer.",
                        "Stocker les matériaux répartis et calés, jamais en rive.",
                        "Ne pas travailler seul en hauteur."
                    ),
                    interdits(
                        "Marcher sur des plaques fragiles sans plateforme.",
                        "Travailler sur une toiture mouillée ou verglacée.",
                        "Enlever un garde-corps sans protection de remplacement."
                    ),
                    savoir(
                        "Plaques et poussières",
                        "Plaques lourdes : portées à deux, sur chant, avec des gants.",
                        "Ponçage et coupe : masque FFP, lunettes, aspiration à l'outil si possible.",
                        "Échafaudage roulant ou plateforme pour les plafonds, jamais un escabeau sans stabilité."
                    ),
                    savoir(
                        "Produits et ventilation",
                        "Lire l'étiquette et la fiche de données de sécurité : gants, masque, lunettes adaptés.",
                        "Ventiler la pièce ; pas de flamme ni de cigarette près des solvants.",
                        "Chiffons imprégnés de peinture ou de solvant : les stocker dans un bidon fermé en métal et les évacuer, car ils peuvent s'échauffer.",
                        "Ne jamais mélanger des produits de natures différentes."
                    ),
                    savoir(
                        "Coupe et colle",
                        "Coupe à l'eau de préférence : la poussière est dangereuse pour les poumons.",
                        "Genouillères pour le travail au sol, gants contre la colle.",
                        "Outils électriques : prise protégée par un différentiel, rallonge en bon état, jamais dans l'eau."
                    ),
                    savoir(
                        "Vitrage et pose",
                        "Vitrage lourd : ventouses, chariot ou engin ; gants anti-coupure et chaussures de sécurité.",
                        "Stockage sur chevalet ou râtelier, jamais appuyé contre un mur sans calage.",
                        "Pose à deux au minimum ; zone dégagée en dessous."
                    ),
                    savoir(
                        "Fibres et poussières",
                        "Laines minérales : gants, masque, lunettes, vêtements longs fermés ; se doucher après.",
                        "Vieux bâtiment : se méfier de l'amiante avant de percer ou de retirer.",
                        "Isolant et feu : respecter la classe de réaction au feu et les distances aux conduits chauds."
                    )
                ),
                reference = "Code du travail ; recommandations OPPBTP et INRS."
            ),
            Fiche(
                id = "charpente",
                titre = "Charpente",
                resume = "Levage, stabilité provisoire et circulation.",
                sections = listOf(
                    avant(
                        "Disposer des plans, de l'ordre de levage et des appuis ; stocker bois et métal à plat sur cales.",
                        "Prévoir le plan de levage : accessoires d'élingage adaptés, engin de levage et signaleur.",
                        "Accès, échafaudage, plancher de travail et filets si nécessaire."
                    ),
                    pendant(
                        "Élinguer en deux points minimum, symétriquement ; guider avec des cordes.",
                        "Stabiliser dès la pose : contreventement provisoire avant de décrocher la grue.",
                        "Fixer au fur et à mesure ; vérifier les appuis.",
                        "Ne jamais marcher sur les pannes, sablières ou arbalétriers sans protection.",
                        "Outils électroportatifs : carters en place ; tronçonneuse avec pantalon anticoupure."
                    ),
                    interdits(
                        "Décrocher une ferme non contreventée.",
                        "Marcher sur une panne ou un arbalétrier sans protection.",
                        "Lever par vent fort."
                    ),
                    savoir(
                        "Stabilité provisoire",
                        "Chaque élément posé est contreventé tout de suite, avant d'être lâché.",
                        "Garde-corps périphérique ou filet avant le travail en hauteur.",
                        "Stockage des bois sur cales, à plat, hors des zones de passage.",
                        "Arrêt du travail par vent fort, pluie ou verglas."
                    )
                )
            ),
            Fiche(
                id = "etancheite-feu",
                titre = "Étanchéité : chalumeau et risque d'incendie",
                resume = "Permis de feu, gaz, surveillance après travaux.",
                sections = listOf(
                    avant(
                        "Permis de feu pour tous les travaux par point chaud, avec analyse des risques et moyens de lutte (extincteurs adaptés).",
                        "Dégager la zone de tout combustible ; protéger les isolants ; prévoir des couvertures ignifuges.",
                        "Contrôler le matériel : bouteille, détendeur, flexible daté, clapet anti-retour, chalumeau.",
                        "Stocker les bouteilles debout, à l'écart des sources de chaleur."
                    ),
                    pendant(
                        "Bouteille posée droite, loin de la flamme ; flexible court et protégé ; allumage avec un allumeur adapté.",
                        "Surveillance continue, extincteur à portée de main ; ne pas travailler seul.",
                        "Respecter les distances avec bois, bardages, isolants combustibles.",
                        "Après travaux : surveillance pendant la durée du permis de feu (en général au moins 2 heures) et contrôle des zones cachées.",
                        "Fin de poste : fermer la bouteille, purger le flexible, ranger."
                    ),
                    interdits(
                        "Utiliser un chalumeau sans permis de feu.",
                        "Laisser une bouteille ouverte sans surveillance.",
                        "Chauffer au contact d'isolants combustibles (polystyrène, laines non protégées)."
                    ),
                    urgence(
                        "Début d'incendie : couper le gaz, utiliser l'extincteur si possible sans risque, sinon évacuer et alerter le 18 ou le 112."
                    )
                )
            )
        )
    )
}
