package itransport.stm;

import java.io.File;

import java.applet.*;

import itransport.stm.*;

import jxl.*;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author vera jin xin
 * @version 1.0
 */
public class

ExtManual {
    String excel_file = null;
    String SurveyLoc = null;
    String AssignNo = null;
    String SurveyDate = null;
    String field1 = null;

    public ExtManual() {
        super();
    }

    public void setfile(String file_name) {
        this.excel_file = file_name;
    }

    public String getSurveyLoc() {
        return this.SurveyLoc;
    }

    public String getAssignNo() {
        return this.AssignNo;
    }

    public String getSurveyDate() {
        return this.SurveyDate;
    }


    public int extract_file(String file_name) {
        int wrongFileFlag = 0;

        // used for 10.66.19.213
        //excel_file = "E:\\OraHome1\\reports\\j2ee\\reports_ids\\web\\examples\\Tools\\upload\\tm\\Manual_Count\\";

        // used for 10.66.19.12
        //excel_file = "c:\\oracle\\ora9IDS\\reports\\j2ee\\reports_ids\\web\\examples\\Tools\\upload\\tm\\Manual_Count\\";

        //excel_file = "/examples/Tools/upload/tm/Manual_Count/";
        //excel_file = "http://10.66.19.213:8888/reports/examples/Tools/upload/tm/Manual_Count/";

        excel_file = SMconstant.MANUALCOUNT_UPLOAD_SERVER_DIRECTOR;
        excel_file = excel_file.concat(file_name);
        System.out.println("Mcount: " + excel_file);

        try {
            Workbook workbook = Workbook.getWorkbook(new File(excel_file));
            Sheet sheet = workbook.getSheet(0);

            String name = null;
            int value = 0;

            Cell a1 = sheet.getCell(0, 5);
            Cell a2 = sheet.getCell(7, 5);
            Cell b1 = sheet.getCell(0, 8);
            //Cell b2 = sheet.getCell(1,1);

            if (a1.getType() == CellType.LABEL) {
                LabelCell lc = (LabelCell)a1;
                SurveyLoc = lc.getString();
                //if((SurveyLoc == null) || !(SurveyLoc.substring(0,8).equals("Location")))	wrongFileFlag = 1;
            } else {
                wrongFileFlag = 1;
            }
            if (a2.getType() == CellType.LABEL) {
                LabelCell lc2 = (LabelCell)a2;
                AssignNo = lc2.getString();
            } else if (a2.getType() == CellType.NUMBER) {
                NumberCell nc = (NumberCell)a2;
                value = (int)nc.getValue();
                AssignNo = "" + value;
            }


            if (b1.getType() == CellType.LABEL) {
                LabelCell lc3 = (LabelCell)b1;
                SurveyDate = lc3.getString();
            }

            System.out.println("Loc: " + SurveyLoc + ", AssNo: " + AssignNo + 
                               ",Date: " + SurveyDate);

            /* if (b2.getType() == CellType.NUMBER)
      {
        NumberCell nc = (NumberCell) b2;
        value=(int)nc.getValue();
      }*/

            /*	
	Cell a1;
	Cell[][] mycell;
	LabelCell myLable;
	NumberCell myNumber;
	LabelCell  lc;
	NumberCell nc;
		
	// get total rows
	i=1; foundend=0;
	while((i<1000) && (foundend==0)){
		try{
			a1 = sheet.getCell(0, i);
			if(a1.getType() == CellType.LABEL){
				lc = (LabelCell) a1;		// converted to lable
				temp = lc.getString();		// stored as string
			}
			else if(a1.getType() == CellType.NUMBER){
				nc = (NumberCell) a1;		// converted to lable
				value = (int)nc.getValue();
				temp = "" + value;		// stored as string
			}		
			System.out.println("i: " + i + "  row :" + temp + "<br>");
			i++;
		}catch(Exception e){
			foundend = 1;
			TotalRows = i;
		}
    }
	
	mycell = new Cell[TotalRows][];
	for(i=0; i<TotalRows; i++){
		mycell[i] = new Cell[14];
	}

	rowdata = new String[TotalRows][];
	for(i=0; i<TotalRows; i++){
		rowdata[i] = new String[14];
	}
*/

            // show first row for all label descriptions
            /*for(i=0; i<14; i++){
		mycell[i] = sheet.getCell(i, 0);		// get 1st row from the file
		if(mycell[i].getType() == CellType.LABEL){
			myLable = (LabelCell) mycell[i];		// converted to lable
			myfield[i] = myLable.getString();		// stored as string
		}
	}*/

            /*	for(i=0; i<TotalRows; i++){
		System.out.println("i: " + i + "<br>");
		for(j=0; j<14; j++){
			mycell[i][j] = sheet.getCell(j, i);		// get 1st row from the file
			if(mycell[i][j].getType() == CellType.LABEL){
				myLable = (LabelCell) mycell[i][j];		// converted to lable
				rowdata[i][j] = myLable.getString();		// stored as string
			}
			else if(mycell[i][j].getType() == CellType.NUMBER){
				myNumber = (NumberCell) mycell[i][j];		// converted to lable
				value = (int)myNumber.getValue();
				rowdata[i][j] = "" + value;		// stored as string
			}
			System.out.println("j: " + j + "  :" + rowdata[i][j] + "<br>");
		}		
	}
*/


            //return (String)field1;
            return (wrongFileFlag);

        } catch (Exception e) {

            e.printStackTrace();
            return (1);
        }
        //return (String)field1;

    }

}
