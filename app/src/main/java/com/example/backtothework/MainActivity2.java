package com.example.backtothework;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class MainActivity2 extends AppCompatActivity {
        ImageView detail_image;
        TextView detail_title, detail_description;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        detail_image = findViewById(R.id.detail_image);
        detail_title = findViewById(R.id.detail_title);
        detail_description = findViewById(R.id.detail_description);

        String imageUrl = getIntent().getStringExtra("IMAGE_URL");
        String title = getIntent().getStringExtra("TITLE");
        String description = getIntent().getStringExtra("DESCRIPTION");  // Intent থেকে নাও


        Glide.with(this).load(imageUrl).into(detail_image);
        detail_title.setText(title);
        detail_description.setText(description);

    } //
} //