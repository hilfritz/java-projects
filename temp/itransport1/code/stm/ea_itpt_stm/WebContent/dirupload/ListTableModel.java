package dirupload;

import javax.swing.table.AbstractTableModel;
import java.util.Vector;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class ListTableModel extends AbstractTableModel{
         private boolean DEBUG = false;

         private String[] columnNames = {"File Name",
                                         "Replace Old",
                                         "Survey Date(dd/mm/yy)",
                                         "Uploading Status","Seq No"};

         protected Vector tableData;

         public ListTableModel(){
           tableData=new Vector();
         }

         public int getColumnCount() {
             return columnNames.length;
         }

         public int getRowCount() {
             return tableData.size();
         }

         public String getColumnName(int col) {
             return columnNames[col];
         }

         public Object getValueAt(int row, int col) {
             Vector rowData=(Vector)tableData.elementAt(row);
             return rowData.elementAt(col);

         }

         /*
          * JTable uses this method to determine the default renderer/
          * editor for each cell.  If we didn't implement this method,
          * then the last column would contain text ("true"/"false"),
          * rather than a check box.
          */
         public Class getColumnClass(int c) {
             return getValueAt(0, c).getClass();
         }

         public void removeAll() {
           tableData.removeAllElements();
           fireTableRowsDeleted(0,tableData.size());
         }

         public void insertRow(String fileName, Boolean isReplace,String surveyDate, String status,String seq_no) {
           Vector rowData=new Vector();
            rowData.add(fileName);
            rowData.add(isReplace);
            rowData.add(surveyDate);
            rowData.add(status);
            rowData.add(seq_no);
            tableData.addElement(rowData);

           //this.insertRow(getRowCount(), tableData.lastElement());
           this.fireTableRowsInserted(0,tableData.size());
           //this.fireTableRowsInserted(tableData.size()-1,tableData.size()-1);
         }

         public void deleteRow(int row) {
           tableData.removeElementAt(row);
           this.fireTableRowsDeleted(row,row);
           //.fireTableRowsInserted(0,tableData.size());
         }

         /*
          * Don't need to implement this method unless your table's
          * editable.
          */
         public boolean isCellEditable(int row, int col) {
             //Note that the data/cell address is constant,
             //no matter where the cell appears onscreen.
             if (col == 1 ||col==2) {
                 return true;
             } else {
                 return false;
             }
         }

         /*
          * Don't need to implement this method unless your table's
          * data can change.
          */
         public void setValueAt(Object value, int row, int col) {
             if (DEBUG) {
                 System.out.println("Setting value at " + row + "," + col
                                    + " to " + value
                                    + " (an instance of "
                                    + value.getClass() + ")");
             }
             Vector rowData=(Vector)tableData.elementAt(row);
             rowData.setElementAt(value,col); //;[col]=value;
             fireTableCellUpdated(row, col);

             if (DEBUG) {
                 System.out.println("New value of data:");
                 printDebugData();
             }
         }

         private void printDebugData() {
             int numRows = getRowCount();
             int numCols = getColumnCount();

             for (int i=0; i < numRows; i++) {
                 System.out.print("    row " + i + ":");
                 for (int j=0; j < numCols; j++) {
                   Vector vector=(Vector)tableData.elementAt(i);
                   System.out.print("  " + vector.elementAt(j));
                 }
                 System.out.println();
             }
             System.out.println("--------------------------");
         }

      }

