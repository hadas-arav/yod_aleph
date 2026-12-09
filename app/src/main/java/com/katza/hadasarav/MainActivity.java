
package com.katza.hadasarav;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    // משתנים של המשחק
    int secretNumber; // מספר רנדומלי של המחשב
    int attempts; // מספר ניסיונות
    boolean gameOver; // האם המשחק יסתיים

    // רכיבי המסך
    EditText etGuess; // תיבת הכנסת הניחוש
    Button btnCheckGuess; // כפתור בדיקת הניחוש
    Button btnNewGame; // כפתור התחלת משחק חדש
    TextView tvFeedback; // הודעת המחשב
    TextView tvAttempts; // מספר הנסיונות

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // חיבור הjava והxml

        // קישור בין רכיבי ה-XML ל-Java
        etGuess = findViewById(R.id.etGuess);
        btnCheckGuess = findViewById(R.id.btnCheckGuess);
        btnNewGame = findViewById(R.id.btnNewGame);
        tvFeedback = findViewById(R.id.tvFeedback);
        tvAttempts = findViewById(R.id.tvAttempts);

        // הגדרת האזנה ללחיצות על הכפתורים (בקובץ הזה)
        btnCheckGuess.setOnClickListener(this);
        btnNewGame.setOnClickListener(this);

        // התחלת משחק חדש
        newGame();
    }

    @Override
    public void onClick(View v) {

        // אם לחצו על כפתור בדיקת הניחוש
        if (v == btnCheckGuess) {

            // אם המשחק עדיין לא יסתיים
            if (!gameOver) {

                int guess = Integer.parseInt(etGuess.getText().toString()); // להפוך את המספר לטקסט

                attempts++; // הגדלת מספר הנסיונות

                etGuess.setText(""); // איפוס הטקסט שבתיבת הניחוש

                tvAttempts.setText("מספר ניסיונות: " + attempts); // הצגת מספר הניסיונות

                // אם המספר שהכניסו גדול מהמספר של המחשב
                if (guess > secretNumber) {
                    tvFeedback.setText("המספר גדול מדי, נסי מספר קטן יותר");
                }

                // אם המספר שהכניסו קטן מהמספר של המחשב
                else if (guess < secretNumber) {
                    tvFeedback.setText("המספר קטן מדי, נסי מספר גדול יותר");
                }

                // אם המספר שהכניסו שווה למספר של המחשב
                else {
                    tvFeedback.setText("כל הכבוד! גילית את המספר הנכון ב-"
                            + attempts + " ניסיונות!");

                    gameOver = true;
                    btnCheckGuess.setEnabled(false); // כפתור בדיקת הניחוש ר פעיל יותר
                }
            }
        }

        // אם לחצו על משחק חדש
        else if (v == btnNewGame) {
            newGame();
        }
    }

    // פעולה שמתחילה משחק חדש
    public void newGame() {

        secretNumber = (int)(Math.random() * 100) + 1; // בחירת מספר רנדומלי בטווח 1-10

        attempts = 0; // איפוס מספר ניסיונות
        gameOver = false; // איפוס כך שהמשחק לא נגמר

        etGuess.setText(""); // איפוס הטקסט שבתיבת הניחוש
        tvFeedback.setText("בהצלחה!"); // איתחול המשוב למשפט הראשוני
        tvAttempts.setText("מספר ניסיונות: 0"); // הצגת הניסיונות

        btnCheckGuess.setEnabled(true); // כפתור בדיקת הניחוש פעיל שוב
    }
}
