package com.example.yelobooks.data.book.database.utils.impl

import com.example.yelobooks.data.book.database.utils.HtmlStripper

/**
 * Created by Youssef El Otmany on 22/06/2026.
 */
class FakeHtmlStripper: HtmlStripper {
    override fun strip(html: String?): String {
        return html ?: ""
    }
}