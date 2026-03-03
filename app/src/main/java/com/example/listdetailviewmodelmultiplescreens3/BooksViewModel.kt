package com.example.listdetailviewmodelmultiplescreens3

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class BooksViewModel : ViewModel() {
    val books: MutableList<Book> = mutableStateListOf(
        Book(1, "Kotlin", "Anders B", 9.95),
        Book(2, "More Kotlin", "Bobby C", 19.95),
        Book(3, "Even more Kotlin", "Bobby C", 4.95),
        Book(4, "Kotlin for the win", "Anders B", 29.95),
        Book(5, "Kotlin for the win", "Anders B", 29.95),
        Book(6, "Kotlin for the win", "Anders B", 29.95),
    )

    //var selectedBook by mutableStateOf<Book?>(null)

    /*val selectBook: (Book) -> Unit = {
        selectedBook = it
    }*/

    fun getBook(id: Int): Book? {
        return books.find { book -> book.id == id }
    }

    fun sortBooksByTitle(ascending: Boolean) {
        if (ascending) {
            books.sortBy { book -> book.title }
        } else {
            books.sortByDescending { book -> book.title }
        }
    }

    fun sortBooksByPrice(ascending: Boolean) {
        if (ascending) {
            books.sortBy { it.price }
        } else {
            books.sortByDescending { it.price }
        }
    }

    val addBook: (Book) -> Unit = { book ->
        books.add(book)
    }

    val removeBook: (Book) -> Unit = {
        books.remove(it)
        /* if (it == selectedBook) {
             selectedBook = null
         }*/
    }
}
