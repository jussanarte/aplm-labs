package ao.co.isptec.aplm.todolist;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<String> tarefas;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editTarefa = findViewById(R.id.edit_tarefa);
        ListView listaTarefas = findViewById(R.id.lista_tarefas);

        // 1. Os dados: uma lista de strings
        tarefas = new ArrayList<>();

        // 2. O adapter liga os dados ao ListView, usando o layout de cada linha
        adapter = new ArrayAdapter<>(this, R.layout.item_tarefa, tarefas);
        listaTarefas.setAdapter(adapter);

        // 3. Capturar a tecla Enter no EditText
        editTarefa.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() == KeyEvent.ACTION_DOWN
                        && keyCode == KeyEvent.KEYCODE_ENTER) {
                    String texto = editTarefa.getText().toString().trim();
                    if (!texto.isEmpty()) {
                        tarefas.add(0, texto);          // posição 0 = topo
                        adapter.notifyDataSetChanged(); // avisa o ListView
                        editTarefa.setText("");
                    }
                    return true; // evento tratado
                }
                return false;
            }
        });
    }
}