package com.example.unitconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.unitconverter.ui.theme.UnitConverterTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            UnitConverterTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    UnitConverter()
                }
            }
        }
    }
}

@Composable
fun UnitConverter() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFF7F7FF), Color(0xFFEDE7FF))
                )
            )
    ) {
        Card(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .animateContentSize()
            ) {
                var inputValue by remember { mutableStateOf("") }
                var outputValue by remember { mutableStateOf("") }
                var inputUnit by remember { mutableStateOf("Meters") }
                var outputUnit by remember { mutableStateOf("Meters") }
                var iExpanded by remember { mutableStateOf(false) }
                var oExpanded by remember { mutableStateOf(false) }
                val conversionFactor = remember { mutableStateOf(1.00) }
                val oConversionFactor = remember { mutableStateOf(1.00) }


                fun convertUnits() {

                    // ?: - elvis operator
                    val inputValueDouble = inputValue.toDoubleOrNull() ?: 0.0
                    val result =
                        (inputValueDouble * conversionFactor.value * 100.0 / oConversionFactor.value).roundToInt() / 100.0
                    outputValue = result.toString()
                }

                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Here all the UI elements will be stacked below each other
                    Text("Unit Converter", fontSize = 24.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    OutlinedTextField(
                        value = inputValue,
                        onValueChange = {
                            inputValue = it
                            convertUnits()
                            // Here goes what should happen, when the Value of our OutlinedTextField changes
                        },
                        label = { Text("Enter Value") },
                        shape = RoundedCornerShape(20.dp),
                        placeholder = { Text("Type here...") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row {
                        // Input Box
                        Box {
                            // Input Button
                            OutlinedButton(
                                onClick = { iExpanded = true },
                                shape = RoundedCornerShape(15.dp),
                                border = BorderStroke(1.dp, Color(0xFF6200EE)),
                                modifier = Modifier.height(48.dp)
                            ) {
                                Text(text = inputUnit)
                                Icon(
                                    Icons.Default.ArrowDropDown,
                                    contentDescription = "Arrow Down"
                                )
                            }
                            DropdownMenu(
                                expanded = iExpanded,
                                onDismissRequest = { iExpanded = false },
                                shape = RoundedCornerShape(14.dp),
                                containerColor = Color.White
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Centimeters") },
                                    onClick = {
                                        iExpanded = false
                                        inputUnit = "Centimeters"
                                        conversionFactor.value = 0.01
                                        convertUnits()
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Meters") },
                                    onClick = {
                                        iExpanded = false
                                        inputUnit = "Meters"
                                        conversionFactor.value = 1.0
                                        convertUnits()
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Feet") },
                                    onClick = {
                                        iExpanded = false
                                        inputUnit = "Feet"
                                        conversionFactor.value = 0.3048
                                        convertUnits()
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Milimeters") },
                                    onClick = {
                                        iExpanded = false
                                        inputUnit = "Milimeters"
                                        conversionFactor.value = 0.001
                                        convertUnits()
                                    }
                                )
                            }
                        }
                        IconButton(onClick = {
                            val tmpUnit = inputUnit; inputUnit = outputUnit; outputUnit = tmpUnit
                            val tmp = conversionFactor.value; conversionFactor.value = oConversionFactor.value; oConversionFactor.value = tmp
                            convertUnits()
                        }) {
                            Icon(
                                painter = painterResource(id = R.drawable.swap_icon),
                                contentDescription = null,
                                modifier =  Modifier.size(28.dp)
                            )
                        }
                        // Output Box
                        Box {
                            // Output Button
                            OutlinedButton(
                                onClick = { oExpanded = true },
                                border = BorderStroke(1.dp, Color(0xFF6200EE)),
                                modifier = Modifier.height(48.dp),
                                shape = RoundedCornerShape(15.dp)
                            ) {
                                Text(text = outputUnit)
                                Icon(
                                    Icons.Default.ArrowDropDown,
                                    contentDescription = "Arrow Down"
                                )
                            }
                            DropdownMenu(
                                expanded = oExpanded,
                                onDismissRequest = { oExpanded = false },
                                shape = RoundedCornerShape(12.dp),
                                containerColor = Color.White
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Centimeters") },
                                    onClick = {
                                        oExpanded = false
                                        outputUnit = "Centimeters"
                                        oConversionFactor.value = 0.01
                                        convertUnits()
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Meters") },
                                    onClick = {
                                        oExpanded = false
                                        outputUnit = "Meters"
                                        oConversionFactor.value = 1.00
                                        convertUnits()
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Feet") },
                                    onClick = {
                                        oExpanded = false
                                        outputUnit = "Feet"
                                        oConversionFactor.value = 0.3048
                                        convertUnits()
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Milimeters") },
                                    onClick = {
                                        oExpanded = false
                                        outputUnit = "Milimeters"
                                        oConversionFactor.value = 0.001
                                        convertUnits()
                                    }
                                )
                            }
                        }
                        // Here all the UI elements will be stacked next to each other
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    // Result Text
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        tonalElevation = 6.dp,
                        modifier = Modifier.padding(top = 12.dp)
                    ) {
                        Text(
                            "Result: $outputValue $outputUnit",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            fontSize = 20.sp
                        )
                    }
                }
            }
        }
    }

}





