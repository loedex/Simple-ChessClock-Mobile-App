package com.example.mysemesterproject;

// DO NOT DELETE YOUR PACKAGE LINE! Keep this exact line at the very top:
// package com.example.mysemesterproject;

// Keep your package line at the top! e.g., package com.example.mysemesterproject;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvTimer1, tvTimer2;
    private CardView cardPlayer1, cardPlayer2;
    private Button btnReset;

    private CountDownTimer timer1;
    private CountDownTimer timer2;

    private final long START_TIME_IN_MILLIS = 600000;
    private long timeLeft1InMillis = START_TIME_IN_MILLIS;
    private long timeLeft2InMillis = START_TIME_IN_MILLIS;

    // NEW: We added these to track if a clock is already ticking
    private boolean isTimer1Running = false;
    private boolean isTimer2Running = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTimer1 = findViewById(R.id.tvTimer1);
        tvTimer2 = findViewById(R.id.tvTimer2);
        cardPlayer1 = findViewById(R.id.cardPlayer1);
        cardPlayer2 = findViewById(R.id.cardPlayer2);
        btnReset = findViewById(R.id.btnReset);

        cardPlayer1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // NEW: If the opponent's timer is already running, do nothing!
                // This prevents multiple taps from creating ghost timers.
                if (isTimer2Running) {
                    return;
                }
                pauseTimer1();
                startTimer2();
            }
        });

        cardPlayer2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // NEW: If the opponent's timer is already running, do nothing!
                if (isTimer1Running) {
                    return;
                }
                pauseTimer2();
                startTimer1();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetTimers();
            }
        });
    }

    private void startTimer1() {
        timer1 = new CountDownTimer(timeLeft1InMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft1InMillis = millisUntilFinished;
                updateTimerText(tvTimer1, timeLeft1InMillis);
            }

            @Override
            public void onFinish() {
                tvTimer1.setText("00:00");
                isTimer1Running = false;
            }
        }.start();

        isTimer1Running = true; // Mark timer as active
    }

    private void pauseTimer1() {
        if (timer1 != null) {
            timer1.cancel();
        }
        isTimer1Running = false; // Mark timer as inactive
    }

    private void startTimer2() {
        timer2 = new CountDownTimer(timeLeft2InMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft2InMillis = millisUntilFinished;
                updateTimerText(tvTimer2, timeLeft2InMillis);
            }

            @Override
            public void onFinish() {
                tvTimer2.setText("00:00");
                isTimer2Running = false;
            }
        }.start();

        isTimer2Running = true; // Mark timer as active
    }

    private void pauseTimer2() {
        if (timer2 != null) {
            timer2.cancel();
        }
        isTimer2Running = false; // Mark timer as inactive
    }

    private void updateTimerText(TextView tv, long timeInMillis) {
        int minutes = (int) (timeInMillis / 1000) / 60;
        int seconds = (int) (timeInMillis / 1000) % 60;

        String timeLeftFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);
        tv.setText(timeLeftFormatted);
    }

    private void resetTimers() {
        pauseTimer1();
        pauseTimer2();
        timeLeft1InMillis = START_TIME_IN_MILLIS;
        timeLeft2InMillis = START_TIME_IN_MILLIS;
        updateTimerText(tvTimer1, timeLeft1InMillis);
        updateTimerText(tvTimer2, timeLeft2InMillis);
    }
}