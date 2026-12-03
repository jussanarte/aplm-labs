package ao.co.isptec.aplm.fileexplorer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class InternalStorage extends Activity {

    private static final String LINE_SEP = System.lineSeparator();

    private EditText input;
    private TextView output;

    @Override
    public void onCreate(final Bundle icicle) {
        super.onCreate(icicle);
        this.setContentView(R.layout.internal_storage);

        this.input = findViewById(R.id.internal_storage_input);
        this.output = findViewById(R.id.internal_storage_output);

        Button write = findViewById(R.id.internal_storage_write_button);
        write.setOnClickListener(new OnClickListener() {
            public void onClick(final View v) {
                write();
            }
        });

        Button read = findViewById(R.id.internal_storage_read_button);
        read.setOnClickListener(new OnClickListener() {
            public void onClick(final View v) {
                read();
            }
        });
    }

    private void write() {
        final String text = input.getText().toString(); // ler o ecrã ainda na UI thread

        new Thread(() -> {
            Log.d("FileIO", "write a correr em: " + Thread.currentThread().getName());
            try (FileOutputStream fos = openFileOutput("test.txt", Context.MODE_PRIVATE)) {
                fos.write(text.getBytes());
                runOnUiThread(() -> {
                    Toast.makeText(this, "File written", Toast.LENGTH_SHORT).show();
                    input.setText("");
                    output.setText("");
                });
            } catch (IOException e) {
                Log.e(Constants.LOG_TAG, "IO problem", e);
            }
        }, "FileWriteThreadInternal").start();
    }

    private void read() {
        new Thread(() -> {
            Log.d("FileIO", "read a correr em: " + Thread.currentThread().getName());
            StringBuilder sb = new StringBuilder();
            boolean ok = false;
            try (FileInputStream fis = openFileInput("test.txt");
                 Scanner scanner = new Scanner(fis)) {
                while (scanner.hasNextLine()) {
                    sb.append(scanner.nextLine()).append(LINE_SEP);
                }
                ok = true;
            } catch (IOException e) {
                Log.e(Constants.LOG_TAG, "File not found / IO problem", e);
            }

            final String content = sb.toString();
            final boolean success = ok;
            runOnUiThread(() -> {
                output.setText(content);
                if (success) {
                    Toast.makeText(this, "File read", Toast.LENGTH_SHORT).show();
                }
            });
        }, "FileReadThreadInternal").start();
    }
}
