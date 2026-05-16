package kr.ac.kopo.pomodorotimers;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;


public class ResultActivity extends AppCompatActivity {
    TextView tvResultSubject, tvResultTime, tvResultPomodoro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResultSubject = findViewById(R.id.tvResultSubject);
        tvResultTime = findViewById(R.id.tvResultTime);
        tvResultPomodoro = findViewById(R.id.tvResultPomodoro);

        Intent intent = getIntent();
        String subject = intent.getStringExtra("subject");
        String time = intent.getStringExtra("time");
        int pomodoro = intent.getIntExtra("pomodoro", 0);

        tvResultSubject.setText(subject);
        tvResultTime.setText(time);
        tvResultPomodoro.setText("뽀모도로 " + pomodoro + "회 완료");

        Button btnResultDone = findViewById(R.id.btnResultDone);
        btnResultDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
