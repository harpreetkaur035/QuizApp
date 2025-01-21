package com.example.quizapplication;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.quizapplication.databinding.ActivityMainBinding;

import android.view.Menu;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void C(View view) {
        Intent intent = new Intent(MainActivity.this, QuestionActivity.class);
        startActivity(intent);

    }


    public void Cplus(View view) {
        Intent intent = new Intent(MainActivity.this, QuestionActivity2.class);
        startActivity(intent);

    }

    public void Python(View view) {
        Intent intent = new Intent(MainActivity.this, QuestionActivity3.class);
        startActivity(intent);
    }

    public void Html(View view) {
        Intent intent = new Intent(MainActivity.this, QuestionActivity4.class);
        startActivity(intent);
    }

    public void Kotlin(View view) {
        Intent intent = new Intent(MainActivity.this, QuestionActivity5.class);
        startActivity(intent);
    }

    public void CSharp(View view) {
        Intent intent = new Intent(MainActivity.this, QuestionActivity6.class);
        startActivity(intent);
    }
}

