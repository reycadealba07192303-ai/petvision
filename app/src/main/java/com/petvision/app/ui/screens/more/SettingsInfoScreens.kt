package com.petvision.app.ui.screens.more

import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayChevron
import com.petvision.app.ui.components.ClayDefaults
import com.petvision.app.ui.components.ClayDepth
import com.petvision.app.ui.components.ClayIconTile
import com.petvision.app.ui.components.LocalFloatingNavClearance
import com.petvision.app.ui.components.clay
import com.petvision.app.ui.theme.PoppinsFontFamily

/*
 * Settings → About (app version, Privacy Policy, Terms of Service) and Credits,
 * from the Figma "SETTINGS 3–7" frames, styled to match the rest of the app:
 * a soft blue/yellow hero, grouped clay lists, numbered section cards.
 */

private val TintBlue = Color(0xFFB1D7FD)
private val TintGreen = Color(0xFFDDF3E2)
private val TintYellow = Color(0xFFFFF0C2)
private val TintPink = Color(0xFFFFE0EA)

private const val POLICY_UPDATED = "November 19, 2026"

private val TitleStyle = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp)
private val HeadingStyle = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 17.sp)
private val BodyStyle = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 14.sp, lineHeight = 22.sp)
private val SmallStyle = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 12.sp, lineHeight = 17.sp)

/** Version name from the installed package (build.gradle.kts `versionName`). */
@Composable
private fun appVersionName(): String {
    val context = LocalContext.current
    return remember {
        runCatching { context.packageManager.getPackageInfo(context.packageName, 0).versionName }.getOrNull() ?: "—"
    }
}

/* ------------------------------------------------------------------ */
/* Shared pieces                                                       */
/* ------------------------------------------------------------------ */

/** Clay back button + centred title, then the page content. */
@Composable
private fun InfoPage(title: String, onBack: () -> Unit, content: @Composable () -> Unit) = LightBlueSurfaces {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 32.dp + LocalFloatingNavClearance.current)
    ) {
        item {
            Box(Modifier.fillMaxWidth().height(52.dp)) {
                ClayBackButton(onBack = onBack, background = MaterialTheme.colorScheme.surface, modifier = Modifier.align(Alignment.CenterStart))
                Text(title, style = TitleStyle, color = MaterialTheme.colorScheme.onBackground, textAlign = TextAlign.Center, modifier = Modifier.align(Alignment.Center).padding(horizontal = 56.dp))
            }
            Spacer(Modifier.height(20.dp))
            content()
        }
    }
}

@Composable
private fun Pill(text: String, color: Color = MaterialTheme.colorScheme.primaryContainer, textColor: Color = MaterialTheme.colorScheme.onPrimaryContainer) {
    Box(Modifier.clay(shape = ClayDefaults.PillShape, color = color, depth = ClayDepth.Soft).padding(horizontal = 14.dp, vertical = 6.dp)) {
        Text(text, style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp), color = textColor)
    }
}

/** Hero: soft blue → yellow clay card with the app name, optional tagline and version (no illustration). */
@Composable
private fun AppHero(tagline: String? = null) {
    ClayCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(32.dp), color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.surface)))
                    .padding(top = 24.dp, bottom = 22.dp, start = 20.dp, end = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("If You See What I See", style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 23.sp), color = MaterialTheme.colorScheme.onSurface, textAlign = TextAlign.Center)
            if (tagline != null) {
                Text(tagline, style = BodyStyle, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 4.dp))
            }
            Spacer(Modifier.height(12.dp))
            Pill("Version ${appVersionName()}")
        }
    }
}

/** Small uppercase label above a group. */
@Composable
private fun GroupLabel(text: String) {
    Text(
        text.uppercase(),
        style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 12.sp, letterSpacing = 1.2.sp),
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = 8.dp, top = 22.dp, bottom = 10.dp)
    )
}

private data class ListRow(val label: String, val value: String? = null, val onClick: (() -> Unit)? = null)

