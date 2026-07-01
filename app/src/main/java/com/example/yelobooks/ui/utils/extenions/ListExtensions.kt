package com.example.yelobooks.ui.utils.extenions

/**
 * Created by Youssef El Otmany on 29/06/2026.
 */

fun <T> List<T>.deleteRepetitions(): List<T>{
    val set = this.toSet()
    return set.toList()
}