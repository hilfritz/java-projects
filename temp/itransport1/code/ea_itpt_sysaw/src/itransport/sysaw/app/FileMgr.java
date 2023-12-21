package itransport.sysaw.app;

import itransport.sysaw.utils.SYSAWPpty;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - Properties File Manager</p>
 * <p>Description: Static class for SYSAW properties file update, backup and configuration</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20101012  HG     Initial creation
 */
public class FileMgr {

    private static final Logger LOG = Logger.getLogger(FileMgr.class);
    private static final int BUFFER = 1024;
    private static final String zipFileExt = ".zip";

    public static String saveBytesToFile(byte data[], String fileFullPath) {
        File f = createFile(fileFullPath);
        return saveBytesToFile(data, f);
    }

    public static String saveBytesToFile(byte data[], String parent, String fileName) {
        File f = createFile(parent, fileName);
        return saveBytesToFile(data, f);
    }

    public static String saveBytesToFile(byte data[], String parent, String fileName, boolean appendDate) {
        File f = createFile(parent, fileName);
        return saveBytesToFile(data, f);
    }

    public static byte[] getBytesFromFile(String fileName) {
        byte[] bytes = null;
        File f = new File(fileName);
        if (f.exists()) {
            InputStream is = null;
            try {
                is = new FileInputStream(f);
                long length = f.length();
                if (length > Integer.MAX_VALUE) {
                    LOG.info("File with large size found. File length in bytes:" + length);
                }
                bytes = new byte[(int) length];
                int offset = 0;
                int numRead = 0;
                while (offset < bytes.length && (numRead = is.read(bytes, offset, bytes.length - offset)) >= 0) {
                    offset += numRead;
                }
                if (offset < bytes.length) {
                    throw new IOException("Could not completely read file " + f.getName());
                }
                is.close();
                return bytes;
            } catch (IOException ex) {
                LOG.error("Error while converting file to bytes." + ex.getMessage());
            } finally {
                try {
                    is.close();
                } catch (IOException ex) {
                    LOG.warn("Exception while closing input stream." + ex.getMessage());
                }
            }
        }
        return bytes;
    }

    public static boolean deleteFile(String fileFullPath) {
        File f = new File(fileFullPath);
        return f.delete();
    }

