package com.sandipbhattacharya.sonicgamesh;

import android.content.Intent;
import android.graphics.ColorSpace;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class win2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_win2);
        Intent intent2 = getIntent();
        String message = intent2.getStringExtra("SCORE");
        TextView scoreUgot = (TextView) findViewById(R.id.scoreUgotTx);
        TextView highScore = (TextView) findViewById(R.id.youWon);
        int scoreInt = getIntent().getIntExtra("SCORE" , 0);
        scoreUgot.setText(scoreInt + " ");
        String score1 = scoreUgot.getText().toString();

        Button buttonGoBack;

        //adding button
        buttonGoBack = (Button) findViewById(R.id.weiter);
        buttonGoBack.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v) {

                openNewActivity();
            }
        });

    }


    public void openNewActivity(){
        Intent intent = new Intent(this, MainMenu.class);
        startActivity(intent);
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