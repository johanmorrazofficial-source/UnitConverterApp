package converter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.math.BigDecimal

private const val TEMPERATURE = "TEMPERATURE"
private val temperatureUnits = listOf("Celsius", "Fahrenheit", "Kelvin")

private fun unitsOf(category: String): List<String> =
    if (category == TEMPERATURE) temperatureUnits
    else Category.valueOf(category).units.keys.sorted()

/** "SquareKilometer" -> "Square Kilometer" */
private fun pretty(name: String) = name.replace(Regex("(?<=[a-z])(?=[A-Z])"), " ")

private fun compute(input: String, category: String, from: String, to: String): String {
    val text = input.replace(',', '.').trim()
    if (text.isEmpty() || text == "-" || text == ".") return ""
    return try {
        if (category == TEMPERATURE) {
            val r = UnitConverter.convertTemperature(text.toDouble(), from, to)
            BigDecimal(r).setScale(6, java.math.RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()
        } else {
            UnitConverter.convert(BigDecimal(text), Category.valueOf(category), from, to)
                .round(java.math.MathContext(12)).stripTrailingZeros().toPlainString()
        }
    } catch (e: Exception) { "—" }
}

@Composable
fun ConverterScreen() {
    val categories = Category.values().map { it.name } + TEMPERATURE
    var category by remember { mutableStateOf(categories.first()) }
    var from by remember { mutableStateOf(unitsOf(category).first()) }
    var to by remember { mutableStateOf(unitsOf(category).getOrElse(1) { from }) }
    var input by remember { mutableStateOf("1") }

    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Unit Converter", style = MaterialTheme.typography.headlineMedium)

        Picker("Category", category, categories, { it.lowercase().replaceFirstChar(Char::uppercase) }) {
            category = it
            val u = unitsOf(it); from = u.first(); to = u.getOrElse(1) { u.first() }
        }
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Value") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )
        Picker("From", from, unitsOf(category), ::pretty) { from = it }

        IconButton(onClick = { val t = from; from = to; to = t }, Modifier.align(Alignment.CenterHorizontally)) {
            Icon(Icons.Filled.SwapVert, contentDescription = "Swap units")
        }

        Picker("To", to, unitsOf(category), ::pretty) { to = it }

        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Result", style = MaterialTheme.typography.labelMedium)
                Text(compute(input, category, from, to), style = MaterialTheme.typography.headlineSmall)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Picker(label: String, selected: String, options: List<String>, display: (String) -> String, onSelect: (String) -> Unit) {
    var open by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = open, onExpandedChange = { open = it }) {
        OutlinedTextField(
            value = display(selected), onValueChange = {}, readOnly = true, label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(open) },
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = open, onDismissRequest = { open = false }) {
            options.forEach {
                DropdownMenuItem(text = { Text(display(it)) }, onClick = { onSelect(it); open = false })
            }
        }
    }
}
