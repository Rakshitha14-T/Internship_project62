package com.jeevan.kashtakala.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.jeevan.kashtakala.ui.components.SectionHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen() {
    var searchQuery by remember { mutableStateOf("") }
    
    val catalogItems = listOf(
        CatalogItem("Royal Teak Sofa", "Living Room", 45000.0, "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=500"),
        CatalogItem("Minimalist Oak Table", "Dining", 22000.0, "https://images.unsplash.com/photo-1530018607912-eff2df114f11?w=500"),
        CatalogItem("Luxury King Bed", "Bedroom", 55000.0, "https://images.unsplash.com/photo-1505693413171-293669746a50?w=500"),
        CatalogItem("Office Desk", "Workspace", 15000.0, "https://images.unsplash.com/photo-1518455027359-f3f8164ba6bd?w=500"),
        CatalogItem("Wardrobe (3 Door)", "Bedroom", 35000.0, "https://images.unsplash.com/photo-1595428774223-ef52624120d2?w=500")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Furniture Catalog",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search furniture styles...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                )
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                SectionHeader(title = "Standard Designs")
            }
            
            items(catalogItems.filter { it.name.contains(searchQuery, ignoreCase = true) }) { item ->
                CatalogItemCard(item)
            }
            
            item {
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun CatalogItemCard(item: CatalogItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box {
                AsyncImage(
                    model = item.imageUrl,
                    contentDescription = item.name,
                    modifier = Modifier.fillMaxWidth().height(180.dp),
                    contentScale = ContentScale.Crop
                )
                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
                    color = Color.Black.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = item.category,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
            
            Column(modifier = Modifier.padding(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text(item.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Starting at ₹${String.format("%,.0f", item.basePrice)}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                    }
                    Button(
                        onClick = { /* Navigate to Estimate */ },
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        Text("Get Quote")
                    }
                }
            }
        }
    }
}

data class CatalogItem(
    val name: String,
    val category: String,
    val basePrice: Double,
    val imageUrl: String
)
