package com.sandipbhattacharya.sonicgamesh;

import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class level extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level2);

        ImageView img_animation = (ImageView) findViewById(R.id.back);

        TranslateAnimation animation = new TranslateAnimation(-2200.0f, 2200.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation.setDuration(5000);  // animation duration
        animation.setRepeatCount(1);  // animation repeat count
        animation.setRepeatMode(1);   // repeat animation (left to right, right to left )
        animation.setFillAfter(true);


        ImageView img_animation2 = (ImageView) findViewById(R.id.back2);

        TranslateAnimation animation2 = new TranslateAnimation(-2200.0f, 2200.0f,
                0.0f, 0.0f);          //  new TranslateAnimation(xFrom,xTo, yFrom,yTo)
        animation2.setDuration(10000);  // animation duration
        animation2.setRepeatCount(4);  // animation repeat count
        animation2.setRepeatMode(1);   // repeat animation (left to right, right to left )
        animation2.setFillAfter(true);

        img_animation2.startAnimation(animation2);  // start animation

        img_animation.startAnimation(animation);
    }
}