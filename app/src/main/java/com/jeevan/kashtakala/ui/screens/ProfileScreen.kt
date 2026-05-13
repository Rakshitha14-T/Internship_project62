package com.jeevan.kashtakala.ui.screens

import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jeevan.kashtakala.data.model.CarpenterLevel
import com.jeevan.kashtakala.data.model.User
import com.jeevan.kashtakala.ui.components.SectionHeader
import com.jeevan.kashtakala.ui.viewmodel.AuthViewModel
import com.jeevan.kashtakala.ui.viewmodel.UserViewModel

@Composable
fun ProfileScreen(viewModel: UserViewModel, authViewModel: AuthViewModel) {
    val user by viewModel.userData.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(24.dp))
            ProfileHeader(user)
        }

        item {
            user?.let { LevelProgressCard(it) }
        }

        item {
            SectionHeader(title = "Business Statistics")
            BusinessStatsGrid(user)
        }

        item {
            SectionHeader(title = "Professional Badges")
            AchievementGrid()
        }

        item {
            user?.let { MotivationalMessageCard(it.level) }
        }

        item {
            Button(
                onClick = { authViewModel.logout() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Logout")
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ProfileHeader(user: User?) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(60.dp), tint = Color.Gray)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = user?.name ?: "Master Artisan",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
        )
        Text(
            text = user?.level?.displayName ?: "Novice Carpenter",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun LevelProgressCard(user: User) {
    val level = user.level
    val nextLevel = CarpenterLevel.entries.getOrNull(level.ordinal + 1)
    val progress = if (level.nextLevelPoints != null) {
        (user.experiencePoints - level.minPoints).toFloat() / (level.nextLevelPoints - level.minPoints).toFloat()
    } else 1f

    val animatedProgress by animateFloatAsState(targetValue = progress.coerceIn(0f, 1f))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Crafting Progress", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("${user.experiencePoints} XP", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surface
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(level.displayName, style = MaterialTheme.typography.labelMedium, color = Color.Gray)
                nextLevel?.let {
                    Text(it.displayName, style = MaterialTheme.typography.labelMedium, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun MotivationalMessageCard(level: CarpenterLevel) {
    val message = when(level) {
        CarpenterLevel.NOVICE -> "Every masterpiece starts with a single cut. Welcome to Kashta-Kala!"
        CarpenterLevel.APPRENTICE -> "Your skills are growing. Precision is the key to excellence."
        CarpenterLevel.CRAFTSMAN -> "A true craftsman respects the wood. You're making great progress!"
        CarpenterLevel.ARTISAN -> "Your designs are becoming legendary. Keep pushing the boundaries."
        CarpenterLevel.MASTER -> "A master knows every grain. You are an inspiration to all."
        CarpenterLevel.LEGEND -> "The wood speaks through you. You have achieved immortality in craft."
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )
        }
    }
}

@Composable
fun BusinessStatsGrid(user: User?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        StatCard(
            label = "Quotes",
            value = user?.quotesGenerated?.toString() ?: "0",
            icon = Icons.Default.ReceiptLong,
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.secondary
        )
        StatCard(
            label = "Projects",
            value = user?.projectsCompleted?.toString() ?: "0",
            icon = Icons.Default.TaskAlt,
            modifier = Modifier.weight(1f),
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun StatCard(label: String, value: String, icon: ImageVector, modifier: Modifier, color: Color) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = value, style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold))
            Text(text = label, style = MaterialTheme.typography.labelMedium, color = Color.Gray)
        }
    }
}

@Composable
fun AchievementGrid() {
    val achievements = listOf(
        Triple("First Cut", Icons.Default.Handyman, Color(0xFF8D6E63)),
        Triple("Design Master", Icons.Default.Draw, Color(0xFFD7CCC8)),
        Triple("Golden Quote", Icons.Default.Stars, Color(0xFFFFD700)),
        Triple("Wood Whisperer", Icons.Default.Eco, Color(0xFF4CAF50))
    )

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        achievements.chunked(2).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { (name, icon, color) ->
                    AchievementCard(name, icon, color, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun AchievementCard(name: String, icon: ImageVector, color: Color, modifier: Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(name, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
        }
    }
}
