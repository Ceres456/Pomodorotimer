package kr.ac.kopo.pomodorotimers;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.materialswitch.MaterialSwitch;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    Chronometer chronometer;
    LinearLayout layoutNormalButtons, layoutBreakButtons, cardFocusMode, cardSessionTime;
    FrameLayout timerCircle;
    TextView tvTimerMode, tvTimer, tvRound, tvSessionTime;
    Button btnStart, btnReset, btnBreak, btnResume, btnResetBreak, btnEndSession;
    Button btnMath, btnEnglish, btnMajor;
    Button selectedSubjectBtn;

    String selectedSubject = "수학";
    int pomodoroCount = 0;
    int roundCount = 1;
    boolean isRunning = false;
    boolean isBreakMode = false;
    boolean isDarkMode = false;
    boolean sessionStarted = false;

    long focusSegmentBase = 0;
    long focusPausedSeconds = 0;

    long sessionSegmentBase = 0;
    long sessionAccumSeconds = 0;
    String sessionTimeStr = "00:00";

    final long FOCUS_SECONDS = 25 * 60;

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

        layoutNormalButtons = findViewById(R.id.layoutNormalButtons);
        layoutBreakButtons = findViewById(R.id.layoutBreakButtons);
        cardFocusMode = findViewById(R.id.cardFocusMode);
        cardSessionTime = findViewById(R.id.cardSessionTime);
        timerCircle = findViewById(R.id.timerCircle);
        tvTimerMode = findViewById(R.id.tvTimerMode);
        tvTimer = findViewById(R.id.tvTimer);
        tvRound = findViewById(R.id.tvRound);
        tvSessionTime = findViewById(R.id.tvSessionTime);
        btnStart = findViewById(R.id.btnStart);
        btnReset = findViewById(R.id.btnReset);
        btnBreak = findViewById(R.id.btnBreak);
        btnResume = findViewById(R.id.btnResume);
        btnResetBreak = findViewById(R.id.btnResetBreak);
        btnEndSession = findViewById(R.id.btnEndSession);
        btnMath = findViewById(R.id.btnMath);
        btnEnglish = findViewById(R.id.btnEnglish);
        btnMajor = findViewById(R.id.btnMajor);

        chronometer = new Chronometer(this);
        LinearLayout.LayoutParams chronometerParams = new LinearLayout.LayoutParams(0, 0);
        ((LinearLayout) findViewById(R.id.main)).addView(chronometer, chronometerParams);

        selectedSubjectBtn = btnMath;
        selectedSubjectBtn.setBackgroundColor(Color.parseColor("#5C5CE0"));
        selectedSubjectBtn.setTextColor(Color.parseColor("#FFFFFF"));
        btnEnglish.setBackgroundColor(Color.parseColor("#FFFFFF"));
        btnEnglish.setTextColor(Color.parseColor("#212121"));
        btnMajor.setBackgroundColor(Color.parseColor("#FFFFFF"));
        btnMajor.setTextColor(Color.parseColor("#212121"));

        btnMath.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedSubjectBtn.setBackgroundColor(Color.parseColor("#FFFFFF"));
                selectedSubjectBtn.setTextColor(Color.parseColor("#212121"));
                selectedSubject = "수학";
                selectedSubjectBtn = btnMath;
                selectedSubjectBtn.setBackgroundColor(Color.parseColor("#5C5CE0"));
                selectedSubjectBtn.setTextColor(Color.parseColor("#FFFFFF"));
            }
        });

        btnEnglish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedSubjectBtn.setBackgroundColor(Color.parseColor("#FFFFFF"));
                selectedSubjectBtn.setTextColor(Color.parseColor("#212121"));
                selectedSubject = "영어";
                selectedSubjectBtn = btnEnglish;
                selectedSubjectBtn.setBackgroundColor(Color.parseColor("#5C5CE0"));
                selectedSubjectBtn.setTextColor(Color.parseColor("#FFFFFF"));
            }
        });

        btnMajor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedSubjectBtn.setBackgroundColor(Color.parseColor("#FFFFFF"));
                selectedSubjectBtn.setTextColor(Color.parseColor("#212121"));
                selectedSubject = "전공";
                selectedSubjectBtn = btnMajor;
                selectedSubjectBtn.setBackgroundColor(Color.parseColor("#5C5CE0"));
                selectedSubjectBtn.setTextColor(Color.parseColor("#FFFFFF"));
            }
        });

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isRunning) {
                    focusSegmentBase = SystemClock.elapsedRealtime();
                    chronometer.setBase(SystemClock.elapsedRealtime());
                    chronometer.start();
                    isRunning = true;
                    btnStart.setText("일시정지");

                    if (!sessionStarted) {
                        sessionStarted = true;
                        sessionSegmentBase = SystemClock.elapsedRealtime();
                    } else {
                        sessionSegmentBase = SystemClock.elapsedRealtime();
                    }
                } else {
                    long focusElapsed = (SystemClock.elapsedRealtime() - focusSegmentBase) / 1000;
                    focusPausedSeconds += focusElapsed;

                    long sessionElapsed = (SystemClock.elapsedRealtime() - sessionSegmentBase) / 1000;
                    sessionAccumSeconds += sessionElapsed;

                    chronometer.stop();
                    isRunning = false;
                    btnStart.setText("시작");
                }
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chronometer.stop();
                isRunning = false;
                isBreakMode = false;
                sessionStarted = false;
                pomodoroCount = 0;
                roundCount = 1;
                focusPausedSeconds = 0;
                sessionAccumSeconds = 0;
                sessionTimeStr = "00:00";
                btnStart.setText("시작");
                tvTimer.setText("25:00");
                tvTimerMode.setText("focus");
                tvRound.setText("1회차");
                tvSessionTime.setText("00:00");
                layoutNormalButtons.setVisibility(View.VISIBLE);
                layoutBreakButtons.setVisibility(View.GONE);
                timerCircle.getBackground().setTint(Color.parseColor("#5C5CE0"));
                tvTimer.setTextColor(Color.parseColor("#5C5CE0"));
                btnStart.setBackgroundColor(Color.parseColor("#5C5CE0"));
            }
        });

        btnBreak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isRunning) {
                    long focusElapsed = (SystemClock.elapsedRealtime() - focusSegmentBase) / 1000;
                    focusPausedSeconds += focusElapsed;
                    long sessionElapsed = (SystemClock.elapsedRealtime() - sessionSegmentBase) / 1000;
                    sessionAccumSeconds += sessionElapsed;
                    chronometer.stop();
                    isRunning = false;
                }
                isBreakMode = true;
                btnStart.setText("시작");
                tvTimerMode.setText("휴식 시간");
                tvTimer.setText("25:00");
                layoutNormalButtons.setVisibility(View.GONE);
                layoutBreakButtons.setVisibility(View.VISIBLE);
                timerCircle.getBackground().setTint(Color.parseColor("#3DBE8A"));
                tvTimer.setTextColor(Color.parseColor("#3DBE8A"));
                btnStart.setBackgroundColor(Color.parseColor("#3DBE8A"));
            }
        });

        btnResume.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isBreakMode = false;
                tvTimerMode.setText("focus");
                layoutNormalButtons.setVisibility(View.VISIBLE);
                layoutBreakButtons.setVisibility(View.GONE);
                timerCircle.getBackground().setTint(Color.parseColor("#5C5CE0"));
                tvTimer.setTextColor(Color.parseColor("#5C5CE0"));
                btnStart.setText("시작");
                btnStart.setBackgroundColor(Color.parseColor("#5C5CE0"));
                focusSegmentBase = SystemClock.elapsedRealtime();
                sessionSegmentBase = SystemClock.elapsedRealtime();
                chronometer.setBase(SystemClock.elapsedRealtime());
                chronometer.start();
                isRunning = true;
                btnStart.setText("일시정지");
                if (!sessionStarted) sessionStarted = true;
            }
        });

        btnResetBreak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chronometer.stop();
                isRunning = false;
                isBreakMode = false;
                sessionStarted = false;
                pomodoroCount = 0;
                roundCount = 1;
                focusPausedSeconds = 0;
                sessionAccumSeconds = 0;
                sessionTimeStr = "00:00";
                btnStart.setText("시작");
                tvTimer.setText("25:00");
                tvTimerMode.setText("focus");
                tvRound.setText("1회차");
                tvSessionTime.setText("00:00");
                layoutNormalButtons.setVisibility(View.VISIBLE);
                layoutBreakButtons.setVisibility(View.GONE);
                timerCircle.getBackground().setTint(Color.parseColor("#5C5CE0"));
                tvTimer.setTextColor(Color.parseColor("#5C5CE0"));
                btnStart.setBackgroundColor(Color.parseColor("#5C5CE0"));
            }
        });

        MaterialSwitch switchFocusMode = findViewById(R.id.switchFocusMode);
        switchFocusMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                isDarkMode = true;
                findViewById(R.id.main).setBackgroundColor(Color.parseColor("#1A1A2E"));
                cardFocusMode.setBackgroundColor(Color.parseColor("#25253D"));
                cardSessionTime.setBackgroundColor(Color.parseColor("#25253D"));
                Toast.makeText(getApplicationContext(), "집중 모드 활성화", Toast.LENGTH_SHORT).show();
            } else {
                isDarkMode = false;
                findViewById(R.id.main).setBackgroundColor(Color.parseColor("#FFFFFF"));
                cardFocusMode.setBackgroundColor(Color.parseColor("#F0F0F0"));
                cardSessionTime.setBackgroundColor(Color.parseColor("#F0F0F0"));
                Toast.makeText(getApplicationContext(), "집중 모드 해제", Toast.LENGTH_SHORT).show();
            }
        });

        btnEndSession.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chronometer.stop();
                isRunning = false;
                if (sessionStarted) {
                    long sessionElapsed = (SystemClock.elapsedRealtime() - sessionSegmentBase) / 1000;
                    sessionAccumSeconds += sessionElapsed;
                    sessionTimeStr = formatSessionTime(sessionAccumSeconds);
                }
                Intent intent = new Intent(getApplicationContext(), ResultActivity.class);
                intent.putExtra("subject", selectedSubject);
                intent.putExtra("time", sessionTimeStr);
                intent.putExtra("pomodoro", pomodoroCount);
                startActivity(intent);
            }
        });

        chronometer.setOnChronometerTickListener(new Chronometer.OnChronometerTickListener() {
            @Override
            public void onChronometerTick(Chronometer cmt) {
                if (!isBreakMode) {
                    long elapsed = focusPausedSeconds + (SystemClock.elapsedRealtime() - focusSegmentBase) / 1000;
                    long remaining = FOCUS_SECONDS - elapsed;

                    if (remaining <= 0) {
                        pomodoroCount++;
                        roundCount++;
                        focusPausedSeconds = 0;
                        focusSegmentBase = SystemClock.elapsedRealtime();
                        tvRound.setText(roundCount + "회차");
                        tvTimer.setText("25:00");
                        Toast.makeText(getApplicationContext(), "뽀모도로 완료!", Toast.LENGTH_SHORT).show();
                    } else {
                        int min = (int)(remaining / 60);
                        int sec = (int)(remaining % 60);
                        tvTimer.setText((min < 10 ? "0" : "") + min + ":" + (sec < 10 ? "0" : "") + sec);
                    }
                }

                if (!isBreakMode && sessionStarted) {
                    long total = sessionAccumSeconds + (SystemClock.elapsedRealtime() - sessionSegmentBase) / 1000;
                    sessionTimeStr = formatSessionTime(total);
                    tvSessionTime.setText(sessionTimeStr);
                }
            }
        });
    }

    private String formatSessionTime(long totalSeconds) {
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        if (hours > 0) {
            return hours + ":" + (minutes < 10 ? "0" : "") + minutes + ":" + (seconds < 10 ? "0" : "") + seconds;
        } else {
            return (minutes < 10 ? "0" : "") + minutes + ":" + (seconds < 10 ? "0" : "") + seconds;
        }
    }
}
