package com.example.smarttask.activities
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.smarttask.R
import com.example.smarttask.database.AppDatabase
import com.example.smarttask.models.Task

class AddTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        val btnSave = findViewById<Button>(R.id.btnSaveTask)
        val editTitle = findViewById<EditText>(R.id.editTaskTitle)

        btnSave.setOnClickListener {
            val title = editTitle.text.toString()
            if (title.isNotEmpty()) {
                val newTask = Task(title = title, description = "")
                AppDatabase.getDatabase(this).taskDao().insert(newTask)
                Toast.makeText(this, "Tarefa salva!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}