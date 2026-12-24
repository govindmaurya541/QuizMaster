
package com.example.quizmaster;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class QuizActivity extends AppCompatActivity {

    TextView tvQuestionCount, tvScore, tvQuestion, tvFeedback;
    ProgressBar progressQuiz;
    RadioGroup radioGroup;
    RadioButton option1, option2, option3, option4;
    Button btnNext;

    ArrayList<Question> questions;

    int currentQuestion = 0;
    int score = 0;
    boolean answered = false;

    RadioButton[] optionButtons;

    static class Question {
        String question;
        String[] options;
        int correctAnswer;

        Question(String question, String[] options, int correctAnswer) {
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        initializeViews();
        loadQuestions();
        Collections.shuffle(questions);
        showQuestion();
    }

    private void initializeViews() {

        tvQuestionCount = findViewById(R.id.tvQuestionCount);
        tvScore = findViewById(R.id.tvScore);
        tvQuestion = findViewById(R.id.tvQuestion);
        tvFeedback = findViewById(R.id.tvFeedback);

        progressQuiz = findViewById(R.id.progressQuiz);
        radioGroup = findViewById(R.id.radioGroup);

        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);

        btnNext = findViewById(R.id.btnNext);

        optionButtons = new RadioButton[]{
                option1, option2, option3, option4
        };

        btnNext.setOnClickListener(v -> nextQuestion());
    }

    private void loadQuestions() {

        questions = new ArrayList<>();

        questions.add(new Question(
                "What is the capital of India?",
                new String[]{"Mumbai", "New Delhi", "Kolkata", "Chennai"}, 1));

        questions.add(new Question(
                "Which planet is known as the Red Planet?",
                new String[]{"Earth", "Venus", "Mars", "Jupiter"}, 2));

        questions.add(new Question(
                "Who is known as the Father of the Nation in India?",
                new String[]{"Jawaharlal Nehru", "Mahatma Gandhi", "Sardar Patel", "B. R. Ambedkar"}, 1));

        questions.add(new Question(
                "What is the national animal of India?",
                new String[]{"Lion", "Elephant", "Bengal Tiger", "Leopard"}, 2));

        questions.add(new Question(
                "Which is the largest ocean in the world?",
                new String[]{"Indian Ocean", "Atlantic Ocean", "Arctic Ocean", "Pacific Ocean"}, 3));

        questions.add(new Question(
                "Who invented the telephone?",
                new String[]{"Thomas Edison", "Alexander Graham Bell", "Newton", "Einstein"}, 1));

        questions.add(new Question(
                "What is the currency of Japan?",
                new String[]{"Yuan", "Won", "Yen", "Dollar"}, 2));

        questions.add(new Question(
                "How many continents are there in the world?",
                new String[]{"Five", "Six", "Seven", "Eight"}, 2));

        questions.add(new Question(
                "Which gas do plants absorb from the atmosphere?",
                new String[]{"Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"}, 2));

        questions.add(new Question(
                "Which is the highest mountain in the world?",
                new String[]{"K2", "Mount Everest", "Kangchenjunga", "Makalu"}, 1));
    }

    private void showQuestion() {

        answered = false;

        Question q = questions.get(currentQuestion);

        tvQuestionCount.setText(
                "Question " + (currentQuestion + 1) + " of " + questions.size()
        );

        tvScore.setText("Score: " + score);

        progressQuiz.setProgress(currentQuestion + 1);

        tvQuestion.setText(q.question);

        radioGroup.clearCheck();

        tvFeedback.setText("");
        tvFeedback.setVisibility(TextView.GONE);

        for (int i = 0; i < 4; i++) {

            optionButtons[i].setText(q.options[i]);
            optionButtons[i].setEnabled(true);
            optionButtons[i].setTextColor(Color.WHITE);

            optionButtons[i].setBackgroundResource(R.drawable.bg_option);

            optionButtons[i].setOnClickListener(v -> checkAnswer(
                    optionButtons[0] == v ? 0 :
                            optionButtons[1] == v ? 1 :
                            optionButtons[2] == v ? 2 : 3
            ));
        }

        btnNext.setText(
                currentQuestion == questions.size() - 1
                        ? "View Result  →"
                        : "Next Question  →"
        );
    }

    private void checkAnswer(int selectedAnswer) {

        if (answered) return;

        answered = true;

        Question q = questions.get(currentQuestion);

        int correctAnswer = q.correctAnswer;

        if (selectedAnswer == correctAnswer) {

            score++;

            tvFeedback.setText("✓ Correct Answer! Well done.");

            tvFeedback.setTextColor(Color.rgb(74, 222, 128));

        } else {

            tvFeedback.setText(
                    "✗ Incorrect! Correct answer: " +
                            q.options[correctAnswer]
            );

            tvFeedback.setTextColor(Color.rgb(248, 113, 113));
        }

        // Show correct option in green
        setOptionColor(correctAnswer, "#166534");

        // Show selected wrong option in red
        if (selectedAnswer != correctAnswer) {
            setOptionColor(selectedAnswer, "#991B1B");
        }

        // Lock all options after answering
        for (RadioButton button : optionButtons) {
            button.setEnabled(false);
        }

        radioGroup.check(optionButtons[selectedAnswer].getId());

        tvScore.setText("Score: " + score);

        tvFeedback.setVisibility(TextView.VISIBLE);
    }

    private void setOptionColor(int index, String color) {

        GradientDrawable drawable = new GradientDrawable();

        drawable.setColor(Color.parseColor(color));
        drawable.setCornerRadius(14 * getResources().getDisplayMetrics().density);
        drawable.setStroke(
                (int) (1 * getResources().getDisplayMetrics().density),
                Color.parseColor("#64748B")
        );

        optionButtons[index].setBackground(drawable);
    }

    private void nextQuestion() {

        if (!answered) {

            Toast.makeText(
                    this,
                    "Please select an answer first!",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        currentQuestion++;

        if (currentQuestion < questions.size()) {

            showQuestion();

        } else {

            Intent intent = new Intent(
                    QuizActivity.this,
                    ResultActivity.class
            );

            intent.putExtra("SCORE", score);
            intent.putExtra("TOTAL", questions.size());

            startActivity(intent);
            finish();
        }
    }
}
