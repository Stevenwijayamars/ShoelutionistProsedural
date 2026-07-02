package com.mahasiswa.cruddatamahasiswaapp.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface StudentDao {

    @Insert
    suspend fun insert(student: Student)

    @Update
    suspend fun update(student: Student)

    @Delete
    suspend fun delete(student: Student)

    @Query("SELECT * FROM students ORDER BY id DESC")
    fun getAllStudents(): LiveData<List<Student>>
}