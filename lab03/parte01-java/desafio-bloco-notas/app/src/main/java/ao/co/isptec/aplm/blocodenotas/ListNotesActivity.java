package ao.co.isptec.aplm.blocodenotas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListNotesActivity extends AppCompatActivity {

    private final ArrayList<String> titles = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    private final ActivityResultLauncher<Intent> createLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String title = result.getData().getStringExtra(CreateNoteActivity.EXTRA_TITLE);
                    String text = result.getData().getStringExtra(CreateNoteActivity.EXTRA_TEXT);
                    NoteStore.getNotes().add(new Note(title, text));
                    refreshList();
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listNotes);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titles);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Note note = NoteStore.getNotes().get(position);
            Intent intent = new Intent(this, ReadNoteActivity.class);
            intent.putExtra(CreateNoteActivity.EXTRA_TITLE, note.getTitle());
            intent.putExtra(CreateNoteActivity.EXTRA_TEXT, note.getText());
            startActivity(intent);
        });

        refreshList();
    }

    public void newNotePressed(View view) {
        createLauncher.launch(new Intent(this, CreateNoteActivity.class));
    }

    private void refreshList() {
        titles.clear();
        for (Note n : NoteStore.getNotes()) {
            titles.add(n.getTitle());
        }
        adapter.notifyDataSetChanged();
    }
}