package com.example.yelobooks.ui.library.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.example.yelobooks.R
import com.example.yelobooks.ui.library.utils.LibraryScreenTestTags

/**
 * Created by Youssef El Otmany on 02/06/2026.
 */

@Composable
fun LibraryScreen() {

    Scaffold(Modifier.testTag(LibraryScreenTestTags.screen)) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .padding(innerPadding), contentAlignment = Alignment.Center
        ) {
            Text(stringResource(R.string.library))
        }
    }
}