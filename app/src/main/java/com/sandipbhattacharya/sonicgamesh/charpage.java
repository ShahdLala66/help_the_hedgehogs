package com.sandipbhattacharya.sonicgamesh;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.MediaController;

public class charpage extends MainMenu implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_charpage);

        //2 buttins hinfügen mit switch case

        Button button1 = findViewById(R.id.playsonicbt);
        Button button2 = findViewById(R.id.playshadowbt);


        button1.setOnClickListener((View.OnClickListener) this);
        button2.setOnClickListener(this);



    }
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.playsonicbt:
                Toast.makeText(this, "You're playing now with Sonic",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, sonicchar.class);
                startActivity(intent);



                break;
            case R.id.playshadowbt:
                Toast.makeText(this, "You're playing now with Shadow",
                        Toast.LENGTH_SHORT).show();
                Intent intent2 = new Intent(this, ShadowcharActivity.class);
                startActivity(intent2);

                break;
        }
        }
    protected void onPause(){
        super.onPause();

    }

//ich weiß nicht was das ist aber ohne es funk es nicht
    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}




