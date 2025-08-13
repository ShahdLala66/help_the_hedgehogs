package com.sandipbhattacharya.sonicgamesh;

import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

import java.util.Timer;
import java.util.TimerTask;

public class test extends AppCompatActivity {
    //elemente die nachher auf tauchen werden
    private ImageView sonic, eggman;

    //position von charaktere sonic

    private float sonicX, sonicY;
    private float enemy2X, enemy2Y;
    private int frameHeight;
    private int frameSize;
    private int screenHeight, screenWidth;
    float percent;
    private int sonicSize;
    // Score
    public int scoreInt;
    public int ringScoreInt;


    private float ringX, ringY;
    private float eggmanY, eggmanX;



    //Timer inst und dec

    private Timer timer = new Timer();
    private Handler mHandler = new Handler();
    private Handler Handler = new Handler();

    private boolean isTouch = false;

    public void startRepeating(View v) {
        //mHandler.postDelayed(mToastRunnable, 5000);
        mToastRunnable.run();
    }
    public void startRepeating2(View v) {
        //mHandler.postDelayed(mToastRunnable, 5000);
        mToastRunnable2.run();
    }

    public void stopRepeating(View v) {
        mHandler.removeCallbacks(mToastRunnable);
        mHandler.removeCallbacks(mToastRunnable2);
    }

    private Runnable mToastRunnable = new Runnable() {
        @Override
        public void run() {
            sonicX +=5;
            sonic.setX(sonicX);
            mHandler.postDelayed(this, 50);
        }
    };

    private Runnable mToastRunnable2 = new Runnable() {
        @Override
        public void run() {
            sonicX -=5;
            sonic.setX(sonicX);
            mHandler.postDelayed(this, 50);
        }
    };




        @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test);

        eggman = findViewById(R.id.blue);
        sonic = findViewById(R.id.sonic);
        sonic.setY(50.0f);

        ImageView img_animation = (ImageView) findViewById(R.id.cloud1);
        TranslateAnimation animation = new TranslateAnimation(820.0f, -820.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation.setDuration(14000);  // animation dauer
        animation.setRepeatCount(65);  // animation wiederholungen anzahl
        animation.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation.setFillAfter(true);

        ImageView img_animation2 = (ImageView) findViewById(R.id.cloud2);
        TranslateAnimation animation2 = new TranslateAnimation(2200.0f, -2200.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation2.setDuration(19000);  //// animation dauer
        animation2.setRepeatCount(50);  // animation wiederholungen anzahl
        animation2.setRepeatMode(1);   // wiederholung von  animation (left to right, right to left )
        animation2.setFillAfter(true);

        ImageView img_animation3 = (ImageView) findViewById(R.id.cloud3);
        TranslateAnimation animation3 = new TranslateAnimation(5000.0f, -5000.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation3.setDuration(150000);  // animation dauer
        animation3.setRepeatCount(100);  // animation wiederholungen anzahl
        animation3.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation3.setFillAfter(true);


        ImageView img_animation4 = (ImageView) findViewById(R.id.cloud4);
        TranslateAnimation animation4 = new TranslateAnimation(5000.0f, -5000.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation4.setDuration(130000);  // animation dauer
        animation4.setRepeatCount(65);  // animation wiederholungen anzahl
        animation4.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation4.setFillAfter(true);


        //sternen einzeln zeichnen, weil es so nicht gut
        // aussieht, btw ich sollte es anderes zeichnen

        img_animation.startAnimation(animation);  // start animation
        img_animation2.startAnimation(animation2);
        img_animation3.startAnimation(animation3);
        img_animation4.startAnimation(animation4);


            Button jump = findViewById(R.id.jump);
            jump.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    switch(event.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            jump();
                            break;
                        case MotionEvent.ACTION_UP:
                            land1();
                            break;

                        case MotionEvent.ACTION_CANCEL:
                    }
                    return false;
                }
            });


    }
    public void jump(){
        sonic.setY(50);
        sonicY = sonicY + 10;
        sonic.setY(sonicY);
    }
    public void land1(){
        sonic.setY(50);
        sonicY = sonicY - 10;
        sonic.setY(sonicY);
    }


}




