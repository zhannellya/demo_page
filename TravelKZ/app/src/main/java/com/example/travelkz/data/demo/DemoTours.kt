package com.example.travelkz.data.demo

import com.example.travelkz.domain.model.Category
import com.example.travelkz.domain.model.LocalizedText
import com.example.travelkz.domain.model.Organizer
import com.example.travelkz.domain.model.Region
import com.example.travelkz.domain.model.Review
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.domain.model.TourDay
import com.example.travelkz.domain.model.TourImage

private fun L(kk: String, ru: String, en: String) = LocalizedText(kk, ru, en)
private fun img(tourId: String, vararg urls: String) =
    urls.mapIndexed { index, url -> TourImage("$tourId-img-$index", tourId, url) }

private fun days(vararg items: Triple<Int, LocalizedText, LocalizedText>) =
    items.map { TourDay(it.first, it.second, it.third) }

private fun dates(vararg values: String) = values.toList()

object DemoTours {
    val tours: List<Tour> = listOf(
        tour(
            id = "kolsai",
            name = L("Көлсай көлдері", "Озёра Кольсай", "Kolsai Lakes"),
            regionId = Region.ALMATY_REGION,
            categoryId = Category.LAKES,
            daysCount = 2,
            price = 65_000,
            rating = 4.9f,
            reviews = 128,
            images = img(
                "kolsai",
                "https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1439066615861-d1af74d74000?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1469474968028-56623f02e42e?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Көлсай көлдері — Солтүстік Тянь-Шаньдағы інжу-маржан. Үш көл каскады шыршалы таулардың арасында орналасқан. Мөлдір су, таза ауа және жаяу маршруттар сізді ерекше тыныштыққа бөлейді.",
                "Озёра Кольсай — жемчужина Северного Тянь-Шаня. Каскад из трёх озёр среди еловых гор дарит тишину, чистый воздух и живописные тропы.",
                "Kolsai Lakes are the pearl of the Northern Tian Shan: a cascade of three alpine lakes with spruce forests, clear water and calm hiking trails."
            ),
            lat = 42.9847, lng = 78.3228,
            location = L("Көлсай, Алматы облысы", "Кольсай, Алматинская область", "Kolsai, Almaty Region"),
            program = days(
                Triple(1, L("Алматы — Көлсай-1", "Алматы — Кольсай-1", "Almaty — Kolsai-1"), L("Таңертең шығу, Саты ауылы, көл жағасында серуен.", "Утренний выезд, село Саты, прогулка у озера.", "Morning departure, Saty village, lakeside walk.")),
                Triple(2, L("Көлсай-2 және қайту", "Кольсай-2 и возвращение", "Kolsai-2 and return"), L("Жоғары көлге жаяу шығу, түскі ас, Алматыға оралу.", "Пеший подъём к верхнему озеру и возвращение в Алматы.", "Hike to the upper lake and return to Almaty."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Гид", "Гид", "Guide"), L("Түскі ас", "Обед", "Lunch"), L("Сақтандыру", "Страховка", "Insurance")),
            excluded = listOf(L("Кешкі ас", "Ужин", "Dinner"), L("Жеке шығындар", "Личные расходы", "Personal expenses")),
            packing = listOf(L("Жайлы аяқ киім", "Удобная обувь", "Comfortable shoes"), L("Желқағар", "Ветровка", "Windbreaker"), L("Су", "Вода", "Water")),
            safety = listOf(L("Жолдан шықпаңыз", "Не сходите с тропы", "Stay on the trail"), L("Суға тереңге түспеңіз", "Не заплывайте далеко", "Do not swim far")),
            organizer = Organizers.nomad,
            spots = 12,
            dates = dates("2026-06-12", "2026-06-19", "2026-06-26", "2026-07-03"),
            popular = true,
            offer = true
        ),
        tour(
            id = "charyn",
            name = L("Шарын шатқалы", "Чарынский каньон", "Charyn Canyon"),
            regionId = Region.ALMATY_REGION,
            categoryId = Category.NATURE,
            daysCount = 1,
            price = 25_000,
            rating = 4.8f,
            reviews = 210,
            images = img(
                "charyn",
                "https://images.unsplash.com/photo-1474044159687-1ee9f3a51722?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1509316785289-025f5b846b35?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Шарын шатқалы — Қазақстанның «кіші Гранд-Каньоны». Қызыл жыныстар, Әнші шатқал және Шарын өзенінің жағасы бір күндік сапарға тамаша.",
                "Чарынский каньон называют маленьким Гранд-Каньоном Казахстана: красные скалы, Долина замков и река Чарын.",
                "Charyn Canyon is Kazakhstan's 'little Grand Canyon' — red cliffs, the Valley of Castles and the Charyn River in one day."
            ),
            lat = 43.3500, lng = 79.0800,
            location = L("Шарын, Алматы облысы", "Чарын, Алматинская область", "Charyn, Almaty Region"),
            program = days(
                Triple(1, L("Әнші шатқал", "Долина замков", "Valley of Castles"), L("Таңертең шығу, шатқалда серуен, өзен жағасында демалыс, кешке Алматы.", "Выезд утром, прогулка по каньону, отдых у реки, возвращение вечером.", "Morning drive, canyon walk, riverside rest, evening return."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Гид", "Гид", "Guide"), L("Кіру билеті", "Входной билет", "Park ticket")),
            excluded = listOf(L("Тамақ", "Питание", "Meals")),
            packing = listOf(L("Бас киім", "Головной убор", "Hat"), L("Күннен қорғаныс", "Защита от солнца", "Sun protection"), L("Су", "Вода", "Water")),
            safety = listOf(L("Жыра жиегіне жақындамаңыз", "Не подходите к обрыву", "Stay away from cliff edges")),
            organizer = Organizers.nomad,
            spots = 18,
            dates = dates("2026-05-16", "2026-05-23", "2026-05-30", "2026-06-06"),
            popular = true
        ),
        tour(
            id = "burabay",
            name = L("Бурабай", "Бурабай", "Burabay"),
            regionId = Region.AKMOLA,
            categoryId = Category.REST,
            daysCount = 3,
            price = 85_000,
            rating = 4.8f,
            reviews = 176,
            images = img(
                "burabay",
                "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Бурабай — Ақмола облысының інжуі. Көкжелек көлі, Жұмбақтас және орманды жоталар демалыс пен серуенге арналған.",
                "Бурабай — жемчужина Акмолинской области: озеро Боровое, Жумбактас и лесные гряды для спокойного отдыха.",
                "Burabay is Akmola's gem: Lake Borovoe, Zhumbaktas rock and forested ridges for a relaxed getaway."
            ),
            lat = 53.0870, lng = 70.3140,
            location = L("Бурабай, Ақмола облысы", "Бурабай, Акмолинская область", "Burabay, Akmola Region"),
            program = days(
                Triple(1, L("Астана — Бурабай", "Астана — Бурабай", "Astana — Burabay"), L("Көл жағасына орналасу, кешкі серуен.", "Размещение у озера и вечерняя прогулка.", "Check-in by the lake and an evening stroll.")),
                Triple(2, L("Жұмбақтас және Оқжетпес", "Жумбактас и Окжетпес", "Zhumbaktas and Okzhetpes"), L("Қайық, шолу алаңдары, жергілікті ас.", "Лодка, смотровые площадки, местная кухня.", "Boat ride, viewpoints and local food.")),
                Triple(3, L("Орман соқпағы", "Лесная тропа", "Forest trail"), L("Таңғы серуен және Астанаға қайту.", "Утренняя прогулка и возвращение в Астану.", "Morning walk and return to Astana."))
            ),
            included = listOf(L("Қонақүй", "Отель", "Hotel"), L("Таңғы ас", "Завтрак", "Breakfast"), L("Көлік", "Транспорт", "Transport")),
            excluded = listOf(L("Қайық жеке төлем", "Лодка отдельно", "Boat ride extra")),
            packing = listOf(L("Жүзу киімі", "Купальник", "Swimwear"), L("Жайлы киім", "Удобная одежда", "Comfortable clothes")),
            safety = listOf(L("Көлде балаларды қадағалаңыз", "Следите за детьми у воды", "Watch children near the water")),
            organizer = Organizers.steppe,
            spots = 16,
            dates = dates("2026-06-05", "2026-06-12", "2026-06-20", "2026-07-04"),
            popular = true
        ),
        tour(
            id = "bozzhyra",
            name = L("Бозжыра шатқалы", "Каньон Бозжыра", "Bozzhyra Canyon"),
            regionId = Region.MANGYSTAU,
            categoryId = Category.NATURE,
            daysCount = 3,
            price = 145_000,
            rating = 4.9f,
            reviews = 94,
            images = img(
                "bozzhyra",
                "https://images.unsplash.com/photo-1509316785289-025f5b846b35?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1474044159687-1ee9f3a51722?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1483728642387-6c3bdd6c93e5?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Бозжыра — Маңғыстаудың ғарыштай көрінісі. Ақ шоқылар, тік жарлар және түнгі жұлдыздар экспедиция әуесқойларына арналған.",
                "Бозжыра — инопланетные пейзажи Мангистау: белые пики, обрывы и звёздное небо для любителей экспедиций.",
                "Bozzhyra feels otherworldly: white peaks, sheer cliffs and a sky full of stars for expedition lovers."
            ),
            lat = 44.2520, lng = 54.0700,
            location = L("Бозжыра, Маңғыстау", "Бозжыра, Мангистау", "Bozzhyra, Mangystau"),
            program = days(
                Triple(1, L("Ақтау — Бозжыра", "Актау — Бозжыра", "Aktau — Bozzhyra"), L("Жол бойындағы үстірттер, лагерь құру.", "Плато по пути и установка лагеря.", "Plateau drive and camp setup.")),
                Triple(2, L("Үлкен Бозжыра", "Большая Бозжыра", "Greater Bozzhyra"), L("Шолу нүктелері, күн батуы.", "Смотровые точки и закат.", "Viewpoints and sunset.")),
                Triple(3, L("Қайту", "Возвращение", "Return"), L("Таңғы фотосессия және Ақтауға оралу.", "Утренняя съёмка и возвращение в Актау.", "Sunrise photos and return to Aktau."))
            ),
            included = listOf(L("Жол талғамайтын көлік", "Внедорожник", "Off-road vehicle"), L("Палатқа", "Палатка", "Tent"), L("Ас", "Питание", "Meals")),
            excluded = listOf(L("Авиабилет", "Авиабилет", "Airfare")),
            packing = listOf(L("Жылы киім", "Тёплая одежда", "Warm clothes"), L("Фонарь", "Фонарь", "Headlamp")),
            safety = listOf(L("Жар жиегінде сақ болыңыз", "Осторожно у обрывов", "Be careful near cliffs")),
            organizer = Organizers.caspian,
            spots = 8,
            dates = dates("2026-05-08", "2026-05-22", "2026-09-04", "2026-09-18"),
            popular = true,
            offer = true
        ),
        tour(
            id = "turkistan",
            name = L("Түркістан және Ясауи кесенесі", "Туркестан и мавзолей Ясави", "Turkistan & Yasawi Mausoleum"),
            regionId = Region.TURKISTAN,
            categoryId = Category.HISTORY,
            daysCount = 2,
            price = 55_000,
            rating = 4.9f,
            reviews = 154,
            images = img(
                "turkistan",
                "https://images.unsplash.com/photo-1609137144813-7d9921338f24?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1581873372796-635b67ca2008?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1578894381163-e72c17f2d45f?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Түркістан — Қазақ хандығының рухани астанасы. Қожа Ахмет Ясауи кесенесі ЮНЕСКО мұрасы және киелі зиярат орны.",
                "Туркестан — духовная столица Казахского ханства. Мавзолей Ходжи Ахмеда Ясави — наследие ЮНЕСКО.",
                "Turkistan is the spiritual capital of the Kazakh Khanate. The Khoja Ahmed Yasawi Mausoleum is a UNESCO World Heritage site."
            ),
            lat = 43.2976, lng = 68.2708,
            location = L("Түркістан", "Туркестан", "Turkistan"),
            program = days(
                Triple(1, L("Кесене және кешен", "Мавзолей и комплекс", "Mausoleum complex"), L("Экскурсия, мұражай, кешкі алаң.", "Экскурсия, музей, вечерняя площадь.", "Guided tour, museum and evening square.")),
                Triple(2, L("Отырар мұрасы", "Наследие Отрара", "Otrar heritage"), L("Қала тарихы және қайту.", "История города и возвращение.", "City history and departure."))
            ),
            included = listOf(L("Гид", "Гид", "Guide"), L("Кіру билеттері", "Билеты", "Tickets"), L("Қонақүй", "Отель", "Hotel")),
            excluded = listOf(L("Түскі ас", "Обед", "Lunch")),
            packing = listOf(L("Жабық киім", "Закрытая одежда", "Modest clothing")),
            safety = listOf(L("Киелі жерде тәртіп сақтаңыз", "Соблюдайте тишину", "Remain respectful on sacred grounds")),
            organizer = Organizers.steppe,
            spots = 20,
            dates = dates("2026-04-18", "2026-05-09", "2026-05-23", "2026-06-13"),
            popular = true
        ),
        tour(
            id = "altynemel",
            name = L("Алтын-Емел ұлттық паркі", "Нацпарк Алтын-Эмель", "Altyn-Emel National Park"),
            regionId = Region.ZHETISU,
            categoryId = Category.PARKS,
            daysCount = 2,
            price = 75_000,
            rating = 4.7f,
            reviews = 88,
            images = img(
                "altynemel",
                "https://images.unsplash.com/photo-1509316785289-025f5b846b35?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Алтын-Емелде Әнші құм, Ақтау таулары және ежелгі қорғандар бар. Жел соққанда құм ән салады.",
                "В Алтын-Эмеле поющие барханы, горы Актау и древние курганы. Песок звучит на ветру.",
                "Altyn-Emel is home to the Singing Dune, Aktau mountains and ancient burial mounds. The sand hums in the wind."
            ),
            lat = 43.8600, lng = 78.5700,
            location = L("Алтын-Емел, Жетісу", "Алтын-Эмель, Жетысу", "Altyn-Emel, Zhetisu"),
            program = days(
                Triple(1, L("Әнші құм", "Поющий бархан", "Singing Dune"), L("Құмға шығу, күн батуы.", "Подъём на бархан и закат.", "Climb the dune and watch sunset.")),
                Triple(2, L("Ақтау таулары", "Горы Актау", "Aktau mountains"), L("Түсті жыныстар және қайту.", "Цветные породы и возвращение.", "Colorful ridges and return."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Парк билеті", "Билет в парк", "Park ticket"), L("Гид", "Гид", "Guide")),
            excluded = listOf(L("Түнгі қонақүй", "Ночёвка", "Overnight stay extra if upgraded")),
            packing = listOf(L("Жабық аяқ киім", "Закрытая обувь", "Closed shoes"), L("Шүберек", "Платок", "Scarf")),
            safety = listOf(L("Құмда аяқ киіммен жүріңіз", "Ходите в обуви", "Keep shoes on in hot sand")),
            organizer = Organizers.nomad,
            spots = 10,
            dates = dates("2026-05-02", "2026-05-16", "2026-09-12", "2026-09-26")
        ),
        tour(
            id = "kaindy",
            name = L("Қайыңды көлі", "Озеро Каинды", "Kaindy Lake"),
            regionId = Region.ALMATY_REGION,
            categoryId = Category.LAKES,
            daysCount = 2,
            price = 60_000,
            rating = 4.9f,
            reviews = 119,
            images = img(
                "kaindy",
                "https://images.unsplash.com/photo-1432405972618-c60b0225b8c9?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Қайыңды — су астындағы шыршалы көл. 1911 жылғы көшкіннен кейін пайда болған бұл көл әлемдегі ең ерекше орындардың бірі.",
                "Каинды — озеро с затопленным еловым лесом, возникшее после оползня 1911 года.",
                "Kaindy is a drowned spruce forest lake formed after a 1911 landslide — one of the world's most unusual landscapes."
            ),
            lat = 42.9850, lng = 78.4650,
            location = L("Қайыңды, Алматы облысы", "Каинды, Алматинская область", "Kaindy, Almaty Region"),
            program = days(
                Triple(1, L("Көлсай жолы", "Дорога через Кольсай", "Via Kolsai"), L("Тау жолы, Қайыңдыға жету.", "Горная дорога к Каинды.", "Mountain road to Kaindy.")),
                Triple(2, L("Көл және қайту", "Озеро и возвращение", "Lake and return"), L("Жағалауда серуен, фото, Алматы.", "Прогулка, фото, возврат в Алматы.", "Shore walk, photos, return to Almaty."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Гид", "Гид", "Guide")),
            excluded = listOf(L("Жылқымен серуен", "Конная прогулка", "Horse ride")),
            packing = listOf(L("Жылы куртка", "Тёплая куртка", "Warm jacket")),
            safety = listOf(L("Суға түспеңіз", "Не входите в воду", "Do not enter the cold water")),
            organizer = Organizers.nomad,
            spots = 10,
            dates = dates("2026-06-14", "2026-06-21", "2026-07-05", "2026-07-19"),
            popular = true
        ),
        tour(
            id = "medeu",
            name = L("Медеу және Шымбұлақ", "Медеу и Шымбулак", "Medeu & Shymbulak"),
            regionId = Region.ALMATY_CITY,
            categoryId = Category.MOUNTAINS,
            daysCount = 1,
            price = 30_000,
            rating = 4.8f,
            reviews = 240,
            images = img(
                "medeu",
                "https://images.unsplash.com/photo-1483728642387-6c3bdd6c93e5?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Медеу мұз айдыны мен Шымбұлақ курорты Алматының тау беткейінде. Канат жолы, тау ауасы және қала көрінісі.",
                "Каток Медеу и курорт Шымбулак на склонах Алматы: канатная дорога, горный воздух и вид на город.",
                "Medeu ice rink and Shymbulak resort sit above Almaty — cable cars, mountain air and city views."
            ),
            lat = 43.1570, lng = 77.0590,
            location = L("Медеу, Алматы", "Медеу, Алматы", "Medeu, Almaty"),
            program = days(
                Triple(1, L("Медеу — Шымбұлақ", "Медеу — Шымбулак", "Medeu — Shymbulak"), L("Канат жолы, шолу алаңы, қалаға қайту.", "Канатка, смотровая, возвращение в город.", "Cable car, viewpoint, return to the city."))
            ),
            included = listOf(L("Канат жолы", "Канатная дорога", "Cable car"), L("Гид", "Гид", "Guide")),
            excluded = listOf(L("Мұз айдыны", "Каток", "Ice rink ticket")),
            packing = listOf(L("Жылы киім", "Тёплая одежда", "Warm clothes")),
            safety = listOf(L("Тау жолдарында абайлаңыз", "Осторожно на тропах", "Watch your step on mountain paths")),
            organizer = Organizers.nomad,
            spots = 25,
            dates = dates("2026-01-10", "2026-02-14", "2026-06-07", "2026-07-11"),
            popular = true
        ),
        tour(
            id = "baiterek",
            name = L("Бәйтерек және Астана қаласы", "Байтерек и Астана", "Baiterek & Astana"),
            regionId = Region.ASTANA,
            categoryId = Category.CITIES,
            daysCount = 1,
            price = 20_000,
            rating = 4.6f,
            reviews = 301,
            images = img(
                "baiterek",
                "https://images.unsplash.com/photo-1477959858617-67f85cf4f1df?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1480714378408-67cf0d13bc1b?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1449824913935-59a10b8d2000?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Астананың символы Бәйтерек, Хан Шатыр және Есіл жағалауы — бір күндік қалалық тур.",
                "Символ Астаны Байтерек, Хан Шатыр и набережная Есиля — обзорный городской тур.",
                "Astana's Baiterek tower, Khan Shatyr and the Yesil riverfront in a one-day city tour."
            ),
            lat = 51.1283, lng = 71.4305,
            location = L("Астана", "Астана", "Astana"),
            program = days(
                Triple(1, L("Қала орталығы", "Центр города", "City center"), L("Бәйтерек, мұражайлар, Хан Шатыр.", "Байтерек, музеи, Хан Шатыр.", "Baiterek, museums and Khan Shatyr."))
            ),
            included = listOf(L("Гид", "Гид", "Guide"), L("Кіру билеті", "Билет", "Tower ticket")),
            excluded = listOf(L("Түскі ас", "Обед", "Lunch")),
            packing = listOf(L("Жайлы аяқ киім", "Удобная обувь", "Comfortable shoes")),
            safety = listOf(L("Жолдан өткенде сақ болыңыз", "Соблюдайте ПДД", "Use pedestrian crossings")),
            organizer = Organizers.steppe,
            spots = 30,
            dates = dates("2026-04-12", "2026-05-03", "2026-05-17", "2026-06-01")
        ),
        tour(
            id = "bayanaul",
            name = L("Баянауыл ұлттық паркі", "Баянаульский нацпарк", "Bayanaul National Park"),
            regionId = Region.PAVLODAR,
            categoryId = Category.PARKS,
            daysCount = 3,
            price = 90_000,
            rating = 4.8f,
            reviews = 77,
            images = img(
                "bayanaul",
                "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Баянауыл — гранитті жоталар, Жасыбай көлі және таза қарағайлы орман. Солтүстік Қазақстанның ең әдемі парктерінің бірі.",
                "Баянаул — гранитные гряды, озеро Жасыбай и сосновый бор. Один из красивейших парков севера Казахстана.",
                "Bayanaul offers granite ridges, Lake Zhasybay and pine forest — one of northern Kazakhstan's finest parks."
            ),
            lat = 50.7900, lng = 75.7000,
            location = L("Баянауыл, Павлодар облысы", "Баянаул, Павлодарская область", "Bayanaul, Pavlodar Region"),
            program = days(
                Triple(1, L("Жасыбай", "Жасыбай", "Zhasybay"), L("Көлге орналасу, кешкі шомылу.", "Размещение у озера, вечернее купание.", "Lakeside check-in and an evening swim.")),
                Triple(2, L("Тау соқпақтары", "Горные тропы", "Mountain trails"), L("Кемпіртас және шолу нүктелері.", "Кемпиртас и смотровые.", "Kempir tas rock and viewpoints.")),
                Triple(3, L("Қайту", "Возвращение", "Return"), L("Таңғы серуен және жол.", "Утренняя прогулка и дорога.", "Morning walk and departure."))
            ),
            included = listOf(L("Тұрғын үй", "Проживание", "Stay"), L("Көлік", "Транспорт", "Transport"), L("Гид", "Гид", "Guide")),
            excluded = listOf(L("Жеке экскурсиялар", "Личные экскурсии", "Optional side trips")),
            packing = listOf(L("Жүзу киімі", "Купальник", "Swimwear"), L("Репеллент", "Репеллент", "Insect repellent")),
            safety = listOf(L("Орманда жалғыз қалмаңыз", "Не уходите в лес в одиночку", "Do not hike alone")),
            organizer = Organizers.steppe,
            spots = 14,
            dates = dates("2026-06-18", "2026-07-02", "2026-07-16", "2026-08-06")
        ),
        tour(
            id = "katon",
            name = L("Катонқарағай", "Катон-Карагай", "Katon-Karagay"),
            regionId = Region.EAST_KZ,
            categoryId = Category.MOUNTAINS,
            daysCount = 5,
            price = 180_000,
            rating = 4.9f,
            reviews = 62,
            images = img(
                "katon",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1469474968028-56623f02e42e?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1483728642387-6c3bdd6c93e5?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Катонқарағай — Алтайдың қазақ бөлігі. Рахман бұлақтары, Белуха көрінісі және тың орман — ұзақ экспедиция.",
                "Катон-Карагай — казахский Алтай: Рахмановские ключи, виды на Белуху и девственный лес.",
                "Katon-Karagay is the Kazakh Altai: Rakhman springs, Belukha views and untouched forest on a five-day expedition."
            ),
            lat = 49.1670, lng = 85.6170,
            location = L("Катонқарағай, ШҚО", "Катон-Карагай, ВКО", "Katon-Karagay, East Kazakhstan"),
            program = days(
                Triple(1, L("Өскемен — Катон", "Усть-Каменогорск — Катон", "Oskemen — Katon"), L("Тау жолы, орналасу.", "Горная дорога и размещение.", "Mountain road and check-in.")),
                Triple(2, L("Рахман бұлақтары", "Рахмановские ключи", "Rakhman springs"), L("Термалды су, орман.", "Термы и лес.", "Thermal springs and forest.")),
                Triple(3, L("Көлдер", "Озёра", "Lakes"), L("Жаяу маршрут.", "Пеший маршрут.", "Day hike.")),
                Triple(4, L("Алтай жотасы", "Хребет Алтая", "Altai ridge"), L("Шолу нүктесі.", "Смотровая точка.", "Ridge viewpoint.")),
                Triple(5, L("Қайту", "Возвращение", "Return"), L("Өскеменге оралу.", "Возвращение в Усть-Каменогорск.", "Return to Oskemen."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Тұрғын үй", "Проживание", "Stay"), L("Ас", "Питание", "Meals"), L("Гид", "Гид", "Guide")),
            excluded = listOf(L("Жеке жабдық", "Личное снаряжение", "Personal gear")),
            packing = listOf(L("Трекинг аяқ киімі", "Треккинговая обувь", "Hiking boots"), L("Жаңбырқағар", "Дождевик", "Rain jacket")),
            safety = listOf(L("Ауа райын қадағалаңыз", "Следите за погодой", "Watch the weather"), L("Гидтен қалмаңыз", "Не отставайте от гида", "Stay with the guide")),
            organizer = Organizers.altai,
            spots = 8,
            dates = dates("2026-07-06", "2026-07-20", "2026-08-03", "2026-08-17"),
            popular = true,
            offer = true
        ),
        tour(
            id = "tamgaly",
            name = L("Тамғалы тас", "Тамгалы-Тас", "Tamgaly Tas"),
            regionId = Region.ALMATY_REGION,
            categoryId = Category.HISTORY,
            daysCount = 1,
            price = 22_000,
            rating = 4.7f,
            reviews = 83,
            images = img(
                "tamgaly",
                "https://images.unsplash.com/photo-1551632811-561732d1e306?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1509316785289-025f5b846b35?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Тамғалы тас — Іле өзені жағасындағы ежелгі петроглифтер. Будда бейнелері мен руналық жазулар тарих әуесқойларына арналған.",
                "Тамгалы-Тас — древние петроглифы на берегу Или: образы Будды и рунические надписи.",
                "Tamgaly Tas holds ancient petroglyphs on the Ili riverbank — Buddha images and runic inscriptions for history lovers."
            ),
            lat = 44.0610, lng = 76.9950,
            location = L("Тамғалы тас, Алматы облысы", "Тамгалы-Тас, Алматинская область", "Tamgaly Tas, Almaty Region"),
            program = days(
                Triple(1, L("Петроглифтер", "Петроглифы", "Petroglyphs"), L("Жартас суреттері, өзен жағасы, қайту.", "Наскальные рисунки, берег реки, возвращение.", "Rock art, riverbank and return."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Гид-тарихшы", "Гид-историк", "Historian guide")),
            excluded = listOf(L("Тамақ", "Питание", "Meals")),
            packing = listOf(L("Бас киім", "Головной убор", "Hat"), L("Су", "Вода", "Water")),
            safety = listOf(L("Жартасқа шықпаңыз", "Не лезьте на скалы", "Do not climb the carved rocks")),
            organizer = Organizers.nomad,
            spots = 16,
            dates = dates("2026-04-25", "2026-05-09", "2026-05-23", "2026-06-06")
        )
    )

    val reviews: List<Review> = tours.flatMap { tour -> demoReviews(tour.id, tour.rating) }

    private fun tour(
        id: String,
        name: LocalizedText,
        regionId: String,
        categoryId: String,
        daysCount: Int,
        price: Int,
        rating: Float,
        reviews: Int,
        images: List<TourImage>,
        description: LocalizedText,
        lat: Double,
        lng: Double,
        location: LocalizedText,
        program: List<TourDay>,
        included: List<LocalizedText>,
        excluded: List<LocalizedText>,
        packing: List<LocalizedText>,
        safety: List<LocalizedText>,
        organizer: Organizer,
        spots: Int,
        dates: List<String>,
        popular: Boolean = false,
        offer: Boolean = false
    ) = Tour(
        id = id,
        name = name,
        regionId = regionId,
        categoryId = categoryId,
        durationDays = daysCount,
        pricePerPerson = price,
        rating = rating,
        reviewCount = reviews,
        images = images,
        description = description,
        latitude = lat,
        longitude = lng,
        locationName = location,
        program = program,
        included = included,
        excluded = excluded,
        packingList = packing,
        safetyRules = safety,
        organizer = organizer,
        availableSpots = spots,
        availableDates = dates,
        maxGroupSize = spots + 4,
        isPopular = popular,
        isSpecialOffer = offer
    )

    private fun demoReviews(tourId: String, base: Float): List<Review> {
        val authors = listOf(
            Triple("Алина С.", "https://images.unsplash.com/photo-1544005313-94ddf0286df2?auto=format&fit=crop&w=200&q=80", L("Керемет тур! Табиғат таңғалдырды.", "Отличный тур, природа восхитила.", "Amazing tour, the nature was stunning.")),
            Triple("Ерлан Қ.", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=200&q=80", L("Гид кәсіби, ұйымдастыру жақсы.", "Гид профессиональный, всё чётко.", "Professional guide and smooth organization.")),
            Triple("Мария П.", "https://images.unsplash.com/photo-1529626455594-4ff0802cfb7e?auto=format&fit=crop&w=200&q=80", L("Отбасымен бардық, балаларға ұнады.", "Ездили семьёй, детям понравилось.", "We went as a family and the kids loved it.")),
            Triple("Нұрлан Б.", "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?auto=format&fit=crop&w=200&q=80", L("Фотоға өте қолайлы орын.", "Место очень фотогеничное.", "An incredibly photogenic place.")),
            Triple("Sara K.", "https://images.unsplash.com/photo-1524504388940-b1c1722653e1?auto=format&fit=crop&w=200&q=80", L("Қайта барғым келеді.", "Хочу поехать ещё раз.", "I want to go again."))
        )
        return authors.mapIndexed { index, (name, avatar, text) ->
            Review(
                id = "$tourId-rev-$index",
                tourId = tourId,
                userId = "demo-reviewer-$index",
                userName = name,
                userAvatar = avatar,
                rating = (base - (index % 2) * 0.2f).toInt().coerceIn(4, 5),
                text = text,
                createdAt = 1_720_000_000_000L + index * 86_400_000L,
                photoUri = if (index == 0) "https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=800&q=80" else ""
            )
        }
    }
}
