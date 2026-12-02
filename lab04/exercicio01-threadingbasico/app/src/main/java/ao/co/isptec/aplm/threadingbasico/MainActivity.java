package ao.co.isptec.aplm.threadingbasico;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "TickThread";
    private Thread worker;
    private  Toast toast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStart = findViewById(R.id.btnStart);
        Button btnStop = findViewById(R.id.btnStop);

        btnStart.setOnClickListener(v -> startCounting());
        btnStop.setOnClickListener(v -> stopCounting());
    }

    private void startCounting() {
        stopCounting(); // garante que nunca há duas threads a contar
        worker = new Thread(() -> {
            int counter = 0; // "zerar" = começar de novo a cada Start
            while (!Thread.currentThread().isInterrupted()) {
                Log.d(TAG, "tick " + counter++);
                showToast("tick" + counter);
                //Toast.makeText(this, "tick" + counter, Toast.LENGTH_SHORT).show(); - NOTA: chamar isso diretamente na thread faz com toda a aplicação morra.
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Log.d(TAG, "interrompida, a terminar");
                    showToast("Contagem parada.");
                    return; // sai do ciclo da worker
                }
            }
        }, "TickThread");
        worker.start();
    }

    private void stopCounting() {
        if (worker != null) {
            worker.interrupt();
            worker = null;
        }
    }

    private void showToast(String msg) {
        runOnUiThread(() -> {
            if(toast != null) toast.cancel();
            toast = Toast.makeText(this, msg, Toast.LENGTH_SHORT);
            toast.show();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopCounting(); // não deixar a thread viva depois de a actividade morrer
    }
}