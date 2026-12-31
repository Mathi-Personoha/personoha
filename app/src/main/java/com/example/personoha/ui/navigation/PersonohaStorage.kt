package com.example.personoha.ui.navigation

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class PersonohaStorage(context: Context) {
    private val prefs = context.getSharedPreferences("personoha_persistent_store", Context.MODE_PRIVATE)

    fun hasSavedState(): Boolean = prefs.contains(KEY_TOTAL_CREDITS)

    fun loadTotalCredits(defaultValue: Int): Int = prefs.getInt(KEY_TOTAL_CREDITS, defaultValue)

    fun saveTotalCredits(credits: Int) {
        prefs.edit().putInt(KEY_TOTAL_CREDITS, credits).apply()
    }

    fun loadHabits(): List<HabitItem>? {
        val raw = prefs.getString(KEY_HABITS, null) ?: return null
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val daysArr = obj.optJSONArray("completedDays") ?: JSONArray()
                    val days = buildList {
                        for (j in 0 until daysArr.length()) add(daysArr.getInt(j))
                    }
                    add(
                        HabitItem(
                            id = obj.getString("id"),
                            title = obj.getString("title"),
                            subtitle = obj.getString("subtitle"),
                            credits = obj.getInt("credits"),
                            streak = obj.getInt("streak"),
                            completedToday = obj.getBoolean("completedToday"),
                            category = obj.getString("category"),
                            completedDays = days,
                            rewardedToday = obj.optBoolean("rewardedToday", obj.getBoolean("completedToday"))
                        )
                    )
                }
            }
        }.getOrNull()
    }

    fun saveHabits(habits: List<HabitItem>) {
        val arr = JSONArray()
        habits.forEach { h ->
            val daysArr = JSONArray()
            h.completedDays.forEach { daysArr.put(it) }
            arr.put(
                JSONObject().apply {
                    put("id", h.id)
                    put("title", h.title)
                    put("subtitle", h.subtitle)
                    put("credits", h.credits)
                    put("streak", h.streak)
                    put("completedToday", h.completedToday)
                    put("category", h.category)
                    put("completedDays", daysArr)
                    put("rewardedToday", h.rewardedToday)
                }
            )
        }
        prefs.edit().putString(KEY_HABITS, arr.toString()).apply()
    }

    fun loadEmotionRecords(): Map<String, EmotionRecord>? {
        val raw = prefs.getString(KEY_EMOTION_RECORDS, null) ?: return null
        return runCatching {
            val arr = JSONArray(raw)
            buildMap {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val emotionName = obj.getString("emotion")
                    val emotion = EmotionType.entries.firstOrNull { it.name == emotionName } ?: continue
                    val key = obj.getString("dateKey")
                    put(
                        key,
                        EmotionRecord(
                            dateKey = key,
                            emotion = emotion,
                            reflection = obj.optString("reflection", ""),
                            intensity = obj.optInt("intensity", 4)
                        )
                    )
                }
            }
        }.getOrNull()
    }

    fun saveEmotionRecords(records: Map<String, EmotionRecord>) {
        val arr = JSONArray()
        records.values.forEach { rec ->
            arr.put(
                JSONObject().apply {
                    put("dateKey", rec.dateKey)
                    put("emotion", rec.emotion.name)
                    put("reflection", rec.reflection)
                    put("intensity", rec.intensity)
                }
            )
        }
        prefs.edit().putString(KEY_EMOTION_RECORDS, arr.toString()).apply()
    }

    fun loadDiaryEntries(): List<DiaryEntry>? {
        val raw = prefs.getString(KEY_DIARY_ENTRIES, null) ?: return null
        return runCatching {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val emotionName = obj.optString("emotion", "")
                    val emotion = EmotionType.entries.firstOrNull { it.name == emotionName }
                    add(
                        DiaryEntry(
                            id = obj.getString("id"),
                            dateLabel = obj.getString("dateLabel"),
                            day = obj.getInt("day"),
                            emotion = emotion,
                            text = obj.getString("text"),
                            aiNote = obj.getString("aiNote")
                        )
                    )
                }
            }
        }.getOrNull()
    }

    fun saveDiaryEntries(entries: List<DiaryEntry>) {
        val arr = JSONArray()
        entries.forEach { entry ->
            arr.put(
                JSONObject().apply {
                    put("id", entry.id)
                    put("dateLabel", entry.dateLabel)
                    put("day", entry.day)
                    put("emotion", entry.emotion?.name ?: "")
                    put("text", entry.text)
                    put("aiNote", entry.aiNote)
                }
            )
        }
        prefs.edit().putString(KEY_DIARY_ENTRIES, arr.toString()).apply()
    }

    companion object {
        private const val KEY_TOTAL_CREDITS = "total_credits"
        private const val KEY_HABITS = "habits_json"
        private const val KEY_EMOTION_RECORDS = "emotion_records_json"
        private const val KEY_DIARY_ENTRIES = "diary_entries_json"
    }
}
