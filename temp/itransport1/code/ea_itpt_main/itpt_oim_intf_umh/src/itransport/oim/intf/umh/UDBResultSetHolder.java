package itransport.oim.intf.umh;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Vector;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 6.1.1
 */

public class UDBResultSetHolder {
    public static final int TYPE_SITEINV         = 1;
    public static final int TYPE_REGION          = 2;
    public static final int TYPE_SITESTCONFIG    = 3;
    public static final int TYPE_GLTECHALARMDESC = 11;
    public static final int TYPE_FAILURECLASS    = 21;
    public static final int TYPE_PROBLEMCODE     = 22;
    public static final int TYPE_SIGNALINV       = 23;
    public static final int TYPE_LABORCODE       = 24;
    public static final int TYPE_CONTRACTOR      = 25;
    public static final int TYPE_WOSTATUS        = 26;

    private ResultSetInfo _rsInfo = null;
    private final Vector _records = new Vector();
    private String _sqlStmt = null;
    private int _cursorRow = -1; // cursor for accessing zero-based array of elements in _records

    public UDBResultSetHolder(ResultSet rs, String sqlStmt, boolean extractData) throws SQLException {
        _rsInfo = new ResultSetInfo(rs);

        _records.clear();
        int rowCnt = 0;
        while (rs.next()) {
            if (extractData) {
                for (int i = 0; i < _rsInfo.colCnt; i++) {
                    int javaDataType = _rsInfo.colDataTypes[i];
                    Object value = null;
                    switch (javaDataType) {
                        case ResultSetInfo.JAVA_STRING: {value = rs.getString(_rsInfo.colNames[i]); break;}
                        case ResultSetInfo.JAVA_INT: {value = new Integer(rs.getInt(_rsInfo.colNames[i])); break;}
                        case ResultSetInfo.JAVA_LONG: {value = new Long(rs.getLong(_rsInfo.colNames[i])); break;}
                        case ResultSetInfo.JAVA_FLOAT: {value = new Float(rs.getFloat(_rsInfo.colNames[i])); break;}
                        case ResultSetInfo.JAVA_TIMESTAMP: {value = rs.getTimestamp(_rsInfo.colNames[i]); break;}
                    }
                    _records.addElement(value);
                }
            }
            rowCnt++;
        }

        _sqlStmt = sqlStmt;
        _rsInfo.rowCnt = rowCnt;
    }

    public String[] getColumnNames() {
        return _rsInfo.colNames;
    }

    public int getColCount() {
        return _rsInfo.colCnt;
    }

    public int getRowCount() {
        return _rsInfo.rowCnt;
    }

    // Get the precision of the data stored
    public int getColPrecision(int columnIndex) {
        return _rsInfo.colPrecision[columnIndex-1];
    }

    public int getColPrecision(String columnName) {
        int index = getColumnIndex(columnName);
        return ((index > 0) ? getColPrecision(index) : 0);
    }

    /**
     * Get all the cells in the resultset
     * @return Vector containing all the cells in the resultset
     */
    public Vector getRecords() {
        return (Vector) _records.clone();
    }

    /**
     * Return the column index corresponding to the specified column name in the ResultSet
     * @param columnName Name of column
     * @return Index of column within ResultSet (1=first column, 2=2nd column, ...)
     */
    public int getColumnIndex(String columnName) {
        int index = -1;
        for (int i=0; i<_rsInfo.colCnt; i++) {
            if (_rsInfo.colNames[i].compareToIgnoreCase(columnName) == 0) {
                index = i + 1;
                break;
            }
        }
        return index;
    }

    // Get the element in the specified column (based on the column index) in the current row
    public Object getObject(int columnIndex) {
        return _records.elementAt((_cursorRow * _rsInfo.colCnt) + columnIndex - 1);
    }

    public String getString(int columnIndex) {
        Object obj = getObject(columnIndex);
        return ((obj != null) ? ((String) obj) : null);
    }

    public int getInt(int columnIndex) {
        Object obj = getObject(columnIndex);
        return ((obj != null) ? ((Integer) obj).intValue() : 0);
    }

    public float getFloat(int columnIndex) {
        Object obj = getObject(columnIndex);
        return ((obj != null) ? ((Float) obj).floatValue() : 0);
    }

    public long getLong(int columnIndex) {
        Object obj = getObject(columnIndex);
        return ((obj != null) ? ((Long) obj).longValue() : 0);
    }

    public Timestamp getTimestamp(int columnIndex) {
        Object obj = getObject(columnIndex);
        return ((obj != null) ? ((Timestamp) obj) : null);
    }

    // Get the element in the specified column (based on the column name) in the current row
    public Object getObject(String columnName) {
        int index = getColumnIndex(columnName);
        return ((index > 0) ? getObject(index) : null);
    }

