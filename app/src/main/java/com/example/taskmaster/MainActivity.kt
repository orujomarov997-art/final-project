package com.example.taskmaster.ui

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskmaster.R
import com.example.taskmaster.data.model.Task
import com.example.taskmaster.databinding.ActivityMainBinding
import com.example.taskmaster.databinding.DialogAddTaskBinding
import com.example.taskmaster.ui.adapter.TaskAdapter
import com.example.taskmaster.viewmodel.TaskViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val taskViewModel: TaskViewModel by viewModels()
    private lateinit var taskAdapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        setupRecyclerView()
        taskViewModel.allTasks.observe(this) { tasks ->
            taskAdapter.submitList(tasks)

            if (tasks.isEmpty()) {
                binding.tvEmptyState.visibility = android.view.View.VISIBLE
                binding.recyclerView.visibility = android.view.View.GONE
            } else {
                binding.tvEmptyState.visibility = android.view.View.GONE
                binding.recyclerView.visibility = android.view.View.VISIBLE
            }
        }

        binding.fabAddTask.setOnClickListener {
            showAddTaskDialog()
        }
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter { task ->
            AlertDialog.Builder(this)
                .setTitle("დავალების წაშლა")
                .setMessage("\"${task.title}\" გსურთ დავალების წაშლა?")
                .setPositiveButton("წაშლა") { _, _ ->
                    taskViewModel.delete(task)
                    Toast.makeText(this, "ამოცანა წაიშალა", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("გაუქმება", null)
                .show()
        }

        binding.recyclerView.apply {
            adapter = taskAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }
    private fun showAddTaskDialog() {
        val dialogBinding = DialogAddTaskBinding.inflate(layoutInflater)

        val priorities = arrayOf("მაღალი","საშუალო","დაბალი")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, priorities)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        dialogBinding.spinnerPriority.adapter = spinnerAdapter

        AlertDialog.Builder(this)
            .setTitle("ახალი ამოცანა")
            .setView(dialogBinding.root)
            .setPositiveButton("დამატება") { _, _ ->
                val title = dialogBinding.etTaskTitle.text.toString().trim()
                val description = dialogBinding.etTaskDescription.text.toString().trim()
                val priority = dialogBinding.spinnerPriority.selectedItem.toString()

                if (title.isNotEmpty()) {
                    val newTask = Task(
                        title = title,
                        description = description,
                        priority = priority
                    )
                    taskViewModel.insert(newTask)
                    Toast.makeText(this, "დავალება დამატებულია!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "სათაური არ შეიძლება იყოს ცარიელი!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("გაუქმება", null)
            .show()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_delete_all -> {
                AlertDialog.Builder(this)
                    .setTitle("ყველას წაშლა")
                    .setMessage("ყველა დავალება წაიშლება. დარწმუნებული ხართ?")
                    .setPositiveButton("დიახ წაშალე") { _, _ ->
                        taskViewModel.deleteAll()
                        Toast.makeText(this, "ყველა დავალება წაშლილია", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("არა", null)
                    .show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}