package com.jeevan.kashtakala.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jeevan.kashtakala.ui.components.SectionHeader

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstimatorScreen() {
    var length by remember { mutableStateOf("") }
    var width by remember { mutableStateOf("") }
    var thickness by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("1") }
    
    val woodTypes = listOf(
        WoodType("Teak (Saguwan)", 3500.0),
        WoodType("Oak", 2800.0),
        WoodType("Mahogany", 2200.0),
        WoodType("Rosewood (Sheesham)", 3200.0),
        WoodType("Pine", 1200.0),
        WoodType("Plywood (18mm)", 120.0, isPerSqFt = true)
    )
    
    var selectedWood by remember { mutableStateOf(woodTypes[0]) }
    var isWoodDropdownExpanded by remember { mutableStateOf(false) }
    
    // Calculations
    val l = length.toDoubleOrNull() ?: 0.0
    val w = width.toDoubleOrNull() ?: 0.0
    val t = thickness.toDoubleOrNull() ?: 0.0
    val q = quantity.toIntOrNull() ?: 1
    
    val totalVolumeCft = (l * w * t) / 1728.0 // cubic inches to cubic feet
    val totalAreaSqft = (l * w) / 144.0 // sq inches to sq feet
    
    val unitPrice = selectedWood.price
    val totalCost = if (selectedWood.isPerSqFt) {
        totalAreaSqft * unitPrice * q
    } else {
        totalVolumeCft * unitPrice * q
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "Material Estimator",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Calculate volume and cost for your wood requirements",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(24.dp))

        // Wood Selection Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Select Material", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                ExposedDropdownMenuBox(
                    expanded = isWoodDropdownExpanded,
                    onExpandedChange = { isWoodDropdownExpanded = !isWoodDropdownExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedWood.name,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = isWoodDropdownExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    ExposedDropdownMenu(
                        expanded = isWoodDropdownExpanded,
                        onDismissRequest = { isWoodDropdownExpanded = false }
                    ) {
                        woodTypes.forEach { type ->
                            DropdownMenuItem(
                                text = { Text(type.name) },
                                onClick = {
                                    selectedWood = type
                                    isWoodDropdownExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Dimensions Row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            DimensionField("Length (in)", length, { length = it }, Modifier.weight(1f))
            DimensionField("Width (in)", width, { width = it }, Modifier.weight(1f))
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            DimensionField("Thickness (in)", thickness, { thickness = it }, Modifier.weight(1f))
            DimensionField("Quantity", quantity, { quantity = it }, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Result Summary
        SectionHeader(title = "Estimate Summary")
        Spacer(modifier = Modifier.height(12.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f))
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text("Total Volume", style = MaterialTheme.typography.labelMedium)
                        Text("${String.format("%.2f", totalVolumeCft)} CFT", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Material Cost", style = MaterialTheme.typography.labelMedium)
                        Text("₹${String.format("%.0f", totalCost)}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
                    }
                }
                
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.1f))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Rate: ₹${selectedWood.price} / ${if(selectedWood.isPerSqFt) "Sq.Ft" else "CFT"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.6f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { /* Save Estimate logic */ },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Icon(Icons.Default.Save, contentDescription = null)
            Spacer(Modifier.width(12.dp))
            Text("Save Estimate", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun DimensionField(label: String, value: String, onValueChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = value,
        onValueChange = { if (it.isEmpty() || it.toDoubleOrNull() != null) onValueChange(it) },
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        singleLine = true
    )
}

data class WoodType(
    val name: String,
    val price: Double,
    val isPerSqFt: Boolean = false
)
