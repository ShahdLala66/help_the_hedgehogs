package com.sandipbhattacharya.sonicgamesh;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //ading video and full screen
        VideoView videoView = findViewById(R.id.intro);
        videoView.setVideoPath("android.resource://"+getPackageName()+"/"+ R.raw.sonicintro);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        //hiding control wigets
        MediaController ctrl = new MediaController(videoView.getContext());
        ctrl.setVisibility(VideoView.GONE);
        videoView.setMediaController(ctrl);
        //auto start
        videoView.start();


        Button buttonStartv;

        //adding button
        buttonStartv = (Button) findViewById(R.id.buttonStart);
        buttonStartv.setOnClickListener(new View.OnClickListener() {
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

    @Override
    protected void onDestroy() {
        super.onDestroy();
        System.exit(0);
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

}