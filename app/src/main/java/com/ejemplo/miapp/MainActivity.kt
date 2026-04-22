package com.ejemplo.miapp

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.ejemplo.miapp.databinding.ActivityMainBinding
import com.ejemplo.miapp.databinding.DialogTareaBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val tareas = mutableListOf<Tarea>()
    private lateinit var adapter: TareaAdapter
    private var contadorId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TareaAdapter(tareas,
            onEditar = { tarea -> mostrarDialogo(tarea) },
            onEliminar = { tarea -> eliminarTarea(tarea) }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        binding.fabAgregar.setOnClickListener {
            mostrarDialogo(null)
        }
    }

    private fun mostrarDialogo(tareaExistente: Tarea?) {
        val dialogBinding = DialogTareaBinding.inflate(LayoutInflater.from(this))

        tareaExistente?.let {
            dialogBinding.etTitulo.setText(it.titulo)
            dialogBinding.etDescripcion.setText(it.descripcion)
        }

        AlertDialog.Builder(this)
            .setTitle(if (tareaExistente == null) "Nueva tarea" else "Editar tarea")
            .setView(dialogBinding.root)
            .setPositiveButton("Guardar") { _, _ ->
                val titulo = dialogBinding.etTitulo.text.toString().trim()
                val descripcion = dialogBinding.etDescripcion.text.toString().trim()

                if (titulo.isNotEmpty()) {
                    if (tareaExistente == null) {
                        agregarTarea(titulo, descripcion)
                    } else {
                        editarTarea(tareaExistente, titulo, descripcion)
                    }
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun agregarTarea(titulo: String, descripcion: String) {
        contadorId++
        tareas.add(Tarea(contadorId, titulo, descripcion))
        adapter.notifyItemInserted(tareas.size - 1)
    }

    private fun editarTarea(tarea: Tarea, titulo: String, descripcion: String) {
        val index = tareas.indexOf(tarea)
        tarea.titulo = titulo
        tarea.descripcion = descripcion
        adapter.notifyItemChanged(index)
    }

    private fun eliminarTarea(tarea: Tarea) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar tarea")
            .setMessage("¿Seguro que quieres eliminar \"${tarea.titulo}\"?")
            .setPositiveButton("Eliminar") { _, _ ->
                val index = tareas.indexOf(tarea)
                tareas.remove(tarea)
                adapter.notifyItemRemoved(index)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
