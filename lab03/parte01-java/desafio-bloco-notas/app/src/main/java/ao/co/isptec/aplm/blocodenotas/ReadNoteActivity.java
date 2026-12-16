package ao.co.isptec.aplm.blocodenotas;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReadNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_read_note);

        ((TextView) findViewById(R.id.tvTitle))
                .setText(getIntent().getStringExtra(CreateNoteActivity.EXTRA_TITLE));
        ((TextView) findViewById(R.id.tvText))
                .setText(getIntent().getStringExtra(CreateNoteActivity.EXTRA_TEXT));
    }
}