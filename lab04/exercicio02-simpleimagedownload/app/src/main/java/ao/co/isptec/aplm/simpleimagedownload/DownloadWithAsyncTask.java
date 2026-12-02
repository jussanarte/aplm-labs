package ao.co.isptec.aplm.simpleimagedownload;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;

import java.io.InputStream;
import java.net.URL;

public class DownloadWithAsyncTask extends AsyncTask<String, Void, Bitmap> {
    private final ImageView imageView;
    private final TextView statusText;

    public DownloadWithAsyncTask(ImageView imageView, TextView statusText) {
        this.imageView = imageView;
        this.statusText = statusText;
    }

    @Override
    protected void onPreExecute() {
        Log.d("DL", "onPreExecute em: " + Thread.currentThread().getName());
        statusText.setText(R.string.download_started);
    }

    @Override
    protected Bitmap doInBackground(String... inputUrls) {
        Log.d("DL", "doInBackground em: " + Thread.currentThread().getName());
        try {
            URL url = new URL(inputUrls[0]);
            try (InputStream in = url.openStream()) {
                return BitmapFactory.decodeStream(in);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    protected void onPostExecute(Bitmap result) {
        Log.d("DL", "onPostExecute em: " + Thread.currentThread().getName());
        if (result != null) {
            imageView.setImageBitmap(result);
            statusText.setText(R.string.download_success);
        } else {
            statusText.setText(R.string.download_failed);
        }
    }
}