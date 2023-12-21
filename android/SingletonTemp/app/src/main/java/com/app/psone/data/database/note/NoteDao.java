package com.app.psone.data.database.note;
import java.util.List;

import io.objectbox.Box;


public class NoteDao {
    private Box<Note> noteBox;

    public NoteDao(Box<Note> noteBox) {
        this.noteBox = noteBox;
    }

    public void addNote(String content) {
        Note note = new Note("",content);
        noteBox.put(note);
    }
    public void addNote(Note note) {

        noteBox.put(note);
    }
    public List<Note> getAllNotes() {
        return noteBox.getAll();
    }
}