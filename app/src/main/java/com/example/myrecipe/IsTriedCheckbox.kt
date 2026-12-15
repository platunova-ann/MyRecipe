package com.example.myrecipe


import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.nio.file.WatchEvent


@Composable
fun IsTriedCheckbox(
    isTried: Boolean,
    onIsTriedChange: (Boolean) -> Unit
) {
    Row(


    ) {
        Checkbox(
            checked = isTried,
            onCheckedChange = onIsTriedChange,
//            modifier = Modifier.border(1.dp, color = Color(0xFF4A2E27)),


        )
        Text("Приготовлено", color = Color(0xFF231815), fontSize = 15.sp, modifier = Modifier.padding(start = 4.dp, top = 15.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun IsTriedCheckboxPreview() {
    IsTriedCheckbox(
        isTried = false,
        onIsTriedChange = { }

    )

}