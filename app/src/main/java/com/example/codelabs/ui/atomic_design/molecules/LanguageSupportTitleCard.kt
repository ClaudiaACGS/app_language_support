package com.example.codelabs.ui.atomic_design.molecules

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.example.codelabs.ui.atomic_design.atoms.LanguageSupportText
import com.example.codelabs.ui.theme.Blue
import com.example.codelabs.ui.theme.LanguageSupportDimens
import com.example.codelabs.ui.theme.LanguageSupportFontSize
import com.example.codelabs.ui.theme.White

@Composable
fun LanguageSupportTitleCard(title: String){
    Card(
        colors = CardDefaults.cardColors(Blue),
        shape = RoundedCornerShape(
            topStart = LanguageSupportDimens.dimen_08,
            topEnd = LanguageSupportDimens.dimen_08,
            bottomStart = LanguageSupportDimens.dimen_0,
            bottomEnd = LanguageSupportDimens.dimen_0
        ),
        modifier = Modifier
            .padding(bottom = LanguageSupportDimens.dimen_08)
            .height(LanguageSupportDimens.dimen_80)
            .fillMaxWidth()
    ) {
        LanguageSupportText(
            text = title,
            color = White,
            fontWeight = FontWeight.Bold,
            fontSize = LanguageSupportFontSize.fontSize_25,
            modifier =  Modifier
                .padding(
                    top = LanguageSupportDimens.dimen_28,
                    bottom = LanguageSupportDimens.dimen_10
                )
                .align(Alignment.CenterHorizontally),
            maxLines = 1,
            textAlign = TextAlign.Center,
        )
    }
}