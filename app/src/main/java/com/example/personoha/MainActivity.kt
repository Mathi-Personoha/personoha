package com.example.personoha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.core.view.WindowCompat
import com.example.personoha.ui.navigation.Screen
import com.example.personoha.ui.navigation.rememberPersonohaAppState
import com.example.personoha.ui.screens.AiGrowthCoachScreen
import com.example.personoha.ui.screens.AssessmentIntroScreen
import com.example.personoha.ui.screens.CommunicationDevScreen
import com.example.personoha.ui.screens.ConfidenceDevScreen
import com.example.personoha.ui.screens.CreateAccountScreen
import com.example.personoha.ui.screens.DailyHabitsScreen
import com.example.personoha.ui.screens.EmotionalAwarenessScreen
import com.example.personoha.ui.screens.GrowthGoalsScreen
import com.example.personoha.ui.screens.GrowthPlanScreen
import com.example.personoha.ui.screens.HabitDetailScreen
import com.example.personoha.ui.screens.InnerDiaryScreen
import com.example.personoha.ui.screens.MilestonesScreen
import com.example.personoha.ui.screens.MoodCheckInScreen
import com.example.personoha.ui.screens.PersonalDevScreen
import com.example.personoha.ui.screens.PersonalStyleScreen
import com.example.personoha.ui.screens.PersonalityAssessmentScreen
import com.example.personoha.ui.screens.PersonalityResultsScreen
import com.example.personoha.ui.screens.PlanReadyScreen
import com.example.personoha.ui.screens.PracticeFeedbackScreen
import com.example.personoha.ui.screens.PrivacyAndDataScreen
import com.example.personoha.ui.screens.ProfileScreen
import com.example.personoha.ui.screens.ProgressDashboardScreen
import com.example.personoha.ui.screens.SettingsScreen
import com.example.personoha.ui.screens.SignInScreen
import com.example.personoha.ui.screens.SpeakingPracticeScreen
import com.example.personoha.ui.screens.StyleGuideScreen
import com.example.personoha.ui.screens.TodayDashboardScreen
import com.example.personoha.ui.screens.TraitDetailScreen
import com.example.personoha.ui.screens.WelcomeOnboardingScreen
import com.example.personoha.ui.screens.YourPaceScreen
import com.example.personoha.ui.theme.PersonohaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.enableEdgeToEdge(window)
        WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        setContent {
            PersonohaTheme {
                val appState = rememberPersonohaAppState()

                BackHandler(enabled = appState.canGoBack && appState.currentScreen != Screen.SPLASH) {
                    appState.popBack()
                }

                Crossfade(
                    targetState = appState.currentScreen,
                    animationSpec = tween(durationMillis = 360),
                    label = "Personoha Navigation"
                ) { screen ->
                    when (screen) {
                        Screen.SPLASH -> PersonohaSplashScreen(
                            onFinished = { appState.resetTo(Screen.WELCOME) }
                        )

                        // Module 1: Onboarding & Account (Screens 01–06)
                        Screen.WELCOME -> WelcomeOnboardingScreen(appState)
                        Screen.SIGN_IN -> SignInScreen(appState)
                        Screen.CREATE_ACCOUNT -> CreateAccountScreen(appState)
                        Screen.GROWTH_GOALS -> GrowthGoalsScreen(appState)
                        Screen.YOUR_PACE -> YourPaceScreen(appState)
                        Screen.PLAN_READY -> PlanReadyScreen(appState)

                        // Module 2: Personality Assessment & Dashboard (Screens 07–12)
                        Screen.TODAY_DASHBOARD -> TodayDashboardScreen(appState)
                        Screen.ASSESSMENT_INTRO -> AssessmentIntroScreen(appState)
                        Screen.ASSESSMENT -> PersonalityAssessmentScreen(appState)
                        Screen.PERSONALITY_RESULTS -> PersonalityResultsScreen(appState)
                        Screen.TRAIT_DETAIL -> TraitDetailScreen(appState)
                        Screen.GROWTH_PLAN -> GrowthPlanScreen(appState)

                        // Module 3: AI Personal Mentor (Screens 13–18)
                        Screen.AI_GROWTH_COACH -> AiGrowthCoachScreen(appState)
                        Screen.CONFIDENCE_DEV -> ConfidenceDevScreen(appState)
                        Screen.PERSONAL_DEV -> PersonalDevScreen(appState)
                        Screen.COMMUNICATION_DEV -> CommunicationDevScreen(appState)
                        Screen.SPEAKING_PRACTICE -> SpeakingPracticeScreen(appState)
                        Screen.PRACTICE_FEEDBACK -> PracticeFeedbackScreen(appState)

                        // Module 4: Personal Style & Appearance (Screens 19–20)
                        Screen.PERSONAL_STYLE -> PersonalStyleScreen(appState)
                        Screen.STYLE_GUIDE -> StyleGuideScreen(appState)

                        // Module 5: Emotional Development & Inner Diary (Screens 21–24)
                        Screen.EMOTIONAL_AWARENESS -> EmotionalAwarenessScreen(appState)
                        Screen.MOOD_CHECK_IN -> MoodCheckInScreen(appState)
                        Screen.INNER_DIARY -> InnerDiaryScreen(appState)
                        Screen.DAILY_HABITS -> DailyHabitsScreen(appState)

                        // Module 6: Growth Tracking, Profile & Settings (Screens 25–30)
                        Screen.HABIT_DETAIL -> HabitDetailScreen(appState)
                        Screen.PROGRESS_DASHBOARD -> ProgressDashboardScreen(appState)
                        Screen.MILESTONES -> MilestonesScreen(appState)
                        Screen.PROFILE -> ProfileScreen(appState)
                        Screen.SETTINGS -> SettingsScreen(appState)
                        Screen.PRIVACY_AND_DATA -> PrivacyAndDataScreen(appState)
                    }
                }
            }
        }
    }
}
