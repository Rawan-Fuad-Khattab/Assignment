package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;

    boolean doubleBack = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                validateInputs();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        etEmail.addTextChangedListener(watcher);
        etPassword.addTextChangedListener(watcher);

        btnLogin.setOnClickListener(v -> {
            Intent intent =
                    new Intent(MainActivity.this,
                            ModeActivity.class);
            startActivity(intent);
        });
    }

    private void validateInputs() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        boolean validEmail =
                Patterns.EMAIL_ADDRESS.matcher(email).matches();

        boolean validPassword =
                password.length() >= 6;

        if (!validEmail && email.length() > 0) {
            etEmail.setError("Invalid Email");
        } else {
            etEmail.setError(null);
        }

        if (!validPassword && password.length() > 0) {
            etPassword.setError("Password must be at least 6 characters");
        } else {
            etPassword.setError(null);
        }

        btnLogin.setEnabled(validEmail && validPassword);
    }

    @Override
    public void onBackPressed() {

        if (doubleBack) {
            finishAffinity();
            return;
        }

        doubleBack = true;

        Snackbar.make(
                findViewById(android.R.id.content),
                "Press back again to exit",
                Snackbar.LENGTH_SHORT
        ).show();

        new Handler().postDelayed(
                () -> doubleBack = false,
                2000
        );
    }
}