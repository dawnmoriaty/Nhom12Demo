package com.example.todo.viewmodel

import androidx.lifecycle.*
import com.example.todo.data.Todo
import com.example.todo.repository.TodoRepository
import kotlinx.coroutines.launch

class TodoViewModel(private val repository: TodoRepository) : ViewModel() {

    // Chuyển Flow sang LiveData để Activity quan sát
    val allTodos: LiveData<List<Todo>> = repository.allTodos.asLiveData()

    fun insert(task: String) = viewModelScope.launch {
        repository.insert(Todo(task = task))
    }

    fun delete(todo: Todo) = viewModelScope.launch {
        repository.delete(todo)
    }
    fun update(todo: Todo) = viewModelScope.launch {
        repository.update(todo)
    }
    fun updateStatus(todo: Todo, isChecked: Boolean) = viewModelScope.launch {
        val updatedTodo = todo.copy(isCompleted = isChecked)
        repository.update(updatedTodo)
    }
}

// Factory để tạo ViewModel có tham số
class TodoViewModelFactory(private val repository: TodoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TodoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}