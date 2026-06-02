package com.example.yelobooks.ui.home.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags

/**
 * Created by Youssef El Otmany on 02/06/2026.
 */

@Composable
fun HomeScreen() {

    Scaffold(Modifier.testTag(HomeScreenTestTags.screen).fillMaxSize()) { innerPadding ->
        Box(Modifier
            .fillMaxSize()
            .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Text("Home Screen")
        }
    }
}