package com.example.myrecipe

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import java.time.LocalDateTime
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text

import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.ui.Modifier
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//0xFF
@Composable
fun DatePickerField(
    date: LocalDateTime?,
    onDateChange: (LocalDateTime?) -> Unit
) {
    var isDialogOpen by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.spacedBy(9.dp),
//        modifier = Modifier
//            .background(color = Color(0xFFF5EFC6))
    ) {
        Button(
            onClick = { isDialogOpen = true },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFA5BCD6),
                contentColor = Color(0xFF231815)
            ),
            shape = ButtonDefaults.shape,
            border = BorderStroke(1.dp, color = Color.Black),
            modifier = Modifier
                .size(width = 135.dp, height = 40.dp)



        )
        {
            Text("Выбрать дату ", fontSize = 13.sp, color = Color(0xFF231815))
        }
        Text(
            text = if (date == null) "Дата не выбрана" else date.format(
                DateTimeFormatter.ofPattern(
                    "dd.MM.yyyy"//Формат типа 2026-10-15T14:30
                ),

            ), color = Color(0xFF4A2E27),
            fontSize = 13.sp

        )
        if (isDialogOpen) {
            val datePickerState = rememberDatePickerState(
                initialSelectedDateMillis = date?.atZone(ZoneId.systemDefault())?.toInstant()
                    ?.toEpochMilli()
            )
            DatePickerDialog(
                onDismissRequest = { isDialogOpen = false },
                confirmButton = {
                    TextButton(onClick = {
                        val millis = datePickerState.selectedDateMillis
                        if (millis != null) {
                            val newDate = Instant.ofEpochMilli(millis)
                                .atZone(ZoneId.systemDefault())
                                .toLocalDateTime()
                            onDateChange(newDate)

                        }
                        isDialogOpen = false

                    }) {
                        Text("Ok")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { isDialogOpen = false }) {
                        Text("Отмена")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun DatePickerFieldNoEmptyPreview() {
    DatePickerField(
        date = LocalDateTime.of(2026, 10, 15, 14, 30),
        onDateChange = { }
    )

}

@Preview(showBackground = true)
@Composable
fun DatePickerFieldEmptyPreview() {
    DatePickerField(
        date = null,
        onDateChange = { }
    )

}