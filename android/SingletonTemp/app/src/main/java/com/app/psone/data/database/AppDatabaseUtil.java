package com.app.psone.data.database;
import android.content.Context;

import com.app.psone.R;
import com.app.psone.util.DateUtil;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import io.objectbox.Box;
import io.objectbox.BoxStore;

public class AppDatabaseUtil {
    public static void exportDatabase(Context context, BoxStore boxStore) {
        // Step 1: Iterate over all entity types and copy entities to a list
        List<Object> allEntities = getAllEntities(boxStore);

        // Step 2: Serialize the list of entities to a file
        serializeToFile(context, allEntities);
    }

    private static List<Object> getAllEntities(BoxStore boxStore) {
        List<Object> allEntities = new ArrayList<>();

        // Iterate over all entity classes
        for (Class<?> entityClass : boxStore.getAllEntityClasses()) {
            Box<?> box = boxStore.boxFor(entityClass);

            // Copy entities to the list
            allEntities.addAll(box.getAll());
        }

        return allEntities;
    }

    private static void serializeToFile(Context context, List<Object> entities) {
        try {
            String filename = context.getString(R.string.app_name)+"_objectboxdb_backup_"+ DateUtil.dateToFilenameString(new Date());
            // Define the destination file
            File destFile = new File(context.getExternalFilesDir(null), filename);

            // Create ObjectOutputStream to serialize the list to a file
            try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(destFile))) {
                // Write the list to the file
                objectOutputStream.writeObject(entities);
            }

            // Notify the user or perform any other actions as needed
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
