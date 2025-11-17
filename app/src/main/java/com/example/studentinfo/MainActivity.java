package com.example.studentinfo;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    StudentAdapter adapter;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listStudents);

        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "student-db")
                .allowMainThreadQueries()
                .build();
        loadStudents();


        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                final Student s = (Student) adapter.getItem(position);

                new AlertDialog.Builder(MainActivity.this)
                        .setTitle(s.name)
                        .setMessage(
                                "Grade 1: " + s.grade1 +
                                        "\nGrade 2: " + s.grade2 +
                                        "\nGrade 3: " + s.grade3 +
                                        "\n\nGPA: " + String.format("%.2f", s.gpa))
                        .setNegativeButton("Delete", (dialog, i) -> {
                            db.studentDao().delete(s);
                            Toast.makeText(MainActivity.this,
                                    "Deleted", Toast.LENGTH_SHORT).show();
                            loadStudents();
                        })
                        .setPositiveButton("OK", null)
                        .show();
            }
        });
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mainmenu, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menuadd) {
            startActivity(new Intent(this, AddStudent.class));
            return true;
        } else if (item.getItemId() == R.id.menuabout) {
            new AlertDialog.Builder(this)
                    .setTitle("About")
                    .setMessage("Student Management - Lab Project\nDone by: Malak Mansour")
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (item.getItemId() == R.id.menuexit) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadStudents() {
        List<Student> students = db.studentDao().getAll();
        adapter = new StudentAdapter(this, students);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudents();
    }
}
