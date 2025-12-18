package com.example.assignment5;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Student Info
        TextView tvStudentInfo = findViewById(R.id.tvStudentInfo);
        SharedPreferences prefs = getSharedPreferences("student_prefs", MODE_PRIVATE);

        String info =
                "Name: " + prefs.getString("name", "-") + "\n" +
                        "Program: " + prefs.getString("program", "-") + "\n" +
                        "Email: " + prefs.getString("email", "-") + "\n" +
                        "Student Code: " + prefs.getString("code", "-") + "\n" +
                        "Semester: " + prefs.getString("semester", "-");

        tvStudentInfo.setText(info);

        // ✅ Load Announcements Fragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.announcementsContainer, new AnnouncementsFragment())
                .commit();

        // ✅ Add Events (simple list)
        LinearLayout eventsContainer = findViewById(R.id.eventsContainer);

        String[] events = {
                "Tech Talk - Friday 2 PM",
                "Sports Day - Saturday 10 AM",
                "Assignment Submission - Monday",
                "Project Demo - Next Week"
        };

        for (String e : events) {
            TextView tv = new TextView(this);
            tv.setText("• " + e);
            tv.setTextSize(18);
            tv.setPadding(0, 12, 0, 12);
            eventsContainer.addView(tv);
        }
    }
}
