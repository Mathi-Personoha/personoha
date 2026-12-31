package com.example.personoha.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import com.example.personoha.ui.theme.MoodAngryColor
import com.example.personoha.ui.theme.MoodAnxiousColor
import com.example.personoha.ui.theme.MoodCalmColor
import com.example.personoha.ui.theme.MoodExcitedColor
import com.example.personoha.ui.theme.MoodHappyColor
import com.example.personoha.ui.theme.MoodLovedColor
import com.example.personoha.ui.theme.MoodSadColor
import java.util.Calendar
import java.util.Locale

/**
 * All 30 Personoha screens (plus SPLASH launch animation).
 */
enum class Screen(val number: Int, val label: String) {
    SPLASH(0, "Splash"),

    // Module 1: Onboarding & Account (01–06)
    WELCOME(1, "Welcome"),
    SIGN_IN(2, "Sign In"),
    CREATE_ACCOUNT(3, "Create Account"),
    GROWTH_GOALS(4, "Growth Goals"),
    YOUR_PACE(5, "Your Pace"),
    PLAN_READY(6, "Plan Ready"),

    // Module 2: Personality Assessment & Dashboard (07–12)
    TODAY_DASHBOARD(7, "Today Dashboard"),
    ASSESSMENT_INTRO(8, "Assessment Intro"),
    ASSESSMENT(9, "Personality Assessment"),
    PERSONALITY_RESULTS(10, "Personality Results"),
    TRAIT_DETAIL(11, "Trait Detail"),
    GROWTH_PLAN(12, "Growth Plan"),

    // Module 3: AI Personal Mentor (13–18)
    AI_GROWTH_COACH(13, "AI Growth Coach"),
    CONFIDENCE_DEV(14, "Confidence Development"),
    PERSONAL_DEV(15, "Personal Development"),
    COMMUNICATION_DEV(16, "Communication Development"),
    SPEAKING_PRACTICE(17, "Speaking Practice"),
    PRACTICE_FEEDBACK(18, "Practice Feedback"),

    // Module 4: Personal Style & Appearance (19–20)
    PERSONAL_STYLE(19, "Personal Style"),
    STYLE_GUIDE(20, "Style Guide"),

    // Module 5: Emotional Development & Inner Diary (21–24)
    EMOTIONAL_AWARENESS(21, "Emotional Awareness"),
    MOOD_CHECK_IN(22, "Mood Check-In"),
    INNER_DIARY(23, "My Inner Diary"),
    DAILY_HABITS(24, "Daily Habits"),

    // Module 6: Growth Tracking, Profile & Settings (25–30)
    HABIT_DETAIL(25, "Habit Detail"),
    PROGRESS_DASHBOARD(26, "Progress Dashboard"),
    MILESTONES(27, "Milestones"),
    PROFILE(28, "Profile"),
    SETTINGS(29, "Settings"),
    PRIVACY_AND_DATA(30, "Privacy & Data")
}

enum class EmotionType(val label: String, val score: Float, val color: Color, val emoji: String) {
    HAPPY("Happy", 0.88f, MoodHappyColor, "😊"),
    EXCITED("Excited", 0.94f, MoodExcitedColor, "🤩"),
    CALM("Calm", 0.78f, MoodCalmColor, "😌"),
    SAD("Sad", 0.34f, MoodSadColor, "😢"),
    ANXIOUS("Anxious", 0.42f, MoodAnxiousColor, "😟"),
    ANGRY("Angry", 0.25f, MoodAngryColor, "😠"),
    LOVED("Loved", 0.96f, MoodLovedColor, "🥰")
}

data class EmotionRecord(
    val dateKey: String,
    val emotion: EmotionType,
    val reflection: String = "",
    val intensity: Int = 4
)

data class TaskRewardEvent(
    val habitTitle: String,
    val creditsEarned: Int
)

fun formatDateKey(year: Int, monthZeroBased: Int, day: Int): String =
    String.format(Locale.US, "%04d-%02d-%02d", year, monthZeroBased + 1, day)

fun todayDateKey(): String {
    val cal = Calendar.getInstance()
    return formatDateKey(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH))
}

