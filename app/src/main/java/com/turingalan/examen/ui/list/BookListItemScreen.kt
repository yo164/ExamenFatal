package com.turingalan.examen.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.turingalan.examen.data.model.Book

@Composable
fun BookListItemScreen(libro: Book, onClick: (Long) -> Unit){

    Card (
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable(onClick = {libro.id})
    ){

        Column (
            modifier = Modifier
                .padding(start = 6.dp)
        ){
            Text(libro.title, modifier = Modifier.padding(4.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(libro.author, modifier = Modifier.padding(4.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text( libro.editorial, modifier = Modifier.padding(4.dp))
        }
    //titulo, autor, editorial
    }
}
val librillo = Book(
    id = 10001,
    title = "American Psycho",
    author = "Bret Easton Ellis",
    isbn = "9788495501479",
    editorial = "Debolsillo",
    publicationYear = 1991,
    editionYear = 2001
)
@Preview
@Composable
fun ShowMe(){
    BookListItemScreen(librillo) { }
}