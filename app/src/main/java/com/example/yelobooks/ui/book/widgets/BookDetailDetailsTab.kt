package com.example.yelobooks.ui.book.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.yelobooks.R
import com.example.yelobooks.domain.book.model.FullBookModel
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags

/**
 * Created by Youssef El Otmany on 29/06/2026.
 */


@Composable
fun BookDetailDetailsTab(modifier: Modifier = Modifier, book: FullBookModel) {
    val availabilityLabel = if (book.isForSale) stringResource(R.string.for_sale)
    else stringResource(R.string.not_for_sale)
    Column(modifier = modifier.testTag(BookDetailScreenTestTags.DETAILS_TAB)) {
        MetaRow(
            icon = Icons.Default.Person,
            label = stringResource(R.string.meta_author),
            value = book.authors,
            testTag = BookDetailScreenTestTags.DETAILS_AUTHOR
        )
        book.publisher?.let {
            MetaRow(
                icon = Icons.Default.Business,
                label = stringResource(R.string.meta_publisher),
                value = it,
                testTag = BookDetailScreenTestTags.DETAILS_PUBLISHER
            )
        }
        book.publishedDate?.let {
            MetaRow(
                icon = Icons.Default.CalendarToday,
                label = stringResource(R.string.meta_published),
                value = it,
                testTag = BookDetailScreenTestTags.DETAILS_PUBLISHED_DATE
            )
        }
        book.pageCount?.takeIf { it > 0 }?.let {
            MetaRow(
                icon = Icons.Default.Description,
                label = stringResource(R.string.meta_pages),
                value = it.toString(),
                testTag = BookDetailScreenTestTags.DETAILS_PAGES
            )
        }
        book.language?.let { code ->
            val languageLabel = when (code.lowercase()) {
                "en" -> stringResource(R.string.language_en)
                "es" -> stringResource(R.string.language_es)
                "fr" -> stringResource(R.string.language_fr)
                "de" -> stringResource(R.string.language_de)
                "it" -> stringResource(R.string.language_it)
                "pt" -> stringResource(R.string.language_pt)
                "zh" -> stringResource(R.string.language_zh)
                "ja" -> stringResource(R.string.language_ja)
                "ko" -> stringResource(R.string.language_ko)
                "ar" -> stringResource(R.string.language_ar)
                else -> code.uppercase()
            }
            MetaRow(
                icon = Icons.Default.Language,
                label = stringResource(R.string.meta_language),
                value = languageLabel,
                testTag = BookDetailScreenTestTags.DETAILS_LANGUAGE
            )
        }
        book.isbn13?.let {
            MetaRow(
                icon = Icons.Default.QrCode2,
                label = stringResource(R.string.meta_isbn),
                value = it,
                testTag = BookDetailScreenTestTags.DETAILS_ISBN
            )
        }
        MetaRow(
            icon = Icons.Default.LocalOffer,
            label = stringResource(R.string.meta_availability),
            value = availabilityLabel,
            testTag = BookDetailScreenTestTags.DETAILS_AVAILABILITY
        )
    }
}

@Composable
private fun MetaRow(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    value: String,
    testTag: String,
) {
    Row(
        modifier = modifier
            .testTag(testTag)
            .fillMaxWidth()
            .padding(vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.End
        )
    }
    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
}

@Preview
@Composable
fun PreviewBookDetailDetailsTabFull() {
    BookDetailDetailsTab(
        book = FullBookModel(
            id = "1", title = "The Pragmatic Programmer",
            authors = "Andrew Hunt, David Thomas",
            publisher = "Addison-Wesley Professional An-Wesley Professional",
            publishedDate = "1999-10-20",
            pageCount = 352,
            language = "en",
            isbn13 = "9780132119177",
            categories = "Computers",
            isForSale = true
        )
    )
}

@Preview
@Composable
fun PreviewBookDetailDetailsTabMinimal() {
    BookDetailDetailsTab(
        book = FullBookModel(
            id = "2", title = "Unknown Book",
            authors = "Anonymous",
            categories = "",
            isForSale = false
        )
    )
}

@Preview
@Composable
fun PreviewBookDetailDetailsTabFrench() {
    BookDetailDetailsTab(
        book = FullBookModel(
            id = "3", title = "Le Petit Prince",
            authors = "Antoine de Saint-Exupéry",
            publisher = "Gallimard",
            publishedDate = "1943-04-06",
            pageCount = 96,
            language = "fr",
            categories = "Fiction",
            isForSale = true
        )
    )
}
