package com.example.assignmentvolley;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ViewPostsActivity extends AppCompatActivity {

    private List<Post> postList;
    private PostAdapter adapter;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_posts);

        ListView lvPosts = findViewById(R.id.lvPosts);
        postList = new ArrayList<>();
        adapter = new PostAdapter();
        lvPosts.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(this);
        fetchPosts();

        lvPosts.setOnItemClickListener((parent, view, position, id) -> showPostDetail(postList.get(position)));
    }

    private void fetchPosts() {
        String url = "https://jsonplaceholder.typicode.com/posts";

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);
                            postList.add(new Post(
                                    obj.getInt("id"),
                                    obj.getString("title"),
                                    obj.getString("body"),
                                    obj.getInt("userId")));
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> Toast.makeText(ViewPostsActivity.this, getString(R.string.error_prefix) + error.getMessage(),
                        Toast.LENGTH_SHORT).show());

        requestQueue.add(request);
    }

    private void showPostDetail(Post post) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(post.getTitle());
        builder.setMessage("ID: " + post.getId() + "\n" +
                "User ID: " + post.getUserId() + "\n\n" +
                post.getBody());
        builder.setPositiveButton(getString(R.string.close), (dialog, which) -> dialog.dismiss());
        builder.show();
    }

    private class PostAdapter extends BaseAdapter {
        @Override
        public int getCount() {
            return postList.size();
        }

        @Override
        public Object getItem(int position) {
            return postList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return postList.get(position).getId();
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(ViewPostsActivity.this).inflate(R.layout.post_item, parent, false);
            }

            Post post = postList.get(position);

            TextView tvTitle = convertView.findViewById(R.id.tvPostTitle);
            TextView tvBody = convertView.findViewById(R.id.tvPostBodyPreview);
            TextView tvMeta = convertView.findViewById(R.id.tvPostMeta);

            tvTitle.setText(post.getTitle());
            tvBody.setText(post.getBody());
            tvMeta.setText("#" + post.getId() + " • User " + post.getUserId());

            return convertView;
        }
    }
}
