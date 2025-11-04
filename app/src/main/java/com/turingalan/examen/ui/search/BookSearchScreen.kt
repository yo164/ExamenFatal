package com.turingalan.examen.ui.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


// TODO Implementar Composable(s) con pantalla de busqueda
@Composable
fun BookSearchScreen(
) {
    var valueText by remember { mutableStateOf("") }
    var busqueda by remember { mutableStateOf("")}
    Column {
        Text("Turing Bookstore")

        TextField(
            modifier = Modifier.padding(20.dp),
            state = rememberTextFieldState(),
            label = { Text("Las cronicas de Narnia")},
            lineLimits = TextFieldLineLimits.SingleLine
        )


        Text("Introduce tu busqueda")

        Button(
            modifier = Modifier.fillMaxWidth().padding(8.dp),

            onClick = {
                //funcion de busqueda


            }){
            Text("Buscar")
        }
    }

}


@Preview
@Composable
fun Show(){
    BookSearchScreen()
}