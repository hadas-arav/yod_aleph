package com.katza.hadasarav;

import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button btnPlus1, btnMinus1, btnPlus10, btnMinus10;
    Button btnCheckGuess, btnNewGame;

    TextView tvNumber, tvFeedback, tvAttempts;
    ImageView ivTrophy;

    int secretNumber;
    int attempts;
    boolean gameOver;

    int defaultFeedbackColor = Color.parseColor("#D85B83");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // קישור בין המשתנים לרכיבים שב-XML
        tvNumber = findViewById(R.id.tvNumber);
        tvFeedback = findViewById(R.id.tvFeedback);
        tvAttempts = findViewById(R.id.tvAttempts);

        btnPlus1 = findViewById(R.id.btnPlus1);
        btnMinus1 = findViewById(R.id.btnMinus1);
        btnPlus10 = findViewById(R.id.btnPlus10);
        btnMinus10 = findViewById(R.id.btnMinus10);

        btnCheckGuess = findViewById(R.id.btnCheckGuess);
        btnNewGame = findViewById(R.id.btnNewGame);

        ivTrophy = findViewById(R.id.ivTrophy);

        // הגדרת מאזינים לכפתורים
        btnPlus1.setOnClickListener(this);
        btnMinus1.setOnClickListener(this);
        btnPlus10.setOnClickListener(this);
        btnMinus10.setOnClickListener(this);
        btnCheckGuess.setOnClickListener(this);
        btnNewGame.setOnClickListener(this);

        newGame();
    }

    @Override
    public void onClick(View v) {

        if (v == btnPlus1 && !gameOver) {
            int number = Integer.parseInt(tvNumber.getText().toString());
            number = number + 1;

            if (number > 100) {
                number = 100;
            }

            tvNumber.setText(String.valueOf(number));
        }

        else if (v == btnMinus1 && !gameOver) {
            int number = Integer.parseInt(tvNumber.getText().toString());
            number = number - 1;

            if (number < 1) {
                number = 1;
            }

            tvNumber.setText(String.valueOf(number));
        }

        else if (v == btnPlus10 && !gameOver) {
            int number = Integer.parseInt(tvNumber.getText().toString());
            number = number + 10;

            if (number > 100) {
                number = 100;
            }

            tvNumber.setText(String.valueOf(number));
        }

        else if (v == btnMinus10 && !gameOver) {
            int number = Integer.parseInt(tvNumber.getText().toString());
            number = number - 10;

            if (number < 1) {
                number = 1;
            }

            tvNumber.setText(String.valueOf(number));
        }

        else if (v == btnCheckGuess && !gameOver) {

            int guess = Integer.parseInt(tvNumber.getText().toString());

            attempts++;

            tvAttempts.setText("מספר ניסיונות: " + attempts);

            if (guess == secretNumber) {

                tvFeedback.setText(
                        "כל הכבוד! גילית את המספר הנכון ב-" +
                                attempts + " ניסיונות! 🏆"
                );

                tvFeedback.setTextColor(Color.GREEN);

                ivTrophy.setVisibility(View.VISIBLE);

                gameOver = true;

                disableGameButtons();

            } else {

                int distance = Math.abs(guess - secretNumber);

                String hotCold;

                if (distance <= 5) {
                    hotCold = "🔥 רותח";
                }
                else if (distance <= 10) {
                    hotCold = "☀️ חם";
                }
                else if (distance <= 20) {
                    hotCold = "💧 קר";
                }
                else {
                    hotCold = "❄️ קפוא";
                }

                if (guess > secretNumber) {
                    tvFeedback.setText(
                            "המספר גדול מדי, נסי מספר קטן יותר! " + hotCold
                    );
                } else {
                    tvFeedback.setText(
                            "המספר קטן מדי, נסי מספר גדול יותר! " + hotCold
                    );
                }

                tvFeedback.setTextColor(Color.RED);

                if (attempts == 10) {

                    tvFeedback.setText(
                            "הפסדת! המספר שהוגרל היה " + secretNumber
                    );

                    gameOver = true;

                    disableGameButtons();
                }
            }
        }

        else if (v == btnNewGame) {
            newGame();
        }
    }

    // השבתת הכפתורים בסיום המשחק
    public void disableGameButtons() {

        btnPlus1.setEnabled(false);
        btnMinus1.setEnabled(false);
        btnPlus10.setEnabled(false);
        btnMinus10.setEnabled(false);
        btnCheckGuess.setEnabled(false);
    }

    // התחלת משחק חדש
    public void newGame() {

        secretNumber = (int)(Math.random() * 100) + 1;

        attempts = 0;
        gameOver = false;

        tvNumber.setText("50");

        tvFeedback.setText("האם תצליחי לנחש?");
        tvFeedback.setTextColor(defaultFeedbackColor);

        tvAttempts.setText("מספר ניסיונות: 0");

        ivTrophy.setVisibility(View.GONE);

        btnPlus1.setEnabled(true);
        btnMinus1.setEnabled(true);
        btnPlus10.setEnabled(true);
        btnMinus10.setEnabled(true);
        btnCheckGuess.setEnabled(true);
    }
}