    public static Set<String> getStringFromFile(String fileName) {
        Set<String> strSet = new HashSet<String>();
        File f = new File(fileName);
        if (!f.exists()) {
            LOG.warn("File not found:" + fileName);
            return strSet;
        }
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(f));
            String line = br.readLine();
            while (line != null) {
                strSet.add(line.trim());
                line = br.readLine();
            }
        } catch (IOException ex) {
            LOG.error("Error while reading file:" + ex.getMessage());
            strSet.clear();
        } finally {
            try {
                br.close();
            } catch (Exception ex) {
                LOG.warn("Exception while closing BufferedReader:" + ex.getMessage());
            }
            return strSet;
        }
    }

    private static String saveBytesToFile(byte data[], File f) {
        try {
            BufferedOutputStream output = new BufferedOutputStream(new FileOutputStream(f));
            output.write(data, 0, data.length);
            output.flush();
            output.close();
        } catch (Exception e) {
            LOG.error("Failed to save bytes to file:" + e.getMessage());
            return null;
        }
        return f.getAbsolutePath();
    }

    private static File createFile(String parent, String fileName) {
        File parentDir = new File(parent);
        if (!parentDir.exists()) {
            parentDir.mkdirs();
        }
        return new File(parent, fileName);
    }

    private static File createFile(String filePath) {
        File f = new File(filePath);
        File dirParent = f.getParentFile();
        if (!dirParent.exists()) {
            dirParent.mkdirs();
        }
        if (!f.exists()) {
            try {
                f.createNewFile();
            } catch (IOException ex) {
                f = null;
                LOG.error("Create file " + f.getAbsolutePath() + " failed:" + ex.getMessage());
            }
        }
        return f;
    }

    public static String now() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat(SYSAWPpty.pptyNamingFormat);
        return sdf.format(cal.getTime());
    }

    public static String today() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd");
        return sdf.format(cal.getTime());
    }

    /**
     * @param source file path of the file to be compressed
     * @param destParentFolder folder to place the zippied file
     * * @param destFileName name of the output zippped file
     */
    public static String zip(String source, String destParentFolder, String destFileName) {
        File destFile = new File(destParentFolder);
        File sourceFile = new File(source);
        if (!destFile.isDirectory()) {
            destParentFolder = sourceFile.getParent();
            LOG.warn("Invalid folder name. Using default output folder: " + destParentFolder);
        }
        if (!destFileName.endsWith(zipFileExt)) {
            destFileName = destFileName + zipFileExt;
        }
        File f = new File(destParentFolder, destFileName);
        if (f.exists()) {
            f.delete();
        }
        String output = f.getAbsolutePath();
        if (sourceFile.isDirectory()) {
            zipFolder(source, output);
        } else {
            zipFile(source, output);
        }
        return output;
    }

    private static boolean zipFolder(String srcFolder, String destZipFile) {
        ZipOutputStream zip = null;
        FileOutputStream fileWriter = null;
        boolean result = true;
        //create zip output stream and destination file
        try {
            fileWriter = new FileOutputStream(destZipFile);
            zip = new ZipOutputStream(fileWriter);
        } catch (Exception e) {
            LOG.error("Exception encountered when trying to create "
                    + " zip output file:" + e.toString());
            result = false;
        }
        if (result) {
            result = addFolderToZip("", srcFolder, zip);
        }
        //close zip output stream
        try {
            zip.flush();
            zip.close();
        } catch (Exception e) {
            LOG.warn("Exception encountered when trying to close "
                    + " zip output stream:" + e.toString());
        }
        return true;
    }

    /**
     * Function to compress a file. Set successful = false if there is no
     * exception encountered during compression.
     * @param srcFile absolute path of file to be compressed
     * @param destZipFile zip output file
     */
    private static boolean zipFile(String srcFile, String destZipFile) {
        boolean result = true;
        ZipOutputStream zip = null;
        FileOutputStream fileWriter = null;
        //create zip output stream and destination file
        try {
            fileWriter = new FileOutputStream(destZipFile);
            zip = new ZipOutputStream(fileWriter);
        } catch (Exception e) {
            LOG.warn("Exception encountered when trying to create "
                    + " zip output file:" + e.toString());
            result = false;
        }
        //start to zip a single file
        if (result) {
            result = addFileToZip("", srcFile, zip);
        }
        //close zip and file output stream
        try {
            zip.flush();
            fileWriter.flush();
            zip.close();
            fileWriter.close();
        } catch (Exception e) {
            LOG.warn("Exception encountered when trying to close "
                    + " zip output stream:" + e.toString());
        }
        return result;
    }

    /**Function to write source file into zip. If the source file is a folder,
     * call "addFolderToZip" to add all files in the folder to zip output stream
     * @param path relative path of the folder/file in zipped file, relative to
     * the root archive
     * @param srcFile absolute path of file to be zipped
     * @param zip zip output stream to generate zip file
     */
    private static boolean addFileToZip(String path, String srcFile, ZipOutputStream zip) {
        boolean result = true;
        File f = new File(srcFile);
        if (f.isDirectory()) {
            addFolderToZip(path, srcFile, zip);
        } else {
            byte[] buf = new byte[BUFFER];
            int len;
            try {
                FileInputStream in = new FileInputStream(srcFile);
                zip.putNextEntry(new ZipEntry(path + "/" + f.getName()));
                while ((len = in.read(buf)) > 0) {
                    zip.write(buf, 0, len);
                }
            } catch (Exception e) {
                LOG.error("Failed to add file " + f.getName()
                        + " into zip:" + e.toString());
                result = false;
            }
        }
        return result;
    }

    /**
     * add the srcFolder to the zip stream
     * @param path relative path of the folder/file in zipped file, relative to
     * the root archive
     * @param srcFile absolute path of file to be zipped
     * @param zip zip output stream to generate zip file
     */
    private static boolean addFolderToZip(String path, String srcFolder, ZipOutputStream zip) {
        boolean result = true;
        try {
            File folder = new File(srcFolder);
            String fileList[] = folder.list();
            for (int i = 0; i < fileList.length; i++) {
                addFileToZip(path + "/" + folder.getName(), srcFolder + "/" + fileList[i], zip);
            }
        } catch (Exception e) {
            LOG.error("Failed to list files in  " + srcFolder);
            result = false;
        }
        return result;
    }
}
