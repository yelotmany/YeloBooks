package com.example.yelobooks.ui.book.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.yelobooks.R
import com.example.yelobooks.ui.book.utils.BookDetailScreenTestTags
import com.example.yelobooks.ui.utils.extenions.deleteRepetitions

/**
 * Created by Youssef El Otmany on 29/06/2026.
 */
@Composable
fun BookDetailCategoriesRow(categoryList: List<String>) {

    val filteredCategory = categoryList.deleteRepetitions()
    Column(
        modifier = Modifier.testTag(BookDetailScreenTestTags.CATEGORIES),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = stringResource(R.string.categories_section),
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
            ),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            filteredCategory.forEach { category ->
                SuggestionChip(onClick = {}, label = { Text(category) })
            }
        }
    }

}

@Preview
@Composable
private fun BookDetailCategoriesRowPreview(){
    val categories = listOf("Fiction", "Literary", "Fiction", "Classics", "Fiction", "Biographical")
    BookDetailCategoriesRow(categories)
}

@Preview
@Composable
private fun BookDetailCategoriesRowSinglePreview() {
    BookDetailCategoriesRow(listOf("Fiction"))
}

@Preview
@Composable
private fun BookDetailCategoriesRowManyUniquePreview() {
    BookDetailCategoriesRow(
        listOf("Programming", "Software Engineering", "Computer Science", "Design Patterns", "Architecture", "Testing")
    )
}