/**
 * @File name:	deleteFile.java
 * @Project name:	TI-HUB
 * This class is used to delete some files in the specified directory (created by DongYun on 20000128).
 * @author:	Wang Dong Yun
 */

package


itransport.stm;

import java.io.*;

public class DeleteFile {
    /*public static void main(String[] argv)
  {
	delete(argv[0],argv[1]);
  }*/

    /**
     * delete some files
     *@param String dir -- the directory in which some files will be deleted
     *@param String filter -- files which will be deleted is filter*.jpg
     */
    public static
    //public static void delete(String dir, String filter)
    void delete(String filename) {
        File file;

        try {
            file = new File(filename);
            file.delete();
        } catch (Exception e) {
            e.printStackTrace();
        }
        file = null;
        /*File a_file, file;
	String[] file_list;
		
	try
	{
		a_file = new File(dir);
		file_list = a_file.list();
		for (int i=0;i<file_list.length;i++)
		{
			if ((file_list[i].length() == 12) && (file_list[i].substring(0,4)).equals(filter) && (file_list[i].indexOf(".jpg") != 0))
			{
				file = new File(dir,file_list[i]);
				file.delete();
			}
		}		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	a_file = null;
	file = null;
	file_list = null;
	*/
    }
}
