package itransport.image;

import java.io.File;

public class deleteFile
{

    public deleteFile()
    {
    }

    public static void main(String argv[])
    {
        deleteImage(argv[0], argv[1]);
    }

    public static boolean deleteImage(String dir, String fileName)
    {
        File a_file = null;
        File file = null;
        File newFile = null;
        String file_list[] = null;
        String filter = null;
        boolean ret = false;
        try
        {
            newFile = new File(dir, fileName);
            if(newFile.exists())
            {
                filter = fileName.substring(0, fileName.indexOf(".") - 4);
                a_file = new File(dir);
                file_list = a_file.list();
                for(int i = 0; i < file_list.length; i++)
                {
                    if(file_list[i].indexOf(".jpg") != -1 && file_list[i].substring(0, file_list[i].indexOf(".") - 4).equals(filter) && !file_list[i].equals(fileName))
                    {
                        file = new File(dir, file_list[i]);
                        file.delete();
                    }
                }

                ret = true;
            } else
            {
                ret = false;
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
            ret = false;
        }
        a_file = null;
        file = null;
        newFile = null;
        file_list = null;
        filter = null;
        return ret;
    }
}
