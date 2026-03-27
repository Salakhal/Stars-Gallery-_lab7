package com.example.starsgallery_lab7.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

import com.example.starsgallery_lab7.R;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // تأكد بلي السمية ديال ملف XML ديال النجمة الصفراء هي هادي
        setContentView(R.layout.activity_splash);

        // هاد الكود كيخلي التطبيق يتسنى 3 ثواني (3000 ميلي ثانية) عاد كيدوز لـ ListActivity
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashActivity.this, ListActivity.class);
                startActivity(intent);
                finish(); // كنسدو Splash باش الا درتي رجوع ماتعاودش تبان
            }
        }, 3000);
    }
}