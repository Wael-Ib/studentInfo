package com.example.studentinfo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class StudentAdapter extends BaseAdapter {

    Context ctx;
    List<Student> list;

    public StudentAdapter(Context ctx, List<Student> list) {
        this.ctx = ctx;
        this.list = list;
    }

    @Override
    public int getCount() { return list.size(); }

    @Override
    public Object getItem(int i) { return list.get(i); }

    @Override
    public long getItemId(int i) { return list.get(i).id; }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(ctx).inflate(R.layout.item_student, viewGroup, false);
        }
        TextView tvid = view.findViewById(R.id.itid);

        TextView tvName = view.findViewById(R.id.itName);
        TextView tvGpa = view.findViewById(R.id.itgpa);

        Student s = list.get(i);
        tvid.setText(s.uniid);

        tvName.setText(s.name);
        tvGpa.setText("GPA: " + String.format("%.2f", s.gpa));

        return view;
    }
}
