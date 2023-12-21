package dirUpload;

import java.util.Vector;

import dirUpload.ListTableModel;

public class PrintTableModel extends ListTableModel {
	public PrintTableModel() {
		super();

		columnNames = new String[] { "File Name", "Survey Date(dd/mm/yy)", "Uploading Status", "Seq No" };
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

	public Class getColumnClass(int c) {
		return getValueAt(0, c).getClass();
	}

	public boolean isCellEditable(int row, int col) {
		// Note that the data/cell address is constant,
		// no matter where the cell appears onscreen.
		if (col == 1 || col == 2) {
			return true;
		} else {
			return false;
		}
	}

	public void insertRow(String fileName, String surveyDate, String status) {
		Vector rowData = new Vector();
		rowData.add(fileName);
		rowData.add(surveyDate);
		rowData.add(status);
		tableData.addElement(rowData);

		this.fireTableRowsInserted(0, tableData.size());
	}

	public void setValueAt(Object value, int row, int col) {
		Vector rowData = (Vector) tableData.elementAt(row);
		rowData.setElementAt(value, col); // ;[col]=value;
		fireTableCellUpdated(row, col);
	}
}
