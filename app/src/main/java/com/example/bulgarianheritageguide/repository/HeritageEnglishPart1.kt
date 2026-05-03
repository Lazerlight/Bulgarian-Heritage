package com.example.bulgarianheritageguide.repository

/**
 * English titles and body text for heritage sites (ids 1–50).
 * Long text is the main article; [HeritageRepository] appends the shared English “reader” section.
 */
internal val HERITAGE_EN_PART1: Map<Int, Triple<String, String, String>> = mapOf(
    1 to Triple(
        "Bansko",
        "Renaissance mountain town with rich cultural traditions.",
        "Bansko combines an old-town atmosphere, church heritage, and memory of leading Bulgarian National Revival figures. Besides winter tourism, it is known for museums and distinctive stone houses."
    ),
    2 to Triple(
        "Mount Vihren",
        "One of the highest and most iconic peaks in Pirin.",
        "Vihren is a symbol of Pirin and a classic goal for Bulgarian mountaineering since the early 20th century. Its rugged alpine scenery and wide panoramas represent high Bulgaria at its most dramatic."
    ),
    3 to Triple(
        "Church of Dobarsko",
        "Medieval church with outstanding frescoes.",
        "The church at Dobarsko ranks among the most fascinating monuments of religious art in Southwest Bulgaria. Its murals preserve rare iconographic choices and reflect spiritual life in mountain communities."
    ),
    4 to Triple(
        "Melnik and Rozhen Monastery",
        "Historic town and monastery ensemble in the Pirin region.",
        "Melnik is Bulgaria’s smallest town yet packed with Revival-period heritage, while Rozhen Monastery completes the historical landscape. Together they illustrate trade, faith, and culture in the Pirin borderlands."
    ),
    5 to Triple(
        "Rupite and Samuil’s Fortress",
        "Historic area linked to Tsar Samuil.",
        "Rupite and Samuil’s Fortress anchor memory of the medieval Bulgarian state. The landscape pairs natural scenery with the story of some of the First Bulgarian Empire’s most dramatic chapters."
    ),
    6 to Triple(
        "Nessebar",
        "Ancient town with layered Black Sea history.",
        "Nessebar layers Thracian, Greek, Roman, and medieval heritage in a compact old town. Stone churches and narrow lanes make it one of the most precious cultural zones on the Bulgarian coast."
    ),
    7 to Triple(
        "Malko Tarnovo and Petrova Niva",
        "Strandzha cultural and historical region.",
        "Malko Tarnovo and Petrova Niva are tied to key events in the national liberation struggles in Thrace. The area preserves memory of the Ilinden–Preobrazhenie Uprising and local sacrifice."
    ),
    8 to Triple(
        "Sozopol",
        "Black Sea town with ancient roots and maritime culture.",
        "Sozopol is among the oldest towns on the Bulgarian coast, heir to ancient Apollonia. Archaeological finds and the old quarter speak of uninterrupted urban life across the centuries."
    ),
    9 to Triple(
        "Varna Museums",
        "Museum cluster with major exhibitions for Northeast Bulgaria.",
        "Varna’s museums span prehistory to the modern age, including remarkable archaeological discoveries. The city is one of the country’s foremost cultural centres."
    ),
    10 to Triple(
        "Devnya Mosaic Museum",
        "Leading museum of late-antique mosaics in Bulgaria.",
        "The Devnya museum preserves impressive Roman mosaics from ancient Marcianopolis. The displays are essential for understanding late-antique urban culture in these lands."
    ),
    11 to Triple(
        "Veliko Tarnovo and Tsarevets",
        "Medieval capital of the Second Bulgarian Empire.",
        "Tsarevets and old Veliko Tarnovo were the heart of Bulgarian statehood in the 12th–14th centuries. The fortress and patriarchal complex symbolise the political and spiritual power of the Tarnovo kingdom."
    ),
    12 to Triple(
        "Svishtov",
        "Danube town with Revival and economic history.",
        "Svishtov was an important trade and education centre on the Danube, linked to the rise of Bulgarian schooling and civic life. Its historic fabric reflects modernisation in the 19th and 20th centuries."
    ),
    13 to Triple(
        "Baba Vida Fortress",
        "Best-preserved medieval fortress in Bulgaria.",
        "Baba Vida is a key monument of Balkan military architecture. The Danube citadel illustrates successive phases of fortification from the Middle Ages through Ottoman times."
    ),
    14 to Triple(
        "Magura Cave",
        "Cave with prehistoric rock art and grand chambers.",
        "Magura is famous for prehistoric paintings that illuminate rituals and symbols of deep antiquity. Its chambers and archaeological record give the site international scientific importance."
    ),
    15 to Triple(
        "Belogradchik Rocks",
        "Natural phenomenon of spectacular rock formations.",
        "The Belogradchik Rocks are among Bulgaria’s most recognisable natural symbols. Red sandstone towers and the historic fortress create a memorable cultural landscape."
    ),
    16 to Triple(
        "Vratsa and Ledenika Cave",
        "Region of karst wonders and historical traditions.",
        "Ledenika is one of Bulgaria’s most visited show caves, while Vratsa is a major regional cultural centre. The area blends natural heritage, museum collections, and liberation-era memory."
    ),
    17 to Triple(
        "Kaleto Mezdra",
        "Ancient and medieval fortress in the Iskar gorge.",
        "The fortress at Mezdra controlled a vital transport corridor and was contested by successive civilisations. Archaeological layers show continuous settlement from remote antiquity."
    ),
    18 to Triple(
        "Kozloduy and Radetzky Steamer",
        "National memorial sites of Botev’s detachment.",
        "The museum ship Radetzky and memorial places near Kozloduy commemorate Hristo Botev and his band. The site is one of the strongest symbols of Bulgaria’s struggle for freedom."
    ),
    19 to Triple(
        "Etara and Gabrovo",
        "Open-air ethnographic and crafts centre in the Balkan range.",
        "The Etara complex presents traditional crafts, water-powered workshops, and Revival-period daily life. Together with Gabrovo it highlights regional enterprise and identity."
    ),
    20 to Triple(
        "Architectural Reserve Bozhentsi",
        "Preserved Revival village with authentic architecture.",
        "Bozhentsi keeps the character of an old Balkan settlement with cobbled lanes and timber-and-stone houses. The reserve is a model of historic fabric kept close to its original form."
    ),
    21 to Triple(
        "Tryavna",
        "Revival town of woodcarvers and icon painters.",
        "Tryavna is famed for its architectural school, woodcarving, and icon painting. The town preserves the atmosphere of the Bulgarian National Revival and national art history."
    ),
    22 to Triple(
        "Dryanovo Monastery and Bacho Kiro Cave",
        "Monastic and revolutionary complex in the Pre-Balkan hills.",
        "Dryanovo Monastery and Bacho Kiro Cave are tightly linked to the April Uprising and liberation struggles. The place unites monastic tradition with revolutionary memory."
    ),
    23 to Triple(
        "Dobrich",
        "Regional cultural centre in Dobrudja.",
        "Dobrich safeguards valuable museum collections and literary memory of Dobrudja culture. The city reflects the history of Northeast Bulgaria across political eras."
    ),
    24 to Triple(
        "Balchik Palace",
        "Seaside palace complex with botanical garden.",
        "The Balchik palace was built as a royal residence and is now one of the busiest cultural sites on the Black Sea. Park design, architecture, and sea views form an integrated whole."
    ),
    25 to Triple(
        "Cape Kaliakra",
        "Cape and fortress with ancient and medieval history.",
        "Kaliakra is a strategic cape inhabited and fortified from antiquity to the late Middle Ages. It is both a natural landmark and a symbol of the Dobrudja coast."
    ),
    26 to Triple(
        "Perperikon",
        "Rock city and sanctuary complex in the Eastern Rhodopes.",
        "Perperikon is among Bulgaria’s most important archaeological sites, tied to Thracian cult practice and later urban functions. Its monumental layout shows long cultural continuity."
    ),
    27 to Triple(
        "Tatul",
        "Thracian megalithic cult complex.",
        "The sanctuary at Tatul is key for studying Thracian religion. Excavations show use of the site across several historical periods."
    ),
    28 to Triple(
        "Rila Monastery",
        "Bulgaria’s foremost monastery and spiritual symbol.",
        "Founded in the 10th century, Rila Monastery is a pinnacle of Bulgarian spiritual and artistic tradition. The ensemble is UNESCO-listed and central to national memory."
    ),
    29 to Triple(
        "The Seven Rila Lakes",
        "High-mountain glacial lakes with iconic scenery.",
        "The Seven Rila Lakes are a natural emblem of Rila and among the country’s most popular hiking destinations. Relief, water, and panoramas combine in a unique way."
    ),
    30 to Triple(
        "Lovech",
        "Town closely linked to modern Bulgarian history.",
        "Lovech is associated with Vasil Levski and the growth of Revival-era civic institutions. Historic quarters and museums preserve memory of the national liberation movement."
    ),
    31 to Triple(
        "Troyan Monastery",
        "Major stavropegial monastery in Stara Planina.",
        "Troyan Monastery is one of Northern Bulgaria’s chief spiritual centres, with outstanding works of art. It also played a role in 19th-century events."
    ),
    32 to Triple(
        "Teteven",
        "Mountain town of Revival character and natural assets.",
        "Teteven is known for its Balkan scenery and traditional architecture. The area belongs to the historic routes of Central Stara Planina."
    ),
    33 to Triple(
        "Oreshak",
        "Village linked to crafts and monastic tradition.",
        "Oreshak is noted for proximity to Troyan Monastery and local craft culture. It reflects typical Balkan community life."
    ),
    34 to Triple(
        "Krushuna Waterfalls",
        "Travertine cascades in a northern karst landscape.",
        "The Krushuna falls are among the most scenic water features in Northern Bulgaria. Boardwalks and nature make the area attractive for ecotourism."
    ),
    35 to Triple(
        "Pleven Panorama",
        "Museum complex dedicated to the Liberation of 1877.",
        "The Pleven Epopee 1877 panorama presents decisive battles of the Russo-Turkish War. It is both an educational and memorial centre."
    ),
    36 to Triple(
        "Kaylaka Park",
        "Nature park and recreation area near Pleven.",
        "Kaylaka combines canyon scenery, water bodies, and historic points near the city. It is a traditional place for walking, sport, and outdoor learning."
    ),
    37 to Triple(
        "Pordim",
        "Town linked to the Liberation War of 1877.",
        "Pordim preserves monuments and museum spaces related to the 1877 campaign. It belongs on the map of Bulgaria’s liberation."
    ),
    38 to Triple(
        "Nikopol",
        "Danube town with multi-layered heritage.",
        "Nikopol has been a strategic and trading hub on the Danube since the Middle Ages. Its story illustrates the river as a cultural and political corridor."
    ),
    39 to Triple(
        "Ruse Regional Museum",
        "Museum centre for the history of the Ruse region.",
        "Ruse museum displays trace the city from antiquity to the modern era. Rich collections make Ruse a major cultural pole on the Danube."
    ),
    40 to Triple(
        "Ivanovo Rock-Hewn Churches",
        "Rock monastery complex protected by UNESCO.",
        "The Ivanovo churches are exceptional monuments of medieval spirituality and mural painting. They testify to high monastic culture in the 13th–14th centuries."
    ),
    41 to Triple(
        "Old Plovdiv",
        "Architectural reserve of ancient and Revival heritage.",
        "Old Plovdiv layers Thracian, Roman, and Revival urban fabric. The Roman theatre, house-museums, and cobbled lanes form one of Bulgaria’s finest cultural quarters."
    ),
    42 to Triple(
        "Hisarya",
        "Town of Roman walls and mineral springs.",
        "Hisarya descends from an ancient spa centre and keeps well-preserved fortifications. Archaeology and healing springs define its distinctive profile."
    ),
    43 to Triple(
        "Asen’s Fortress",
        "Medieval fortress above Asenovgrad.",
        "Asen’s Fortress was an important stronghold in the Rhodope foreland. Its chapel and panoramic position underline its medieval role."
    ),
    44 to Triple(
        "Karlovo",
        "Birthplace of Vasil Levski and Revival centre.",
        "Karlovo occupies a central place in national memory through Levski’s life and work. The town preserves Revival architecture and strong educational traditions."
    ),
    45 to Triple(
        "Kalofer",
        "Town linked to Hristo Botev and Revival culture.",
        "Kalofer was a major spiritual and school centre of the Revival. Memory of Botev and local crafts underpins its cultural identity."
    ),
    46 to Triple(
        "Perushtitsa",
        "Historic town tied to the April Uprising.",
        "Perushtitsa symbolises civic resistance during the liberation struggles. Memorial sites keep memory of 1876 alive."
    ),
    47 to Triple(
        "Batak",
        "Martyr town and national memorial site.",
        "Batak is one of the strongest symbols of the tragic April Uprising. Historic sites carry memory of victims and the fight for freedom."
    ),
    48 to Triple(
        "Abritus, Razgrad",
        "Ancient city and archaeological reserve.",
        "Abritus reveals an important Roman and late-antique centre in Northeast Bulgaria. Ruins and the museum clarify urban life in antiquity."
    ),
    49 to Triple(
        "Sboryanovo and Sveshtari",
        "Thracian complex with a tomb of world significance.",
        "The Sboryanovo reserve and Thracian tomb at Sveshtari rank among Bulgaria’s greatest Thracian monuments. UNESCO recognises the tomb’s unique architecture and sculpture."
    ),
    50 to Triple(
        "Cherven",
        "Medieval fortified town near Ruse.",
        "Cherven was a major centre of the Second Bulgarian Empire with a well-studied fortification system. Archaeology reveals vibrant urban and spiritual life."
    )
)
