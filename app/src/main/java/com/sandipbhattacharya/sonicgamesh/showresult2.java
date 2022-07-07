package com.sandipbhattacharya.sonicgamesh;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.ColorSpace;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class showresult2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_result2);
        Intent intent = getIntent();
        String message = intent.getStringExtra("SCORE");
        TextView scoreUgot = (TextView) findViewById(R.id.scoreUgotTx);
        TextView highScore = (TextView) findViewById(R.id.highScoreTx);
        int scoreInt = getIntent().getIntExtra("SCORE", 0);
        scoreUgot.setText(scoreInt + " ");
        String score1 = scoreUgot.getText().toString();


        SharedPreferences settings = getSharedPreferences("GAME_DATA", Context.MODE_PRIVATE);
        int highScoreInt = settings.getInt("Highscore", 0);

        if (scoreInt > highScoreInt) {
            highScore.setText("Highscore: " + scoreInt);

            //speichern
            SharedPreferences.Editor editor = settings.edit();
            editor.putInt("Highscore", scoreInt);
            editor.commit();
        } else {
            highScore.setText("Highscore:" + highScoreInt);
        }

        defineButtons();



    }

    public void defineButtons() {
        findViewById(R.id.tryAgainBt).setOnClickListener(buttonClickListener);
        findViewById(R.id.backToMM).setOnClickListener(buttonClickListener);
    }

    private View.OnClickListener buttonClickListener = new View.OnClickListener() {

        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.tryAgainBt:
                    Intent intent1 = new Intent(showresult2.this, shadow_level.class);
                    startActivity(intent1);
                    break;
                case R.id.backToMM:
                    Intent intent2 = new Intent(showresult2.this, MainMenu.class);
                    startActivity(intent2);
                    break;
            }
        }
    };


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

    public void onPointerCaptureChanged(boolean hasCapture)
    {
        super.onPointerCaptureChanged(hasCapture);
    }


}