fun formatReadableDate(dateKey: String): String {
    val parts = dateKey.split("-")
    if (parts.size != 3) return dateKey
    val year = parts[0].toIntOrNull() ?: return dateKey
    val month = (parts[1].toIntOrNull() ?: 1) - 1
    val day = parts[2].toIntOrNull() ?: 1
    val monthNames = listOf(
        "January", "February", "March", "April", "May", "June",
        "July", "August", "September", "October", "November", "December"
    )
    val mName = monthNames.getOrElse(month) { "December" }
    return "$mName $day, $year"
}

data class HabitItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val credits: Int,
    val streak: Int,
    val completedToday: Boolean,
    val category: String,
    val completedDays: List<Int>,
    val rewardedToday: Boolean = completedToday
)

data class DiaryEntry(
    val id: String,
    val dateLabel: String,
    val day: Int,
    val emotion: EmotionType?,
    val text: String,
    val aiNote: String
)

data class AssessmentQuestion(
    val id: Int,
    val category: String,
    val question: String,
    val options: List<String>
)

data class MentorMessage(
    val isUser: Boolean,
    val text: String
)

val PersonohaAssessmentQuestions = listOf(
    AssessmentQuestion(
        1, "Self-Confidence",
        "When walking into a room of new people, what feels most natural to you?",
        listOf(
            "I greet someone warmly right away",
            "I take a moment to observe, then join in",
            "I prefer staying near someone I already know",
            "I smile politely and hope someone starts talking"
        )
    ),
    AssessmentQuestion(
        2, "Communication",
        "When sharing an idea at work or with friends, how do you usually express it?",
        listOf(
            "I explain it clearly with examples",
            "I keep it brief and thoughtful",
            "I rehearse it in my head first",
            "I sometimes hesitate even when it is good"
        )
    ),
    AssessmentQuestion(
        3, "Emotional Awareness",
        "After a challenging conversation, what helps you reset best?",
        listOf(
            "Writing my thoughts in a quiet space",
            "Talking through how I felt with a friend",
            "Taking a slow walk to clear my mind",
            "Distracting myself until the feeling fades"
        )
    ),
    AssessmentQuestion(
        4, "Openness",
        "How do you usually respond to a fresh routine or style suggestion?",
        listOf(
            "I love experimenting right away",
            "I try one small change first",
            "I think carefully before committing",
            "I prefer sticking to what feels familiar"
        )
    ),
    AssessmentQuestion(
        5, "Personal Growth",
        "Which daily win makes you feel proudest at the end of the day?",
        listOf(
            "Speaking up with calm confidence",
            "Staying consistent with small habits",
            "Understanding and naming my emotions",
            "Feeling put-together and authentic"
        )
    )
)

