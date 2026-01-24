package com.example.lab09;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

public class FormFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_form, container, false);

        EditText edtName = view.findViewById(R.id.edtName);
        EditText edtAge = view.findViewById(R.id.edtAge);
        Button btnAdd = view.findViewById(R.id.btnAdd);

        DBHandler dbHandler = new DBHandler(getContext());

        btnAdd.setOnClickListener(v -> {
            String name = edtName.getText().toString();
            int age = Integer.parseInt(edtAge.getText().toString());

            dbHandler.addStudent(name, age);
            edtName.setText("");
            edtAge.setText("");
        });

        return view;
    }
}
