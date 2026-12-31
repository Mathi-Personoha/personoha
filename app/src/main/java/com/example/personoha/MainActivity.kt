package com.example.personoha

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.personoha.ui.components.LocalOpenDrawer
import com.example.personoha.ui.components.PersonohaBottomNavigation
import com.example.personoha.ui.components.PersonohaDrawerContent
import com.example.personoha.ui.components.TaskRewardDialog
import kotlinx.coroutines.launch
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
import com.example.personoha.ui.theme.DeepEmerald
import com.example.personoha.ui.theme.PersonohaTheme

private val AuthAndOnboardingScreens = setOf(
    Screen.SPLASH,
    Screen.WELCOME,
    Screen.SIGN_IN,
    Screen.CREATE_ACCOUNT,
    Screen.GROWTH_GOALS,
    Screen.YOUR_PACE,
    Screen.PLAN_READY
)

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
                val navController = rememberNavController()
                appState.bindNavController(navController)

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                val currentScreen = currentRoute?.let { route ->
                    Screen.entries.firstOrNull { it.name == route }
                } ?: appState.currentScreen

                LaunchedEffect(currentScreen) {
                    appState.currentScreenState = currentScreen
                }

                val showBottomBar = currentScreen !in AuthAndOnboardingScreens
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val coroutineScope = rememberCoroutineScope()

                val openDrawerAction: (() -> Unit)? = if (showBottomBar) {
                    { coroutineScope.launch { drawerState.open() } }
                } else {
                    null
                }

                CompositionLocalProvider(LocalOpenDrawer provides openDrawerAction) {
                    ModalNavigationDrawer(
                        drawerState = drawerState,
                        gesturesEnabled = showBottomBar,
                        drawerContent = {
                            if (showBottomBar) {
                                PersonohaDrawerContent(
                                    userName = appState.userName,
                                    totalCredits = appState.totalCredits,
                                    onNavigateHome = { appState.navigateTab(Screen.TODAY_DASHBOARD) },
                                    onNavigateProfile = { appState.navigateTab(Screen.PROFILE) },
                                    onNavigateSettings = { appState.navigate(Screen.SETTINGS) },
                                    onNavigateNotifications = { appState.navigate(Screen.SETTINGS) },
                                    onNavigatePrivacy = { appState.navigate(Screen.PRIVACY_AND_DATA) },
                                    onLogout = { appState.resetTo(Screen.WELCOME) },
                                    onCloseDrawer = { coroutineScope.launch { drawerState.close() } }
                                )
                            }
                        }
                    ) {
                        Scaffold(
                            containerColor = DeepEmerald,
                            contentWindowInsets = WindowInsets(0, 0, 0, 0),
                            bottomBar = {
                                if (showBottomBar) {
                                    PersonohaBottomNavigation(
                                        currentScreen = currentScreen,
                                        onNavigateTab = { tabScreen ->
                                            appState.navigateTab(tabScreen)
                                        }
                                    )
                                }
                            }
                        ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.SPLASH.name,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        enterTransition = { fadeIn(animationSpec = tween(240)) },
                        exitTransition = { fadeOut(animationSpec = tween(240)) }
                    ) {
                        composable(Screen.SPLASH.name) {
                            PersonohaSplashScreen {
                                appState.resetTo(Screen.WELCOME)
                            }
                        }

                        // Module 1: Onboarding & Account (Screens 01–06)
                        composable(Screen.WELCOME.name) {
                            WelcomeScreen(
                                onSkip = { appState.navigate(Screen.TODAY_DASHBOARD) },
                                onGetStarted = { appState.navigate(Screen.GROWTH_GOALS) },
                                onSignIn = { appState.navigate(Screen.SIGN_IN) }
                            )
                        }
                        composable(Screen.SIGN_IN.name) { SignInScreen(appState) }
                        composable(Screen.CREATE_ACCOUNT.name) { CreateAccountScreen(appState) }
                        composable(Screen.GROWTH_GOALS.name) { GrowthGoalsScreen(appState) }
                        composable(Screen.YOUR_PACE.name) { YourPaceScreen(appState) }
                        composable(Screen.PLAN_READY.name) { PlanReadyScreen(appState) }

                        // Module 2: Personality Assessment & Dashboard (Screens 07–12)
                        composable(Screen.TODAY_DASHBOARD.name) { TodayDashboardScreen(appState) }
                        composable(Screen.ASSESSMENT_INTRO.name) { AssessmentIntroScreen(appState) }
                        composable(Screen.ASSESSMENT.name) { PersonalityAssessmentScreen(appState) }
                        composable(Screen.PERSONALITY_RESULTS.name) { PersonalityResultsScreen(appState) }
                        composable(Screen.TRAIT_DETAIL.name) { TraitDetailScreen(appState) }
                        composable(Screen.GROWTH_PLAN.name) { GrowthPlanScreen(appState) }

                        // Module 3: AI Personal Mentor (Screens 13–18)
                        composable(Screen.AI_GROWTH_COACH.name) { AiGrowthCoachScreen(appState) }
                        composable(Screen.CONFIDENCE_DEV.name) { ConfidenceDevScreen(appState) }
                        composable(Screen.PERSONAL_DEV.name) { PersonalDevScreen(appState) }
                        composable(Screen.COMMUNICATION_DEV.name) { CommunicationDevScreen(appState) }
                        composable(Screen.SPEAKING_PRACTICE.name) { SpeakingPracticeScreen(appState) }
                        composable(Screen.PRACTICE_FEEDBACK.name) { PracticeFeedbackScreen(appState) }

                        // Module 4: Personal Style & Appearance (Screens 19–20)
                        composable(Screen.PERSONAL_STYLE.name) { PersonalStyleScreen(appState) }
                        composable(Screen.STYLE_GUIDE.name) { StyleGuideScreen(appState) }

                        // Module 5: Emotional Development & Inner Diary (Screens 21–24)
                        composable(Screen.EMOTIONAL_AWARENESS.name) { EmotionalAwarenessScreen(appState) }
                        composable(Screen.MOOD_CHECK_IN.name) { MoodCheckInScreen(appState) }
                        composable(Screen.INNER_DIARY.name) { InnerDiaryScreen(appState) }
                        composable(Screen.DAILY_HABITS.name) { DailyHabitsScreen(appState) }

                        // Module 6: Growth Tracking, Profile & Settings (Screens 25–30)
                        composable(Screen.HABIT_DETAIL.name) { HabitDetailScreen(appState) }
                        composable(Screen.PROGRESS_DASHBOARD.name) { ProgressDashboardScreen(appState) }
                        composable(Screen.MILESTONES.name) { MilestonesScreen(appState) }
                        composable(Screen.PROFILE.name) { ProfileScreen(appState) }
                        composable(Screen.SETTINGS.name) { SettingsScreen(appState) }
                        composable(Screen.PRIVACY_AND_DATA.name) { PrivacyAndDataScreen(appState) }
                    }
                }
                    }
                }

                TaskRewardDialog(
                    event = appState.pendingTaskReward,
                    onDismiss = { appState.dismissTaskReward() }
                )
            }
        }
    }
}
