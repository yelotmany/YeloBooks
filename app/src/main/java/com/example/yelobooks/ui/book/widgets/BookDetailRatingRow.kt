package com.example.yelobooks.ui.book.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.StarHalf
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import com.example.yelobooks.ui.utils.extenions.roundedStars
import com.example.yelobooks.ui.utils.iconImage

/**
 * Created by Youssef El Otmany on 27/06/2026.
 */

@Composable
fun BookDetailRatingRow(modifier: Modifier = Modifier, rating: Double, count: Int?) {
    Row(
        modifier = modifier.testTag(BookDetailScreenTestTags.RATING_VIEW),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        val roundedRating = rating.roundedStars()
        val fullStars = roundedRating.toInt()
        val restant: Double = roundedRating % 1
        repeat(5) { index ->
            val icon: ImageVector = when {
                index < fullStars -> Icons.Default.Star
                index == fullStars && restant == 0.5 -> Icons.AutoMirrored.Filled.StarHalf
                else -> Icons.Default.StarBorder
            }
            Icon(
                modifier = Modifier
                    .testTag(BookDetailScreenTestTags.ratingViewStart(index))
                    .size(18.dp)
                    .semantics {
                        iconImage = icon
                        hideFromAccessibility()
                    },
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
        }
        Spacer(Modifier.width(6.dp))
        Text(
            modifier = Modifier.testTag(BookDetailScreenTestTags.RATING_VIEW_VALUE),
            text = buildString {
                append(rating)
                if (count != null && count > 0) append(" (%,d)".format(count))
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview
@Composable
fun PreviewBookDetailRatingRowFiveStars() {
    BookDetailRatingRow(rating = 5.0, count = 1)
}

@Preview
@Composable
fun PreviewBookDetailRatingRowThreeHalf() {
    BookDetailRatingRow(rating = 3.5, count = 7)
}

@Preview
@Composable
fun PreviewBookDetailRatingRowPoorPunctuation() {
    BookDetailRatingRow(rating = 1.1, count = 7)
}

@Preview
@Composable
fun PreviewBookDetailRatingRowAlmostHalf() {
    BookDetailRatingRow(rating = 1.2, count = 16)
}

@Preview
@Composable
fun PreviewBookDetailRatingRowMoreThanHalf() {
    BookDetailRatingRow(rating = 3.7, count = 7)
}

@Preview
@Composable
fun PreviewBookDetailRatingRowAlmostFiveStars() {
    BookDetailRatingRow(rating = 4.9, count = 134)
}