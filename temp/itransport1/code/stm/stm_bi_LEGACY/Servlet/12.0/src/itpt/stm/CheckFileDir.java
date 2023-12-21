package itpt.stm;

import java.io.*;

import java.util.*;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author vera jin xin
 * @version 1.0
 */
public class

CheckFileDir {
    File[] file_list;
    File directory;
    String[] FileInDir;
    String[] FileDate;
    int TotFileInDir;

    public CheckFileDir() {
        super();
    }

    public String[] getFileInDir() {
        return this.FileInDir;
    }

    public String[] getFileDate() {
        return this.FileDate;
    }

    public int getTotFileInDir() {
        return this.TotFileInDir;
    }

    public void check_filedir(String dirname) 
    {
        file_list = null;
        //file=null;
        SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
        TimeZone.setDefault(stz);
        Calendar cal = Calendar.getInstance();

        FileInDir = new String[100];
        FileDate = new String[100];

        //directory = new File(".\\src\\excel_test");
        directory = new File(dirname);
        file_list = directory.listFiles();

        int currYer, currMon, currDay;
        String tempday = "", tempmon = "";
        String fdate = null;

        String f_name_date = null;

        System.out.println("*****************************************************");
        for (int i = 0; file_list != null && i < file_list.length; i++) 
        {
            cal.setTime(new Date(file_list[i].lastModified()));
            tempday = "";
            tempmon = "";

            currYer = cal.get(Calendar.YEAR);
            currMon = cal.get(Calendar.MONTH);
            currDay = cal.get(Calendar.DAY_OF_MONTH);

            currMon = currMon + 1;

            if (currMon < 10)
                tempmon = "0";
            tempmon = tempmon.concat("" + currMon);
            System.out.println("tempmon: " + tempmon);

            if (currDay < 10)
                tempday = "0";
            tempday = tempday.concat("" + currDay);
            System.out.println("tempday: " + tempday);

            fdate = "" + currYer;
            fdate = fdate.concat("" + tempmon);
            fdate = fdate.concat("" + tempday);

            f_name_date = fdate;

            /*f_name_date=Integer.toString(cal.get(Calendar.YEAR))+
					Integer.toString(1+cal.get(Calendar.MONTH))+
					Integer.toString(cal.get(Calendar.DAY_OF_MONTH));
		*/
            FileInDir[i] = file_list[i].getName();
            FileDate[i] = f_name_date;
            System.out.println(file_list[i].getName() + " last modified on:" + 
                               f_name_date);
            TotFileInDir = i;
        }
    }
    /*public static void main(String[] args) {
    jfile_test jfile_test1 = new jfile_test();
  }*/

}
