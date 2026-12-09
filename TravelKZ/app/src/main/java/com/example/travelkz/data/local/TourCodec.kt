package com.example.travelkz.data.local

import com.example.travelkz.domain.model.LocalizedText
import com.example.travelkz.domain.model.Organizer
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.domain.model.TourDay
import com.example.travelkz.domain.model.TourImage
import org.json.JSONArray
import org.json.JSONObject

object TourCodec {
    fun encode(tour: Tour): String {
        val obj = JSONObject()
        obj.put("id", tour.id)
        obj.put("name", loc(tour.name))
        obj.put("regionId", tour.regionId)
        obj.put("categoryId", tour.categoryId)
        obj.put("durationDays", tour.durationDays)
        obj.put("pricePerPerson", tour.pricePerPerson)
        obj.put("rating", tour.rating.toDouble())
        obj.put("reviewCount", tour.reviewCount)
        val images = JSONArray()
        tour.images.forEach { image ->
            images.put(JSONObject().put("id", image.id).put("tourId", image.tourId).put("url", image.url))
        }
        obj.put("images", images)
        obj.put("description", loc(tour.description))
        obj.put("latitude", tour.latitude)
        obj.put("longitude", tour.longitude)
        obj.put("locationName", loc(tour.locationName))
        val program = JSONArray()
        tour.program.forEach { day ->
            program.put(
                JSONObject().put("day", day.day).put("title", loc(day.title)).put("description", loc(day.description))
            )
        }
        obj.put("program", program)
        obj.put("included", locList(tour.included))
        obj.put("excluded", locList(tour.excluded))
        obj.put("packingList", locList(tour.packingList))
        obj.put("safetyRules", locList(tour.safetyRules))
        obj.put(
            "organizer",
            JSONObject()
                .put("id", tour.organizer.id)
                .put("name", tour.organizer.name)
                .put("phone", tour.organizer.phone)
                .put("avatarUrl", tour.organizer.avatarUrl)
                .put("about", loc(tour.organizer.about))
        )
        obj.put("availableSpots", tour.availableSpots)
        val dates = JSONArray()
        tour.availableDates.forEach { dates.put(it) }
        obj.put("availableDates", dates)
        obj.put("maxGroupSize", tour.maxGroupSize)
        obj.put("isPopular", tour.isPopular)
        obj.put("isSpecialOffer", tour.isSpecialOffer)
        return obj.toString()
    }

    fun decode(json: String): Tour? = runCatching {
        val obj = JSONObject(json)
        val organizerObj = obj.getJSONObject("organizer")
        val imageArr = obj.optJSONArray("images") ?: JSONArray()
        val programArr = obj.optJSONArray("program") ?: JSONArray()
        val dateArr = obj.optJSONArray("availableDates") ?: JSONArray()
        Tour(
            id = obj.getString("id"),
            name = readLoc(obj.getJSONObject("name")),
            regionId = obj.getString("regionId"),
            categoryId = obj.getString("categoryId"),
            durationDays = obj.getInt("durationDays"),
            pricePerPerson = obj.getInt("pricePerPerson"),
            rating = obj.optDouble("rating", 5.0).toFloat(),
            reviewCount = obj.optInt("reviewCount", 0),
            images = (0 until imageArr.length()).map { i ->
                val item = imageArr.getJSONObject(i)
                TourImage(item.getString("id"), item.getString("tourId"), item.getString("url"))
            },
            description = readLoc(obj.getJSONObject("description")),
            latitude = obj.optDouble("latitude"),
            longitude = obj.optDouble("longitude"),
            locationName = readLoc(obj.getJSONObject("locationName")),
            program = (0 until programArr.length()).map { i ->
                val item = programArr.getJSONObject(i)
                TourDay(item.getInt("day"), readLoc(item.getJSONObject("title")), readLoc(item.getJSONObject("description")))
            },
            included = readLocList(obj.optJSONArray("included")),
            excluded = readLocList(obj.optJSONArray("excluded")),
            packingList = readLocList(obj.optJSONArray("packingList")),
            safetyRules = readLocList(obj.optJSONArray("safetyRules")),
            organizer = Organizer(
                id = organizerObj.getString("id"),
                name = organizerObj.getString("name"),
                phone = organizerObj.getString("phone"),
                avatarUrl = organizerObj.optString("avatarUrl"),
                about = readLoc(organizerObj.getJSONObject("about"))
            ),
            availableSpots = obj.optInt("availableSpots", 10),
            availableDates = (0 until dateArr.length()).map { i -> dateArr.getString(i) },
            maxGroupSize = obj.optInt("maxGroupSize", 12),
            isPopular = obj.optBoolean("isPopular"),
            isSpecialOffer = obj.optBoolean("isSpecialOffer")
        )
    }.getOrNull()

    private fun loc(text: LocalizedText) =
        JSONObject().put("kk", text.kk).put("ru", text.ru).put("en", text.en)

    private fun locList(items: List<LocalizedText>): JSONArray {
        val arr = JSONArray()
        items.forEach { arr.put(loc(it)) }
        return arr
    }

    private fun readLoc(obj: JSONObject) =
        LocalizedText(obj.optString("kk"), obj.optString("ru"), obj.optString("en"))

    private fun readLocList(arr: JSONArray?): List<LocalizedText> {
        if (arr == null) return emptyList()
        return (0 until arr.length()).map { i -> readLoc(arr.getJSONObject(i)) }
    }
}
