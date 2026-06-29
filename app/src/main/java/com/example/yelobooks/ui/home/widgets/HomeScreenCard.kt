@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.yelobooks.ui.home.widgets

import android.util.Log
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.yelobooks.domain.book.model.BookModel
import com.example.yelobooks.ui.home.preview.HomeScreenPreviewDataProvider
import com.example.yelobooks.ui.home.utils.HomeScreenTestTags

/**
 * Created by Youssef El Otmany on 15/06/2026.
 */

@Composable
fun HomeScreenCard(
    book: BookModel,
    onClick: (bookId: String, thumbnailUrl: String?) -> Unit,
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
) {
    Log.d("Hola", book.thumbnailUrl)
    val secureUrl = book.thumbnailUrl.replace("http://", "https://")
    Card(modifier = Modifier.testTag(HomeScreenTestTags.CARD), onClick = { onClick(book.id, secureUrl) }) {
        Column {
            val sharedModifier: Modifier =
                if (sharedTransitionScope != null && animatedVisibilityScope != null) {
                    with(sharedTransitionScope) {
                        Modifier.sharedElement(
                            sharedContentState = rememberSharedContentState(key = "book_cover_${book.id}"),
                            animatedVisibilityScope = animatedVisibilityScope
                        )
                    }
                } else Modifier

            AsyncImage(
                modifier = Modifier
                    .testTag(HomeScreenTestTags.CARD_IMAGE)
                    .then(sharedModifier)
                    .fillMaxWidth()
                    .aspectRatio(3f / 4f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.LightGray),
                model = secureUrl,
                contentDescription = book.title,
                contentScale = ContentScale.Crop,
            )
            Column(
                modifier = Modifier.padding(
                    start = 8.dp,
                    top = 8.dp,
                    end = 8.dp,
                    bottom = 16.dp
                )
            ) {
                Text(
                    book.title,
                    modifier = Modifier.testTag(HomeScreenTestTags.CARD_TITLE),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    book.author,
                    modifier = Modifier.testTag(HomeScreenTestTags.CARD_AUTHOR),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

        }
    }
}

@Preview
@Composable
fun HomeScreenPreview(
    @PreviewParameter(provider = HomeScreenPreviewDataProvider::class)
    books: List<BookModel>
) {
    HomeScreenCard(book = books.first(), onClick = { _, _ -> })
}
