package com.example.yelobooks.ui.home.widgets

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopSearchBar
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.yelobooks.R
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags
import kotlinx.coroutines.launch

/**
 * Created by Youssef El Otmany on 15/06/2026.
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YeloSearchBar(
    searchBarState: SearchBarState = rememberSearchBarState(),
    textFieldState: TextFieldState = rememberTextFieldState()
) {

    val scope = rememberCoroutineScope()
    val scrollBehavior = SearchBarDefaults.enterAlwaysSearchBarScrollBehavior()

    val inputField: @Composable () -> Unit = {
        SearchBarDefaults.InputField(
            modifier = Modifier
                .fillMaxWidth(),
            searchBarState = searchBarState,
            textFieldState = textFieldState,
            onSearch = {
                scope.launch { searchBarState.animateToExpanded() }
            },
            placeholder = { Text(stringResource(R.string.home_scree_search_place_holder_text)) },
            leadingIcon = {
                if (searchBarState.currentValue == SearchBarValue.Expanded) {
                    IconButton(
                        onClick = { scope.launch { searchBarState.animateToCollapsed() } }
                    ) {
                        Icon(
                            modifier = Modifier.testTag(HomeScreenTestTags.SEARCH_BAR_BACK_BUTTON),
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                        )
                    }
                } else {
                    Icon(
                        modifier = Modifier.testTag(HomeScreenTestTags.SEARCH_BAR_SEARCH_ICON),
                        imageVector = Icons.Outlined.Search,
                        contentDescription = stringResource(R.string.cd_search)
                    )
                }
            },
        )
    }

    TopSearchBar(
        modifier = Modifier.testTag(HomeScreenTestTags.SEARCH_BAR),
        state = searchBarState,
        inputField = inputField,
        scrollBehavior = scrollBehavior
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
fun YeloSearchBarPreview() {
    YeloSearchBar()
}