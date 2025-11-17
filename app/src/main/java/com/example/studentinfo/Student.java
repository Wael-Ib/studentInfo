package com.example.studentinfo;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Student {

    @PrimaryKey(autoGenerate = true)
    public int id;
    public  String uniid;

    public String name;
    public double grade1;
    public double grade2;
    public double grade3;
    public double gpa;

    public Student(String uniid,String name, double grade1, double grade2, double grade3, double gpa) {
        this.uniid=uniid;
        this.name = name;
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.grade3 = grade3;
        this.gpa = gpa;
    }
}
