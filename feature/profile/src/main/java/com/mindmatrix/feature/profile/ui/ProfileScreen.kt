package com.mindmatrix.feature.profile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.mindmatrix.core.domain.model.User
import com.mindmatrix.core.ui.components.*
import com.mindmatrix.core.ui.theme.EcoGreen
import com.mindmatrix.core.ui.theme.CarpentryAmber
import com.mindmatrix.core.ui.theme.WasteRed

/**
 * Shared profile & rewards screen.
 * [scoreLabel] and [scorePrimary] allow per-app customization (eco score vs business score).
 */
@Composable
fun ProfileScreen(
    user: User,
    scoreLabel: String = "Eco Score",
    primaryScore: Int = user.ecoScore,
    maxScore: Int = 1000,
    onSignOut: () -> Unit
) {
    val badges = listOf(
        BadgeData("First Report", Icons.Default.Flag, EcoGreen),
        BadgeData("10 Reports", Icons.Default.Star, CarpentryAmber),
        BadgeData("Cleanup Pro", Icons.Default.CheckCircle, EcoGreen),
        BadgeData("Top Volunteer", Icons.Default.EmojiEvents, CarpentryAmber)
    ).take(if (user.ecoScore >= 100) 4 else if (user.ecoScore >= 50) 3 else if (user.ecoScore >= 10) 2 else 1)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // ── Profile Header ───────────────────────────────────────────────
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
                                Color.Transparent
                            )
                        )
                    )
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Avatar
                    if (user.photoUrl.isNotBlank()) {
                        AsyncImage(
                            model = user.photoUrl,
                            contentDescription = "Avatar",
                            modifier = Modifier
                                .size(96.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(96.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = user.displayName.firstOrNull()?.uppercase() ?: "U",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = user.displayName.ifBlank { "User" },
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = user.email,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // ── Score Progress ───────────────────────────────────────────────
        item {
            GlassCard(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                Text(
                    text = "$scoreLabel: $primaryScore / $maxScore",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(10.dp))
                LabeledProgressBar(
                    label = "Progress to next level",
                    progress = (primaryScore.toFloat() / maxScore).coerceIn(0f, 1f),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // ── Stats row ────────────────────────────────────────────────────
        item {
            Spacer(Modifier.height(4.dp))
            Row(
                modifier = Modifier.padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatTile(
                    icon = Icons.Default.Assignment,
                    value = "${user.totalReports}",
                    label = "Reports",
                    modifier = Modifier.weight(1f)
                )
                StatTile(
                    icon = Icons.Default.RequestQuote,
                    value = "${user.totalQuotes}",
                    label = "Quotes",
                    tint = CarpentryAmber,
                    modifier = Modifier.weight(1f)
                )
                StatTile(
                    icon = Icons.Default.EmojiEvents,
                    value = "${badges.size}",
                    label = "Badges",
                    tint = EcoGreen,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // ── Achievements ─────────────────────────────────────────────────
        item {
            Spacer(Modifier.height(16.dp))
            SectionHeader(
                title = "Achievements",
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                badges.forEach { badge ->
                    BadgeChip(label = badge.label, icon = badge.icon, color = badge.color)
                }
            }
        }

        // ── Sign Out ──────────────────────────────────────────────────────
        item {
            Spacer(Modifier.height(32.dp))
            OutlinedButton(
                onClick = onSignOut,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = WasteRed
                )
            ) {
                Icon(Icons.Default.Logout, contentDescription = "Sign Out", tint = WasteRed)
                Spacer(Modifier.width(8.dp))
                Text("Sign Out", color = WasteRed, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

private data class BadgeData(
    val label: String,
    val icon: ImageVector,
    val color: Color
)
