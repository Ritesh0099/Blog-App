package com.ritesh.newblogapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.ritesh.newblogapp.R;

public class HomeActivity extends AppCompatActivity {

    Button addPostBtn, viewPostsBtn, logoutBtn;
    TextView welcomeText;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        addPostBtn = findViewById(R.id.addPostBtn);
        viewPostsBtn = findViewById(R.id.viewPostsBtn);
        logoutBtn = findViewById(R.id.logoutBtn);
        welcomeText = findViewById(R.id.welcomeText);

        auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();

        if (user == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        } else {
            welcomeText.setText("Welcome, " + user.getEmail());
        }

        addPostBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, AddPostActivity.class));
        });

        viewPostsBtn.setOnClickListener(v -> {
            startActivity(new Intent(this, ViewPostsActivity.class));
        });

        logoutBtn.setOnClickListener(v -> {
            auth.signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
