package com.sandipbhattacharya.sonicgamesh;

import android.content.Intent;
import android.graphics.Point;
import android.os.Handler;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import java.util.Timer;
import java.util.TimerTask;


public class LevelSonic extends AppCompatActivity {

    //elemente die nachher auf tauchen werden
    private ImageView sonic, enemy1, enemy2, ring;
    private TextView  scoreTx, startTx;


    //damit es nicht rausfliegt, ich könnte es dafür benutzen, wenn spring es soll
    // auf dem boden stoppen aber, wenn es springen will über einem loch oder so dann soll es losgelasssen wird
    // (also in changePos soll es wieder nach dem release 20- auf dauer machen und nicht nur einmal)
    private int frameHeight;
    private int frameSize;
    private int screenHeight, screenWidth;


    //position von charaktere sonic
    private float sonicY, sonicX;
    private float enemy1X, enemy1Y;
    private float enemy2X, enemy2Y;
    private float ringX, ringY;


    //Timer inst und dec

    private Timer timer = new Timer();
    private Handler handler = new Handler();

    //status von sonic
    private boolean action_flg = false;
    private boolean start_flg = false;
    private int sonicSize;

    // Score
    private int score;
    private int m;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level_sonic);


/////////////////////////Hintergrund///////////////////////////////////////////////////////

        //ImageView floor = (ImageView) findViewById(R.id.floor);
        //floor.setRotation(90);
        ///hintergrund, läuft erst mit einem klick- also erst wenn der spieler bereit ist
        ImageView img_animation = (ImageView) findViewById(R.id.back);
        TranslateAnimation animation = new TranslateAnimation(2200.0f, -2200.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation.setDuration(5000);  // animation dauer
        animation.setRepeatCount(1);  // animation wiederholungen anzahl
        animation.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation.setFillAfter(true);
        ImageView img_animation2 = (ImageView) findViewById(R.id.back2);
        TranslateAnimation animation2 = new TranslateAnimation(2200.0f, -2200.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation2.setDuration(10000);  //// animation dauer
        animation2.setRepeatCount(50);  // animation wiederholungen anzahl
        animation2.setRepeatMode(1);   // wiederholung von  animation (left to right, right to left )
        animation2.setFillAfter(true);
        //sternen einzeln zeichnen, weil es so nicht gut
        // aussieht, btw ich sollte es anderes zeichnen
        img_animation2.startAnimation(animation2);  // start animation
        img_animation.startAnimation(animation);
//////////////////////////////////////////////////////////////////////////////////////////////////


        //deklaration von die Bilder
        scoreTx = findViewById(R.id.scoreTx);
        startTx = findViewById(R.id.startTx);
        sonic = findViewById(R.id.sonic);
        ring = findViewById(R.id.ring);
        enemy1 = findViewById(R.id.enemy1);
        enemy2 = findViewById(R.id.enemy2);

        //screen size berechnen und speichern
        WindowManager windowManager = getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        screenWidth= size.x;
        screenHeight = size.y;






        //position einstellen
        ring.setX(-80.0f);
        ring.setY(-80.0f);
        enemy1.setX(400.0f);
        enemy1.setY(450.0f);
        enemy2.setX(-80.0f);
        enemy2.setY(-80.0f);
        scoreTx.setY(50);

        //score einstellen


        //nur für kurze zeit
        sonicY= 700.0f;





    }


        private void hitCheck(){
        //enenmy 1
//        float orangeCenterX = orangeX + orange.getWidth() / 2.0f;
//        float orangeCenterY = orangeY + orange.getHeight() / 2.0f;
//
//        if (0 <= orangeCenterX && orangeCenterX <= boxSize &&
//                boxY <= orangeCenterY && orangeCenterY <= boxY + boxSize) {
//            orangeX = -100.0f;
//            score += 10;
//            //soundPlayer.playHitSound();
//        }
        sonicSize = sonic.getHeight();
        // ring
        float ringCenterX = ringX + ring.getWidth() / 2.0f;
        float ringCenterY = ringY + ring.getHeight() / 2.0f;

        if ((0 <= ringCenterX && ringCenterX <= sonicSize) &&
                (sonicY <= ringCenterY) && (ringCenterY <= sonicY + sonicSize)) {
            ringX = -500.0f;


            //soundPlayer.playHitSound();
        }
//            if (ringX == 1000.0f) { adding red star to make it star there so it can add a lot of score
//                score += 10;
//                scoreTx.setText("score: " + score);
            //if score == score + 50 then red star x =100f
            if (ringX == -500.0f) {
                score += 10;
                scoreTx.setText("score: " + score);
            }



        // enemy1
        float blackCenterX = enemy1X + enemy1.getWidth() / 2.0f;
        float blackCenterY = enemy1Y + enemy1.getHeight() / 2.0f;

        if (0 <= blackCenterX && blackCenterX <= sonicSize &&
                sonicY <= blackCenterY && blackCenterY <= sonicY + sonicSize) {

            //soundPlayer.playOverSound();
            //add lives? if true live--, if lives ==0 then gamm over

            // Game Over!!
            if (timer != null) {
                timer.cancel();
                timer = null;
            }

            // Show ResultActivity
            Intent intent = new Intent(getApplicationContext(), showResult.class);
            intent.putExtra("SCORE",  score);
            startActivity(intent);
        }
        // Show ResultActivity
        //Intent intent = new Intent(getApplicationContext(), ResultActivity.class);
        //intent.putExtra("SCORE", score);
        //startActivity(intent);
        //if (score == 100) {
        //Intent intent = new Intent(getApplicationContext(), ResultActivity.class);
        //intent.putExtra("SCORE", score);
        //startActivity(intent); but with cutscene
        //}



    }



    @Override
    public boolean onTouchEvent(MotionEvent event) {
        //alegemin geschriben wie der touch even funktionren soll, wenn
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            //nur einmalig, in methode ChangPos passiert es ständig, hier:
            // mehr mals klicken bleibt oben, gut
            sonicY -= 140;


            //springe!!!
            // FrameHeight

            // sonic, funktioniert nicht
            //sonicY = (int)sonic.getY();
            //sonicSize = sonic.getHeight();
            // FrameHeight
            FrameLayout frameLayout = findViewById(R.id.frame);
            frameHeight = frameLayout.getHeight();


            startTx.setVisibility(View.GONE);

            // Start den timer. wenn es in oneCreate dann fangt, es direkt-
            // es sollte erst anfangen erst, wenn der spieler was macht
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            changePos();
                        }
                    });
                }
            }, 1, 50); //bei grossere zahlen änderen sich die werte viel langsamer- bot wird nicht schneller schnell
        }
        else if (event.getAction() == MotionEvent.ACTION_UP) {
            //action_flg = false;
            //geht wieder nach unten

            sonicY += 140;

        }



        return super.onTouchEvent(event);
    }



    private void changePos() {
        hitCheck();
        //bot- boden
        //Geschwindigkeit, bei jeden touch wird es 0.5 schneller
        enemy1X -=1;
        if(enemy1X <0) {
            enemy1X= screenWidth + 1000;
            enemy1Y =  (frameHeight - enemy1.getHeight() -190);
        }

        enemy1.setX(enemy1X);
        enemy1.setY(enemy1Y);

        enemy2X -=1;
        if(enemy2X <0) {
            enemy2X= screenWidth + 800;
            enemy2Y =  ((frameHeight - enemy2.getHeight()) -340);

        }
        enemy2.setX(enemy2X);
        enemy2.setY(enemy2Y);

        ringX -=2;
        if(ringX <0) {
            ringX= screenWidth + 500;
            ringY =  ((frameHeight - ring.getHeight()) -305);


        }

        ring.setX(ringX);
        ring.setY(ringY);

        //sollte aber double touch sein nicht nur einmal!!
        if (action_flg) {
            //touching
            //sonicY -= 20; -> funktionrt nicht bei dem so- schon aber nicht wie ich es will

        //bot- fliegen!!


        } else {
            //sonicY += 20;
            sonic.setY(sonicY);

        }
    }

public void onBoxPressed() {

}


}











