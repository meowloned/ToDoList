package com.example.todolist.data.repository


import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository


class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {
    private var tasks: List<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        if (tasks == null) {
            tasks = dataSource.getTodos().map { it.toDomain() }
        }
        return tasks!!
    }

    override suspend fun toggleTodo(id: Int) {
        tasks = tasks?.map { task ->
            if (task.id == id) {
                task.copy(isCompleted = !task.isCompleted)
            } else {
                task
            }
        }
    }
}


