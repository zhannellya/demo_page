package com.example.travelkz.data.demo

object DemoChatReplies {
    val greetings = listOf(
        "Сәлеметсіз бе! TravelKZ қызметіне қош келдіңіз.",
        "Сәлем! Мен тур менеджерімін, қалай көмектесе аламын?",
        "Қош келдіңіз! Сапарыңызды бірге жоспарлайық."
    )
    val followUps = listOf(
        "Тур туралы қандай ақпарат қажет?",
        "Бронь жасауға көмектесуге дайынмын.",
        "Күнді, адам санын және төлем тәсілін айтыңыз, мен есептеймін.",
        "Бұл турдың бос орындары бар. Қай күн ыңғайлы?",
        "Қосымша сұрақтарыңыз болса, жаза беріңіз."
    )

    fun replyFor(index: Int): String {
        if (index == 0) return greetings[index % greetings.size]
        return followUps[(index - 1) % followUps.size]
    }
}
