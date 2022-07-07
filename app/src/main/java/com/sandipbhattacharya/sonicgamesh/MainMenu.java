package com.sandipbhattacharya.sonicgamesh;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.Toast;

public class MainMenu extends MainActivity {
    private long backPressedTime;
    private Toast backToast;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        Button Quit;
        View v;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_menu);

        Quit = (Button) findViewById(R.id.Quit);
        Quit.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                finishAffinity(); //alle activiteten werden geschlossen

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

    //tap twice to exit
    @Override
    public void onBackPressed() {
        if (backPressedTime + 2000 > System.currentTimeMillis()) {
            backToast.cancel();
            super.onBackPressed();
            return;
        } else {
            backToast = Toast.makeText(getBaseContext(), "Press back again to exit", Toast.LENGTH_SHORT);
            backToast.show();
        }

        backPressedTime = System.currentTimeMillis();
    }




}








