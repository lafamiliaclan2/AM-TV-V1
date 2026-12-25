package al.shqiptv;

import android.app.Activity;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

public class PlayerActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        VideoView video = new VideoView(this);
        FrameLayout box = new FrameLayout(this);
        box.addView(video, new FrameLayout.LayoutParams(-1, -1, Gravity.CENTER));
        setContentView(box);
        video.setMediaController(new MediaController(this));
        video.setVideoPath(getIntent().getStringExtra("url"));
        video.setOnErrorListener((m, w, e) -> {
            Toast.makeText(this, "Kanali s'po hapet", Toast.LENGTH_LONG).show();
            finish();
            return true;
        });
        video.start();
    }
}
