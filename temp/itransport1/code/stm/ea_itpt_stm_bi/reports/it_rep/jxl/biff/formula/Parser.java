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
 * Interface used by the two different types of formula parser
 */
interface Parser
{
  /**
   * Parses the formula
   *
   * @exception FormulaException if an error occurs
   */
  public void parse() throws FormulaException;

  /**
   * Gets the string version of the formula
   *
   * @return the formula as a string
   */
  public String getFormula();

  /**
   * Gets the bytes for the formula. This takes into account any
   * token mapping necessary because of shared formulas
   *
   * @return the bytes in RPN
   */
  public byte[] getBytes();

  /**
   * Adjusts all the relative cell references in this formula by the
   * amount specified.  
   *
   * @param colAdjust
   * @param rowAdjust
   */
 public void adjustRelativeCellReferences(int colAdjust, int rowAdjust);
}
