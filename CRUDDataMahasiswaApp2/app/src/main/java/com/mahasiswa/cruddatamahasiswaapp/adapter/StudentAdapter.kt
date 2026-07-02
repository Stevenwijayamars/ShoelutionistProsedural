package com.mahasiswa.cruddatamahasiswaapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mahasiswa.cruddatamahasiswaapp.R
import com.mahasiswa.cruddatamahasiswaapp.data.Student

class StudentAdapter(
    private val onDelete: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    private var students = listOf<Student>()

    inner class ViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_student,
                parent,
                false
            )
        return ViewHolder(view)
    }

    override fun getItemCount() = students.size

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val student = students[position]
        holder.itemView.findViewById<TextView>(
            R.id.txtName
        ).text = student.name
        holder.itemView.findViewById<TextView>(
            R.id.txtMajor
        ).text = student.major
        holder.itemView.findViewById<Button>(
            R.id.btnDelete
        ).setOnClickListener {
            onDelete(student)
        }
    }

    fun setData(list: List<Student>) {
        students = list
        notifyDataSetChanged()
    }
}