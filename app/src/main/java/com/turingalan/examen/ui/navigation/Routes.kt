package com.turingalan.examen.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface SealedClass {
    @Serializable
    data object BookList : SealedClass

    @Serializable
    data class BookDetail(val bookId: Int) : SealedClass
}