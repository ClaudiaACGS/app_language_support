package com.example.codelabs.ui.atomic_design.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.codelabs.R
import com.example.codelabs.ui.atomic_design.molecules.LanguageSupportTitleCard
import com.example.codelabs.ui.theme.Blue
import com.example.codelabs.ui.theme.LanguageSupportDimens
import com.example.codelabs.ui.theme.White

@Composable
fun HomeScreen(){
    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .background(Blue)
                    .fillMaxWidth()
            ) {

                LanguageSupportTitleCard(stringResource(R.string.title))

                Column(
                    modifier = Modifier
                        .background(White)
                        .fillMaxWidth()
                        .padding(LanguageSupportDimens.dimen_16)
                ) {
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
        }
    }
}