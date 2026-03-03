package com.example.todolist.presentation.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {
    var selectedId: MutableState<TodoItem?> = mutableStateOf(null)
    val todos: MutableState<List<TodoItem>> = mutableStateOf(emptyList())
    init {
        loadTodos()
    }

    fun loadTodos() {
        viewModelScope.launch {
                todos.value = getTodosUseCase()
        }
    }
    fun toggleTodo(id: Int) {
        viewModelScope.launch {
                toggleTodoUseCase(id)
                loadTodos()
        }
    }
    fun selectTodo(todo: TodoItem) {
        selectedId.value = todo
    }
}