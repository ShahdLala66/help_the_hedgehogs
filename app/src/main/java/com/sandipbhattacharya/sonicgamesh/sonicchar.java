package com.sandipbhattacharya.sonicgamesh;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class sonicchar extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sonicchar);

        //ading video and full screen
       /* VideoView videoView = findViewById(R.id.soniccutscene);
        videoView.setVideoPath("android.resource://" + getPackageName() + "/" + R.raw.soniccutsc);
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        //hiding control wigets
        MediaController ctrl = new MediaController(videoView.getContext());
        ctrl.setVisibility(VideoView.GONE);
        videoView.setMediaController(ctrl);
        //auto start
        videoView.start();
*/
        defineButtons();
    }

    public void defineButtons() {
        findViewById(R.id.skipbt).setOnClickListener(buttonClickListener);
        findViewById(R.id.backbt).setOnClickListener(buttonClickListener);
    }

    private View.OnClickListener buttonClickListener = new View.OnClickListener() {

        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.skipbt:
                    Intent intent1 = new Intent(sonicchar.this, LevelSonic.class);
                    startActivity(intent1);
                    Toast.makeText(sonicchar.this, "I dont know", Toast.LENGTH_SHORT).show();
                    break;
                case R.id.backbt:
                    Intent intent2 = new Intent(sonicchar.this, charpage.class);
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

}













