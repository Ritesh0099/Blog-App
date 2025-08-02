package com.ritesh.newblogapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.ritesh.newblogapp.R;

import java.util.HashMap;

public class AddPostActivity extends AppCompatActivity {

    EditText titleET, descET, imageUrlET;
    Button submitBtn;
    FirebaseFirestore db;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_post);

        titleET = findViewById(R.id.titleET);
        descET = findViewById(R.id.descET);
        imageUrlET = findViewById(R.id.imageUrlET);
        submitBtn = findViewById(R.id.submitBtn);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        submitBtn.setOnClickListener(v -> {
            String title = titleET.getText().toString().trim();
            String desc = descET.getText().toString().trim();
            String imageUrl = imageUrlET.getText().toString().trim();

            if (TextUtils.isEmpty(title) || TextUtils.isEmpty(desc)) {
                Toast.makeText(this, "Title and Description are required", Toast.LENGTH_SHORT).show();
                return;
            }

            String userId = auth.getCurrentUser().getUid();
            HashMap<String, Object> post = new HashMap<>();
            post.put("title", title);
            post.put("description", desc);
            post.put("imageUrl", imageUrl);
            post.put("userId", userId);
            post.put("timestamp", System.currentTimeMillis());

            db.collection("posts").add(post)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(this, "Post added", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                    );
        });
    }
}
