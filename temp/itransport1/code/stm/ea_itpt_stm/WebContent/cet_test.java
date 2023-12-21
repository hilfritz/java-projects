package excel_test;

import java.io.File;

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

cet_test {
    String excel_file;

    public cet_test(String file_name) {
        excel_file = file_name;
        try {
            //Workbook workbook = Workbook.getWorkbook(new File("test_file.xls"));
            Workbook workbook = Workbook.getWorkbook(new File(file_name));
            Sheet sheet = workbook.getSheet(0);
            String field1 = null;
            String field2 = null;
            String name = null;
            int value = 0;

            Cell a1 = sheet.getCell(0, 0);
            Cell a2 = sheet.getCell(0, 1);
            Cell b1 = sheet.getCell(1, 0);
            Cell b2 = sheet.getCell(1, 1);

            if (a1.getType() == CellType.LABEL) {
                LabelCell lc = (LabelCell)a1;
                field1 = lc.getString();
            }
            if (a2.getType() == CellType.LABEL) {
                LabelCell lc2 = (LabelCell)a2;
                field2 = lc2.getString();
            }
            if (b1.getType() == CellType.LABEL) {
                LabelCell lc3 = (LabelCell)b1;
                name = lc3.getString();
            }

            if (b2.getType() == CellType.NUMBER) {
                NumberCell nc = (NumberCell)b2;
                value = (int)nc.getValue();
            }
            System.out.println(field1 + "," + field2);
            System.out.println(name + "," + value);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        cet_test cet_test1 = new cet_test(args[0]);
    }

}