/** One clay card holding text-only rows (no icons) separated by thin dividers. */
@Composable
private fun GroupedList(rows: List<ListRow>) {
    ClayCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp)) {
        rows.forEachIndexed { index, row ->
            Row(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .then(if (row.onClick != null) Modifier.clickable(onClick = row.onClick) else Modifier)
                        .heightIn(min = 64.dp)
                        .padding(start = 20.dp, end = 16.dp, top = 10.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(row.label, style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 16.sp), color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.weight(1f).padding(end = 14.dp))
                if (row.value != null) Pill(row.value) else ClayChevron()
            }
            if (index < rows.lastIndex) {
                Box(Modifier.padding(horizontal = 20.dp).fillMaxWidth().height(1.dp).background(MaterialTheme.colorScheme.outlineVariant))
            }
        }
    }
}

/** Coloured summary banner at the top of a policy page. */
@Composable
private fun SummaryBanner(tint: Color, title: String, text: String) {
    ClayCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp), color = tint) {
        Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp)) {
            Text(title, style = HeadingStyle, color = Color(0xFF181712))
            Text(text, style = SmallStyle.copy(fontSize = 13.sp, lineHeight = 19.sp), color = Color(0xFF55657C), modifier = Modifier.padding(top = 4.dp))
        }
    }
}

/** Numbered policy section: number badge, heading and body. */
@Composable
private fun NumberedSection(number: Int, heading: String, body: String) {
    ClayCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.Top) {
            ClayIconTile(color = MaterialTheme.colorScheme.primaryContainer, shape = CircleShape, modifier = Modifier.size(34.dp)) {
                Text("$number", style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 15.sp), color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Column(Modifier.padding(start = 14.dp)) {
                Text(heading, style = HeadingStyle, color = MaterialTheme.colorScheme.onSurface, modifier = Modifier.padding(top = 4.dp))
                Text(body, style = BodyStyle, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 6.dp))
            }
        }
    }
}

@Composable
private fun PolicyPage(
    title: String,
    onBack: () -> Unit,
    bannerTint: Color,
    bannerTitle: String,
    bannerText: String,
    sections: List<Pair<String, String>>
) {
    InfoPage(title = title, onBack = onBack) {
        SummaryBanner(bannerTint, bannerTitle, bannerText)
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            Pill("Last updated · $POLICY_UPDATED", color = MaterialTheme.colorScheme.surface, textColor = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Spacer(Modifier.height(14.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            sections.forEachIndexed { index, (heading, body) -> NumberedSection(index + 1, heading, body) }
        }
    }
}

/* ------------------------------------------------------------------ */
/* About                                                               */
/* ------------------------------------------------------------------ */

@Composable
internal fun AboutInfoScreen(onBack: () -> Unit, onOpenPrivacy: () -> Unit, onOpenTerms: () -> Unit) {
    InfoPage(title = "About", onBack = onBack) {
        AppHero(
            "Learn how cats and dogs perceive colors and their surroundings, explore their vision through camera filters, and discover helpful pet care information."
        )
        GroupLabel("App information")
        GroupedList(
            listOf(
                ListRow("App Version", value = appVersionName()),
                ListRow("Privacy Policy", onClick = onOpenPrivacy),
                ListRow("Terms of Service", onClick = onOpenTerms)
            )
        )
        Text(
            "Made for curious pet lovers",
            style = SmallStyle,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
        )
    }
}

/* ------------------------------------------------------------------ */
/* Privacy Policy / Terms of Service                                   */
/* ------------------------------------------------------------------ */

@Composable
internal fun PrivacyPolicyScreen(onBack: () -> Unit) {
    PolicyPage(
        title = "Privacy Policy",
        onBack = onBack,
        bannerTint = TintGreen,
        bannerTitle = "Your data stays with you",
        bannerText = "No account, no sign-up, nothing collected.",
        sections =
            listOf(
                "Information we collect" to
                    "We do not collect, store, or share any personal data. No account or sign-up is required, and your display preferences (like Dark Mode and Larger Text) stay strictly on your device.",
                "How we use it" to
                    "Because we don't collect your data, we never use, sell, or share it. Everything runs locally on your phone to power the visual simulations and learning content that show how cats and dogs see the world."
            )
    )
}

@Composable
internal fun TermsOfServiceScreen(onBack: () -> Unit) {
    PolicyPage(
        title = "Terms of Service",
        onBack = onBack,
        bannerTint = TintYellow,
        bannerTitle = "For learning and fun",
        bannerText = "Simple rules for using the app.",
        sections =
            listOf(
                "Acceptance of terms" to
                    "By using this app, you agree to these terms. If you do not agree, please stop using the app.",
                "Using the app" to
                    "We built this app for general learning and entertainment only. Our visual simulations show an approximation of how cats and dogs see the world; they are not a scientific or veterinary tool. Please use the app responsibly, and do not copy, modify, or misuse any part of it."
            )
    )
}

/* ------------------------------------------------------------------ */
/* Credits                                                             */
/* ------------------------------------------------------------------ */

private data class TeamMember(val name: String, val role: String, val tint: Color)

private val team =
    listOf(
        // Researchers first, then developers.
        TeamMember("Allene Niña Cantada", "Researcher · UI/UX Designer · Illustrator", TintPink),
        TeamMember("Raffy Sabijon", "Researcher · UI/UX Designer", TintGreen),
        TeamMember("Laurice Tandang", "Researcher · UI/UX Designer", TintYellow),
        TeamMember("Jay Remollo", "Developer", TintBlue),
        TeamMember("Reyca De Alba", "Developer", TintPink)
    )

private val visualSources =
    listOf(
        "Unsplash", "Pexels", "Brown Dog Eye Close Up", "Cat Fanciers' Association", "Pets on Me", "Petfinder",
        "Kelowna Kennel Club", "American Short Fiction", "Happy Tails Pet Resort", "Lane Veterinary", "ExpertoAnimal",
        "Preventive Vet", "Yappily", "Royal Canin", "HowStuffWorks", "Newsweek", "Magnific"
    )

private fun initials(name: String): String =
    name.split(" ").filter { it.isNotBlank() }.let { (it.first().take(1) + it.last().take(1)).uppercase() }

@Composable
private fun TeamCard(member: TeamMember) {
    ClayCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
            ClayIconTile(color = member.tint, shape = CircleShape, modifier = Modifier.size(52.dp)) {
                Text(initials(member.name), style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 18.sp), color = Color(0xFF181712))
            }
            Column(Modifier.weight(1f).padding(start = 14.dp)) {
                Text(member.name, style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 21.sp), color = MaterialTheme.colorScheme.onSurface)
                Text(member.role, style = SmallStyle, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 3.dp))
            }
        }
    }
}

