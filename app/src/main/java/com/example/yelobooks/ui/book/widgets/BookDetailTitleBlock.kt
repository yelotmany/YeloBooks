package com.example.yelobooks.ui.book.widgets

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags

/**
 * Created by Youssef El Otmany on 29/06/2026.
 */


@Composable
fun BookDetailTitleBlock(modifier: Modifier = Modifier, book: FullBookModel) {
    Column(
        modifier = modifier
            .testTag(BookDetailScreenTestTags.TITLE_BLOCK)
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = book.title,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.4).sp
            ),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.testTag(BookDetailScreenTestTags.TITLE)
        )
        book.subtitle?.let {
            Spacer(Modifier.height(6.dp))
            Text(
                text = it,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.testTag(BookDetailScreenTestTags.SUBTITLE)
            )
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = book.authors,
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.testTag(BookDetailScreenTestTags.AUTHORS)
        )
        if (book.averageRating != null) {
            Spacer(Modifier.height(14.dp))
            BookDetailRatingRow(
                rating = book.averageRating,
                count = book.ratingsCount
            )
        }
    }
}

@Preview
@Composable
fun PreviewBookDetailTitleBlockFull() {
    BookDetailTitleBlock(
        book = FullBookModel(
            id = "1", title = "The Pragmatic Programmer",
            subtitle = "From Journeyman to Master",
            authors = "Andrew Hunt, David Thomas",
            averageRating = 4.5, ratingsCount = 7,
            categories = "", isForSale = true
        )
    )
}

@Preview
@Composable
fun PreviewBookDetailTitleBlockNoSubtitle() {
    BookDetailTitleBlock(
        book = FullBookModel(
            id = "2", title = "Clean Code",
            authors = "Robert C. Martin",
            averageRating = 4.1, ratingsCount = 243,
            categories = "", isForSale = false
        )
    )
}

@Preview
@Composable
fun PreviewBookDetailTitleBlockNoRating() {
    BookDetailTitleBlock(
        book = FullBookModel(
            id = "3", title = "The Pragmatic Programmer",
            subtitle = "From Journeyman to Master",
            authors = "Andrew Hunt, David Thomas",
            categories = "", isForSale = true
        )
    )
}

@Preview
@Composable
fun PreviewBookDetailTitleBlockMinimal() {
    BookDetailTitleBlock(
        book = FullBookModel(
            id = "4", title = "Structure and Interpretation of Computer Programs",
            authors = "Harold Abelson",
            categories = "", isForSale = false
        )
    )
}