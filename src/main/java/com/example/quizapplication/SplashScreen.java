package com.example.quizapplication;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.quizapplication.databinding.ActivitySplashScreenBinding;

public class SplashScreen extends AppCompatActivity {

    Animation top_anim,bottom_anim;

    ImageView image;
    TextView logo,slogan;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        image = findViewById(R.id.imageview);
        logo = findViewById(R.id.textView);
        slogan = findViewById(R.id.textview);


        top_anim = AnimationUtils.loadAnimation(  this,R.anim.top_animation);
        bottom_anim = AnimationUtils.loadAnimation(this,R.anim.bottom_animation);



        image.setAnimation(top_anim);
        logo.setAnimation(bottom_anim);
        slogan.setAnimation(bottom_anim);


        new Handler().postDelayed(new Runnable(){

            @Override
            public void run() {


                Intent intent = new Intent(SplashScreen.this,Register.class);
                startActivity(intent);
                finish();
            }
        }, 3000);





    }
}