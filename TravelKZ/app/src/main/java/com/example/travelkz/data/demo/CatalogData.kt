package com.example.travelkz.data.demo

import com.example.travelkz.domain.model.Category
import com.example.travelkz.domain.model.LocalizedText
import com.example.travelkz.domain.model.Region

object CatalogData {
    val categories = listOf(
        Category(Category.NATURE, LocalizedText("Табиғат", "Природа", "Nature"), "nature"),
        Category(Category.MOUNTAINS, LocalizedText("Таулар", "Горы", "Mountains"), "mountains"),
        Category(Category.LAKES, LocalizedText("Көлдер", "Озёра", "Lakes"), "lakes"),
        Category(Category.HISTORY, LocalizedText("Тарихи орындар", "Исторические места", "Historic sites"), "history"),
        Category(Category.PARKS, LocalizedText("Ұлттық парктер", "Нац. парки", "National parks"), "parks"),
        Category(Category.CITIES, LocalizedText("Қалалар", "Города", "Cities"), "cities"),
        Category(Category.SACRED, LocalizedText("Киелі орындар", "Святые места", "Sacred sites"), "sacred"),
        Category(Category.REST, LocalizedText("Демалыс орындары", "Отдых", "Recreation"), "rest")
    )

    val regions = listOf(
        Region(Region.ASTANA, LocalizedText("Астана", "Астана", "Astana")),
        Region(Region.ALMATY_CITY, LocalizedText("Алматы", "Алматы", "Almaty")),
        Region(Region.SHYMKENT, LocalizedText("Шымкент", "Шымкент", "Shymkent")),
        Region(Region.AKMOLA, LocalizedText("Ақмола облысы", "Акмолинская область", "Akmola Region")),
        Region(Region.ALMATY_REGION, LocalizedText("Алматы облысы", "Алматинская область", "Almaty Region")),
        Region(Region.TURKISTAN, LocalizedText("Түркістан облысы", "Туркестанская область", "Turkistan Region")),
        Region(Region.MANGYSTAU, LocalizedText("Маңғыстау облысы", "Мангистауская область", "Mangystau Region")),
        Region(Region.EAST_KZ, LocalizedText("Шығыс Қазақстан облысы", "Восточно-Казахстанская область", "East Kazakhstan")),
        Region(Region.KARAGANDA, LocalizedText("Қарағанды облысы", "Карагандинская область", "Karaganda Region")),
        Region(Region.ZHETISU, LocalizedText("Жетісу облысы", "Жетысуская область", "Zhetisu Region")),
        Region(Region.PAVLODAR, LocalizedText("Павлодар облысы", "Павлодарская область", "Pavlodar Region"))
    )

    fun category(id: String) = categories.first { it.id == id }
    fun region(id: String) = regions.first { it.id == id }
}
