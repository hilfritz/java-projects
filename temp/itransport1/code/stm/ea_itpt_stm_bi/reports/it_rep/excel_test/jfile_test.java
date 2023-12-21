package excel_test;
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

public class jfile_test {
  File[] file_list;
  File directory;
  public jfile_test() {
    file_list=null;
    file=null;
    SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
    TimeZone.setDefault(stz);
    Calendar cal = Calendar.getInstance();

    directory = new File(".\\src\\excel_test");
    file_list= directory.listFiles();
    String f_name_date=null;

    for(int i=0;i<file_list.length;i++){
      cal.setTime(new Date(file_list[i].lastModified()));
      f_name_date=Integer.toString(cal.get(Calendar.YEAR))+Integer.toString(1+cal.get(Calendar.MONTH))+Integer.toString(cal.get(Calendar.DAY_OF_MONTH));
      System.out.println(file_list[i].getName()+"last modified on:"+f_name_date);
    }
  }
  public static void main(String[] args) {
    jfile_test jfile_test1 = new jfile_test();
  }

}