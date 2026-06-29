package com.example.yelobooks.ui.book.utils

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.example.yelobooks.domain.book.model.FullBookModel

/**
 * Created by Youssef El Otmany on 27/06/2026.
 */
class BookDetailPreviewDataProvider() : PreviewParameterProvider<FullBookModel> {

    override val values: Sequence<FullBookModel>
        get() = sequenceOf(
            FullBookModel(
                id = "5wBQEp6ruIAC",
                title = "The Pragmatic Programmer",
                subtitle = "From Journeyman to Master",
                authors = "Andrew Hunt, David Thomas",
                publisher = "Addison-Wesley Professional",
                publishedDate = "1999-10-20",
                description = "Straight from the programming trenches, The Pragmatic Programmer " +
                        "cuts through the increasing specialization and technicalities of modern " +
                        "software development to examine the core process… You'll become a " +
                        "Pragmatic Programmer.", // HTML-stripped; full field is block-level HTML
                isbn13 = "9780132119177",
                pageCount = 352,
                categories = "Computers / Programming / General",
                averageRating = 4.5,
                ratingsCount = 7,
                language = "en",
                thumbnailUrl = "https://books.google.com/books/content?id=5wBQEp6ruIAC" +
                        "&printsec=frontcover&img=1&zoom=1" +
                        "&imgtk=AFLRE70hpGJ1xowLmeKoCny3mSJSBMhtncKBFSaLJXknre2mK-QcGt7EzXthoyYsqmQWUOm4bkq-TMoUj86f_A0CavQFmquifrEaiP93-2W2POBhucLEZ1gKUDGS5Nt5YVQDeEy3dzsC" +
                        "&source=gbs_api",
                previewLink = "http://books.google.es/books?id=5wBQEp6ruIAC&hl=&source=gbs_api",
                infoLink = "https://play.google.com/store/books/details?id=5wBQEp6ruIAC&source=gbs_api",
                buyLink = "https://play.google.com/store/books/details?id=5wBQEp6ruIAC&rdid=book-5wBQEp6ruIAC&rdot=1&source=gbs_api",
                viewability = "PARTIAL",
                accessViewStatus = "SAMPLE",
                isForSale = true,
                isDetailLoaded = true,
            )
        )
}