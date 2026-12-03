package ao.co.isptec.aplm.fileexplorer;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;

import android.os.StrictMode;

public class ExternalStorage extends Activity {

    // wrap some operations that are likely to be needed in more than one place in FileUtil

    private EditText input;
    private TextView output;

    @Override
    public void onCreate(final Bundle icicle) {
        super.onCreate(icicle);
        this.setContentView(R.layout.external_storage);

        this.input = findViewById(R.id.external_storage_input);
        this.output = findViewById(R.id.external_storage_output);

        Button write = findViewById(R.id.external_storage_write_button);
        write.setOnClickListener(new OnClickListener() {
            public void onClick(final View v) {
                write();
            }
        });

        Button read = findViewById(R.id.external_storage_read_button);
        read.setOnClickListener(new OnClickListener() {
            public void onClick(final View v) {
                read();
            }
        });
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder()
                .detectDiskReads()
                .detectDiskWrites()
                .penaltyLog()
                .build());

    }

    private void write() {
        if (!FileUtil.isExternalStorageWritable()) {
            Toast.makeText(this, "External storage not writable", Toast.LENGTH_SHORT).show();
            return;
        }
        final String text = input.getText().toString(); // ler o ecrã ainda na UI thread

        new Thread(() -> {
            Log.d("FileIO", "write a correr em: " + Thread.currentThread().getName());
            File file = new File(getExternalFilesDir(null), "test.txt");
            FileUtil.writeStringAsFile(text, file);

            runOnUiThread(() -> {   // voltar à UI thread para mexer no ecrã
                Toast.makeText(this, "File written", Toast.LENGTH_SHORT).show();
                input.setText("");
                output.setText("");
            });
        }, "FileWriteThread").start();
    }

    private void read() {
        if (!FileUtil.isExternalStorageReadable()) {
            Toast.makeText(this, "External storage not readable", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            Log.d("FileIO", "read a correr em: " + Thread.currentThread().getName());
            File file = new File(getExternalFilesDir(null), "test.txt");
            final String content = (file.exists() && file.canRead())
                    ? FileUtil.readFileAsString(file) : null;

            runOnUiThread(() -> {
                if (content != null) {
                    output.setText(content);
                    Toast.makeText(this, "File read", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Unable to read file: " + file.getAbsolutePath(),
                            Toast.LENGTH_SHORT).show();
                }
            });
        }, "FileReadThread").start();
    }
}

