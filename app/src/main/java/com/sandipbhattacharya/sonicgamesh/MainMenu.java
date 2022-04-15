package com.sandipbhattacharya.sonicgamesh;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class MainMenu extends MainActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        Button Quit;
        View v;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        Quit = (Button) findViewById(R.id.Quit);
        Quit.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                finish();
            }
        });

        Button buttonStartv;

        //adding button
        buttonStartv = (Button) findViewById(R.id.playbt);
        buttonStartv.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View vv) {

                openNewActivity();
            }
        });
    }
    public void openNewActivity(){
        Intent intent = new Intent(this, charpage.class);
        startActivity(intent);
    }



}








