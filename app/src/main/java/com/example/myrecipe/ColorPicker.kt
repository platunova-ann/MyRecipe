package com.example.myrecipe

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState


@Composable
fun ColorPicker(
    colorSelected: Int,
    onColorSelected: (Int) -> Unit,
    onDismiss: () -> Unit
) {
    val hsv = remember(colorSelected) {
        FloatArray(3).also { android.graphics.Color.colorToHSV(colorSelected, it) }
    }
    var hue by rememberSaveable(colorSelected) { mutableStateOf(hsv[0]) }
    var saturation by rememberSaveable(colorSelected) { mutableStateOf(hsv[1]) }
    var brightness by rememberSaveable(colorSelected) { mutableStateOf(hsv[2]) }
    val pickedColor = Color.hsv(hue, saturation, brightness)
    val burgundy = Color(0xFF4D0E12)
    val beige = Color(0xFFF5EFC6)
    BoxWithConstraints {
        val paletteHeight = when {
            maxHeight < 400.dp -> 100.dp
            maxHeight < 550.dp -> 180.dp
            else -> 300.dp
        }
        Column(
            Modifier
                .background(beige)
                .verticalScroll(rememberScrollState())
                .padding(12.dp)
                .width(300.dp)

        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(50.dp)
                        .background(pickedColor, RoundedCornerShape(12.dp))
                        .border(2.dp, Color.Black, RoundedCornerShape(12.dp))
                )
                Text("Выберите цвет", Modifier.padding(start = 20.dp), color = burgundy)
            }

            ColorPalette(hue, saturation, brightness, paletteHeight) { newHue, newSaturation ->
                hue = newHue
                saturation = newSaturation
            }

            Text("Яркость  ${(brightness * 100).roundToInt()}%", color = burgundy)
            Slider(
                value = brightness,
                onValueChange = { brightness = it },
                modifier = Modifier.semantics { contentDescription = "Яркость" },
                colors = androidx.compose.material3.SliderDefaults.colors(
                    thumbColor = burgundy,
                    activeTrackColor = burgundy,
                    inactiveTrackColor = burgundy.copy(alpha = 0.2f)
                )
            )
            Button(
                onClick = {
                    onColorSelected(pickedColor.toArgb())
                    onDismiss()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = burgundy,
                    contentColor = beige
                )
            ) {
                Text("Выбрать")
            }
        }
    }
}

@Composable
fun ColorPalette(
    hue: Float,
    saturation: Float,
    brightness: Float,
    paletteHeight: Dp,
    onColorPicked: (Float, Float) -> Unit,

    ) {
    val spectrum = remember {
        Brush.horizontalGradient(
            listOf(
                Color.Red,
                Color.Yellow,
                Color.Green,
                Color.Cyan,
                Color.Blue,
                Color.Magenta,
                Color.Red
            )
        )
    }
    val fade = remember {
        Brush.verticalGradient(listOf(Color.White.copy(alpha = 0f), Color.White))
    }
    Canvas(
        Modifier
            .padding(vertical = 12.dp)
            .width(300.dp)
            .height(paletteHeight)
            .pointerInput(Unit) {
                detectTapGestures { point ->
                    val x = (point.x / size.width).coerceIn(0f, 1f)
                    val y = (point.y / size.height).coerceIn(0f, 1f)
                    onColorPicked(x * 360f, 1f - y)
                }


            }
            .pointerInput(Unit) {
                detectDragGestures(
                    onDrag = { change, _ ->
                        val x = (change.position.x / size.width).coerceIn(0f, 1f)
                        val y = (change.position.y / size.height).coerceIn(0f, 1f)
                        onColorPicked(x * 360f, 1f - y)

                    }


                )
            }
    ) {
        drawRect(spectrum)
        drawRect(fade)
        drawRect(Color.Black.copy(alpha = 1f - brightness))
        val center = Offset(
            size.width * hue / 360f,
            size.height * (1f - saturation)
        )
        drawCircle(
            Color.hsv(hue, saturation, brightness),
            radius = 10.dp.toPx(),
            center = center
        )
        drawCircle(Color.Black, 10.dp.toPx(), center, style = Stroke(3.dp.toPx()))
        drawCircle(Color.White, 10.dp.toPx(), center, style = Stroke(1.5.dp.toPx()))
    }
}

@Preview(name = "Выбор цвета", showBackground = true, widthDp = 360, heightDp = 560)
@Composable
fun ColorPickerPreview() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        ColorPicker(Color.Red.toArgb(), onColorSelected = {}, onDismiss = {})
    }
}

@Preview(name = "Палитра", showBackground = true, widthDp = 324, heightDp = 324)
@Composable
fun ColorPalettePreview() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        ColorPalette(180f, 0.7f, 0.8f, paletteHeight = 300.dp) { _, _ -> }
    }
}
