package com.example.personoha.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.personoha.ui.components.IconCircleBadge
import com.example.personoha.ui.components.PersonohaCard
import com.example.personoha.ui.components.PersonohaIcon
import com.example.personoha.ui.components.PersonohaPrimaryButton
import com.example.personoha.ui.components.PersonohaSecondaryButton
import com.example.personoha.ui.components.PersonohaTopBar
import com.example.personoha.ui.components.PillTag
import com.example.personoha.ui.components.ScreenScaffold
import com.example.personoha.ui.components.SectionHeader
import com.example.personoha.ui.navigation.PersonohaAppState
import com.example.personoha.ui.navigation.Screen
import com.example.personoha.ui.theme.CardEmerald
import com.example.personoha.ui.theme.CardEmeraldDeep
import com.example.personoha.ui.theme.DarkForest
import com.example.personoha.ui.theme.DarkestEmerald
import com.example.personoha.ui.theme.GoldBorder
import com.example.personoha.ui.theme.GoldBorderStrong
import com.example.personoha.ui.theme.LightGold
import com.example.personoha.ui.theme.LuxuryGold
import com.example.personoha.ui.theme.MintAccent
import com.example.personoha.ui.theme.MintGlow
import com.example.personoha.ui.theme.SoftSage
import com.example.personoha.ui.theme.WarmIvory

