/*********************************************************************
*
*      Copyright (C) 2002 Andrew Khan
*
* This library is free software; you can redistribute it and/or
* modify it under the terms of the GNU Lesser General Public
* License as published by the Free Software Foundation; either
* version 2.1 of the License, or (at your option) any later version.
*
* This library is distributed in the hope that it will be useful,
* but WITHOUT ANY WARRANTY; without even the implied warranty of
* MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
* Lesser General Public License for more details.
*
* You should have received a copy of the GNU Lesser General Public
* License along with this library; if not, write to the Free Software
* Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA 02111-1307 USA
***************************************************************************/

package jxl.biff.formula;

import jxl.Cell;
import jxl.biff.IntegerHelper;
import jxl.biff.CellReferenceHelper;

/**
 * A cell reference in a formula
 */
class CellReference extends Operand implements ParsedThing
{
  /**
   * Indicates whether the column reference is relative or absolute
   */
  private boolean columnRelative;

  /**
   * Indicates whether the row reference is relative or absolute
   */
  private boolean rowRelative;

  /**
   * The column reference
   */
  private int column;

  /**
   * The row reference
   */
  private int row;

  /**
   * The cell containing the formula.  Stored in order to determine
   * relative cell values
   */
  private Cell relativeTo;

  /**
   * Constructor
   *
   * @param rt the cell containing the formula
   */
  public CellReference(Cell rt)
  {
    relativeTo = rt;
  }

  /**
   * Constructor
   */
  public CellReference()
  {
  }

  /**
   * Constructor invoked when parsing a text string
   *
   * @param s the string being parsed
   */
  public CellReference(String s)
  {
    column = CellReferenceHelper.getColumn(s);
    row = CellReferenceHelper.getRow(s);
    columnRelative = CellReferenceHelper.isColumnRelative(s);
    rowRelative = CellReferenceHelper.isRowRelative(s);
  }

  /** 
   * Reads the ptg data from the array starting at the specified position
   *
   * @param data the RPN array
   * @param pos the current position in the array, excluding the ptg identifier
   * @return the number of bytes read
   */
  public int read(byte[] data, int pos)
  {
    row = IntegerHelper.getInt(data[pos], data[pos+1]);
    int columnMask = IntegerHelper.getInt(data[pos+2], data[pos+3]);
    column = columnMask & 0x00ff;
    columnRelative = ((columnMask & 0x4000) != 0);
    rowRelative = ((columnMask & 0x8000) != 0);

    return 4;
  }

  /**
   * Accessor for the column
   *
   * @return the column
   */
  public int getColumn()
  {
    return column;
  }

  /**
   * Accessor for the row
   *
   * @return the row
   */
  public int getRow()
  {
    return row;
  }

  /**
   * Gets the cell reference as a string for this item
   *
   * @param buf the string buffer to populate
   */
  public void getString(StringBuffer buf)
  {
    CellReferenceHelper.getCellReference(column, row, buf);
  }

  /**
   * Gets the token representation of this item in RPN
   *
   * @return the bytes applicable to this formula
   */
  byte[] getBytes()
  {
    byte[] data = new byte[5];
    data[0] = Token.REF.getCode();

    IntegerHelper.getTwoBytes(row, data, 1);

    int grcol = column;

    // Set the row/column relative bits if applicable
    if (rowRelative)
    {
      grcol |= 0x8000;
    }

    if (columnRelative)
    {
      grcol |= 0x4000;
    }

    IntegerHelper.getTwoBytes(grcol, data, 3);

    return data;
  }

  /**
   * Adjusts all the relative cell references in this formula by the
   * amount specified.  Used when copying formulas
   *
   * @param colAdjust the amount to add on to each relative cell reference
   * @param rowAdjust the amount to add on to each relative row reference
   */
  public void adjustRelativeCellReferences(int colAdjust, int rowAdjust)
  {
    if (columnRelative)
    {
      column += colAdjust;
    }
    
    if (rowRelative)
    {
      row += rowAdjust;
    }
  }
}
