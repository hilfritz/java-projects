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

/**
 * Abstract base class for an item in a formula parse tree
 */
abstract class ParseItem
{
  /**
   * The parent of this parse item
   */
  private ParseItem parent;

  /**
   * Constructor
   */
  public ParseItem()
  {
  }

  /**
   * Called by this class to initialize the parent
   */
  protected void setParent(ParseItem p)
  {
    parent = p;
  }

  /**
   * Gets the string representation of this item
   * @param ws the workbook settings
   */
  abstract void getString(StringBuffer buf);

  /**
   * Gets the token representation of this item in RPN
   *
   * @return the bytes applicable to this formula
   */
  abstract byte[] getBytes();

  /**
   * Adjusts all the relative cell references in this formula by the
   * amount specified.  Used when copying formulas
   *
   * @param colAdjust the amount to add on to each relative cell reference
   * @param rowAdjust the amount to add on to each relative row reference
   */
  abstract void adjustRelativeCellReferences(int colAdjust, int rowAdjust);
}



