package com.example.quizapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.quizapplication.DBHandler;
import com.example.quizapplication.R;




public class ResultActivity extends AppCompatActivity {

    TextView tv, tv2, tv3;
    Button btnRestart;
    TextView resultText;

    public DBHandler dbHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_result);

        tv = (TextView) findViewById(R.id.tvres);
        tv2 = (TextView) findViewById(R.id.tvres2);
        tv3 = (TextView) findViewById(R.id.tvres3);

        btnRestart = (Button) findViewById(R.id.btnRestart);

        resultText=findViewById(R.id.resulttext);


        StringBuffer sb = new StringBuffer();
        sb.append("Correct answer :" +QuestionActivity.correct +"\n");

        StringBuffer sb2 = new StringBuffer();
        sb2.append("Incorrect answer :" +QuestionActivity.wrong+"\n");

        StringBuffer sb3 = new StringBuffer();
        sb3.append("Final Grades :" +QuestionActivity.correct+"\n");

        StringBuffer sb4 = new StringBuffer();
        sb4.append(QuestionActivity.correct+ "/"+ "5");

        tv.setText(sb);
        tv2.setText(sb2);
        tv3.setText(sb3);
        resultText.setText(sb4);

        QuestionActivity.correct=0;
        QuestionActivity.wrong=0;

        dbHandler = new DBHandler(ResultActivity.this);





        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              //  String courseScore = courseScoreEdt.getText().toString();
                Intent intent = new Intent(ResultActivity.this, MainActivity.class);
                startActivity(intent);
            }



        });










    }
}