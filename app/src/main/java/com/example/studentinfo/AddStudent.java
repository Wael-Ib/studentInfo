package com.example.studentinfo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class AddStudent extends AppCompatActivity {

    EditText  etid,etName, etG1, etG2, etG3;
    Button btnSave;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);
        etid = findViewById(R.id.etid);

        etName = findViewById(R.id.etName);
        etG1=findViewById(R.id.etG1);
        etG2=findViewById(R.id.etG2);
        etG3=findViewById(R.id.etG3);

        btnSave = findViewById(R.id.btnSave);

        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "student-db")
                .allowMainThreadQueries()
                .build();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = etid.getText().toString().trim();
                String name = etName.getText().toString().trim();
                String grade1 = etG1.getText().toString().trim();
                String grade2 = etG2.getText().toString().trim();
                String grade3 = etG3.getText().toString().trim();

                if (id.isEmpty() || name.isEmpty() || grade1.isEmpty() || grade2.isEmpty() || grade3.isEmpty()) {
                    Toast.makeText(AddStudent.this, "Please enter name and grade", Toast.LENGTH_SHORT).show();
                    return;
                }


                double g1 = Double.parseDouble(grade1);
                double g2 = Double.parseDouble(grade2);
                double g3 = Double.parseDouble(grade3);

                double gpa = (g1 + g2 + g3) / 3.0;
                Student s = new Student(id, name, g1, g2, g3, gpa);
                db.studentDao().insert(s);
                Toast.makeText(AddStudent.this, "Saved", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}

