package com.example.todo.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.todo.R
import com.example.todo.data.Todo

/**
 * TodoAdapter - Adapter cho RecyclerView hiển thị danh sách Todo
 * Sử dụng ListAdapter với DiffUtil để tối ưu hiệu suất
 */
class TodoAdapter(
    private val onTodoCheckedChange: (Todo, Boolean) -> Unit,
    private val onTodoClick: (Todo) -> Unit = {}
) : ListAdapter<Todo, TodoAdapter.TodoViewHolder>(TodoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_todo, parent, false)
        return TodoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo = getItem(position)
        holder.bind(todo, onTodoCheckedChange, onTodoClick)
    }

    /**
     * ViewHolder cho mỗi item Todo
     */
    class TodoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTask: TextView = itemView.findViewById(R.id.tvTask)
        private val cbDone: CheckBox = itemView.findViewById(R.id.cbDone)

        fun bind(
            todo: Todo,
            onCheckedChange: (Todo, Boolean) -> Unit,
            onTodoClick: (Todo) -> Unit
        ) {
            tvTask.text = todo.task
            cbDone.isChecked = todo.isCompleted

            // Hiệu ứng gạch ngang khi hoàn thành
            if (todo.isCompleted) {
                tvTask.paintFlags = tvTask.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                tvTask.paintFlags = tvTask.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            // Xử lý sự kiện checkbox
            cbDone.setOnCheckedChangeListener { _, isChecked ->
                onCheckedChange(todo, isChecked)
            }

            // Xử lý sự kiện click vào item
            itemView.setOnClickListener {
                onTodoClick(todo)
            }
        }
    }

    /**
     * DiffUtil Callback để so sánh các Todo items
     * Giúp RecyclerView cập nhật hiệu quả hơn
     */
    class TodoDiffCallback : DiffUtil.ItemCallback<Todo>() {
        override fun areItemsTheSame(oldItem: Todo, newItem: Todo): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Todo, newItem: Todo): Boolean {
            return oldItem == newItem
        }
    }
}