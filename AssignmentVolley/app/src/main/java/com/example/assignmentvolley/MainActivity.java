package com.example.assignmentvolley;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    private EditText etTitle, etBody, etUserId;
    private View responseCard;
    private TextView tvResponseContent;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitle = findViewById(R.id.etTitle);
        etBody = findViewById(R.id.etBody);
        etUserId = findViewById(R.id.etUserId);
        Button btnSubmit = findViewById(R.id.btnSubmit);
        Button btnViewAll = findViewById(R.id.btnViewAll);
        responseCard = findViewById(R.id.responseCard);
        tvResponseContent = findViewById(R.id.tvResponseContent);

        requestQueue = Volley.newRequestQueue(this);

        btnSubmit.setOnClickListener(v -> submitPost());
        btnViewAll.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ViewPostsActivity.class);
            startActivity(intent);
        });
    }

    private void submitPost() {
        String title = etTitle.getText().toString().trim();
        String body = etBody.getText().toString().trim();
        String userIdStr = etUserId.getText().toString().trim();

        if (title.isEmpty() || body.isEmpty() || userIdStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_fill_all), Toast.LENGTH_SHORT).show();
            return;
        }

        int userId = Integer.parseInt(userIdStr);
        String url = "https://jsonplaceholder.typicode.com/posts";

        JSONObject postData = new JSONObject();
        try {
            postData.put("title", title);
            postData.put("body", body);
            postData.put("userId", userId);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, postData,
                response -> {
                    responseCard.setVisibility(View.VISIBLE);
                    try {
                        String content = "ID: " + response.getInt("id") + "\n" +
                                "Title: " + response.getString("title") + "\n" +
                                "Body: " + response.getString("body") + "\n" +
                                "User ID: " + response.getInt("userId");
                        tvResponseContent.setText(content);
                        Toast.makeText(MainActivity.this, getString(R.string.success_created), Toast.LENGTH_SHORT)
                                .show();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> Toast.makeText(MainActivity.this, getString(R.string.error_prefix) + error.getMessage(),
                        Toast.LENGTH_SHORT).show());

        requestQueue.add(request);
    }
}