package com.turingalan.examen.ui.results

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.turingalan.examen.data.model.Book
import com.turingalan.examen.ui.list.BookListItemScreen

@Composable
fun ResultListScreen(
    libros: List<Book>,
    onBookClick : (Long) -> (Unit))
{

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        items(libros) { libro ->
            BookListItemScreen(libro = libro,
                onClick = { onBookClick(libro.id) })
        }
    }

}

