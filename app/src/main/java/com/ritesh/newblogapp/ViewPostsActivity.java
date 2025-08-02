package com.ritesh.newblogapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.ritesh.newblogapp.adapter.PostAdapter;
import com.ritesh.newblogapp.model.PostModel;

import java.util.ArrayList;

public class ViewPostsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PostAdapter postAdapter;
    private ArrayList<PostModel> postList;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_posts); // ✅ Use your app R

        recyclerView = findViewById(R.id.recyclerViewPosts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        postList = new ArrayList<>();
        postAdapter = new PostAdapter(this, postList);
        recyclerView.setAdapter(postAdapter);

        db = FirebaseFirestore.getInstance();
        loadPosts();
    }

    private void loadPosts() {
        db.collection("posts")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        postList.clear();
                        QuerySnapshot result = task.getResult();
                        for (DocumentSnapshot doc : result) {
                            PostModel post = doc.toObject(PostModel.class);
                            postList.add(post);
                        }
                        postAdapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(this, "Failed to load posts", Toast.LENGTH_SHORT).show();
                        Log.e("ViewPostsActivity", "Error loading posts", task.getException());
                    }
                });
    }
}
