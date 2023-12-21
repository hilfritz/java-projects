package com.app.psone.data.database.photo;

import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;

@Entity
public class Photo {
    public static final String TABLE_NAME = "photos";
    @Id(assignable = true)
    public long id = 0;

    public String url;

    public Photo() {
    }

    public Photo(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public long getId() {
        return id;
    }
}
