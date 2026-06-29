package com.example.yelobooks.ui.book.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.yelobooks.R
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags

/**
 * Created by Youssef El Otmany on 29/06/2026.
 */

@Composable
fun BookDetailBottomCta(
    modifier: Modifier = Modifier,
    isForSale: Boolean,
    buyLink: String?,
    onBuyClicked: () -> Unit,
    onSaveClicked: () -> Unit,
) {
    Column(
        modifier = modifier
            .testTag(BookDetailScreenTestTags.BOTTOM_CTA)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, bottom = 12.dp)
                .navigationBarsPadding(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isForSale && buyLink != null) {
                OutlinedButton(
                    onClick = onBuyClicked,
                    modifier = Modifier
                        .testTag(BookDetailScreenTestTags.BUY_BUTTON)
                        .height(52.dp)
                ) {
                    Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.buy_book))
                }
            }
            Button(
                onClick = onSaveClicked,
                modifier = Modifier
                    .testTag(BookDetailScreenTestTags.SAVE_BUTTON)
                    .height(52.dp)
                    .weight(1f)
            ) {
                Icon(imageVector = Icons.Default.BookmarkBorder, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.save_to_library),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewBookDetailBottomCtaForSale() {
    BookDetailBottomCta(
        isForSale = true,
        buyLink = "https://play.google.com/store/books",
        onBuyClicked = {},
        onSaveClicked = {}
    )
}

@Preview
@Composable
fun PreviewBookDetailBottomCtaNotForSale() {
    BookDetailBottomCta(
        isForSale = false,
        buyLink = null,
        onBuyClicked = {},
        onSaveClicked = {}
    )
}