package com.example.todo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.todo.adapter.TodoAdapter
import com.example.todo.viewmodel.TodoViewModel
import com.example.todo.viewmodel.TodoViewModelFactory

/**
 * MainActivity - Sử dụng RecyclerView với XML Layout
 * Minh họa kiến trúc MVVM theo sổ tay lý thuyết:
 * UI (Activity) -> ViewModel -> Repository -> Room (Single Source of Truth)
 */
class MainActivity : AppCompatActivity() {

    // ViewModel với Factory pattern
    private val todoViewModel: TodoViewModel by viewModels {
        TodoViewModelFactory((application as TodoApplication).repository)
    }

    private lateinit var todoAdapter: TodoAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var etNewTask: EditText
    private lateinit var btnAdd: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_xml)

        // Khởi tạo views
        recyclerView = findViewById(R.id.recyclerView)
        etNewTask = findViewById(R.id.etNewTask)
        btnAdd = findViewById(R.id.btnAdd)

        // Setup RecyclerView
        setupRecyclerView()

        // Setup observers
        observeViewModel()

        // Setup button click
        btnAdd.setOnClickListener {
            addNewTodo()
        }
    }

    private fun setupRecyclerView() {
        todoAdapter = TodoAdapter(
            onTodoCheckedChange = { todo, isChecked ->
                // Cập nhật trạng thái completed
                todoViewModel.updateStatus(todo, isChecked)
            },
            onTodoClick = { todo ->
                // Có thể thêm xử lý click item (edit, delete, etc.)
            }
        )

        recyclerView.apply {
            adapter = todoAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }

    private fun observeViewModel() {
        // Observe LiveData từ ViewModel
        // Khi Room thay đổi -> Flow emit -> LiveData update -> UI tự động cập nhật
        todoViewModel.allTodos.observe(this, Observer { todos ->
            todos?.let {
                todoAdapter.submitList(it)
            }
        })
    }

    private fun addNewTodo() {
        val task = etNewTask.text.toString().trim()
        if (task.isNotEmpty()) {
            todoViewModel.insert(task)
            etNewTask.text.clear()
        }
    }
}