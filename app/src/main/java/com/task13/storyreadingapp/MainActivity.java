package com.task13.storyreadingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ImageView btnst1= findViewById(R.id.imgTitle);
        ImageView btnst2= findViewById(R.id.btnStory2);
        ImageView btnst3= findViewById(R.id.btnStory3);
        ImageView btnst4= findViewById(R.id.btnStory4);
        ImageView btnst5= findViewById(R.id.btnStory5);
        btnst1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent ca = new Intent(getApplicationContext(), ReadStory.class);
                ca.putExtra("KeyStory", "StoryA");
                startActivity(ca);
            }
        });

        btnst2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent ca = new Intent(getApplicationContext(), ReadStory.class);
                ca.putExtra("KeyStory", "StoryB");
                startActivity(ca);
            }
        });


        btnst3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent ca = new Intent(getApplicationContext(), ReadStory.class);
                ca.putExtra("KeyStory", "StoryC");
                startActivity(ca);
            }
        });


        btnst4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent ca = new Intent(getApplicationContext(), ReadStory.class);
                ca.putExtra("KeyStory", "StoryD");
                startActivity(ca);
            }
        });


        btnst5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent ca = new Intent(getApplicationContext(), ReadStory.class);
                ca.putExtra("KeyStory", "StoryE");
                startActivity(ca);
            }
        });
    }
}