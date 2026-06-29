package com.example.yelobooks.ui.book.utils

object BookDetailScreenTestTags {

    // Screen states
    const val SCREEN = "book_detail_screen"
    const val PROGRESS_BAR = "book_detail_screen_progress_bar"

    // Hero section
    const val HERO_PANEL = "book_detail_screen_hero_panel"
    const val COVER_IMAGE = "book_detail_screen_cover_image"

    // Title block
    const val TITLE_BLOCK = "book_detail_screen_title_block"
    const val TITLE = "book_detail_screen_title"
    const val SUBTITLE = "book_detail_screen_subtitle"
    const val AUTHORS = "book_detail_screen_authors"
    const val RATING_VIEW = "book_detail_screen_rating_view"
    const val RATING_VIEW_VALUE = "book_detail_screen_rating_view_value"
    fun ratingViewStart(index: Int) = "book_detail_screen_rating_view_stars_${index}"

    // Top bar
    const val BACK_BUTTON = "book_detail_screen_back_button"
    const val BOOKMARK_BUTTON = "book_detail_screen_bookmark_button"

    // Tab control
    const val TAB_CONTROL = "book_detail_screen_tab_control"
    const val TAB_ABOUT = "book_detail_screen_tab_about"
    const val TAB_DETAILS = "book_detail_screen_tab_details"

    // About tab
    const val ABOUT_TAB = "book_detail_screen_about_tab"
    const val DESCRIPTION = "book_detail_screen_description"
    const val CATEGORIES = "book_detail_screen_categories"

    // Details tab
    const val DETAILS_TAB = "book_detail_screen_details_tab"
    const val DETAILS_AUTHOR = "book_detail_screen_details_author"
    const val DETAILS_PUBLISHER = "book_detail_screen_details_publisher"
    const val DETAILS_PUBLISHED_DATE = "book_detail_screen_details_published_date"
    const val DETAILS_PAGES = "book_detail_screen_details_pages"
    const val DETAILS_LANGUAGE = "book_detail_screen_details_language"
    const val DETAILS_ISBN = "book_detail_screen_details_isbn"
    const val DETAILS_AVAILABILITY = "book_detail_screen_details_availability"

    // Error state
    const val ERROR_TITLE = "book_detail_screen_error_title_text"
    const val ERROR_MESSAGE = "book_detail_screen_error_message_text"

    // Bottom CTA
    const val BOTTOM_CTA = "book_detail_screen_bottom_cta"
    const val SAVE_BUTTON = "book_detail_screen_save_button"
    const val BUY_BUTTON = "book_detail_screen_buy_button"
}