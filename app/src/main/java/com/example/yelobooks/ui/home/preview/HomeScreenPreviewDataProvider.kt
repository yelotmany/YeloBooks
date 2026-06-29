package com.example.yelobooks.ui.home.preview

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.yelobooks.data.book.database.model.AccessStatus
import com.example.yelobooks.domain.book.model.BookModel

/**
 * Created by Youssef El Otmany on 15/06/2026.
 */
class HomeScreenPreviewDataProvider : PreviewParameterProvider<List<BookModel>> {

    override val values: Sequence<List<BookModel>>
        get() = sequenceOf(
            listOf(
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
                ),
            )
        )
}