package ao.co.isptec.aplm.blocodenotas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class CreateNoteActivity extends AppCompatActivity {

    public static final String EXTRA_TITLE = "note_title";
    public static final String EXTRA_TEXT = "note_text";

    private EditText etTitle;
    private EditText etText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_note);
        etTitle = findViewById(R.id.etTitle);
        etText = findViewById(R.id.etText);
    }

    public void okPressed(View view) {
        String title = etTitle.getText().toString().trim();
        if (title.isEmpty()) {
            etTitle.setError("Escreva um título");
            return;
        }
        Intent data = new Intent();
        data.putExtra(EXTRA_TITLE, title);
        data.putExtra(EXTRA_TEXT, etText.getText().toString());
        setResult(RESULT_OK, data);
        finish();
    }

    public void cancelPressed(View view) {
        setResult(RESULT_CANCELED);
        finish();
    }
}