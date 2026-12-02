package ao.co.isptec.aplm.simpleimagedownload;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.net.URL;

public class MainActivity extends AppCompatActivity {
    public static final String KEY_HANDLER_MSG = "status";
    private static final String IMAGE_SOURCE = "https://i.pinimg.com/736x/4c/11/ba/4c11ba53df73a1325db6ad54713aafad.jpg";
    private TextView statusTextView;
    // declare handler

    private Runnable imageDownloader;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnDownloadFile = findViewById(R.id.btnDownloadFile);
        Button btnDownloadFileAsync = findViewById(R.id.btnDownloadFileAsync);
        ImageView imageView = findViewById(R.id.image_view);
        statusTextView = findViewById(R.id.status);

        // exercise 1 - step 1
        btnDownloadFile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new Thread(imageDownloader, "Download thread").start();
                statusTextView.setText(getString(R.string.download_started));
            }
        });

        // exercise 1 - step 1
        imageDownloader = new Runnable() {
            public void run() {
                // exercise 1 - step 1
                downloadImage(IMAGE_SOURCE);
            }
        };

        // exercise 1 - step 2 to implement
        btnDownloadFileAsync.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        // initialize handler
    }

    private void downloadImage(String urlStr){
        try {
//          URL imageUrl = new URL("https", "android.com", "/images/froyo.png");
            URL imageUrl = new URL(urlStr);
            Bitmap image = BitmapFactory.decodeStream(imageUrl.openStream());
            if (image != null) {
                Log.i("DL", getString(R.string.download_success));
            } else {
                Log.i("DL", getString(R.string.download_failed_stream));
            }
        } catch (Exception e) {
            Log.i("DL", getString(R.string.download_failed));
            e.printStackTrace();
        }
    }
}