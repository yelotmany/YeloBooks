package com.example.yelobooks.ui.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yelobooks.data.book.model.AccessStatus
import com.example.yelobooks.domain.book.BookModel
import com.example.yelobooks.ui.home.uistate.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.seconds

/**
 * Created by Youssef El Otmany on 15/06/2026.
 */
@HiltViewModel
class HomeScreenViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        loadBooks()
    }

    private fun loadBooks() {

        viewModelScope.launch {
            delay(1.seconds)
            val books = listOf(
                BookModel(
                    "XdMBTKWSfeMC",
                    "Taras Bulba",
                    "Nikolái V. Gogol",
                    "http://books.google.com/books/content?id=5wBQEp6ruIAC&printsec=frontcover&img=1&zoom=5&edge=curl&source=gbs_api",
                    null,
                    "2006-12-19",
                    AccessStatus.SAMPLE
                ),
                BookModel(
                    "icKmd-tlvPMC",
                    "Journey to the Center of the Earth",
                    "Jules Verne",
                    "",
                    null,
                    "2006-04-25",
                    AccessStatus.SAMPLE
                ),
                BookModel(
                    "1RKjZlrYouEC",
                    "The Dream of the Celt",
                    "Mario Vargas Llosa",
                    "",
                    null,
                    "2012-06-05",
                    AccessStatus.SAMPLE
                ),
                BookModel(
                    "UiRdEQAAQBAJ",
                    "The History of the Peloponnesian War",
                    "Thucydides",
                    "",
                    null,
                    "2021-01-13",
                    AccessStatus.SAMPLE
                ),
                BookModel(
                    "yzs6HicjgsAC",
                    "Cat's Cradle",
                    "Kurt Vonnegut",
                    "",
                    null,
                    "1998-09-08",
                    AccessStatus.NONE
                ),
                BookModel(
                    "D86zAwAAQBAJ",
                    "The Happy Prince and Other Stories",
                    "Oscar Wilde",
                    "",
                    null,
                    "2019-06-28",
                    AccessStatus.SAMPLE
                ),
                BookModel(
                    "5nNpEAAAQBAJ",
                    "The Last Man",
                    "Mary Shelley",
                    "",
                    null,
                    "2019-10-12",
                    AccessStatus.SAMPLE
                )
            )
            _uiState.value = HomeUiState.Success(books = books)
        }
    }
}