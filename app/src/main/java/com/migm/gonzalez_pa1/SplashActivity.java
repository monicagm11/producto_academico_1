package com.migm.gonzalez_pa1;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;

import com.migm.gonzalez_pa1.databinding.ActivitySplashBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class SplashActivity extends AppCompatActivity {

    private ActivitySplashBinding binding;

    AppCompatTextView firstLetter,secondLetter, thirdLetter;

    AppCompatImageView mainIcon;

    ArrayList<AppCompatTextView> letterList;

    Animation moveUpAnimation, moveDownAnimation, rotateAnimation;

    int index = 0;
    int maxIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        firstLetter = binding.firstLetter;
        secondLetter = binding.secondLetter;
        thirdLetter = binding.thirdLetter;
        mainIcon = binding.mainIcon;

        letterList = new ArrayList<>(List.of(firstLetter,
                secondLetter,
                thirdLetter
        ));

        maxIndex = letterList.size();

        rotateAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        mainIcon.startAnimation(rotateAnimation);

        moveUpAnimation = AnimationUtils.loadAnimation(this, R.anim.move_up);

        moveUpAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                letterList.get(index).startAnimation(moveDownAnimation);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

        moveDownAnimation = AnimationUtils.loadAnimation(this, R.anim.move_down);

        moveDownAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
                index++;
                if (index < maxIndex) {
                    letterList.get(index).startAnimation(moveUpAnimation);
                }
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

        letterList.get(index).startAnimation(moveUpAnimation);

        new Timer().schedule(
                new TimerTask(){
                    @Override
                    public void run(){
                        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                        startActivity(intent);
                    }
                }, 3000);

    }


}