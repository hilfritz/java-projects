package com.app.psone.data.database.photo;

import java.util.List;

import io.objectbox.Box;

public class PhotoDao {

    private Box<Photo> box;

    public PhotoDao(Box<Photo> box) {
        this.box = box;
    }

    public void add(String content) {
        Photo photo = new Photo(content);
        box.put(photo);
    }

    public List<Photo> getAll() {
        return box.query().orderDesc(Photo_.id).build().find();
        //return box.getAll();
    }
}