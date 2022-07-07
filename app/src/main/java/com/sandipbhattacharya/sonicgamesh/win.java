package com.sandipbhattacharya.sonicgamesh;

import android.content.Intent;
import android.graphics.ColorSpace;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class win extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_win);
        Intent intent2 = getIntent();
        String message = intent2.getStringExtra("SCORE");
        TextView scoreUgot = (TextView) findViewById(R.id.scoreUgotTx);
        TextView highScore = (TextView) findViewById(R.id.youWon);
        int scoreInt = getIntent().getIntExtra("SCORE" , 0);
        scoreUgot.setText(scoreInt + " ");
        String score1 = scoreUgot.getText().toString();


        //adding button

        Button button1 = findViewById(R.id.weiter);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v) {

                openNewActivity();
            }
        });
    }
    public void openNewActivity(){
        Intent intent = new Intent(this, test.class);
        startActivity(intent);
    }

    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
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

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ColorSpace.Model model = savedInstanceState.getParcelable("parcelable");
    }


}