@Composable
private fun ResourceCard(emoji: String, tint: Color, title: String, text: String) {
    ClayCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            ClayIconTile(color = tint, shape = RoundedCornerShape(14.dp), modifier = Modifier.size(46.dp)) {
                Text(emoji, style = TextStyle(fontSize = 19.sp))
            }
            Column(Modifier.weight(1f).padding(start = 14.dp)) {
                Text(title, style = HeadingStyle, color = MaterialTheme.colorScheme.onSurface)
                Text(text, style = SmallStyle.copy(fontSize = 13.sp, lineHeight = 19.sp), color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 3.dp))
            }
        }
    }
}

@Composable
internal fun CreditsScreen(onBack: () -> Unit) {
    InfoPage(title = "Credits", onBack = onBack) {
        AppHero()

        GroupLabel("The team")
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            team.forEach { member -> TeamCard(member) }
        }

        GroupLabel("Research & resources")
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            ResourceCard("Aa", TintBlue, "Typography", "Poppins font family")
            ResourceCard("R", TintGreen, "Vision research", "Studies on feline and canine color perception and visual acuity")
        }

        GroupLabel("Image sources")
        ClayCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(26.dp)) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                visualSources.forEachIndexed { index, source ->
                    Row(Modifier.fillMaxWidth().heightIn(min = 42.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text((index + 1).toString().padStart(2, '0'), style = SmallStyle, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(end = 14.dp))
                        Text(source, style = BodyStyle, color = MaterialTheme.colorScheme.onSurface)
                    }
                    if (index < visualSources.lastIndex) {
                        Box(Modifier.fillMaxWidth().height(1.dp).background(MaterialTheme.colorScheme.outlineVariant))
                    }
                }
            }
        }

        Text(
            "Thank you to every pet lover, photographer and researcher whose work made this app possible.",
            style = SmallStyle,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(top = 22.dp, start = 12.dp, end = 12.dp)
        )
    }
}
