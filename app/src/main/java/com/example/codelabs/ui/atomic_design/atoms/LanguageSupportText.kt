package com.example.codelabs.ui.atomic_design.atoms

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit

@Composable
fun LanguageSupportText(
    text: String,
    fontSize: TextUnit,
    fontWeight: FontWeight,
    maxLines: Int,
    color: Color,
    modifier: Modifier = Modifier,
    textAlign: TextAlign = TextAlign.Start
) {
    Text(
        text = text,
        fontSize = fontSize,
        fontWeight = fontWeight,
        maxLines = maxLines,
        color = color,
        modifier = modifier,
        style = TextStyle(
            color = color,
            fontWeight = fontWeight,
        ),
        textAlign = textAlign
    )
}