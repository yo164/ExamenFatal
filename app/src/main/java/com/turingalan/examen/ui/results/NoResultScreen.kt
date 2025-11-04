package com.turingalan.examen.ui.results

import android.view.RoundedCorner
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun NoResultScreen(){

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center


    ) {
        Card(modifier = Modifier

            .background(MaterialTheme.colorScheme.primaryContainer)
            .height(70.dp)
            .fillMaxWidth()

        )
        {
            Text("No hay resultados", modifier = Modifier.padding(horizontal = 120.dp))

        }
        Button(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            onClick = {// vuelve a la busqueda navigate.navigateTo('BookSearchScreen')
            }
        ) {
            Text("Volver a la busqueda")
        }

    }


}

@Preview
@Composable
fun Showme(){
    NoResultScreen()
}