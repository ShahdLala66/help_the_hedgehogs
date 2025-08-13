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


public class shadow_level extends AppCompatActivity {
    //elemente die nachher auf tauchen werden
    private ImageView shadow, enemy1, enemy2, ring, gun, carred, carblue;
    private TextView startTx, scoreRingTx;

    float percent, percent2; //für die Guidline


    //damit es nicht rausfliegt, ich könnte es dafür benutzen, wenn spring es soll
    // auf dem boden stoppen aber, wenn es springen will über einem loch oder so dann soll es losgelasssen wird
    // (also in changePos soll es wieder nach dem release 20- auf dauer machen und nicht nur einmal)
    private int frameHeight; //
    private int frameSize;
    private int screenHeight, screenWidth;


    //position von charaktere sonic
    private float shadowY, shadowX;
    private float enemy1X, enemy1Y;
    private float enemy2X, enemy2Y, carblueX, carblueY, carredY, carredX;
    private float ringX, ringY;
    private float gunX, gunY;


    //Timer inst und dec

    private Timer timer = new Timer();
    private Handler handler = new Handler();

    //status von sonic
    private boolean action_flg = false;
    private boolean start_flg = false;
    private int shadowSize;

    // Score
    public int scoreInt;
    public int ringScoreInt;
    private int m;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shadow_level);






                //if score =/ 0 => score=0 (loose rings)
                //if onAction sonic old disapper, sonic rolling appear erst aber nch score 50
