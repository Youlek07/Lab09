package com.example.lab09;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class TableFragment extends Fragment {

    DBHandler dbHandler;
    StudentAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_table, container, false);

        EditText edtSearch = view.findViewById(R.id.edtSearch);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        dbHandler = new DBHandler(getContext());

        adapter = new StudentAdapter(getContext(), loadStudents(""));
        recyclerView.setAdapter(adapter);

        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.updateList(loadStudents(s.toString()));
            }
        });
        return view;
    }

    private ArrayList<Student> loadStudents(String name) {
        Cursor cursor = dbHandler.getStudentByName(name);
        ArrayList<Student> list = new ArrayList<>();

        while (cursor.moveToNext()) {
            list.add(new Student(
                cursor.getInt(0),
                cursor.getString(1),
                cursor.getInt(2)
            ));
        }
        cursor.close();
        return list;
    }
}
