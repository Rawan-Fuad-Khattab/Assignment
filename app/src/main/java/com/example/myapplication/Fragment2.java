package com.example.myapplication;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.myapplication.databinding.Fragment2Binding;

public class Fragment2 extends Fragment {

    private Fragment2Binding binding;
    private OnDataSendListener listener;

    public interface OnDataSendListener {
        void onDataSend(String name, String email, String gender);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnDataSendListener) {
            listener = (OnDataSendListener) context;
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = Fragment2Binding.inflate(inflater, container, false);

        TextWatcher validationWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String name = binding.etName.getText().toString().trim();
                String email = binding.etEmail.getText().toString().trim();
                binding.btnContinue.setEnabled(!name.isEmpty() && email.contains("@"));
            }
            @Override
            public void afterTextChanged(Editable s) {}
        };

        binding.etName.addTextChangedListener(validationWatcher);
        binding.etEmail.addTextChangedListener(validationWatcher);

        binding.btnContinue.setOnClickListener(v -> {
            String name = binding.etName.getText().toString();
            String email = binding.etEmail.getText().toString();
            String gender = binding.rbMale.isChecked() ? "Male" : "Female";
            if (listener != null) {
                listener.onDataSend(name, email, gender);
            }
        });

        return binding.getRoot();
    }
}