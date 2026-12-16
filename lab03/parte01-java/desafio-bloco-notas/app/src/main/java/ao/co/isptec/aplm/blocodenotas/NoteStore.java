package ao.co.isptec.aplm.blocodenotas;

import java.util.ArrayList;

public class NoteStore {
    private static final ArrayList<Note> NOTES = new ArrayList<>();

    public static ArrayList<Note> getNotes() {
        return NOTES;
    }
}