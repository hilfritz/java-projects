package com.app.psone.data.database;

import android.content.Context;

import com.app.psone.data.database.note.NoteDao;
import com.app.psone.data.database.photo.PhotoDao;

public interface AppDatabase {
    public void init(Context context);

    public NoteDao getNoteDao();
    public PhotoDao getPhotoDao();
}
