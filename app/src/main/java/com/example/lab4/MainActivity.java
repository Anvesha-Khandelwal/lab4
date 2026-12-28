package com.example.lab4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final long DELAY_MS = 1000; // count once per second

    private final Handler handler = new Handler(Looper.getMainLooper());

    private TextView tvCounter;
    private int count = 0;
    private boolean isRunning = false;

    private final Runnable counterTask = new Runnable() {
        @Override
        public void run() {
            count++;
            tvCounter.setText(String.valueOf(count));
            handler.postDelayed(this, DELAY_MS);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCounter = findViewById(R.id.tvCounter);
        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop = findViewById(R.id.btnStop);

        btnStart.setOnClickListener(v -> {
            if (!isRunning) {          // prevents starting two counters
                isRunning = true;
                count = 0;             // so counting begins from One
                handler.post(counterTask);
            }
        });

        btnStop.setOnClickListener(v -> {
            isRunning = false;
            handler.removeCallbacks(counterTask);
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(counterTask);
    }
}