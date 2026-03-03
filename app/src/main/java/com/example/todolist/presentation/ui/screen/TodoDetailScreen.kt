package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.viewmodel.TodoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: TodoViewModel,
    navController: NavHostController
){
    val selectedItemId: TodoItem? = viewModel.selectedId.value
    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text(
                    text = "Детали задачи",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )},

            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (selectedItemId != null) {
                Card(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Заголовок: ${selectedItemId.title}",
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Описание: ${selectedItemId.description}",
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row() {
                            Text(text = "Статус: ")
                            if (selectedItemId.isCompleted) {
                                Text(
                                    text = "Выполнено",
                                    color = Color(34, 139, 34)
                                )
                            } else {
                                Text(
                                    text = "Не выполнено",
                                    color = Color.Red
                                )
                            }
                        }

                    }
                }
                Button(
                    onClick = {
                        navController.navigate("listScreen")
                    },
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("Назад")
                }
            } else {
                Text("Задача не выбрана")
            }
        }
    }
}