/////////////////////////Hintergrund///////////////////////////////////////////////////////

                //ImageView floor = (ImageView) findViewById(R.id.floor);
                //floor.setRotation(90);
                ///hintergrund, läuft erst mit einem klick- also erst wenn der spieler bereit ist
                ImageView img_animation = (ImageView) findViewById(R.id.building1);
                TranslateAnimation animation = new TranslateAnimation(2800.0f, -2800.0f,
                        0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
                animation.setDuration(10000);  // animation dauer
                animation.setRepeatCount(65);  // animation wiederholungen anzahl
                animation.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
                animation.setFillAfter(true);

                ImageView img_animation2 = (ImageView) findViewById(R.id.building2);
                TranslateAnimation animation2 = new TranslateAnimation(2900.0f, -2900.0f,
                        0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
                animation2.setDuration(12500);  //// animation dauer
                animation2.setRepeatCount(50);  // animation wiederholungen anzahl
                animation2.setRepeatMode(1);   // wiederholung von  animation (left to right, right to left )
                animation2.setFillAfter(true);


                ImageView img_animation3 = (ImageView) findViewById(R.id.sh_buildings3);
                TranslateAnimation animation3 = new TranslateAnimation(5000.0f, -5000.0f,
                        0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
                animation3.setDuration(15000);  // animation dauer
                animation3.setRepeatCount(100);  // animation wiederholungen anzahl
                animation3.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
                animation3.setFillAfter(true);


                ImageView img_animation4 = (ImageView) findViewById(R.id.sh_building3);
                TranslateAnimation animation4 = new TranslateAnimation(5500.0f, -5500.0f,
                        0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
                animation4.setDuration(17500);  // animation dauer
                animation4.setRepeatCount(65);  // animation wiederholungen anzahl
                animation4.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
                animation4.setFillAfter(true);

                ImageView img_animation5 = (ImageView) findViewById(R.id.lamp);
                TranslateAnimation animation5 = new TranslateAnimation(5800.0f, -5800.0f,
                        0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
                animation5.setDuration(13000);  // animation dauer
                animation5.setRepeatCount(65);  // animation wiederholungen anzahl
                animation5.setRepeatMode(1);   // wiederholung von animation (left to right, right to left )
                animation5.setFillAfter(true);

                img_animation.startAnimation(animation);  // start animation
                img_animation2.startAnimation(animation2);
                img_animation3.startAnimation(animation3);
                img_animation4.startAnimation(animation4);
                img_animation5.startAnimation(animation5);


//////////////////////////////////////////////////////////////////////////////////////////////////

                //deklaration von die Bilder
                scoreRingTx = findViewById(R.id.ringscore);
                startTx = findViewById(R.id.startTx);
                shadow = findViewById(R.id.shadow);
                ring = findViewById(R.id.ring);
                enemy1 = findViewById(R.id.badguy2);
                enemy2 = findViewById(R.id.badguy1);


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

                shadowSize = shadow.getHeight();//weil quadrat es ist egal ob beide oder nur höhe oder breite
                // ring
                float ringCenterX = ringX + ring.getWidth() / 2.0f;
                float ringCenterY = ringY + ring.getHeight() / 2.0f;

                if ((0 <= ringCenterX && ringCenterX <= shadowSize) &&
                        (shadowY <= ringCenterY) && (ringCenterY <= shadowY + shadowSize)) {
                    ringX = -500.0f;
                    ring.setX(ringX);
                    ringScoreInt += 1; //+ score
                    scoreRingTx.setText( ringScoreInt + "x ");
                    return;
                }


                // enemy1
                float blackCenterX = enemy1X + enemy1.getWidth() / 2.0f; //mittelpunkt von badguy 1 bild
                float blackCenterY = enemy1Y + enemy1.getHeight() / 2.0f;




                if (0 <= blackCenterX && blackCenterX <= shadowSize &&
                        shadowY <= blackCenterY && blackCenterY <= shadowY + shadowSize && scoreInt==0 ) {
                    if (timer != null) { //timer und handler stoppen sonst macht es probleme
                        timer.cancel();
                        timer = null;
                    }

                    // Show ResultActivity
                    Intent intent = new Intent(getApplicationContext(), showresult2.class);
                    intent.putExtra("SCORE",  scoreInt);
                    startActivity(intent);
                    return;
                }

                // enemy2
                float beeCenterX = enemy2X + enemy2.getWidth() / 2.0f;
                float beekCenterY = enemy2Y + enemy2.getHeight() / 2.0f;



                 if (0 <= beeCenterX && beeCenterX <= shadowSize &&
                        shadowY <= beekCenterY && beekCenterY <= shadowY + shadowSize && scoreInt==0 ) {

                    if (timer != null) {
                        timer.cancel();
                        timer = null;
                    }

                    // Show ResultActivity
                    Intent intent = new Intent(getApplicationContext(), showresult2.class);
                    intent.putExtra("SCORE",  ringScoreInt);
                    startActivity(intent);
                    return;
                }

                if (ringScoreInt ==3) {

                    timer.cancel();
                    timer = null;
                    Intent intent2 = new Intent(getApplicationContext(), win2.class);
                    intent2.putExtra("SCORE", ringScoreInt);
                    startActivity(intent2); //but with cutscene
                }
                return;



            }

            int i;

            @Override
            public boolean onTouchEvent(MotionEvent event) {
                //alegemin geschriben wie der touch even funktionren soll, wenn
                if (event.getAction() == MotionEvent.ACTION_DOWN) {
                    shadowY -= 250;
                    FrameLayout frameLayout = findViewById(R.id.frame);
                    frameHeight = frameLayout.getHeight();

                    // FrameHeight mit guidline, damit überall desselbe ist
                    Guideline guidleine = findViewById(R.id.gl75t);
                    percent = ((ConstraintLayout.LayoutParams)guidleine.getLayoutParams()).guidePercent;
                    Guideline guidleine2 = findViewById(R.id.gl90r);
                    percent2 = ((ConstraintLayout.LayoutParams)guidleine.getLayoutParams()).guidePercent;


                    shadowY = (float) ((percent2* frameHeight) - shadow.getHeight() * 2.2);
                    shadow.setY(shadowY);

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
                    shadowY+=250;

                }

                return super.onTouchEvent(event);
            }

            private void changePos() {
                hitCheck();//weil timer ruft change pos jede milisekunde und chang pos ruft hitckeck jede milisekunde in dem fal auch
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
                    enemy2Y = (float) ((percent* frameHeight) - enemy1.getHeight() * 0.5);

                }
                enemy2.setX(enemy2X);
                enemy2.setY(enemy2Y);

                ringX -=1; //Ring X pos soll sich jeder sekunde weniger werden, wenn es 0 ist sollte man es ausserhalb der Bildschrim +500f fliegen lassen
                if(ringX <0) {
                    ringX= screenWidth + 500;
                    ringY = (float) ((percent* frameHeight ) - ring.getHeight()  * 0.3);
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
                    shadow.setY(shadowY);

                }
            }


        }













