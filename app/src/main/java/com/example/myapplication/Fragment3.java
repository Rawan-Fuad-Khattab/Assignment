package com.example.myapplication;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.example.myapplication.databinding.Fragment3Binding;

public class Fragment3 extends Fragment {

    private Fragment3Binding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = Fragment3Binding.inflate(inflater, container, false);

        if (getArguments() != null) {
            String name = getArguments().getString("user_name");
            String email = getArguments().getString("user_email");
            String gender = getArguments().getString("user_gender");

            binding.tvWelcomeName.setText("Welcome, " + name + "!");
            String summary = "Email: " + email + "\nGender: " + gender;
            binding.tvSummary.setText(summary);
        }

        binding.cbConfirm.setOnCheckedChangeListener((buttonView, isChecked) -> {
            binding.btnFinish.setEnabled(isChecked);
            binding.btnFinish.setText(isChecked ? "Finish" : "Continue");
        });

        binding.btnFinish.setOnClickListener(v ->
                Toast.makeText(getContext(), "Registration Complete!", Toast.LENGTH_SHORT).show()
        );

        return binding.getRoot();
    }
}