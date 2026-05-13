package com.jeevan.kashtakala.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jeevan.kashtakala.ui.components.SectionHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuotesScreen() {
    var searchQuery by remember { mutableStateOf("") }
    
    val mockQuotes = listOf(
        Quote("QT-2026-001", "Mr. Ramesh Sharma", "14 May 2026", 45000.0, QuoteStatus.SENT),
        Quote("QT-2026-002", "Sunil Verma", "12 May 2026", 12500.0, QuoteStatus.DRAFT),
        Quote("QT-2026-003", "Hotel Grand Regency", "10 May 2026", 280000.0, QuoteStatus.APPROVED),
        Quote("QT-2026-004", "Anil K.", "08 May 2026", 8500.0, QuoteStatus.EXPIRED)
    )

    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(MaterialTheme.colorScheme.background).padding(top = 16.dp)) {
                Text(
                    text = "Quotations",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search customers or ID...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                    )
                )
                Spacer(Modifier.height(16.dp))
            }
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { /* New Quote */ },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = Color.White,
                shape = CircleShape,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("New Quote") }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SectionHeader(title = "Recent Quotes")
            }
            
            items(mockQuotes.filter { it.customerName.contains(searchQuery, ignoreCase = true) || it.id.contains(searchQuery) }) { quote ->
                QuoteCard(quote)
            }
            
            item {
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun QuoteCard(quote: Quote) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(quote.id, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                StatusBadge(quote.status)
            }
            
            Spacer(Modifier.height(8.dp))
            
            Text(quote.customerName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            
            Spacer(Modifier.height(4.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Event, null, modifier = Modifier.size(14.dp), tint = Color.Gray)
                Spacer(Modifier.width(4.dp))
                Text(quote.date, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
            
            Divider(modifier = Modifier.padding(vertical = 12.dp), thickness = 0.5.dp)
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Total Amount", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                    Text("₹${String.format("%,.0f", quote.amount)}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                }
                
                Row {
                    IconButton(onClick = { /* Share */ }) {
                        Icon(Icons.Default.Share, "Share", tint = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = { /* Download */ }) {
                        Icon(Icons.Default.Download, "Download", tint = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}

@Composable
fun StatusBadge(status: QuoteStatus) {
    val color = when(status) {
        QuoteStatus.DRAFT -> Color.Gray
        QuoteStatus.SENT -> MaterialTheme.colorScheme.primary
        QuoteStatus.APPROVED -> Color(0xFF4CAF50)
        QuoteStatus.EXPIRED -> Color(0xFFF44336)
    }
    
    Surface(
        color = color.copy(alpha = 0.12f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = status.name,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = FontWeight.Bold
        )
    }
}

data class Quote(
    val id: String,
    val customerName: String,
    val date: String,
    val amount: Double,
    val status: QuoteStatus
)

enum class QuoteStatus {
    DRAFT, SENT, APPROVED, EXPIRED
}
