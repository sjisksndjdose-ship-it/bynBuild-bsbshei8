package com.roman.welcome;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private boolean clicked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvSubtitle = findViewById(R.id.tvSubtitle);
        Button btnAction = findViewById(R.id.btnAction);

        btnAction.setOnClickListener(v -> {
            clicked = !clicked;
            if (clicked) {
                tvSubtitle.setText(getString(R.string.btn_status));
                btnAction.setText("إعادة تعيين");
            } else {
                tvSubtitle.setText(getString(R.string.welcome_subtitle));
                btnAction.setText(getString(R.string.btn_continue));
            }
        });
    }
}