// SCREEN 19 – PERSONAL STYLE
@Composable
fun PersonalStyleScreen(appState: PersonohaAppState) {
    val archetypes = listOf("Timeless Minimal", "Warm Classic", "Refined Creative", "Relaxed Executive")
    val categories = listOf("Smart Casual", "Tailored Layers", "Elevated Basics", "Occasion Wear")
    val palettes = listOf(
        Pair("Emerald & Warm Ivory", listOf(DarkForest, Color(0xFFFFF8E8), LuxuryGold)),
        Pair("Midnight & Champagne", listOf(Color(0xFF192A38), Color(0xFFEBD9B4), Color(0xFF8C7A6B))),
        Pair("Sage & Soft Sand", listOf(Color(0xFF5D7A6E), Color(0xFFE6DEC8), Color(0xFF3E4C46)))
    )

    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "Find Your Signature Style",
                eyebrow = "Personal Style Advisor",
                onBack = { appState.popBack() },
                credits = appState.totalCredits
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                "Dress to honor how you want to feel—poised, comfortable, and effortlessly you.",
                style = MaterialTheme.typography.bodyMedium,
                color = SoftSage
            )
            Spacer(Modifier.height(16.dp))

            SectionHeader("Style Preference")
            Spacer(Modifier.height(10.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                archetypes.take(2).forEach { style ->
                    val active = appState.selectedStyleArchetype == style
                    StyleChip(style, active, Modifier.weight(1f)) { appState.selectedStyleArchetype = style }
                }
            }
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                archetypes.drop(2).forEach { style ->
                    val active = appState.selectedStyleArchetype == style
                    StyleChip(style, active, Modifier.weight(1f)) { appState.selectedStyleArchetype = style }
                }
            }

            Spacer(Modifier.height(18.dp))
            SectionHeader("Clothing Categories")
            Spacer(Modifier.height(10.dp))
            categories.forEach { cat ->
                val selected = appState.selectedClothingCategories.contains(cat)
                PersonohaCard(
                    borderColor = if (selected) LightGold else GoldBorder,
                    backgroundColor = if (selected) Color(0xFF155749) else CardEmerald,
                    onClick = {
                        if (selected) appState.selectedClothingCategories.remove(cat)
                        else appState.selectedClothingCategories.add(cat)
                    },
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconCircleBadge(PersonohaIcon.SHIRT, size = 36.dp)
                        Spacer(Modifier.width(12.dp))
                        Text(cat, style = MaterialTheme.typography.titleSmall, color = WarmIvory, modifier = Modifier.weight(1f))
                        if (selected) PillTag("Selected", LightGold)
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            SectionHeader("Color Palette")
            Spacer(Modifier.height(10.dp))
            palettes.forEach { (name, swatches) ->
                val active = appState.selectedColorPalette == name
                PersonohaCard(
                    borderColor = if (active) LightGold else GoldBorder,
                    onClick = { appState.selectedColorPalette = name },
                    modifier = Modifier.padding(bottom = 10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            swatches.forEach { color ->
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                        .border(1.dp, GoldBorderStrong, CircleShape)
                                )
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(name, style = MaterialTheme.typography.titleSmall, color = WarmIvory, modifier = Modifier.weight(1f))
                        if (active) PillTag("Active", MintAccent, MintGlow)
                    }
                }
            }

            Spacer(Modifier.height(14.dp))
            PersonohaPrimaryButton(
                text = "Open My Style Guide",
                onClick = { appState.navigate(Screen.STYLE_GUIDE) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun StyleChip(label: String, active: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = if (active) LightGold else CardEmeraldDeep,
        border = BorderStroke(1.dp, if (active) LightGold else GoldBorder)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = if (active) DarkestEmerald else WarmIvory,
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 10.dp)
        )
    }
}

// SCREEN 20 – STYLE GUIDE
@Composable
fun StyleGuideScreen(appState: PersonohaAppState) {
    ScreenScaffold(
        topBar = {
            PersonohaTopBar(
                title = "The Everyday Edit",
                eyebrow = appState.selectedStyleArchetype,
                onBack = { appState.popBack() },
                credits = appState.totalCredits
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            PersonohaCard(backgroundColor = CardEmeraldDeep, borderColor = GoldBorderStrong) {
                Text("YOUR SIGNATURE COMBINATION", style = MaterialTheme.typography.labelSmall, color = MintAccent)
                Spacer(Modifier.height(6.dp))
                Text(appState.selectedColorPalette, style = MaterialTheme.typography.headlineSmall, color = LightGold)
                Spacer(Modifier.height(6.dp))
                Text("Softly structured layers paired with warm metallic accents communicate poise without effort.", style = MaterialTheme.typography.bodySmall, color = SoftSage)
            }

            Spacer(Modifier.height(16.dp))
            SectionHeader("Outfit Inspirations")
            Spacer(Modifier.height(10.dp))

            OutfitCard(
                title = "Morning Presentation",
                items = "Tailored deep-emerald blazer · Warm ivory knit · Brushed gold studs",
                mood = "Poised & Authoritative",
                colors = listOf(DarkForest, Color(0xFFFFF8E8), LuxuryGold)
            )
            OutfitCard(
                title = "Coffee & Deep Work",
                items = "Crisp linen shirt · Soft sage trousers · Minimal leather watch",
                mood = "Calm & Focused",
                colors = listOf(Color(0xFFC5D9CE), Color(0xFFE8E2D4), Color(0xFF4D665C))
            )
            OutfitCard(
                title = "Evening Dinner",
                items = "Satin emerald midi or dark knit · Champagne scarf · Soft warm fragrance",
                mood = "Warm & Refined",
                colors = listOf(Color(0xFF064C3E), Color(0xFFF3D58D), Color(0xFF0B2923))
            )

            Spacer(Modifier.height(10.dp))
            PersonohaCard {
                Text("GROOMING & PRESENCE TIPS", style = MaterialTheme.typography.labelSmall, color = LightGold)
                Spacer(Modifier.height(8.dp))
                Text(
                    "• Keep shoes clean and pressed—it anchors every outfit.\n• Choose one signature scent that evokes calm confidence.\n• Tailor shoulder seams for an instant posture lift.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmIvory
                )
            }

            Spacer(Modifier.height(18.dp))
            PersonohaPrimaryButton(
                text = if (appState.styleSaved) "Look Saved to Profile" else "Save My Everyday Edit (+15 pts)",
                trailingIcon = PersonohaIcon.CHECK,
                onClick = {
                    if (!appState.styleSaved) {
                        appState.styleSaved = true
                        appState.totalCredits += 15
                    }
                }
            )
            Spacer(Modifier.height(10.dp))
            PersonohaSecondaryButton(
                text = "Back to Growth Plan",
                onClick = { appState.navigateTab(Screen.GROWTH_PLAN) }
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun OutfitCard(title: String, items: String, mood: String, colors: List<Color>) {
    PersonohaCard(modifier = Modifier.padding(bottom = 10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = WarmIvory)
            PillTag(mood, MintAccent, MintGlow)
        }
        Spacer(Modifier.height(8.dp))
        Text(items, style = MaterialTheme.typography.bodySmall, color = SoftSage)
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            colors.forEach { c ->
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(c)
                        .border(1.dp, GoldBorderStrong, CircleShape)
                )
            }
        }
    }
}
