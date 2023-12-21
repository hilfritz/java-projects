/*********************************************************************
*
*      Copyright (C) 2003 Andrew Khan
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

package jxl;

/**
 * Exposes some cell reference helper methods to the public interface.
 * This class merely delegates to the internally used reference helper
 */
public class CellReferenceHelper
{
  /**
   * Appends the cell reference for the column and row passed in to the string
   * buffer
   *
   * @param column the column
   * @param row the row
   * @param buf the string buffer to append
   */
  public static void getCellReference(int column, int row, StringBuffer buf)
  {
    jxl.biff.CellReferenceHelper.getCellReference(column, row, buf);
  }

  /**
   * Gets the cell reference for the specified column and row
   *
   * @param column
   * @param row
   * @return 
   */
  public static String getCellReference(int column, int row)
  {
    return jxl.biff.CellReferenceHelper.getCellReference(column, row);
  }

  /**
   * Gets the columnn number of the string cell reference
   *
   * @param s the string to parse
   * @return the column portion of the cell reference
   */
  public static int getColumn(String s)
  {
    return jxl.biff.CellReferenceHelper.getColumn(s);
  }

  /**
   * Gets the row number of the cell reference
   */
  public static int getRow(String s)
  {
    return jxl.biff.CellReferenceHelper.getRow(s);
  }

  /**
   * Sees if the column component is relative or not
   *
   * @param s
   * @return TRUE if the column is relative, FALSE otherwise
   */
  public static boolean isColumnRelative(String s)
  {
    return jxl.biff.CellReferenceHelper.isColumnRelative(s);
  }

  /**
   * Sees if the row component is relative or not
   *
   * @param s
   * @return TRUE if the row is relative, FALSE otherwise
   */
  public static boolean isRowRelative(String s)
  {
    return jxl.biff.CellReferenceHelper.isRowRelative(s);
  }
}
