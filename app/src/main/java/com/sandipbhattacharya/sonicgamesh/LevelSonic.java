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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

import java.util.Timer;
import java.util.TimerTask;


public class LevelSonic extends AppCompatActivity {

    //elemente die nachher auf tauchen werden
    private ImageView sonic, enemy1, enemy2, ring, chiliDog;
    private TextView  scoreTx, startTx, scoreRingTx;

    float percent, percent2;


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
    private float chiliDogX, chiliDogY;


    //Timer inst und dec

    private Timer timer = new Timer();
    private Handler handler = new Handler();

    //status von sonic
    private boolean action_flg = false;
    private boolean start_flg = false;
    private int sonicSize;

    // Score
    public int scoreInt;
    public int ringScoreInt;
    private int m;
    int ringSpeed, sonicSpeed, chilliDogspeed, enemy1Speed, enemy2Speed;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level_sonic);


//if score =/ 0 => score=0 (loose rings)
        //if onAction sonic old disapper, sonic rolling appear erst aber nch score 50
/////////////////////////Hintergrund///////////////////////////////////////////////////////

        //ImageView floor = (ImageView) findViewById(R.id.floor);
        //floor.setRotation(90);
        ///hintergrund, läuft erst mit einem klick- also erst wenn der spieler bereit ist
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
        animation2.setDuration(19000);  //// animation dauer
        animation2.setRepeatCount(50);  // animation wiederholungen anzahl
        animation2.setRepeatMode(1);   // wiederholung von  animation (left to right, right to left )
        animation2.setFillAfter(true);


        ImageView img_animation3 = (ImageView) findViewById(R.id.cloud3);
        TranslateAnimation animation3 = new TranslateAnimation(5000.0f, -5000.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation3.setDuration(15000);  // animation dauer
        animation3.setRepeatCount(100);  // animation wiederholungen anzahl
        animation3.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation3.setFillAfter(true);


        ImageView img_animation4 = (ImageView) findViewById(R.id.cloud4);
        TranslateAnimation animation4 = new TranslateAnimation(5000.0f, -5000.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation4.setDuration(13000);  // animation dauer
        animation4.setRepeatCount(65);  // animation wiederholungen anzahl
        animation4.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation4.setFillAfter(true);

        ImageView img_animation5 = (ImageView) findViewById(R.id.cargray);
        TranslateAnimation animation5 = new TranslateAnimation(5000.0f, -5000.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation5.setDuration(7500);  // animation dauer
        animation5.setRepeatCount(50);  // animation wiederholungen anzahl
        animation5.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation5.setFillAfter(true);

        ImageView img_animation6 = (ImageView) findViewById(R.id.treebig);
        TranslateAnimation animation6 = new TranslateAnimation(5000.0f, -5000.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation6.setDuration(5000);  // animation dauer
        animation6.setRepeatCount(100);  // animation wiederholungen anzahl
        animation6.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
        animation6.setFillAfter(true);



        //sternen einzeln zeichnen, weil es so nicht gut
        // aussieht, btw ich sollte es anderes zeichnen

        img_animation.startAnimation(animation);  // start animation
        img_animation2.startAnimation(animation2);
        img_animation3.startAnimation(animation3);
        img_animation4.startAnimation(animation4);
        img_animation5.startAnimation(animation5);
        img_animation6.startAnimation(animation6);

//////////////////////////////////////////////////////////////////////////////////////////////////


        //deklaration von die Bilder
        scoreTx = findViewById(R.id.scoreTx);
        scoreRingTx = findViewById(R.id.ringscore);
        startTx = findViewById(R.id.startTx);
        sonic = findViewById(R.id.sonic);
        ring = findViewById(R.id.ring);
        enemy1 = findViewById(R.id.badguy2);
        enemy2 = findViewById(R.id.badguy1);
        chiliDog = findViewById(R.id.chilidog);

        //screen size berechnen und speichern
        WindowManager windowManager = getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        screenWidth= size.x;
        screenHeight = size.y;


    }

    protected void onPause(){
        super.onPause();

    }
    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
    }

    int hilfe;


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
        sonicSize = sonic.getHeight();//weil quadrat es ist egal ob beide oder nur höhe oder breite
        // ring
        float ringCenterX = ringX + ring.getWidth() / 2.0f;
        float ringCenterY = ringY + ring.getHeight() / 2.0f;

        float chillidogCenterX = chiliDogX + chiliDog.getWidth() / 2.0f;
        float chillidogCenterY = chiliDogY + chiliDog.getHeight() / 2.0f;


        if ((0 <= chiliDogY && chiliDogX <= sonicSize) &&
                (sonicY <= chiliDogY) && (chiliDogY <= sonicY + sonicSize)) {
            chiliDogX = -500.0f;
            chiliDog.setX(chiliDogX);
            scoreInt += 1; //
            scoreTx.setText(scoreInt + "x ");
            return;
        }

        if ((0 <= ringCenterX && ringCenterX <= sonicSize) &&
                (sonicY <= ringCenterY) && (ringCenterY <= sonicY + sonicSize)) {
            ringX = -500.0f;
            ring.setX(ringX);
            ringScoreInt += 1; //+ score
            scoreRingTx.setText( ringScoreInt + "x ");
            //soundPlayer.playHitSound();
            return;

        }

//

        // enemy1
        float blackCenterX = enemy1X + enemy1.getWidth() / 2.0f;
        float blackCenterY = enemy1Y + enemy1.getHeight() / 2.0f;

        if (0 <= blackCenterX && blackCenterX <= sonicSize &&
                sonicY <= blackCenterY && blackCenterY <= sonicY + sonicSize && scoreInt!=0) {
            //soundPlayer.playOverSound();
            //add lives? if true live--, if lives ==0 then gamm over
            // Game Over!!

            scoreInt = scoreInt * 0; //
            ringScoreInt=0;
            hilfe=1;
            scoreTx.setText(scoreInt + "x ");
            return;


        }

        if (0 <= blackCenterX && blackCenterX <= sonicSize &&
                sonicY <= blackCenterY && blackCenterY <= sonicY + sonicSize && scoreInt==0 && hilfe!=1) {
            //soundPlayer.playOverSound();
            //add lives? if true live--, if lives ==0 then gamm over
            // Game Over!!
            if (timer != null) {
                timer.cancel();
                timer = null;
            }

            // Show ResultActivity
            Intent intent = new Intent(getApplicationContext(), showResult.class);
            intent.putExtra("SCORE",  scoreInt);
            startActivity(intent);
            return;
        }

        // enemy2
        float beeCenterX = enemy2X + enemy2.getWidth() / 2.0f;
        float beekCenterY = enemy2Y + enemy2.getHeight() / 2.0f;

        if (0 <= beeCenterX && beeCenterX <= sonicSize && sonicY <= beekCenterY && beekCenterY <= sonicY + sonicSize && scoreInt!=0) {
            scoreInt = scoreInt * 0; //
            ringScoreInt=0;
            hilfe=1;
            scoreTx.setText(scoreInt + "x ");
            return;

        }

        else if (0 <= beeCenterX && beeCenterX <= sonicSize &&
                sonicY <= beekCenterY && beekCenterY <= sonicY + sonicSize && scoreInt==0 && hilfe!=1) {

            if (timer != null) {
                timer.cancel();
                timer = null;
            }

            // Show ResultActivity
            Intent intent = new Intent(getApplicationContext(), showResult.class);
            intent.putExtra("SCORE",  scoreInt);
            startActivity(intent);
            return;
        }

        if (scoreInt == 2) {

            timer.cancel();
            timer = null;
        Intent intent2 = new Intent(getApplicationContext(), win.class);
        intent2.putExtra("SCORE", scoreInt);
        startActivity(intent2); //but with cutscene
        }
        return;

    }


    int i;

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        //alegemin geschriben wie der touch even funktionren soll, wenn
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            sonicY -= 225;
            //nur einmalig, in methode ChangPos passiert es ständig, hier:
            // mehr mals klicken bleibt oben, gut
           /* Timer timer2 = new Timer();
            timer2.schedule(new TimerTask() {
                @Override
                public void run() {
                    //what you want to do
                   sonicY += 210;
                }
            }, 5000, 5000000);//wait 0 ms before doing the action and do it evry 1000ms (1second)
           // timer2.cancel();//stop the timer */
            //springe!!
            // FrameHeight
            FrameLayout frameLayout = findViewById(R.id.frame);
            frameHeight = frameLayout.getHeight();

            // FrameHeight mit guidline, damit überall desselbe ist
            Guideline guidleine = findViewById(R.id.gl75t);
            percent = ((ConstraintLayout.LayoutParams)guidleine.getLayoutParams()).guidePercent;
            Guideline guidleine2 = findViewById(R.id.gl90r);
            percent2 = ((ConstraintLayout.LayoutParams)guidleine.getLayoutParams()).guidePercent;


            sonicY = (float) ((percent2* frameHeight) - sonic.getHeight() * 2.2);
            sonic.setY(sonicY);

            startTx.setVisibility(View.GONE);

            // Start den timer. wenn es in oneCreate dann fangt, es direkt-
            // es sollte erst anfangen erst, wenn der spieler was macht//jedes mal ich los lasse den screen es
            // addiert die neue speed auf die alte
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
              sonicY+=225;


        }




        return super.onTouchEvent(event);
    }



    private void changePos() {
        hitCheck();
        //bot- boden
        //Geschwindigkeit, bei jeden touch wird es 0.5 sch  neller
        enemy1X -=2;
        if(enemy1X <0) {
            enemy1X= screenWidth + 5000;
            enemy1Y = (float) ((percent * frameHeight) - enemy1.getHeight() * 0.5);
        }

        enemy1.setX(enemy1X);
        enemy1.setY(enemy1Y);

        enemy2X -=2;
        if(enemy2X <0) {
            enemy2X= screenWidth + 800;
            enemy2Y = (float) ((percent* frameHeight) - enemy1.getHeight() * 1.5);

        }
        enemy2.setX(enemy2X);
        enemy2.setY(enemy2Y);

        ringX -=1;
        if(ringX <0) {
            ringX= screenWidth + 500;
            ringY = (float) ((percent* frameHeight ) - ring.getHeight()  * 0.5);
        }
        ring.setX(ringX);
        ring.setY(ringY);

        chiliDogX -=1;
        if(chiliDogX <0) {
            chiliDogX= screenWidth + 750;
            chiliDogY = (float) ((percent* frameHeight) - chiliDog.getHeight() * 0.5);
        }

        chiliDog.setX(chiliDogX);
        chiliDog.setY(chiliDogY);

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





}











