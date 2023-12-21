package itransport.stm;

import java.io.File;

import java.applet.*;

import jxl.*;

import java.util.Date.*;
import java.util.TimeZone;

import java.text.*;

import itransport.stm.*;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author vera jin xin
 * @version 1.0
 */
public class

ExtGlide {
    String field1 = null;
    String field2 = null;
    String name = null;
    String myfile_name = null;
    String myfull_path = null;
    String sdate = null;
    int value = 0;
    int wrongFileFlag = 0;
    String excel_file = "";
    String[] myfield;
    int TotalRows = 0;
    String[][] rowdata;


    public ExtGlide() {
        super();
    }

    public void setfile(String file_name) {
        this.excel_file = file_name;
    }

    public String getfield() {
        return this.field1;
    }

    public String[][] getrow() {
        return this.rowdata;
    }

    public String getfile_name() {
        return this.myfile_name;
    }

    public int getTotal_Rows() {
        return this.TotalRows;
    }

    public String getfullpath() {
        return this.myfull_path;
    }

    public String extract_Date(String fullpath_filename) {
        String temp = null;
        try {
            Workbook workbook = 
                Workbook.getWorkbook(new File(fullpath_filename));
            Sheet sheet = workbook.getSheet(0);
            Cell a1;
            LabelCell lc;

            a1 = sheet.getCell(1, 1);
            if (a1.getType() == CellType.LABEL) {
                lc = (LabelCell)a1; // converted to lable
                temp = lc.getString(); // stored as string
                if (temp != null)
                    sdate = temp;
            } else {
                wrongFileFlag = 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sdate;
    }

    public int extract_file(String file_name) {
        //excel_file = file_name;
        int i, j, m;
        int value, foundend;
        String temp = null;
        String xstr = null;

        myfile_name = file_name;

        //excel_file = "e:\\upload\\glide\\";
        //excel_file = "c:\\oracle\\ora9IDS\\reports\\j2ee\\reports_ids\\web\\examples\\Tools\\upload\\glide\\";
        excel_file = SMconstant.GLIDE_UPLOAD_SERVER_DIRECTOR;
        excel_file = excel_file.concat(file_name);
        myfull_path = excel_file;

        System.out.println("excel: " + excel_file);

        try {
            Workbook workbook = Workbook.getWorkbook(new File(excel_file));
            Sheet sheet = workbook.getSheet(0);


            Cell a1;
            Cell[][] mycell;
            LabelCell myLable;
            NumberCell myNumber;
            //TimeCell myTime;
            DateCell myDate;
            LabelCell lc;
            NumberCell nc;

            a1 = sheet.getCell(7, 0);
            if (a1.getType() == CellType.LABEL) {
                lc = (LabelCell)a1; // converted to lable
                temp = lc.getString(); // stored as string
                if ((temp == null) || (!temp.equals("Others")))
                    wrongFileFlag = 1;
            } else {
                wrongFileFlag = 1;
            }


            //String stringa1 = a1.getContents(); 
            if (wrongFileFlag == 0) {
                // get total rows based on column 0
                i = 1;
                foundend = 0;
                while ((i < 1000) && (foundend == 0)) {
                    try {
                        temp = "";
                        a1 = sheet.getCell(0, i);
                        if (a1.getType() == CellType.LABEL) {
                            lc = (LabelCell)a1; // converted to lable
                            temp = lc.getString(); // stored as string
                        } else if (a1.getType() == CellType.NUMBER) {
                            nc = (NumberCell)a1; // converted to lable
                            value = (int)nc.getValue();
                            temp = "" + value; // stored as string
                        }
                        //System.out.println("i: " + i + "  len: " + temp.length() + "<br>");
                        if ((temp == null) || (temp.length() < 5)) {
                            foundend = 1;
                            TotalRows = i;
                        }
                        i++;
                    } catch (Exception e) {
                        foundend = 1;
                        TotalRows = i;
                    }
                }

                mycell = new Cell[TotalRows][];
                for (i = 0; i < TotalRows; i++) {
                    mycell[i] = new Cell[20];
                }

                rowdata = new String[TotalRows][];
                for (i = 0; i < TotalRows; i++) {
                    rowdata[i] = new String[20];
                }


                // show first row for all label descriptions
                /*for(i=0; i<14; i++){
		mycell[i] = sheet.getCell(i, 0);		// get 1st row from the file
		if(mycell[i].getType() == CellType.LABEL){
			myLable = (LabelCell) mycell[i];		// converted to lable
			myfield[i] = myLable.getString();		// stored as string
		}
	}*/

                //TimeZone gmtZone = TimeZone.getTimeZone("GMT");
                SimpleDateFormat format = new SimpleDateFormat("dd MMM yyyy");
                //format.setTimeZone(gmtZone);
                //DateCell dateCell = .... 
                //String dateString = format.format(dateCell.getDate());


                for (i = 0; i < TotalRows; i++) {
                    System.out.println("i: " + i + "<br>");
                    for (j = 0; j < 16; j++) {
                        mycell[i][j] = 
                                sheet.getCell(j, i); // get 1st row from the file
                        if (mycell[i][j].getType() == CellType.LABEL) {
                            myLable = 
                                    (LabelCell)mycell[i][j]; // converted to lable
                            rowdata[i][j] = 
                                    myLable.getString(); // stored as string
                        } else if (mycell[i][j].getType() == CellType.NUMBER) {
                            myNumber = (NumberCell)mycell[i][j];
                            value = (int)myNumber.getValue();
                            rowdata[i][j] = "" + value; // stored as string
                        }
                        /*else if(mycell[i][j].getType() == CellType.DATE){
				myDate = (DateCell) mycell[i][j];		// converted to lable
				//xstr = "" + myDate.getDate();
				xstr = format.format(myDate.getDate());
				rowdata[i][j] = xstr;		// stored as string
				//System.out.println("date: " + xstr + "<br>");
			}*/
                        else {
                            rowdata[i][j] = mycell[i][j].getContents();
                        }
                        if ((i == 1) && (j == 1)) {
                            sdate = rowdata[i][j];
                            System.out.println("date: " + sdate + "<br>");
                        }
                        //System.out.println("j: " + j + "  :" + rowdata[i][j] + "<br><br>");
                    }
                }
            } // if(wrongFileFlag == 0){


            //return (String)field1;
            return wrongFileFlag;

        } catch (Exception e) {
            e.printStackTrace();
        }
        //return (String)field1;
        return 1;
    }

}
