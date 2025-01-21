package com.example.quizapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class QuestionActivity6 extends AppCompatActivity {


    String questions[]={
            " Who is the father of C language?",
            " All keywords in C are in ____________",
            "Which of the following cannot be a variable name in C?",
            "What is short int in C programming?",
            "Which keyword is used to prevent any changes in the variable within a C program?"
    };

    String answer[]={
            "Dennis Ritchie",
            "LowerCase letters",
            " volatile",
            " Short is the qualifier and int is the basic data type",
            "const"
    };
    String opt[]={
            "Steve Jobs",  " James Gosling",  " Dennis Ritchie",  " Rasmus Lerdorf",
            "UpperCase letters",  "CamelCase letters",  "CamelCase letters",  " LowerCase letters",
            " volatile",  "true",  "friend",  "export",
            " The basic data type of C",  "Qualifier",  " Short is the qualifier and int is the basic data type",  "All of the mentioned",
            "immutable",  "mutable",  "const",  "volatile"

    };


    int flag=0;
    public static int marks=0, correct=0, wrong=0;




    TextView tv;
    Button submitbutton, quitbutton;
    RadioGroup radio_g;
    RadioButton rb1,rb2,rb3,rb4;
    private TextView questionnumber;






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_question6);


        final TextView score= (TextView) findViewById(R.id.textview4);
        TextView textview = (TextView) findViewById(R.id.DispName);
        Intent intent = getIntent();


        questionnumber = findViewById(R.id.DispName);
        submitbutton = (Button) findViewById(R.id.button3);
        quitbutton = (Button) findViewById(R.id.buttonquit);
        tv = (TextView) findViewById(R.id.tvque);



        radio_g=(RadioGroup) findViewById(R.id.answergrp);
        rb1=(RadioButton) findViewById(R.id.radiobutton);
        rb2=(RadioButton) findViewById(R.id.radiobutton2);
        rb3=(RadioButton) findViewById(R.id.radiobutton3);
        rb4=(RadioButton) findViewById(R.id.radiobutton4);


        tv.setText(questions[flag]);
        rb1.setText(opt[0]);
        rb2.setText(opt[1]);
        rb3.setText(opt[2]);
        rb4.setText(opt[3]);


        submitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (radio_g.getCheckedRadioButtonId()== -1){
                    Toast.makeText(QuestionActivity6.this, "Please select one choice ", Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton uans=(RadioButton) findViewById(radio_g.getCheckedRadioButtonId());
                String ansText= uans.getText().toString();


                if(ansText.equals(answer[flag]))
                {
                    correct++;
                    Toast.makeText(QuestionActivity6.this, "Correct", Toast.LENGTH_SHORT).show();

                }
                else{
                    wrong ++;
                    Toast.makeText(QuestionActivity6.this, "Wrong", Toast.LENGTH_SHORT).show();
                }

                flag++;
                if(score!=null)
                {
                    score.setText(""+correct);

                    if(flag<questions.length)
                    {
                        tv.setText(questions[flag]);
                        rb1.setText(opt[flag*4]);
                        rb2.setText(opt[flag*4+1]);
                        rb3.setText(opt[flag*4+2]);
                        rb4.setText(opt[flag*4+3]);
                        questionnumber.setText(flag+ "/"+questions.length+" Question");

                    }

                    else{
                        marks = correct;
                        Intent in = new Intent(QuestionActivity6.this, ResultActivity6.class);
                        startActivity(in);

                    }


                    radio_g.clearCheck();

                }
            }
        });


        quitbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1= new Intent(getApplicationContext(), ResultActivity6.class);
                startActivity(intent1);

            }
        });


    }
}