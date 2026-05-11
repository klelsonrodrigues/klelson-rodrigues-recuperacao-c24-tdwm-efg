package com.example.smarttask.activities
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.smarttask.R
import com.example.smarttask.database.AppDatabase
import com.example.smarttask.models.Task

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private var taskList = mutableListOf<Task>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listViewTasks)

        listView.setOnItemLongClickListener { _, _, position, _ ->
            val task = taskList[position]
            task.isCompleted = !task.isCompleted

            AppDatabase.getDatabase(this).taskDao().update(task)
            Toast.makeText(this, "Status atualizado!", Toast.LENGTH_SHORT).show()
            loadTasks()
            true
        }
    }

    override fun onResume() {
        super.onResume()
        loadTasks()
    }

    private fun loadTasks() {
        val db = AppDatabase.getDatabase(this)
        taskList = db.taskDao().getAllTasks().toMutableList()


        val displayList = taskList.map {
            if (it.isCompleted) " [CONCLUÍDA] ${it.title}"
            else " [PENDENTE] ${it.title}"
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, displayList)
        listView.adapter = adapter
    }
}