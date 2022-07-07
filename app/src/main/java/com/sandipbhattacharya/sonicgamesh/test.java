package com.sandipbhattacharya.sonicgamesh;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Timer;

public class test extends AppCompatActivity {
    //elemente die nachher auf tauchen werden
    private ImageView sonic, enemy1, enemy2, ring, chiliDog;
    private TextView scoreTx, startTx, scoreRingTx;

    //position von charaktere sonic
    private float sonicY, sonicX;
    private float enemy1X, enemy1Y;
    private float enemy2X, enemy2Y;
    private float ringX, ringY;
    private float chiliDogX, chiliDogY;



    //Timer inst und dec

    private Timer timer = new Timer();
    private Handler mHandler = new Handler();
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
            enemy1X +=5;
            enemy1.setX(enemy1X);
            mHandler.postDelayed(this, 50);
        }
    };

    private Runnable mToastRunnable2 = new Runnable() {
        @Override
        public void run() {
            enemy1X -=5;
            enemy1.setX(enemy1X);
            mHandler.postDelayed(this, 50);
        }
    };



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test);

        enemy2 = findViewById(R.id.blue);
        enemy1 = findViewById(R.id.sonic);
        ImageView img_animation = (ImageView) findViewById(R.id.cloud1);
        TranslateAnimation animation = new TranslateAnimation(2200.0f, -2200.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation.setDuration(14000);  // animation dauer
        animation.setRepeatCount(65);  // animation wiederholungen anzahl
        animation.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation.setFillAfter(true);

        ImageView img_animation2 = (ImageView) findViewById(R.id.cloud2);
        TranslateAnimation animation2 = new TranslateAnimation(2200.0f, -2200.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation2.setDuration(190000);  //// animation dauer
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



    }

}


