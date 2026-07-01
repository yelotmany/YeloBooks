package com.example.yelobooks.data.book.database.utils.impl

import androidx.core.text.HtmlCompat
import com.example.yelobooks.data.book.database.utils.HtmlStripper

/**
 * Created by Youssef El Otmany on 22/06/2026.
 */
class AndroidHtmlStripper : HtmlStripper {
    override fun strip(html: String?): String {
        return HtmlCompat.fromHtml(html ?: "", HtmlCompat.FROM_HTML_MODE_LEGACY).toString().trim()
    }
}