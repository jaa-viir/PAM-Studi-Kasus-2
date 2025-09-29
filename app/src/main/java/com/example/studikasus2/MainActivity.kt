package com.example.studikasus2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorApp()
        }
    }
}

@Composable
fun CalculatorApp() {
    var displayText by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf(0.0) }
    var operation by remember { mutableStateOf("") }
    var isOperationPressed by remember { mutableStateOf(false) }
    var isDecimalAdded by remember { mutableStateOf(false) }

    fun onNumberClicked(number: String) {
        displayText = if (displayText == "0" || isOperationPressed) {
            isOperationPressed = false
            number
        } else {
            displayText + number
        }
    }

    fun onOperationClicked(op: String) {
        if (operation.isNotEmpty() && !isOperationPressed) {
            val secondNumber = displayText.toDouble()
            val result = when (operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else {
                    displayText = "Error"
                    return
                }
                else -> 0.0
            }
            displayText = if (result == result.toInt().toDouble()) {
                result.toInt().toString()
            } else {
                String.format("%.6f", result).trimEnd('0').trimEnd('.')
            }
            firstNumber = result
        } else {
            firstNumber = displayText.toDouble()
        }
        operation = op
        isOperationPressed = true
        isDecimalAdded = false
    }

    fun onEqualsClicked() {
        if (operation.isNotEmpty() && !isOperationPressed) {
            val secondNumber = displayText.toDouble()
            val result = when (operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) {
                    firstNumber / secondNumber
                } else {
                    displayText = "Error"
                    return
                }
                else -> 0.0
            }
            displayText = if (result == result.toInt().toDouble()) {
                result.toInt().toString()
            } else {
                String.format("%.6f", result).trimEnd('0').trimEnd('.')
            }
            operation = ""
            isOperationPressed = true
            isDecimalAdded = false
            firstNumber = result
        }
    }

    fun onDecimalClicked() {
        if (!isDecimalAdded) {
            displayText = if (displayText == "0" || isOperationPressed) {
                isOperationPressed = false
                "0."
            } else {
                displayText + "."
            }
            isDecimalAdded = true
        }
    }

    fun onClearClicked() {
        displayText = "0"
        firstNumber = 0.0
        operation = ""
        isOperationPressed = false
        isDecimalAdded = false
    }

    fun onDeleteClicked() {
        displayText = if (displayText.length > 1) {
            val newText = displayText.dropLast(1)
            if (!newText.contains(".")) {
                isDecimalAdded = false
            }
            newText
        } else {
            isDecimalAdded = false
            "0"
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF14141F))
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Bar with Title and Circles
            Box(
                modifier = Modifier
                    .widthIn(max = 371.dp)
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(Color(0xFF1A1A2B))
                    .border(2.dp, Color(0xFF1A1A2B), RoundedCornerShape(50.dp))
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Text(
                    text = "Studi Kasus 2",
                    color = Color(0xFF7F849C),
                    fontSize = 16.sp,
                    modifier = Modifier.align(Alignment.CenterStart)
                )

                Row(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFFD600))
                    )
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF314F78))
                    )
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFD2451D))
                    )
                }
            }

            // Calculator Container
            Box(
                modifier = Modifier
                    .widthIn(max = 371.dp)
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .clip(RoundedCornerShape(50.dp))
                    .background(Color(0xFF1A1A2B))
                    .border(2.dp, Color(0xFF1A1A2B), RoundedCornerShape(50.dp))
                    .padding(24.dp)
            ) {
                Column(
                    modifier = Modifier.wrapContentHeight(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Display
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(88.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White)
                            .padding(16.dp),
                        contentAlignment = Alignment.CenterEnd
                    ) {
                        Text(
                            text = displayText,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1A2B),
                            textAlign = TextAlign.End,
                            maxLines = 1
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Buttons Grid
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Row 1: C, DEL, ÷
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OperatorButton("C", Modifier.weight(1f)) { onClearClicked() }
                            OperatorButton("⌫", Modifier.weight(1f)) { onDeleteClicked() }
                            OperatorButton("÷", Modifier.weight(1f)) { onOperationClicked("/") }
                        }

                        // Row 2: 7, 8, 9, ×
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            NumberButton("7", Modifier.weight(1f)) { onNumberClicked("7") }
                            NumberButton("8", Modifier.weight(1f)) { onNumberClicked("8") }
                            NumberButton("9", Modifier.weight(1f)) { onNumberClicked("9") }
                            OperatorButton("×", Modifier.weight(1f)) { onOperationClicked("*") }
                        }

                        // Row 3: 4, 5, 6, −
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            NumberButton("4", Modifier.weight(1f)) { onNumberClicked("4") }
                            NumberButton("5", Modifier.weight(1f)) { onNumberClicked("5") }
                            NumberButton("6", Modifier.weight(1f)) { onNumberClicked("6") }
                            OperatorButton("−", Modifier.weight(1f)) { onOperationClicked("-") }
                        }

                        // Row 4: 1, 2, 3, +
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            NumberButton("1", Modifier.weight(1f)) { onNumberClicked("1") }
                            NumberButton("2", Modifier.weight(1f)) { onNumberClicked("2") }
                            NumberButton("3", Modifier.weight(1f)) { onNumberClicked("3") }
                            OperatorButton("+", Modifier.weight(1f)) { onOperationClicked("+") }
                        }

                        // Row 5: 0, ., =
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            NumberButton("0", Modifier.weight(2f)) { onNumberClicked("0") }
                            NumberButton(".", Modifier.weight(1f)) { onDecimalClicked() }
                            EqualsButton("=", Modifier.weight(1f)) { onEqualsClicked() }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NumberButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(60.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF346299),
            contentColor = Color(0xFFBAC2DE)
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun OperatorButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(60.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF346299),
            contentColor = Color(0xFFEAEEFA)
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun EqualsButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(60.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF346299),
            contentColor = Color(0xFFEAEEFA)
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        )
    ) {
        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}