    public String getString(String columnName) {
        int index = getColumnIndex(columnName);
        return ((index > 0) ? getString(index) : null);
    }

    public int getInt(String columnName) {
        int index = getColumnIndex(columnName);
        return ((index > 0) ? getInt(index) : 0);
    }

    public float getFloat(String columnName) {
        int index = getColumnIndex(columnName);
        return ((index > 0) ? getFloat(index) : 0);
    }

    public long getLong(String columnName) {
        int index = getColumnIndex(columnName);
        return ((index > 0) ? getLong(index) : 0);
    }

    public Timestamp getTimestamp(String columnName) {
        int index = getColumnIndex(columnName);
        return ((index > 0) ? getTimestamp(index) : null);
    }

    /**
     * Advance row cursor, for fetching data in the next row
     * @return true if there is one more row, false if no more row exists in the resultset
     */
    public synchronized boolean next() {
        if (_cursorRow < _rsInfo.rowCnt - 1) {
            _cursorRow++;
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Advance row cursor by 1 row if the last row has not been reached yet
     * @return True if row cursor can be advanced, False if row cursor cannot be advanced
     */
    public synchronized boolean previous() {
        if (_cursorRow > 0) {
            _cursorRow--;
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Set row cursor to be placed before the first row
     */
    public synchronized void beforeFirst() {
        _cursorRow = -1;
    }

    /**
     * Set row cursor to be placed after the last row
     */
    public synchronized void afterLast() {
        _cursorRow = _rsInfo.rowCnt;
    }

    /**
     * Set row cursor to point to the first row
     */
    public synchronized void first() {
        _cursorRow = (_rsInfo.rowCnt > 0) ? 0 : -1;
    }

    /**
     * Set row cursor to point to the last row in the result set
     */
    public synchronized void last() {
        _cursorRow = (_rsInfo.rowCnt > 0) ? (_rsInfo.rowCnt - 1) : -1;
    }

    /**
     * Get the current row cursor position. 0 = before 1st row, 1 = 1st row, 2 = 2nd row, ...
     * @return Current row position
     */
    public synchronized int getRow() {
        return _cursorRow + 1;
    }

    /**
     * Get the number of rows actually stored within the UDBResultSetHolder. The
     * return value may differ from getRowCount() when the extractData flag in
     * UDBResultSetHolder() is false.
     * @return Number of rows stored in UDBResultSetHolder
     */
    public int getRowsStored() {
        return (_records.size() / _rsInfo.colCnt);
    }

    /**
     * <p>Title: UMH Interface</p>
     * <p>Description: Inner class for storing information on resultset data stored in UDBResultSetHolder</p>
     * <p>Copyright: Copyright (c) 2004</p>
     * <p>Company: ST Electronics (Info-Comm Systems) Pte Ltd</p>
     * @author Tok Meng Yong
     * @version 6.1
     */
    class ResultSetInfo {
        public int colCnt = 0;
        public int rowCnt = 0;
        public String[] colNames = null;
        public int[] colDataTypes = null;
        public int[] colPrecision = null;

        public static final int JAVA_STRING    = 1;
        public static final int JAVA_INT       = 11;
        public static final int JAVA_LONG      = 12;
        public static final int JAVA_FLOAT     = 13;
        public static final int JAVA_TIMESTAMP = 21;

        public ResultSetInfo(ResultSet rs) throws SQLException {
            try {
                ResultSetMetaData rsmd = rs.getMetaData();

                colCnt = rsmd.getColumnCount();

                colNames = new String[colCnt];
                for (int i=0; i<colCnt; i++)
                    colNames[i] = rsmd.getColumnName(i+1);

                colDataTypes = new int[colCnt];
                for (int i=0; i<colCnt; i++)
                    colDataTypes[i] = parseJavaDataType(rsmd, i+1);

                colPrecision = new int[colCnt];
                for (int i=0; i<colCnt; i++)
                    colPrecision[i] = rsmd.getPrecision(i+1);
            }
            catch (SQLException ex) {
                throw ex;
            }
        }

        private int parseJavaDataType(ResultSetMetaData rsmd, int colIndex) throws SQLException {
            int sqlDataType = rsmd.getColumnType(colIndex);
            int javaDataType = 0;
            switch(sqlDataType) {
                case java.sql.Types.VARCHAR: {javaDataType = JAVA_STRING; break;}
                case java.sql.Types.NUMERIC: {javaDataType = ((rsmd.getScale(colIndex) > 0) ? JAVA_FLOAT : JAVA_INT); break;}
                case java.sql.Types.TIMESTAMP: {javaDataType = JAVA_TIMESTAMP; break;}
                default: {javaDataType = 0; break;}
            }
            return javaDataType;
        }
    }
}