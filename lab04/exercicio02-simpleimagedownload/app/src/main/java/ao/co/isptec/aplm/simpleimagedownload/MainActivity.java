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
import android.os.Handler;
import  android.os.Looper;
import  android.os.Message;

public class MainActivity extends AppCompatActivity implements Handler.Callback {
    public static final String KEY_HANDLER_MSG = "status";
    private static final String IMAGE_SOURCE = "https://raw.githubusercontent.com/jussanarte/aplm-labs/refs/heads/main/tadc_censorbar.jpg";
    private TextView statusTextView;

    //Handler
    private Handler handler = new Handler(Looper.getMainLooper(), this);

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

    @Override
    public boolean handleMessage(Message msg) {
        String text = msg.getData().getString(KEY_HANDLER_MSG);
        Log.d("DL", "handleMessage a correr em: " + Thread.currentThread().getName());
        Log.d("DL", "texto recebido: [" + text + "]");
        statusTextView.setText(text);
        Log.d("DL", "TextView agora: [" + statusTextView.getText() + "]");
        return true;
    }

    //Métodos Privados
    private void downloadImage(String urlStr){
        try {
            URL imageUrl = new URL(urlStr);
            Bitmap image = BitmapFactory.decodeStream(imageUrl.openStream());
            sendMessage(getString(R.string.download_success));
            if (image != null) {
                //Log.i("DL", getString(R.string.download_success));
                sendMessage(getString(R.string.download_success));
            } else {
                //Log.i("DL", getString(R.string.download_failed_stream));
                sendMessage(getString(R.string.download_failed_stream));
            }
        } catch (Exception e) {
            //Log.i("DL", getString(R.string.download_failed));
            sendMessage(getString(R.string.download_failed));
            e.printStackTrace();
        }
    }
    private void sendMessage(String what) {
        Log.d("DL", "sendMessage chamado em: " + Thread.currentThread().getName() + " | a enviar: [" + what + "]");
        Bundle bundle = new Bundle();
        bundle.putString(KEY_HANDLER_MSG, what);
        Message message = new Message();
        message.setData(bundle);
        handler.sendMessage(message);
    }
}