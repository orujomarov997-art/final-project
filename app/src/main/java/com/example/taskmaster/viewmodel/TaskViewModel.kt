package com.example.taskmaster.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.taskmaster.data.database.TaskDatabase
import com.example.taskmaster.data.model.Task
import com.example.taskmaster.data.repository.TaskRepository
import kotlinx.coroutines.launch
class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TaskRepository
    val allTasks: LiveData<List<Task>>

    init {
        val dao = TaskDatabase.getDatabase(application).taskDao()
        repository = TaskRepository(dao)
        allTasks = repository.allTasks
    }
    fun insert(task: Task) = viewModelScope.launch {
        repository.insert(task)
    }
    fun delete(task: Task) = viewModelScope.launch {
        repository.delete(task)
    }
    fun deleteAll() = viewModelScope.launch {
        repository.deleteAll()
    }
}