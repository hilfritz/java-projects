package com.rtz.p2p;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FolderUtil {
    private static final Logger LOG = LoggerFactory.getLogger(FolderUtil.class);
    public boolean createFolder(String folderName){
        String currentDirectory = System.getProperty("user.dir");

        // Create a File object representing the "received" folder
        File receivedFolder = new File(currentDirectory, folderName);

        // Check if the folder already exists or create it if it doesn't
        if (!receivedFolder.exists()) {
            boolean created = receivedFolder.mkdir();
            if (created) {
                //System.out.println("The 'received' folder has been created in the current directory.");
                return true;
            } else {
                LOG.error("Failed to create the '"+folderName+"' folder.");
            }
        } else {
            LOG.info("The '"+folderName+"' folder already exists in the current directory.");
        }
        return false;
    }

    public boolean createFolderStructure(String folderPath) {
        try {
            Path path = Paths.get(folderPath);

            // Create directories recursively
            Files.createDirectories(path);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            LOG.error("unable to create folder");
        }
        return false;
    }
    public boolean isFolderExist(String path){
        try{
            File file = new File(path);
            return file.exists() && file.isDirectory();
        }catch (Exception e){
            e.printStackTrace();
        }
        return false;
    }
}
