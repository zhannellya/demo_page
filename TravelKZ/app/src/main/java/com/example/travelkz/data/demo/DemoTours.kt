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

private fun dates(vararg values: String) =
    com.example.travelkz.utils.BookingDates.extendThrough2027(values.toList())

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
            id = "khantengri",
            name = L("Хан Тәңірі экспедициясы", "Экспедиция Хан-Тенгри", "Khan Tengri expedition"),
            regionId = Region.ALMATY_REGION,
            categoryId = Category.MOUNTAINS,
            daysCount = 7,
            price = 320_000,
            rating = 4.9f,
            reviews = 41,
            images = img(
                "khantengri",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1483728642387-6c3bdd6c93e5?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Хан Тәңірі — Тянь-Шаньның ең әдемі шыңдарының бірі. Базалық лагерь, мұздықтар және 7000 метрге жуық биіктік. Тек тәжірибелі альпинистерге.",
                "Хан-Тенгри — один из красивейших пиков Тянь-Шаня: базовый лагерь, ледники и почти 7000 метров. Для опытных альпинистов.",
                "Khan Tengri is one of the Tian Shan's most striking peaks — base camp, glaciers and nearly 7,000 m. For experienced climbers."
            ),
            lat = 42.2106, lng = 80.1754,
            location = L("Хан Тәңірі, Алматы облысы", "Хан-Тенгри, Алматинская область", "Khan Tengri, Almaty Region"),
            program = days(
                Triple(1, L("Қарқара", "Каркара", "Karkara"), L("Жиын, жүк, шекаралық аймақ.", "Сбор, груз, приграничная зона.", "Gathering, gear and the border zone.")),
                Triple(2, L("Базалық лагерь", "Базовый лагерь", "Base camp"), L("Мұздыққа көшу.", "Переход к леднику.", "Move onto the glacier.")),
                Triple(3, L("Акклиматизация", "Акклиматизация", "Acclimatization"), L("Жоғары лагерьге шығу.", "Выход в высокий лагерь.", "Climb to a high camp.")),
                Triple(4, L("Жота", "Гребень", "Ridge"), L("Техникалық учаске.", "Технический участок.", "Technical ridge section.")),
                Triple(5, L("Шолу", "Обзор", "Viewpoint"), L("Хан Тәңірі көрінісі.", "Вид на Хан-Тенгри.", "Khan Tengri viewpoint.")),
                Triple(6, L("Түсу", "Спуск", "Descent"), L("Базаға оралу.", "Возврат в базу.", "Return to base.")),
                Triple(7, L("Қайту", "Возвращение", "Return"), L("Алматыға жол.", "Дорога в Алматы.", "Road back to Almaty."))
            ),
            included = listOf(L("Гид-альпинист", "Гид-альпинист", "Climbing guide"), L("Палатка", "Палатки", "Tents"), L("Ас", "Питание", "Meals"), L("Рация", "Рации", "Radios")),
            excluded = listOf(L("Жеке жабдық", "Личное снаряжение", "Personal climbing gear"), L("Сақтандыру plus", "Расширенная страховка", "Extra insurance")),
            packing = listOf(L("Мысықтар", "Кошки", "Crampons"), L("Шлем", "Каска", "Helmet"), L("Пуховик", "Пуховик", "Down jacket")),
            safety = listOf(L("Тек гидпен жүріңіз", "Только с гидом", "Stay with the guide"), L("Биіктік ауруын қадағалаңыз", "Следите за высотной болезнью", "Watch for altitude sickness")),
            organizer = Organizers.altai,
            spots = 6,
            dates = dates("2027-07-10", "2027-07-24", "2027-08-07"),
            popular = true
        ),
        tour(
            id = "bigalmaty",
            name = L("Үлкен Алматы шыңы", "Пик Большой Алматинский", "Big Almaty Peak"),
            regionId = Region.ALMATY_CITY,
            categoryId = Category.MOUNTAINS,
            daysCount = 1,
            price = 28_000,
            rating = 4.8f,
            reviews = 156,
            images = img(
                "bigalmaty",
                "https://images.unsplash.com/photo-1469474968028-56623f02e42e?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1483728642387-6c3bdd6c93e5?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Үлкен Алматы шыңы (3684 м) — қала маңындағы классикалық трек. Үлкен Алматы көлінен басталып, альпілік шалғындар мен қарлы жотаға шығады.",
                "Пик Большой Алматинский (3684 м) — классический трек у города: от БАО через альпийские луга к снежному гребню.",
                "Big Almaty Peak (3,684 m) is a classic day trek from Big Almaty Lake through alpine meadows to a snowy ridge."
            ),
            lat = 43.0500, lng = 76.9850,
            location = L("Үлкен Алматы көлі, Алматы", "БАО, Алматы", "Big Almaty Lake, Almaty"),
            program = days(
                Triple(1, L("Көл — шың — қала", "Озеро — пик — город", "Lake — peak — city"), L("Таңертең шығу, 6–8 сағат трек, кешке Алматы.", "Утренний старт, 6–8 часов трека, вечером город.", "Morning start, 6–8 hour trek, evening return."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Гид", "Гид", "Guide")),
            excluded = listOf(L("Тамақ", "Питание", "Meals")),
            packing = listOf(L("Трекинг таяқшалары", "Палки", "Trekking poles"), L("Желқағар", "Ветровка", "Windbreaker"), L("Су 1.5 л", "Вода 1.5 л", "1.5 L water")),
            safety = listOf(L("Ауа райы тез өзгереді", "Погода меняется быстро", "Weather changes fast"), L("Жолдан шықпаңыз", "Не сходите с тропы", "Stay on the trail")),
            organizer = Organizers.nomad,
            spots = 12,
            dates = dates("2026-12-20", "2027-05-15", "2027-06-12", "2027-07-10"),
            popular = true
        ),
        tour(
            id = "turgen",
            name = L("Түрген шатқалы және сарқырамалар", "Ущелье Тургень", "Turgen Gorge"),
            regionId = Region.ALMATY_REGION,
            categoryId = Category.MOUNTAINS,
            daysCount = 2,
            price = 45_000,
            rating = 4.7f,
            reviews = 98,
            images = img(
                "turgen",
                "https://images.unsplash.com/photo-1432405972618-c60b0225b8c9?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Түрген — Іле Алатауындағы жасыл шатқал. Аюлы сарқырама, ыстық бұлақтар және тау өзенінің бойымен серуен.",
                "Тургень — зелёное ущелье Иле Алатау: Медвежий водопад, горячие источники и тропа вдоль горной реки.",
                "Turgen is a green Ile Alatau gorge with Bear waterfall, hot springs and a river trail."
            ),
            lat = 43.2667, lng = 77.6000,
            location = L("Түрген, Алматы облысы", "Тургень, Алматинская область", "Turgen, Almaty Region"),
            program = days(
                Triple(1, L("Сарқырама", "Водопад", "Waterfall"), L("Аюлы сарқырамаға жаяу шығу, кешкі асу.", "Пеший выход к Медвежьему водопаду.", "Hike to Bear waterfall and overnight.")),
                Triple(2, L("Бұлақтар және қайту", "Источники и возврат", "Springs and return"), L("Ыстық бұлақ, Алматыға оралу.", "Горячие ключи и дорога в Алматы.", "Hot springs and return to Almaty."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Гид", "Гид", "Guide"), L("Тұрғын үй", "Проживание", "Stay")),
            excluded = listOf(L("Кешкі ас", "Ужин", "Dinner")),
            packing = listOf(L("Жаңбырқағар", "Дождевик", "Rain jacket"), L("Резеңке етік", "Резиновые сапоги", "Rubber boots")),
            safety = listOf(L("Тас жолда абайлаңыз", "Осторожно на мокрых камнях", "Watch wet rocks")),
            organizer = Organizers.nomad,
            spots = 14,
            dates = dates("2027-05-08", "2027-05-22", "2027-06-05", "2027-06-19")
        ),
        tour(
            id = "tuyuksu",
            name = L("Тұйықсу мұздығы", "Ледник Туюк-Су", "Tuyuksu Glacier"),
            regionId = Region.ALMATY_CITY,
            categoryId = Category.MOUNTAINS,
            daysCount = 2,
            price = 55_000,
            rating = 4.8f,
            reviews = 74,
            images = img(
                "tuyuksu",
                "https://images.unsplash.com/photo-1483728642387-6c3bdd6c93e5?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Тұйықсу — Шымбұлақ үстіндегі мұздық. Альпілік лагерь, қарлы асу және Алматының ең жақын мұздық пейзажы.",
                "Туюк-Су — ледник над Шымбулаком: альпийский лагерь, снежный перевал и ближайший ледниковый пейзаж Алматы.",
                "Tuyuksu is the glacier above Shymbulak — alpine hut, snow pass and Almaty's closest ice landscape."
            ),
            lat = 43.0505, lng = 77.0800,
            location = L("Тұйықсу, Алматы", "Туюк-Су, Алматы", "Tuyuksu, Almaty"),
            program = days(
                Triple(1, L("Шымбұлақ — лагерь", "Шымбулак — лагерь", "Shymbulak — hut"), L("Канат жолы, мұздыққа жаяу.", "Канатка и подход к леднику.", "Cable car and glacier approach.")),
                Triple(2, L("Мұздық және қайту", "Ледник и возврат", "Glacier and return"), L("Мұз үстінде серуен, қалаға оралу.", "Прогулка по льду, возврат в город.", "Ice walk and return to the city."))
            ),
            included = listOf(L("Канат жолы", "Канатная дорога", "Cable car"), L("Гид", "Гид", "Guide"), L("Каска", "Каска", "Helmet")),
            excluded = listOf(L("Мысықтар жалға алу", "Аренда кошек", "Crampon rental")),
            packing = listOf(L("Күннен қорғаныс", "Защита от солнца", "Sun protection"), L("Жылы қолғап", "Перчатки", "Gloves")),
            safety = listOf(L("Жрықтарға жақындамаңыз", "Не подходите к трещинам", "Stay away from crevasses")),
            organizer = Organizers.nomad,
            spots = 10,
            dates = dates("2027-06-06", "2027-06-20", "2027-07-04", "2027-07-18"),
            popular = true
        ),
        tour(
            id = "zhongar",
            name = L("Жоңғар Алатауы", "Джунгарский Алатау", "Zhongar Alatau"),
            regionId = Region.ZHETISU,
            categoryId = Category.MOUNTAINS,
            daysCount = 4,
            price = 140_000,
            rating = 4.8f,
            reviews = 53,
            images = img(
                "zhongar",
                "https://images.unsplash.com/photo-1469474968028-56623f02e42e?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1500534314209-a25ddb2bd429?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Жоңғар Алатауы — Жетісудағы жабайы жота. Көлдер, мұздықтар және сирек туристер. Тың табиғатқа арналған төрт күндік жорық.",
                "Джунгарский Алатау — дикий хребет Жетысу: озёра, ледники и мало туристов. Четыре дня по нетронутой природе.",
                "Zhongar Alatau is Zhetisu's wild range — lakes, glaciers and few tourists on a four-day trek."
            ),
            lat = 45.0500, lng = 80.0000,
            location = L("Жоңғар Алатауы, Жетісу", "Джунгарский Алатау, Жетысу", "Zhongar Alatau, Zhetisu"),
            program = days(
                Triple(1, L("Талдықорған — лагерь", "Талдыкорган — лагерь", "Taldykorgan — camp"), L("Тау жолы, алғашқы лагерь.", "Горная дорога и первый лагерь.", "Mountain road and first camp.")),
                Triple(2, L("Көлдер", "Озёра", "Lakes"), L("Жоғары көлдерге шығу.", "Подъём к верхним озёрам.", "Hike to the upper lakes.")),
                Triple(3, L("Жота", "Хребет", "Ridge"), L("Шолу нүктесі, мұздық.", "Смотровая и ледник.", "Ridge viewpoint and glacier.")),
                Triple(4, L("Қайту", "Возвращение", "Return"), L("Талдықорғанға оралу.", "Возврат в Талдыкорган.", "Return to Taldykorgan."))
            ),
            included = listOf(L("Көлік", "Транспорт", "Transport"), L("Палатка", "Палатки", "Tents"), L("Ас", "Питание", "Meals"), L("Гид", "Гид", "Guide")),
            excluded = listOf(L("Жеке ұйқы қап", "Спальник", "Sleeping bag")),
            packing = listOf(L("Трекинг етік", "Треккинговые ботинки", "Hiking boots"), L("Жылы қабат", "Тёплый слой", "Warm layer")),
            safety = listOf(L("Аю аймағы — тамақты сақтаңыз", "Медвежий район — храните еду", "Bear country — store food well")),
            organizer = Organizers.altai,
            spots = 8,
            dates = dates("2027-07-03", "2027-07-17", "2027-08-07"),
            offer = true
        ),
        tour(
            id = "aksuzhabagly",
            name = L("Ақсу-Жабағылы таулары", "Горы Аксу-Жабаглы", "Aksu-Zhabagly mountains"),
            regionId = Region.TURKISTAN,
            categoryId = Category.MOUNTAINS,
            daysCount = 3,
            price = 95_000,
            rating = 4.7f,
            reviews = 66,
            images = img(
                "aksuzhabagly",
                "https://images.unsplash.com/photo-1501785888041-af3ef285b470?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?auto=format&fit=crop&w=1400&q=80",
                "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1400&q=80"
            ),
            description = L(
                "Ақсу-Жабағылы — Қазақстанның ең көне қорығы. Тау шатқалдары, арқарлар мен сирек өсімдіктер. Үш күндік эко-жорық.",
                "Аксу-Жабаглы — старейший заповедник Казахстана: ущелья, архары и редкие растения. Трёхдневный эко-поход.",
                "Aksu-Zhabagly is Kazakhstan's oldest reserve — gorges, argali and rare plants on a three-day eco trek."
            ),
            lat = 42.3333, lng = 70.6167,
            location = L("Ақсу-Жабағылы, Түркістан облысы", "Аксу-Жабаглы, Туркестанская область", "Aksu-Zhabagly, Turkistan Region"),
            program = days(
                Triple(1, L("Қорық кіреберісі", "Въезд в заповедник", "Reserve entrance"), L("Кіру рұқсаты, төменгі шатқал.", "Пропуск и нижнее ущелье.", "Permit and lower gorge.")),
                Triple(2, L("Ақсу шатқалы", "Ущелье Аксу", "Aksu gorge"), L("Терен каньон, құстар.", "Глубокий каньон и птицы.", "Deep canyon and birdwatching.")),
                Triple(3, L("Қайту", "Возвращение", "Return"), L("Шымкентке жол.", "Дорога на Шымкент.", "Road to Shymkent."))
            ),
            included = listOf(L("Рұқсат", "Пропуск", "Permit"), L("Гид-эколог", "Гид-эколог", "Ecology guide"), L("Көлік", "Транспорт", "Transport"), L("Тұрғын үй", "Проживание", "Stay")),
            excluded = listOf(L("Жеке бинокль", "Бинокль", "Binoculars")),
            packing = listOf(L("Бинокль", "Бинокль", "Binoculars"), L("Жайлы аяқ киім", "Удобная обувь", "Comfortable shoes")),
            safety = listOf(L("Жолдан шықпаңыз", "Не сходите с тропы", "Stay on marked trails"), L("Жануарларды мазаламаңыз", "Не беспокойте животных", "Do not disturb wildlife")),
            organizer = Organizers.steppe,
            spots = 10,
            dates = dates("2027-04-17", "2027-05-08", "2027-05-22", "2027-09-11")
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
