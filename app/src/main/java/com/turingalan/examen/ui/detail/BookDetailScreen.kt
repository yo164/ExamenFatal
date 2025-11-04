package com.turingalan.examen.ui.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BookDetailScreen(){
    Column {

        //titulo

        //autor
        Row {
            Column {
                //editorial

                //isbn
            }
            Column {
                //Año publicacion

                //Año edicion

            }
        }
        Button(onClick = {//navegar a la busqueda
             }) {
            Text("Volver a la busqueda")
         }
    }
}