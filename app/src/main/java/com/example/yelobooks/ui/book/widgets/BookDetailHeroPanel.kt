@file:OptIn(ExperimentalSharedTransitionApi::class)

package com.example.yelobooks.ui.book.widgets

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.yelobooks.R
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags

/**
 * Created by Youssef El Otmany on 29/06/2026.
 */
@Composable
fun BookDetailHeroPanel(
    modifier: Modifier = Modifier,
    bookId: String,
    thumbnailUrl: String?,
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
) {
    Box(
        modifier = modifier
            .testTag(BookDetailScreenTestTags.HERO_PANEL)
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 4.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .padding(vertical = 8.dp, horizontal = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .clip(RoundedCornerShape(16.dp))
                .padding(16.dp),
            tonalElevation = 2.dp,
            shadowElevation = 8.dp,
            shape = RoundedCornerShape(16.dp),
        ) {
            val sharedModifier: Modifier =
                if (sharedTransitionScope != null && animatedVisibilityScope != null) {
                    with(sharedTransitionScope) {
                        Modifier.sharedElement(
                            sharedContentState = rememberSharedContentState(key = "book_cover_$bookId"),
                            animatedVisibilityScope = animatedVisibilityScope
                        )
                    }
                } else Modifier

            AsyncImage(
                model = thumbnailUrl,
                contentDescription = stringResource(R.string.cd_book_image),
                modifier = sharedModifier
                    .testTag(BookDetailScreenTestTags.COVER_IMAGE)
                    .width(158.dp)
                    .aspectRatio(3f / 4f),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Preview
@Composable
fun BookDetailHeroPanelPreview(){
    BookDetailHeroPanel(thumbnailUrl = "", bookId = "book1")
}

@Preview
@Composable
fun BookDetailHeroPanelNoImagePreview() {
    BookDetailHeroPanel(thumbnailUrl = null, bookId = "book2")
}
