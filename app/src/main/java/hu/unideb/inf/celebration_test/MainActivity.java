package hu.unideb.inf.celebration_test;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import hu.unideb.inf.celebration_test.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    DownloadAsyncTask downloadAsyncTask;
    String path;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        path = this.getFilesDir().getParent();

        downloadAsyncTask = new DownloadAsyncTask(
                binding.downloadButton,
                binding.progressBar,
                binding.downloadTextView,
                path
        );
    }
    public void startDownload(View view) {
        downloadAsyncTask.execute();
    }

    MediaPlayer mPlayer = new MediaPlayer();;

    public void playSong(View view) {
        if (mPlayer.isPlaying()) {
            mPlayer.reset();
        }
        try {
            mPlayer.setDataSource(
                    path + "/files/song.mp3");
            mPlayer.prepare();
// Start playing the Music file
            mPlayer.start();
        } catch (Exception e) {
            Log.e("IOEX", e.getMessage());
        }
    }
}