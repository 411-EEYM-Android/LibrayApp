package com.pjasoft.libraryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.pjasoft.libraryapp.components.Header
import com.pjasoft.libraryapp.components.PopularBook
import com.pjasoft.libraryapp.models.books
import com.pjasoft.libraryapp.ui.theme.LibraryAppTheme

@Composable
fun BooksScreen(
    innerPadding : PaddingValues,
    navController: NavController
){
    val colors = MaterialTheme.colorScheme

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        item {
            Header(
                innerPadding
            )
        }

        item {
            Text(
                text = "Libros Populares"
            )
            LazyRow(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(books){ book ->
                    PopularBook(
                        book = book,
                        navController = navController
                    )
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun BooksScreenPreview(){
    LibraryAppTheme {
        BooksScreen(
            innerPadding = PaddingValues(15.dp),
            navController = rememberNavController()
        )
    }
}
