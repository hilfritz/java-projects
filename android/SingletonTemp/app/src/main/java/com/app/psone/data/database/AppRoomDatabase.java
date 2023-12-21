package com.app.psone.data.database;


import com.app.psone.data.database.note.Note;
import com.app.psone.data.database.note.NoteDao;
import com.app.psone.data.database.photo.Photo;
import com.app.psone.data.database.photo.PhotoDao;


public abstract class AppRoomDatabase{
    public abstract NoteDao noteDao();
    public abstract PhotoDao photoDao();
}