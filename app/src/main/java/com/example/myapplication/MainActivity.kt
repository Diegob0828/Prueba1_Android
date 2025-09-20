package com.example.myapplication

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var rvTasks: RecyclerView
    private lateinit var adapter: TaskAdapter
    private lateinit var btnAddTask: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvTasks = findViewById(R.id.rv_tasks)
        btnAddTask = findViewById(R.id.btn_add_task)

        // Configurar RecyclerView
        adapter = TaskAdapter()
        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = adapter

        // Configurar botón agregar tarea
        btnAddTask.setOnClickListener {
            showAddTaskDialog()
        }
    }

    private fun showAddTaskDialog() {
        val builder = AlertDialog.Builder(this)
        val inflater = layoutInflater
        val dialogView = inflater.inflate(R.layout.dialog_add_task, null)
        builder.setView(dialogView)

        val etTaskName = dialogView.findViewById<EditText>(R.id.et_task_name)
        val rbImportance = dialogView.findViewById<RatingBar>(R.id.rb_importance_dialog)

        builder.setPositiveButton("Agregar") { _, _ ->
            val name = etTaskName.text.toString().trim()
            val importanceRating = rbImportance.rating
            val importance = importanceRating.toInt()

            if (name.isNotEmpty() && importance > 0) {
                val newTask = Task(name, importance)
                adapter.addTask(newTask)
                Toast.makeText(this, "Tarea agregada", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        builder.setNegativeButton("Cancelar", null)
        builder.show()
    }
}