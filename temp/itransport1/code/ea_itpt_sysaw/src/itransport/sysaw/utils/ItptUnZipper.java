package itransport.sysaw.utils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * This class implements Java Zip function for file de-compression.
 */
public class ItptUnZipper {

    private String source, destFolder;
    private boolean successful;
    private final int BUFFER = 1024;

    /**
     * Constructor
     * @param source the path of a zipped file to be de-compressed
     * @param destFolder the path of destination folder to put unzipped files
     */
    public ItptUnZipper(String source, String destFolder) {
        this.source = source;
        this.destFolder = destFolder;
        this.successful = true;
    }

    /**
     * Function to prepare for file unzip. This function checks if there is any
     * existing folder with the same name as specified by "destFolder". A recusive
     * function is called to delete the folder if the folder already exists, followed
     * by a function to start unzipping the file.
     */
    public boolean startUnZip() {
        if (source.endsWith(".zip")) {
            System.out.println("Start extracting file from " + source);
            try {
                ZipFile fileToUnzip = new ZipFile(source);
                File outputFolder = new File(destFolder);
                if (!outputFolder.exists()) {
                    this.createDir(outputFolder);
                } else if (outputFolder.exists()) {
                    if (outputFolder.isDirectory()) {
                        System.out.println(destFolder + " already exits. "
                                + "Starting to overwrite this folder.");
                        this.deleteFile(outputFolder);
                        outputFolder.delete();
                    }
                    this.createDir(outputFolder);
                }
                for (Enumeration e = fileToUnzip.entries(); e.hasMoreElements();) {
                    ZipEntry entry = (ZipEntry) e.nextElement();
                    unZipEntry(fileToUnzip, entry, outputFolder);
                }
            } catch (Exception e) {
                System.err.println("Exception countered while extracting file "
                        + source + " \n" + e.toString());
                successful = false;
            }
        } else {
            System.err.println("Non-zipped file found. This function can only"
                    + " de-compress zipped files. Please retry.");
            successful = false;
        }
        return successful;
    }

    /**
     * This function upzip a folder recursively.
     * @param zipfile the zipped file to be de-compressed
     * @param entry a ZipEntry object from the zip file to be decompressed
     */
    private void unZipEntry(ZipFile zipfile, ZipEntry entry, File outputFolder) {
        if (entry.isDirectory()) {
            createDir(new File(outputFolder, entry.getName()));
        } else {
            File outputFile = new File(outputFolder, entry.getName());
            if (!outputFile.getParentFile().exists()) {
                createDir(outputFile.getParentFile());
            }
            BufferedInputStream inputStream = null;
            BufferedOutputStream outputStream = null;
            try {
                inputStream = new BufferedInputStream(zipfile.getInputStream(entry));
                int count;
                byte data[] = new byte[BUFFER];
                FileOutputStream fos = new FileOutputStream(outputFile);
                outputStream = new BufferedOutputStream(fos, BUFFER);
                while ((count = inputStream.read(data, 0, BUFFER)) != -1) {
                    outputStream.write(data, 0, count);
                }
            } catch (Exception e) {
                System.err.println(e.toString());
            }

            try {
                outputStream.close();
                inputStream.close();
            } catch (IOException e) {
                successful = false;
                System.err.println(e.toString() + "Exception in extracting "
                        + entry.getName());
            }
        }
    }

    /**
     * This function creates an empty directory.
     * @param dir path of the folder be to created.
     */
    private void createDir(File dir) {
        try {
            dir.mkdir();
        } catch (Exception e) {
            System.err.println(e.toString() + "Failed to create folder at"
                    + dir.getAbsolutePath());
            successful = false;
        }
    }

    /**
     * This function deletes a folder recursively
     * @param fileToBeDeleted the file to be deleted.
     */
    private void deleteFile(File fileToBeDeleted) {
        if (!fileToBeDeleted.isDirectory()) {
            fileToBeDeleted.delete();
        } else {
            //file is empty directory, delete it directly
            if (fileToBeDeleted.list().length == 0) {
                fileToBeDeleted.delete();
            } else {
                //file is non-empty directory, list all files and delete file
                //one by one
                this.addFileToBeDeleted(fileToBeDeleted.listFiles());
            }
        }
    }

    /**
     * This function add all files to be deleted and then call the
     * "deleteFile function to delete the files one by one.
     * @param fileToBeDeleted the file to be deleted.
     */
    private void addFileToBeDeleted(File[] fileList) {
        for (int i = 0; i < fileList.length; i++) {
            this.deleteFile(fileList[i]);
        }
    }
}