@Stable
class PersonohaAppState(
    private val storage: PersonohaStorage? = null
) {
    private var navController: NavHostController? = null
    var currentScreenState by mutableStateOf(Screen.SPLASH)
        internal set

    fun bindNavController(controller: NavHostController) {
        navController = controller
    }

    val currentScreen: Screen
        get() = currentScreenState

    val canGoBack: Boolean
        get() = navController?.previousBackStackEntry != null

    fun navigate(screen: Screen) {
        if (currentScreen != screen) {
            currentScreenState = screen
            navController?.navigate(screen.name) {
                launchSingleTop = true
            }
        }
    }

    fun navigateTab(screen: Screen) {
        val controller = navController ?: return
        if (currentScreen != screen) {
            currentScreenState = screen
            val hasDashboard = runCatching {
                controller.getBackStackEntry(Screen.TODAY_DASHBOARD.name)
            }.isSuccess

            if (hasDashboard) {
                controller.navigate(screen.name) {
                    popUpTo(Screen.TODAY_DASHBOARD.name) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            } else {
                controller.navigate(screen.name) {
                    popUpTo(0) { inclusive = true }
                    launchSingleTop = true
                }
            }
        }
    }

    fun resetTo(screen: Screen) {
        currentScreenState = screen
        navController?.navigate(screen.name) {
            popUpTo(0) { inclusive = true }
            launchSingleTop = true
        }
    }

    fun popBack() {
        navController?.popBackStack()
    }

    // User profile
    var userName by mutableStateOf("Maya")
    var userEmail by mutableStateOf("maya.lin@personoha.app")
    var userBio by mutableStateOf("Growing in calm confidence, clear speaking, and mindful daily habits.")
    var reminderTime by mutableStateOf("08:00 AM")
    var selectedPace by mutableStateOf("Steady growth")
    var totalCredits by mutableIntStateOf(240)
    var todayConfidenceScore by mutableIntStateOf(78)

    // Onboarding goals
    val selectedGoals = mutableStateListOf("Feel more confident", "Communicate better")

    fun toggleGoal(goal: String) {
        if (selectedGoals.contains(goal)) selectedGoals.remove(goal) else selectedGoals.add(goal)
    }

    // Assessment state
    val assessmentAnswers = mutableStateMapOf<Int, Int>()
    var currentQuestionIndex by mutableIntStateOf(0)

    // Style preferences
    var selectedStyleArchetype by mutableStateOf("Timeless Minimal")
    val selectedClothingCategories = mutableStateListOf("Smart Casual", "Tailored Layers")
    var selectedColorPalette by mutableStateOf("Emerald & Warm Ivory")
    var styleSaved by mutableStateOf(false)

    // Habits & Daily tasks
    val habits = mutableStateListOf(
        HabitItem(
            id = "h1", title = "Morning Mirror Affirmation",
            subtitle = "Stand tall and name one strength",
            credits = 20, streak = 8, completedToday = true, category = "Confidence",
            completedDays = listOf(1, 2, 4, 5, 7, 8, 9, 11, 12, 15, 18, 22, 24, 25, 26, 27, 28, 29)
        ),
        HabitItem(
            id = "h2", title = "60-Second Voice Check-In",
            subtitle = "Practice warm tone and steady pace",
            credits = 30, streak = 5, completedToday = false, category = "Communication",
            completedDays = listOf(3, 6, 10, 14, 19, 25, 26, 27, 28)
        ),
        HabitItem(
            id = "h3", title = "Evening Inner Diary Entry",
            subtitle = "Write 3 honest lines without judgment",
            credits = 25, streak = 11, completedToday = false, category = "Emotions",
            completedDays = listOf(2, 3, 5, 8, 12, 16, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28)
        ),
        HabitItem(
            id = "h4", title = "Intentional Outfit Pairing",
            subtitle = "Choose colors that lift your presence",
            credits = 15, streak = 4, completedToday = true, category = "Style",
            completedDays = listOf(4, 9, 13, 17, 26, 27, 28, 29)
        )
    )

    var selectedHabitId by mutableStateOf("h1")

    fun selectedHabit(): HabitItem = habits.firstOrNull { it.id == selectedHabitId } ?: habits.first()

    var pendingTaskReward by mutableStateOf<TaskRewardEvent?>(null)
        private set

    fun dismissTaskReward() {
        pendingTaskReward = null
    }

    fun toggleHabit(id: String) {
        val idx = habits.indexOfFirst { it.id == id }
        if (idx >= 0) {
            val item = habits[idx]
            val nowDone = !item.completedToday
            val shouldAward = nowDone && !item.rewardedToday
            if (shouldAward) {
                totalCredits += item.credits
                pendingTaskReward = TaskRewardEvent(
                    habitTitle = item.title,
                    creditsEarned = item.credits
                )
            }
            val newStreak = if (nowDone && !item.rewardedToday) item.streak + 1 else item.streak
            val todayDay = Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
            val newDays = if (nowDone) {
                (item.completedDays + todayDay).distinct()
            } else {
                item.completedDays.filter { it != todayDay }
            }
            habits[idx] = item.copy(
                completedToday = nowDone,
                streak = newStreak,
                completedDays = newDays,
                rewardedToday = item.rewardedToday || nowDone
            )
            storage?.saveHabits(habits)
            storage?.saveTotalCredits(totalCredits)
        }
    }

    fun addHabit(title: String, subtitle: String, category: String, credits: Int) {
        if (title.isBlank()) return
        habits.add(
            HabitItem(
                id = "h${habits.size + 1}_${System.currentTimeMillis() % 1000}",
                title = title.trim(),
                subtitle = subtitle.trim().ifBlank { "A small daily step forward" },
                credits = credits,
                streak = 0,
                completedToday = false,
                category = category,
                completedDays = emptyList(),
                rewardedToday = false
            )
        )
        storage?.saveHabits(habits)
    }

    val completedHabitsCount: Int get() = habits.count { it.completedToday }

    // Speaking practice simulation
    var lastSpeakingDurationSec by mutableIntStateOf(48)
    var lastSpeakingRecorded by mutableStateOf(false)

    // Personal development actions
    val devActionsCompleted = mutableStateListOf("a1")

    fun toggleDevAction(id: String, points: Int = 15) {
        if (devActionsCompleted.contains(id)) {
            devActionsCompleted.remove(id)
            totalCredits = (totalCredits - points).coerceAtLeast(0)
        } else {
            devActionsCompleted.add(id)
            totalCredits += points
        }
    }

    // Emotion calendar & diary
    val emotionByDay = mutableStateMapOf(
        1 to EmotionType.CALM, 2 to EmotionType.HAPPY, 3 to EmotionType.HAPPY,
        4 to EmotionType.EXCITED, 5 to EmotionType.CALM, 6 to EmotionType.ANXIOUS,
        7 to EmotionType.CALM, 8 to EmotionType.HAPPY, 9 to EmotionType.EXCITED,
        10 to EmotionType.SAD, 11 to EmotionType.CALM, 12 to EmotionType.HAPPY,
        13 to EmotionType.HAPPY, 14 to EmotionType.ANXIOUS, 15 to EmotionType.CALM,
        16 to EmotionType.HAPPY, 17 to EmotionType.EXCITED, 18 to EmotionType.CALM,
        19 to EmotionType.ANGRY, 20 to EmotionType.CALM, 21 to EmotionType.HAPPY,
        22 to EmotionType.HAPPY, 23 to EmotionType.EXCITED, 24 to EmotionType.CALM,
        25 to EmotionType.HAPPY, 26 to EmotionType.EXCITED, 27 to EmotionType.CALM,
        28 to EmotionType.HAPPY, 29 to EmotionType.CALM
    )
    val emotionRecords = mutableStateMapOf<String, EmotionRecord>()
    var selectedDateKey by mutableStateOf(todayDateKey())
    var selectedCalendarDay by mutableIntStateOf(Calendar.getInstance().get(Calendar.DAY_OF_MONTH))
    var lastMoodEmotion by mutableStateOf(EmotionType.CALM)
    var lastMoodIntensity by mutableIntStateOf(4)

    val diaryEntries = mutableStateListOf(
        DiaryEntry(
            id = "d1", dateLabel = "Dec 28 · 9:15 PM", day = 28, emotion = EmotionType.HAPPY,
            text = "I spoke up calmly during our team review and felt proud that my point landed clearly without rushing.",
            aiNote = "Notice how pausing for one breath helped your voice stay warm and grounded."
        ),
        DiaryEntry(
            id = "d2", dateLabel = "Dec 27 · 8:40 PM", day = 27, emotion = EmotionType.CALM,
            text = "Took a quiet walk before dinner and let go of overthinking tomorrow's presentation.",
            aiNote = "Resetting your nervous system gently is a strong sign of emotional awareness."
        )
    )

    init {
        val seedDefaults = mapOf(
            "2026-12-28" to EmotionRecord("2026-12-28", EmotionType.HAPPY, "Spoke up calmly during team review.", 4),
            "2026-12-29" to EmotionRecord("2026-12-29", EmotionType.CALM, "Steady morning breath and clear focus.", 4),
            "2026-12-30" to EmotionRecord("2026-12-30", EmotionType.HAPPY, "Feeling grateful for small daily wins.", 5)
        )
        if (storage != null) {
            totalCredits = storage.loadTotalCredits(totalCredits)
            storage.loadHabits()?.let { savedHabits ->
                if (savedHabits.isNotEmpty()) {
                    habits.clear()
                    habits.addAll(savedHabits)
                }
            }
            val savedEmotions = storage.loadEmotionRecords()
            if (savedEmotions != null) {
                emotionRecords.putAll(savedEmotions)
            } else {
                emotionRecords.putAll(seedDefaults)
                storage.saveEmotionRecords(emotionRecords)
            }
            storage.loadDiaryEntries()?.let { savedEntries ->
                if (savedEntries.isNotEmpty()) {
                    diaryEntries.clear()
                    diaryEntries.addAll(savedEntries)
                }
            }
        } else {
            emotionRecords.putAll(seedDefaults)
        }
    }

    fun saveEmotionForDate(
        dateKey: String,
        emotion: EmotionType,
        reflection: String = "",
        intensity: Int = 4,
        awardCredit: Boolean = true
    ) {
        val isNewDate = !emotionRecords.containsKey(dateKey)
        emotionRecords[dateKey] = EmotionRecord(
            dateKey = dateKey,
            emotion = emotion,
            reflection = reflection.trim(),
            intensity = intensity
        )
        lastMoodEmotion = emotion
        lastMoodIntensity = intensity
        val dayNum = dateKey.split("-").getOrNull(2)?.toIntOrNull()
        if (dayNum != null) {
            emotionByDay[dayNum] = emotion
        }
        if (awardCredit && isNewDate) {
            totalCredits += 15
            storage?.saveTotalCredits(totalCredits)
        }
        if (reflection.isNotBlank()) {
            val readable = formatReadableDate(dateKey)
            diaryEntries.add(
                0,
                DiaryEntry(
                    id = "d${System.currentTimeMillis()}",
                    dateLabel = "$readable · Mood Check-In",
                    day = dayNum ?: 1,
                    emotion = emotion,
                    text = reflection.trim(),
                    aiNote = "Thank you for naming how you feel. Awareness is the first step toward calm clarity."
                )
            )
            storage?.saveDiaryEntries(diaryEntries)
        }
        storage?.saveEmotionRecords(emotionRecords)
    }

    fun saveMoodCheckIn(emotion: EmotionType, intensity: Int, note: String) {
        saveEmotionForDate(
            dateKey = selectedDateKey,
            emotion = emotion,
            reflection = note,
            intensity = intensity,
            awardCredit = true
        )
    }

    fun saveDiaryEntry(text: String, emotion: EmotionType?) {
        if (text.isBlank()) return
        val dayNum = selectedDateKey.split("-").getOrNull(2)?.toIntOrNull() ?: 1
        if (emotion != null) {
            saveEmotionForDate(
                dateKey = selectedDateKey,
                emotion = emotion,
                reflection = text,
                intensity = lastMoodIntensity,
                awardCredit = false
            )
        } else {
            diaryEntries.add(
                0,
                DiaryEntry(
                    id = "d${System.currentTimeMillis()}",
                    dateLabel = "${formatReadableDate(selectedDateKey)} · Inner Diary",
                    day = dayNum,
                    emotion = null,
                    text = text.trim(),
                    aiNote = "Your reflection shows thoughtful honesty. Be gentle with yourself and honor today's progress."
                )
            )
            storage?.saveDiaryEntries(diaryEntries)
        }
        totalCredits += 25
        storage?.saveTotalCredits(totalCredits)
    }

    // AI Mentor mini chat
    val mentorMessages = mutableStateListOf(
        MentorMessage(false, "Good morning, Maya. You've stayed consistent for 8 days. Would you like a 2-minute confidence reset or a quick speaking tip?")
    )

    fun sendMentorMessage(text: String) {
        if (text.isBlank()) return
        mentorMessages.add(MentorMessage(true, text.trim()))
        val reply = when {
            text.contains("confid", ignoreCase = true) ->
                "Try dropping your shoulders, inhaling for 4 seconds, and ending your next sentence on a calm downward note."
            text.contains("speak", ignoreCase = true) || text.contains("comm", ignoreCase = true) ->
                "Start with one clear headline sentence, then pause for a beat. Silence signals poised authority."
            text.contains("style", ignoreCase = true) ->
                "Pair a deep emerald layer with warm ivory near your face—it highlights warmth and executive elegance."
            else ->
                "Small, steady steps compound quickly. Pick one 5-minute action today and let it count completely."
        }
        mentorMessages.add(MentorMessage(false, reply))
    }

    // Settings & Privacy toggles
    var notificationsEnabled by mutableStateOf(true)
    var dailyReminderEnabled by mutableStateOf(true)
    var royalGlowEnabled by mutableStateOf(true)
    var diaryLockEnabled by mutableStateOf(true)
    var aiPersonalizationEnabled by mutableStateOf(true)
    var analyticsSharingEnabled by mutableStateOf(false)
}

@Composable
fun rememberPersonohaAppState(): PersonohaAppState {
    val context = LocalContext.current.applicationContext
    return remember { PersonohaAppState(PersonohaStorage(context)) }
}
