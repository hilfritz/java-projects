/**
 * @File name:	CopyBinaryFile.java
 * @Project name:	TI-HUB
 * This class is used to copy one file (added by DongYun on 20000131)
 * @author:	Wang Dong Yun
 */
package itransport.stm;

import java.io.*;

/** copying of binary files */
public class

CopyBinaryFile {

    /**
     * copy one file
     *@param String sourceFile -- the source file
     *@param String destFile -- destination file
     */
    public static void copy(String sourceFile, String destFile) {
        FileInputStream dis;
        FileOutputStream dos;

        try {
            dis = new FileInputStream(sourceFile);
            dos = new FileOutputStream(destFile);
            byte[] buffer = new byte[1024];
            int readLen = dis.read(buffer);
            while (readLen != -1) {
                dos.write(buffer, 0, readLen);
                readLen = dis.read(buffer);
            }
            dis.close();
            dos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        dis = null;
        dos = null;
    }
}
