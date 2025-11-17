package com.example.studentinfo;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface StudentDAO {
    @Insert
    void insert(Student student);

    @Delete
    void delete(Student student);

    @Query("SELECT * FROM Student ORDER BY name COLLATE NOCASE")
    List<Student> getAll();
}
