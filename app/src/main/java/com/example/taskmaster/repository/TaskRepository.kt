package com.example.taskmaster.data.repository
import androidx.lifecycle.LiveData
import com.example.taskmaster.data.dao.TaskDao
import com.example.taskmaster.data.model.Task
class TaskRepository(private val taskDao: TaskDao) {

    val allTasks: LiveData<List<Task>> = taskDao.getAllTasks()

    suspend fun insert(task: Task) {
        taskDao.insertTask(task)
    }

    suspend fun delete(task: Task) {
        taskDao.deleteTask(task)
    }
    suspend fun deleteAll() {
        taskDao.deleteAllTasks()
    }
}