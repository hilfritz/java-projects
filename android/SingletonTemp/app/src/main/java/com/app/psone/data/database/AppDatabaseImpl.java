package com.app.psone.data.database;

import android.content.Context;

import com.app.psone.data.database.note.Note;
import com.app.psone.data.database.note.NoteDao;
import com.app.psone.data.database.photo.Photo;
import com.app.psone.data.database.photo.PhotoDao;

import io.objectbox.Box;
import io.objectbox.BoxStore;

public class AppDatabaseImpl implements AppDatabase {
    public static final String NAME = "AppDatabase";
    public static final int VERSION = 1;
    private BoxStore boxStore;
    private Box<Note> noteBox;
    private Box<Photo> photoBox;

    private NoteDao noteDao;
    private PhotoDao photoDao;



    public AppDatabaseImpl(){

    }

    @Override
    public void init(Context context) {
        boxStore = MyObjectBox.builder().androidContext(context).build();
        noteBox = boxStore.boxFor(Note.class);
        photoBox = boxStore.boxFor(Photo.class);
        noteDao = new NoteDao(noteBox);
        photoDao = new PhotoDao(photoBox);

    }

    @Override
    public NoteDao getNoteDao() {
        return noteDao;
    }

    @Override
    public PhotoDao getPhotoDao() {
        return photoDao;
    }

    public BoxStore getBox() {
        return boxStore;
    }
}
