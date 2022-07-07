package com.sandipbhattacharya.sonicgamesh;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class ShadowcharActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.shadowchar);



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
                    Intent intent1 = new Intent(ShadowcharActivity.this, shadow_level.class);
                    startActivity(intent1);
                    Toast.makeText(ShadowcharActivity.this, "Watch this cutscene first", Toast.LENGTH_SHORT).show();
                    break;
                case R.id.backbt:
                    Intent intent2 = new Intent(ShadowcharActivity.this, charpage.class);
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
