package com.example.yelobooks.ui.book.widgets

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import com.example.yelobooks.R
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags

/**
 * Created by Youssef El Otmany on 29/06/2026.
 */

@Composable
fun BookDetailAboutTab(modifier: Modifier = Modifier, book: FullBookModel) {
    Column(modifier = modifier.testTag(BookDetailScreenTestTags.ABOUT_TAB)) {
        Text(
            text = stringResource(R.string.about_book_section),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(12.dp))
        if (!book.description.isNullOrBlank()) {
            Text(
                text = book.description,
                style = MaterialTheme.typography.bodyMedium,
                lineHeight = 1.65.em,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.testTag(BookDetailScreenTestTags.DESCRIPTION)
            )
        } else {
            Text(
                text = stringResource(R.string.no_description),
                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.testTag(BookDetailScreenTestTags.DESCRIPTION)
            )
        }
        val categoryList = book.categories
            .split("/", ",")
            .map { it.trim() }
            .filter { it.isNotBlank() }
        if (categoryList.isNotEmpty()) {
            Spacer(Modifier.height(22.dp))
            BookDetailCategoriesRow(categoryList)
        }
    }
}

@Preview
@Composable
fun PreviewBookDetailAboutTabFull() {
    BookDetailAboutTab(
        book = FullBookModel(
            id = "1", title = "Clean Code", authors = "Robert C. Martin",
            description = "A Handbook of Agile Software Craftsmanship. Even bad code can function, but if it isn't clean, it can bring a development organization to its knees.",
            categories = "Computers / Programming / Software Engineering",
            isForSale = false
        )
    )
}

@Preview
@Composable
fun PreviewBookDetailAboutTabNoDescription() {
    BookDetailAboutTab(
        book = FullBookModel(
            id = "2", title = "Clean Code", authors = "Robert C. Martin",
            description = null,
            categories = "Computers / Programming",
            isForSale = false
        )
    )
}

@Preview
@Composable
fun PreviewBookDetailAboutTabNoCategories() {
    BookDetailAboutTab(
        book = FullBookModel(
            id = "3", title = "Clean Code", authors = "Robert C. Martin",
            description = "A Handbook of Agile Software Craftsmanship.",
            categories = "",
            isForSale = false
        )
    )
}