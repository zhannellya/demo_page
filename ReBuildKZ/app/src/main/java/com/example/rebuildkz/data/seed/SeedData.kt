package com.example.rebuildkz.data.seed

import com.example.rebuildkz.data.entity.AdminLogEntity
import com.example.rebuildkz.data.entity.CategoryEntity
import com.example.rebuildkz.data.entity.ChatEntity
import com.example.rebuildkz.data.entity.CityEntity
import com.example.rebuildkz.data.entity.ComplaintEntity
import com.example.rebuildkz.data.entity.FavoriteEntity
import com.example.rebuildkz.data.entity.MaterialEntity
import com.example.rebuildkz.data.entity.MessageEntity
import com.example.rebuildkz.data.entity.UserEntity
import com.example.rebuildkz.data.local.AppDatabase
import com.example.rebuildkz.util.PasswordHasher

object SeedData {
    suspend fun populate(db: AppDatabase) {
        val now = 1_734_000_000_000L
        val userDao = db.userDao()
        val categoryDao = db.categoryDao()
        val cityDao = db.cityDao()
        val materialDao = db.materialDao()
        val favoriteDao = db.favoriteDao()
        val chatDao = db.chatDao()
        val messageDao = db.messageDao()
        val complaintDao = db.complaintDao()
        val logDao = db.adminLogDao()

        val adminId = userDao.insert(
            UserEntity(
                name = "Әкімші",
                email = "admin@rebuild.kz",
                passwordHash = PasswordHasher.hash("admin123"),
                phone = "+77010000001",
                role = "ADMIN",
                createdAt = now
            )
        )
        val userId = userDao.insert(
            UserEntity(
                name = "Айдар Нұрлан",
                email = "user@rebuild.kz",
                passwordHash = PasswordHasher.hash("user123"),
                phone = "+77015551212",
                role = "USER",
                createdAt = now
            )
        )
        val sellerId = userDao.insert(
            UserEntity(
                name = "Сатушы Айгүл",
                email = "seller@rebuild.kz",
                passwordHash = PasswordHasher.hash("seller123"),
                phone = "+77017778899",
                role = "USER",
                createdAt = now
            )
        )
        val blockedId = userDao.insert(
            UserEntity(
                name = "Бұғатталған Бекзат",
                email = "blocked@rebuild.kz",
                passwordHash = PasswordHasher.hash("blocked123"),
                phone = "+77012223344",
                role = "USER",
                isBlocked = true,
                createdAt = now
            )
        )
        userDao.insert(
            UserEntity(
                name = "Жанар Қалиева",
                email = "janar@rebuild.kz",
                passwordHash = PasswordHasher.hash("janar123"),
                phone = "+77019876543",
                role = "USER",
                createdAt = now
            )
        )

        val categories = listOf(
            CategoryEntity(nameKk = "Кірпіш және блок", iconKey = "brick", sortOrder = 1),
            CategoryEntity(nameKk = "Плитка", iconKey = "tile", sortOrder = 2),
            CategoryEntity(nameKk = "Ағаш", iconKey = "wood", sortOrder = 3),
            CategoryEntity(nameKk = "Бояу", iconKey = "paint", sortOrder = 4),
            CategoryEntity(nameKk = "Металл", iconKey = "metal", sortOrder = 5),
            CategoryEntity(nameKk = "Сантехника", iconKey = "plumbing", sortOrder = 6),
            CategoryEntity(nameKk = "Есік пен терезе", iconKey = "door", sortOrder = 7),
            CategoryEntity(nameKk = "Басқа материалдар", iconKey = "other", sortOrder = 8)
        )
        val categoryIds = categories.map { categoryDao.insert(it) }

        val cities = listOf("Алматы", "Астана", "Шымкент", "Қарағанды", "Ақтөбе", "Тараз", "Павлодар")
        val cityIds = cities.map { cityDao.insert(CityEntity(nameKk = it)) }

        val brick = categoryIds[0]
        val tile = categoryIds[1]
        val wood = categoryIds[2]
        val paint = categoryIds[3]
        val metal = categoryIds[4]
        val plumbing = categoryIds[5]
        val door = categoryIds[6]
        val other = categoryIds[7]
        val almaty = cityIds[0]
        val astana = cityIds[1]
        val shymkent = cityIds[2]
        val karaganda = cityIds[3]

        fun material(
            seller: Long,
            title: String,
            description: String,
            category: Long,
            qty: Double,
            unit: String,
            condition: String,
            price: Double,
            free: Boolean,
            city: Long,
            address: String,
            phone: String,
            photos: String,
            status: String,
            reason: String? = null,
            created: Long = now
        ) = MaterialEntity(
            sellerId = seller,
            title = title,
            description = description,
            categoryId = category,
            quantity = qty,
            unit = unit,
            condition = condition,
            price = if (free) 0.0 else price,
            isFree = free,
            cityId = city,
            address = address,
            phone = phone,
            photos = photos,
            status = status,
            rejectionReason = reason,
            createdAt = created,
            updatedAt = created
        )

        val mApprovedBrick = materialDao.insert(
            material(
                sellerId, "Қызыл кірпіш 400 дана",
                "Қалған қызыл кірпіш, үй салудан кейін. Жақсы күйде, суға төзімді.",
                brick, 400.0, "дана", "USED", 45000.0, false, almaty,
                "Абай даңғылы 12", "+77017778899", "brick,block", "APPROVED"
            )
        )
        val mFreeWood = materialDao.insert(
            material(
                sellerId, "Емен тақтай тегін",
                "Жөндеуден қалған емен тақтай. Өзіңіз алып кетесіз.",
                wood, 12.0, "м²", "GOOD", 0.0, true, astana,
                "Тұран даңғылы 45", "+77017778899", "wood", "APPROVED"
            )
        )
        val mPendingPaint = materialDao.insert(
            material(
                userId, "Акрил бояу 8 банка",
                "Ақ және бежевый акрил бояу, ашылмаған.",
                paint, 8.0, "қалта", "NEW", 12000.0, false, almaty,
                "Сәтбаев көшесі 88", "+77015551212", "paint", "PENDING"
            )
        )
        materialDao.insert(
            material(
                userId, "Ескі терезе рамалары",
                "Ағаш рамалар, сынған шыны бар. Қайта өңдеуге.",
                door, 4.0, "дана", "USED", 5000.0, false, shymkent,
                "Байдібек би 3", "+77015551212", "window,wood", "REJECTED",
                "Фото сапасы төмен, қайта жіберіңіз"
            )
        )
        val mTile = materialDao.insert(
            material(
                sellerId, "Керамикалық плитка 20 м²",
                "Ақ плитка, 30×30 см. Бір қорабы ашылған.",
                tile, 20.0, "м²", "GOOD", 28000.0, false, karaganda,
                "Бұқар жырау 17", "+77017778899", "tile", "APPROVED"
            )
        )
        materialDao.insert(
            material(
                sellerId, "Металл құбыр қалдығы",
                "Профиль құбыр 40×40, 18 метр.",
                metal, 18.0, "метр", "USED", 22000.0, false, almaty,
                "Райымбек 201", "+77017778899", "metal", "APPROVED"
            )
        )
        materialDao.insert(
            material(
                sellerId, "Унитаз және раковина",
                "Жаңа сантехника жиынтығы, қорабында.",
                plumbing, 1.0, "қорап", "NEW", 55000.0, false, astana,
                "Қабанбай батыр 9", "+77017778899", "plumbing", "APPROVED"
            )
        )
        val mDoor = materialDao.insert(
            material(
                userId, "Ішкі есік 2 дана",
                "Ламинатталған ішкі есіктер, тұтқасы бар.",
                door, 2.0, "дана", "GOOD", 18000.0, false, almaty,
                "Назарбаев даңғылы 50", "+77015551212", "door", "APPROVED"
            )
        )
        materialDao.insert(
            material(
                sellerId, "Цемент 10 қап",
                "M400 цемент, құрғақ сақталған.",
                other, 10.0, "қалта", "NEW", 16000.0, false, shymkent,
                "Тәуке хан 22", "+77017778899", "other", "SOLD"
            )
        )
        materialDao.insert(
            material(
                userId, "Көбік блок қалдығы",
                "Газоблок 20×30×60, 35 дана.",
                brick, 35.0, "дана", "USED", 9000.0, false, astana,
                "Сарайшық 14", "+77015551212", "block", "ARCHIVED"
            )
        )
        materialDao.insert(
            material(
                blockedId, "Бояу қалдықтары",
                "Бұғатталған пайдаланушының ескі хабарламасы.",
                paint, 3.0, "қалта", "USED", 0.0, true, almaty,
                "Достық 1", "+77012223344", "paint", "REJECTED",
                "Пайдаланушы бұғатталған"
            )
        )

        favoriteDao.insert(FavoriteEntity(userId, mApprovedBrick))
        favoriteDao.insert(FavoriteEntity(userId, mFreeWood))
        favoriteDao.insert(FavoriteEntity(userId, mTile))

        val chatId = chatDao.insert(
            ChatEntity(
                materialId = mApprovedBrick,
                buyerId = userId,
                sellerId = sellerId,
                lastMessage = "Иә, кешкісін алуға болады",
                updatedAt = now + 3_600_000
            )
        )
        messageDao.insert(
            MessageEntity(chatId = chatId, senderId = userId, text = "Сәлеметсіз бе! Кірпіш әлі бар ма?", createdAt = now)
        )
        messageDao.insert(
            MessageEntity(chatId = chatId, senderId = sellerId, text = "Сәлеметсіз бе, иә бар. Қашан аласыз?", createdAt = now + 1_200_000)
        )
        messageDao.insert(
            MessageEntity(chatId = chatId, senderId = userId, text = "Ертең кешкісін келе аламын.", createdAt = now + 2_400_000)
        )
        messageDao.insert(
            MessageEntity(chatId = chatId, senderId = sellerId, text = "Иә, кешкісін алуға болады", createdAt = now + 3_600_000)
        )

        val chat2 = chatDao.insert(
            ChatEntity(
                materialId = mDoor,
                buyerId = sellerId,
                sellerId = userId,
                lastMessage = "Есіктерді көргім келеді",
                updatedAt = now + 4_000_000
            )
        )
        messageDao.insert(
            MessageEntity(chatId = chat2, senderId = sellerId, text = "Есіктерді көргім келеді", createdAt = now + 4_000_000)
        )

        complaintDao.insert(
            ComplaintEntity(
                reporterId = userId,
                materialId = mApprovedBrick,
                reason = "Баға тым жоғары көрінеді, тексеріңіз",
                status = "OPEN",
                createdAt = now
            )
        )
        complaintDao.insert(
            ComplaintEntity(
                reporterId = sellerId,
                materialId = mDoor,
                reason = "Сипаттама толық емес",
                status = "CLOSED",
                createdAt = now - 86_400_000
            )
        )

        logDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = "SEED",
                details = "Демо деректер жүктелді",
                createdAt = now
            )
        )
        logDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = "REJECT",
                details = "Хабарлама #$mPendingPaint күтуде; ескі терезе қабылданбады",
                createdAt = now
            )
        )
    }
}
