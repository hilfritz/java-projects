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

package jxl.write;

import java.io.IOException;
import jxl.Workbook;
import jxl.Sheet;
import jxl.format.UnderlineStyle;
import jxl.format.Colour;

/**
 * A writable workbook
 */
public abstract class WritableWorkbook
{
  // Globally available stuff

  /**
   * The default font for Cell formats
   */
  public final static WritableFont  ARIAL_10_PT = 
    new WritableFont(WritableFont.ARIAL);

  /**
   * The font used for hyperlinks
   */
  public static WritableFont HYPERLINK_FONT = 
    new WritableFont(WritableFont.ARIAL,
                     WritableFont.DEFAULT_POINT_SIZE,
                     WritableFont.NO_BOLD,
                     false,
                     UnderlineStyle.SINGLE,
                     Colour.BLUE);

  /**
   * The default style for cells
   */
  public final static WritableCellFormat NORMAL_STYLE = 
    new WritableCellFormat(ARIAL_10_PT, NumberFormats.DEFAULT);

  /**
   * The style used for hyperlinks
   */
  public static WritableCellFormat HYPERLINK_STYLE = 
    new WritableCellFormat(HYPERLINK_FONT);

  /**
   * Gets the sheets within this workbook.  Use of this method for
   * large worksheets can cause performance problems.
   * 
   * @return an array of the individual sheets
   */
  public abstract WritableSheet[] getSheets();

  /**
   * Gets the specified sheet within this workbook
   * 
   * @param index the zero based index of the reQuired sheet
   * @return The sheet specified by the index
   * @exception IndexOutOfBoundException when index refers to a non-existent
   *            sheet
   */
  public abstract WritableSheet getSheet(int index)
    throws IndexOutOfBoundsException;

  /**
   * Gets the sheet with the specified name from within this workbook
   * 
   * @param name the sheet name
   * @return The sheet with the specified name, or null if it is not found
   */
  public abstract WritableSheet getSheet(String name);

  /**
   * Returns the number of sheets in this workbook
   * 
   * @return the number of sheets in this workbook
   */
  public abstract int getNumberOfSheets();

  /**
   * Closes this workbook, and makes any memory allocated available
   * for garbage collection.  Also closes the underlying output stream
   * if necessary.
   *
   * @exception java.io.IOException
   */
  public abstract void close() throws IOException;

  /**
   * Creates, and returns a worksheet at the specified position
   * with the specified name
   * If the index specified is less than or equal to zero, the new sheet
   * is created at the beginning of the workbook.  If the index is greater
   * than the number of sheet, then the sheet is created at the
   * end of the workbook.
   *
   * @param name
   * @param index
   */
  public abstract WritableSheet createSheet(String name, int index);

  /**
   * Copies the specified sheet and places it at the index
   * specified by the parameter
   *
   * @param s the index of the sheet to copy
   * @param name the name of the new sheet
   * @param index the position of the new sheet
   */
  public abstract void copySheet(int s, String name, int index);

  /**
   * Copies the specified sheet and places it at the index
   * specified by the parameter
   *
   * @param s the name of the sheet to copy
   * @param name the name of the new sheet
   * @param index the position of the new sheet
   */
  public abstract void copySheet(String s, String name, int index);

  /**
   * Removes the sheet at the specified index from this workbook
   * 
   * @param index
   */
  public abstract void removeSheet(int index);

  /**
   * Moves the specified sheet within this workbook to another index
   * position.
   * 
   * @param fromIndex the zero based index of the required sheet
   * @param toIndex the zero based index of the required sheet
   * @return the sheet that has been moved
   */
  public abstract WritableSheet moveSheet(int fromIndex, int toIndex);

  /**
   * Writes out the data held in this workbook in Excel format
   */
  public abstract void write() throws IOException;

  /**
   * Indicates whether or not this workbook is protected
   * 
   * @param prot Protected flag
   */
  public abstract void setProtected(boolean prot);

  /**
   * Sets the RGB value for the specified colour for this workbook
   *
   * @param c the colour whose RGB value is to be overwritten
   * @param r the red portion to set (0-255)
   * @param g the green portion to set (0-255)
   * @param b the blue portion to set (0-255)
   */
  public abstract void setColourRGB(Colour c, int r, int g, int b);

  /**
   * This method can be used to create a writable clone of some other
   * workbook
   * 
   * @param w
   * @deprecated Copying now occurs implicitly as part of the overloaded 
   *   factory method Workbook.createWorkbood
   */
  public void copy(Workbook w) 
  {
    // Was an abstract method - leave the method body blank
  }

  /**
   * Constructor used by the implemenation class
   */
  protected WritableWorkbook() {};
}
