
package com.example.quizmaster;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvFinalScore, tvPercentage;
    TextView tvCorrect, tvIncorrect, tvResultTitle;

    Button btnRestart, btnHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvFinalScore = findViewById(R.id.tvFinalScore);
        tvPercentage = findViewById(R.id.tvPercentage);
        tvCorrect = findViewById(R.id.tvCorrect);
        tvIncorrect = findViewById(R.id.tvIncorrect);
        tvResultTitle = findViewById(R.id.tvResultTitle);

        btnRestart = findViewById(R.id.btnRestart);
        btnHome = findViewById(R.id.btnHome);

        int score = getIntent().getIntExtra("SCORE", 0);
        int total = getIntent().getIntExtra("TOTAL", 10);

        int incorrect = total - score;

        int percentage = total > 0
                ? (score * 100) / total
                : 0;

        tvFinalScore.setText(score + " / " + total);
        tvPercentage.setText(percentage + "% Accuracy");

        tvCorrect.setText(String.valueOf(score));
        tvIncorrect.setText(String.valueOf(incorrect));

        if (percentage >= 80) {
            tvResultTitle.setText("Excellent Work!");
        } else if (percentage >= 50) {
            tvResultTitle.setText("Good Job!");
        } else {
            tvResultTitle.setText("Keep Practicing!");
        }

        btnRestart.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ResultActivity.this,
                    QuizActivity.class
            );

            startActivity(intent);
            finish();
        });

        btnHome.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ResultActivity.this,
                    MainActivity.class
            );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
            finish();
        });
    }
}
