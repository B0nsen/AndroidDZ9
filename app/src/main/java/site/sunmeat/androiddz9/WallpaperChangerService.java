package site.sunmeat.androiddz9;

import android.app.Service;
import android.app.WallpaperManager;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;

import java.io.IOException;

public class WallpaperChangerService extends Service {

    private Handler handler = new Handler();
    private int[] wallpapers = {
            R.drawable.wall1,
            R.drawable.wall2,
            R.drawable.wall3
    };
    private int index = 0;

    private Runnable task = new Runnable() {
        @Override
        public void run() {
            try {
                WallpaperManager.getInstance(getApplicationContext())
                        .setResource(wallpapers[index]);
                index = (index + 1) % wallpapers.length;
            } catch (IOException e) {
                e.printStackTrace();
            }
            handler.postDelayed(this, 10000);
        }
    };

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        handler.post(task);
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        handler.removeCallbacks(task);
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}