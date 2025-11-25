package com.example.todo

import android.app.Application
import com.example.todo.data.TodoDatabase
import com.example.todo.repository.TodoRepository

/**
 * TodoApplication - Application class
 * Khởi tạo Database và Repository một lần duy nhất khi app start
 *
 * Theo kiến trúc Offline-first (Trang 11 trong sổ tay):
 * - Room là "Single Source of Truth"
 * - Repository quản lý luồng dữ liệu từ Room
 * - ViewModel observe dữ liệu qua Flow/LiveData
 */
class TodoApplication : Application() {

    // Database instance - khởi tạo lazy
    private val database by lazy {
        TodoDatabase.getDatabase(this)
    }

    // Repository instance - inject DAO từ database
    val repository by lazy {
        TodoRepository(database.todoDao())
    }
}