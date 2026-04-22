package com.ejemplo.miapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ejemplo.miapp.databinding.ItemTareaBinding

class TareaAdapter(
    private val tareas: MutableList<Tarea>,
    private val onEditar: (Tarea) -> Unit,
    private val onEliminar: (Tarea) -> Unit
) : RecyclerView.Adapter<TareaAdapter.TareaViewHolder>() {

    inner class TareaViewHolder(val binding: ItemTareaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TareaViewHolder {
        val binding = ItemTareaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return TareaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TareaViewHolder, position: Int) {
        val tarea = tareas[position]
        holder.binding.tvTitulo.text = tarea.titulo
        holder.binding.tvDescripcion.text = tarea.descripcion
        holder.binding.btnEditar.setOnClickListener { onEditar(tarea) }
        holder.binding.btnEliminar.setOnClickListener { onEliminar(tarea) }
    }

    override fun getItemCount() = tareas.size
}
