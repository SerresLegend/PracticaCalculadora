package com.example.practicacalculadora

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicacalculadora.ui.theme.PracticaCalculadoraTheme

@Composable
fun Calculator(modifier: Modifier = Modifier) {
    var result by remember { mutableStateOf("") }
    var prevNumber by remember { mutableIntStateOf(0) }
    var currentOperation by remember { mutableStateOf("") }
    var memoryValue by remember {mutableIntStateOf(0)}
    Column(
        modifier = modifier
            .padding(8.dp)
    ) {
        Row {
            Text(
                text = result.ifEmpty { "0" },
                fontSize = 24.sp,
                textAlign = TextAlign.End,
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)
            )
        }
        NumberPanel(
            onNumberClick = { num ->
                result += num
            }
        )
        OperationsPanel(
            selectOperationType = { theOperation ->
                if (result.isNotEmpty()) {
                    prevNumber = result.toInt()
                    result = ""
                    currentOperation = theOperation
                }
            },
            onEqualsClick = {
                val currentNumber = result.toIntOrNull() ?: 0
                var operationResult = 0
                when (currentOperation) {
                    "+" -> operationResult = prevNumber + currentNumber
                    "-" -> operationResult = prevNumber - currentNumber
                    "x" -> operationResult = prevNumber * currentNumber
                    "/" -> {
                        if (currentNumber != 0) {
                            operationResult = prevNumber / currentNumber
                        } else {
                            operationResult = 0
                        }
                    }
                }
                result = operationResult.toString()
                currentOperation = ""
                prevNumber = 0
            }
        )
        PanelMemoria(
            mrEnabled = memoryValue != 0,
            alRecuperarMemoria = {
                result = memoryValue.toString()
            },
            alSumarMemoria = {
                val valorActual = result.toIntOrNull()
                if (valorActual != null) {
                    memoryValue += valorActual
                    result = ""
                }
            },
            alRestarMemoria = {
                val valorActual = result.toIntOrNull()
                if (valorActual != null) {
                    memoryValue -= valorActual
                    result = ""
                }
            }
        )
        ClearOperationsPanel(
            onClearOneClick = {
                result = result.substring(0, result.length - 1)
            },
            onClearAllClick = {
                result = ""
                memoryValue = 0
            }
        )
    }
}

@Composable
fun ClearOperationsPanel(
    onClearOneClick: () -> Unit = {},
    onClearAllClick: () -> Unit = {}
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(
            text = "C",
            onClick = {
                onClearOneClick()
            },
            modifier = Modifier
                .weight(1f)
        )
        TextButton(
            text = "CE",
            onClick = {
                onClearAllClick()
            },
            modifier = Modifier
                .weight(1f)
        )
    }
}

@Composable
fun OperationsPanel(
    selectOperationType: (operation: String) -> Unit,
    onEqualsClick: () -> Unit = {},

) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TextButton(
            text = "+",
            onClick = {
                selectOperationType("+")
            },
            modifier = Modifier
                .weight(1f)
        )
        TextButton(
            text = "-",
            onClick = {
                selectOperationType("-")
            },
            modifier = Modifier
                .weight(1f)
        )
        TextButton(
            text = "x",
            onClick = {
                selectOperationType("x")
            },
            modifier = Modifier
                .weight(1f)
        )
        TextButton(
            text = "/",
            onClick = {
                selectOperationType("/")
            },
            modifier = Modifier
                .weight(1f)
        )
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(
            text = "=",
            onClick = {
                onEqualsClick()
            },
            modifier = Modifier
                .weight(1f)
        )
    }
}

@Composable
fun PanelMemoria(
    mrEnabled: Boolean = false,
    alRecuperarMemoria: () -> Unit,
    alSumarMemoria: () -> Unit,
    alRestarMemoria: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(
            onClick = alRecuperarMemoria,
            enabled = mrEnabled,
            modifier = modifier.weight(1f)
        ) {
            Text("MR", fontSize = 16.sp)
        }
        Button(
            onClick = alSumarMemoria,
            modifier = modifier.weight(1f)
        ) {
            Text("M+", fontSize = 16.sp)
        }
        Button(
            onClick = alRestarMemoria,
            modifier = modifier.weight(1f)
        ) {
            Text("M-", fontSize = 16.sp)
        }
    }
}

@Composable
fun NumberPanel(
    onNumberClick: (num: String) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(
            text = "1",
            onClick = {
                onNumberClick("1")
            },
            modifier = Modifier
                .weight(1f),
        )
        TextButton(
            text = "2",
            onClick = {
                onNumberClick("2")
            },
            modifier = Modifier
                .weight(1f),
        )
        TextButton(
            text = "3",
            onClick = {
                onNumberClick("3")
            },
            modifier = Modifier
                .weight(1f),
        )
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(
            text = "4",
            onClick = {
                onNumberClick("4")
            },
            modifier = Modifier
                .weight(1f)
        )
        TextButton(
            text = "5",
            onClick = {
                onNumberClick("5")
            },
            modifier = Modifier
                .weight(1f)
        )
        TextButton(
            text = "6",
            onClick = {
                onNumberClick("6")
            },
            modifier = Modifier
                .weight(1f)
        )
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(
            text = "7",
            onClick = {
                onNumberClick("7")
            },
            modifier = Modifier
                .weight(1f)
        )
        TextButton(
            text = "8",
            onClick = {
                onNumberClick("8")
            },
            modifier = Modifier
                .weight(1f)
        )
        TextButton(
            text = "9",
            onClick = {
                onNumberClick("9")
            },
            modifier = Modifier
                .weight(1f)
        )
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextButton(
            text = "0",
            onClick = {
                onNumberClick("0")
            },
            modifier = Modifier
                .weight(1f)
        )
    }
}

@Composable
fun TextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled
    ) {
        Text(
            text,
            fontSize = 16.sp,
        )
    }
}

@Preview
@Composable
fun ClearOperationsPanelPreview() {
    PracticaCalculadoraTheme {
        Column {
            ClearOperationsPanel(onClearOneClick = {}, onClearAllClick = {})
        }
    }
}

@Preview
@Composable
fun OperationsPanelPreview() {
    PracticaCalculadoraTheme {
        Column {
            OperationsPanel(selectOperationType = {}, onEqualsClick = {})
        }
    }
}

@Preview
@Composable
fun NumberPanelPreview() {
    PracticaCalculadoraTheme {
        Column {
            NumberPanel(onNumberClick = {})
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    PracticaCalculadoraTheme {
        Calculator()
    }
}
