package com.app.psone.data.database.note;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;

@Entity
public class Note {
    public static final String TABLE_NAME = "notes";
    @Id(assignable = true)
    public long id;

    public String title;
    public String content;
    public Note() {
    }
    public Note(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
