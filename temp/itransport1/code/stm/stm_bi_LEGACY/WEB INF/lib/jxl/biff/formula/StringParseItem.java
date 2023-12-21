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

package jxl.biff.formula;

/**
 * A dummy implementation used for typing information when tokens
 * are read when parsing strings.  These are then stored by the parser before
 * being re-stored as the appropriate RPN syntactic equivalent
 */
class StringParseItem extends ParseItem
{
  /**
   * Constructor
   */
  protected StringParseItem()
  {
  }

  /**
   * Gets the string representation of this item.  Does nothing here
   *
   * @param buf
   */
  void getString(StringBuffer buf)
  {
  }

  /**
   * Gets the token representation of this item in RPN.  Does nothing here
   *
   * @return the bytes applicable to this formula
   */
  byte[] getBytes()
  {
    return new byte[0];
  }

  /**
   * Default behaviour is to do nothing
   *
   * @param colAdjust the amount to add on to each relative cell reference
   * @param rowAdjust the amount to add on to each relative row reference
   */
  public void adjustRelativeCellReferences(int colAdjust, int rowAdjust)
  {
  }
}
