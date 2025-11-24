package com.example.tele;

import android.os.Bundle;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
        public RadioGroup select;
        public TextView show;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        select = findViewById(R.id.rg);
        show = findViewById(R.id.txt);

        select.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if (checkedId == R.id.Easy) {
                    show.setText("Enjoy the story with relaxed battles and \nforgiving enemies.");
                }
                else if (checkedId == R.id.Normal) {
                    show.setText("A balanced experience with standard \nenemy strength and fair challenges.");
                }
                else if (checkedId == R.id.Hard) {
                    show.setText("Stronger enemies, tougher battles, and \nfewer mistakes allowed.");
                }
                else if (checkedId == R.id.Merciless) {
                    show.setText("Brutal enemy strength and higher risks. \nOnly choose this if you seek a real challenge.");
                }
                else {
                    show.setText("");
                }
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}