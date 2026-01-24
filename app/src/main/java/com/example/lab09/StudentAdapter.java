package com.example.lab09;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {

    Context context;
    ArrayList<Student> students;
    DBHandler dbHandler;

    public StudentAdapter(Context context, ArrayList<Student> students) {
        this.context = context;
        this.students = students;
        this.dbHandler = new DBHandler(context);
    }

    public void updateList(ArrayList<Student> newList) {
        students = newList;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvStudent;
        ImageView btnDelete, btnEdit;

        public ViewHolder(View view) {
            super(view);
            tvStudent = view.findViewById(R.id.tvStudent);
            btnDelete = view.findViewById(R.id.btnDelete);
            btnEdit = view.findViewById(R.id.btnEdit);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Student student = students.get(position);

        holder.tvStudent.setText(student.name + " (" + student.age + " l.)");

        holder.btnDelete.setOnClickListener(v -> {
            dbHandler.deleteStudent(student.id);
            students.remove(position);
            notifyItemRemoved(position);
        });

        holder.btnEdit.setOnClickListener(v -> {
            View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_edit_student, null);

            EditText edtName = dialogView.findViewById(R.id.edtEditName);
            EditText edtAge = dialogView.findViewById(R.id.edtEditAge);

            edtName.setText(student.name);
            edtAge.setText(String.valueOf(student.age));

            new AlertDialog.Builder(context).setTitle("Edytuj studenta").setView(dialogView).setPositiveButton("Zapisz", (d, w) -> {
                student.name = edtName.getText().toString();
                student.age = Integer.parseInt(edtAge.getText().toString());
                dbHandler.updateStudent(student.id, student.name, student.age);
                notifyItemChanged(position);
            }).setNegativeButton("Anuluj", null).show();
        });
    }

    @Override
    public int getItemCount() {
        return students.size();
    }
}
