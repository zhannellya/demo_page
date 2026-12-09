package com.example.travelkz.data.demo

import com.example.travelkz.domain.model.LocalizedText
import com.example.travelkz.domain.model.Organizer

object Organizers {
    val nomad = Organizer(
        id = "org-nomad",
        name = "Nomad Travel KZ",
        phone = "+7 727 555 10 10",
        avatarUrl = "https://images.unsplash.com/photo-1529626455594-4ff0802cfb7e?auto=format&fit=crop&w=400&q=80",
        about = LocalizedText(
            "Алматыдағы лицензиялы туроператор. Табиғат турларына 10 жыл.",
            "Лицензированный туроператор из Алматы. 10 лет природных маршрутов.",
            "Licensed Almaty operator with 10 years of nature tours."
        )
    )
    val altai = Organizer(
        id = "org-altai",
        name = "Altai Expeditions",
        phone = "+7 723 222 40 40",
        avatarUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?auto=format&fit=crop&w=400&q=80",
        about = LocalizedText(
            "Шығыс Қазақстан мен Алтай экспедициялары.",
            "Экспедиции по Восточному Казахстану и Алтаю.",
            "East Kazakhstan and Altai expeditions."
        )
    )
    val caspian = Organizer(
        id = "org-caspian",
        name = "Caspian Tours",
        phone = "+7 729 333 20 20",
        avatarUrl = "https://images.unsplash.com/photo-1544005313-94ddf0286df2?auto=format&fit=crop&w=400&q=80",
        about = LocalizedText(
            "Маңғыстау шатқалдары мен Каспий жағалауы.",
            "Каньоны Мангистау и побережье Каспия.",
            "Mangystau canyons and the Caspian coast."
        )
    )
    val steppe = Organizer(
        id = "org-steppe",
        name = "Steppe Discovery",
        phone = "+7 717 444 30 30",
        avatarUrl = "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?auto=format&fit=crop&w=400&q=80",
        about = LocalizedText(
            "Астана, Бурабай және тарихи қалалар.",
            "Астана, Бурабай и исторические города.",
            "Astana, Burabay and historic cities."
        )
    )
}
