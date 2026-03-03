package com.example.todolist.presentation.ui.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.viewmodel.TodoViewModel
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.todolist.presentation.ui.component.TodoItemCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    viewModel: TodoViewModel,
    navController: NavHostController
){
    val todos: List<TodoItem> = viewModel.todos.value
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                    text = "Список задач",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center)
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (todos.isEmpty()) {
                Text(
                    text = "Нет задач",
                    modifier = Modifier.padding(16.dp)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(top = 30.dp, start = 15.dp, end = 15.dp, bottom = 15.dp),
                    verticalArrangement = Arrangement.spacedBy(15.dp)
                ) {
                    items(todos) { todo ->
                        TodoItemCard(
                            todo = todo,
                            checkChange = { viewModel.toggleTodo(todo.id) },
                            onClick = {
                                viewModel.selectTodo(todo)
                                navController.navigate("detailScreen")
                            }
                        )
                    }
                }
            }
        }
    }
}