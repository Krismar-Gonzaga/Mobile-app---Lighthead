package com.example.Lighthead;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    Button change, start, stop;
    RelativeLayout bgbackground;
    TextView textColor;

    private Handler handler;
    private Runnable runnable;
    private boolean isAuto = false;
    private static int interval = 1000;

    private static int currentColor = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bgbackground = ((RelativeLayout) findViewById(R.id.activtiy_main));
        bgbackground.setBackgroundColor(currentColor);
        textColor = findViewById(R.id.textColor);
        start = findViewById(R.id.start);
        stop = findViewById(R.id.stop);
        changeColorMethod();
        startAutochangeColor();
        stopAutochangeColor();

    }

    public void changeColorMethod(){

        change = (Button) findViewById(R.id.change);
        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isAuto){
                    stop();
                }
                int color = getCurrentColor();
                if (color == Color.WHITE){
                    bgbackground.setBackgroundColor(Color.RED);
                    textColor.setText("Red");
                }
                else if (color == Color.RED){
                    bgbackground.setBackgroundColor(Color.BLUE);
                    textColor.setText("Blue");
                }else{
                    bgbackground.setBackgroundColor(Color.WHITE);
                    textColor.setText("White");
                }

            }
        });
    }

    public void startAutochangeColor(){

        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                start.setClickable(false);
                isAuto = true;
                setupAutochangeColor();


            }
        });


    }

    public void setupAutochangeColor(){
        handler = new Handler(Looper.myLooper());

        runnable = new Runnable() {
            @Override
            public void run() {
                int color = getCurrentColor();
                if (color == Color.WHITE){
                    bgbackground.setBackgroundColor(Color.RED);
                    textColor.setText("Red");
                }
                else if (color == Color.RED){
                    bgbackground.setBackgroundColor(Color.BLUE);
                    textColor.setText("Blue");
                }else{
                    bgbackground.setBackgroundColor(Color.WHITE);
                    textColor.setText("White");
                }
                handler.postDelayed(this, interval);
            }
        };
        handler.postDelayed(runnable,interval);
    }
    public void stop(){
        if (handler != null || runnable != null){
            handler.removeCallbacks(runnable);
            start.setClickable(true);
            isAuto = false;
        }
    }

    public void stopAutochangeColor(){
        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stop();
            }
        });

    }
    public int getCurrentColor(){
        int color = ((ColorDrawable)bgbackground.getBackground()).getColor();
        return color;
    }
}