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

package jxl.biff.chart;

import java.io.IOException;
import common.Assert;
import jxl.WorkbookSettings;
import jxl.biff.ByteData;
import jxl.biff.IntegerHelper;
import jxl.biff.IndexMapping;
import jxl.biff.Type;
import jxl.read.biff.MsoDrawingRecord;
import jxl.read.biff.ObjRecord;
import jxl.read.biff.File;

/**
 * Contains the various biff records used to insert a chart into a 
 * worksheet
 */
public class Chart implements ByteData
{
  /**
   * The MsoDrawingRecord associated with the chart
   */
  private MsoDrawingRecord msoDrawingRecord;

  /**
   * The ObjRecord associated with the chart
   */
  private ObjRecord objRecord;

  /**
   * The start pos of the chart bof stream in the data file
   */  
  private int startpos;

  /**
   * The start pos of the chart bof stream in the data file
   */
  private int endpos;  

  /**
   * A handle to the Excel file
   */
  private File file;

  /**
   * The chart byte data
   */
  private byte[] data;

  /**
   * Flag which indicates that the byte data has been initialized
   */
  private boolean initialized;

  /**
   * The workbook settings
   */
  private WorkbookSettings workbookSettings;

  /**
   * Constructor
   *
   * @param mso a <code>MsoDrawingRecord</code> value
   * @param obj an <code>ObjRecord</code> value
   * @param sp an <code>int</code> value
   * @param ep an <code>int</code> value
   * @param f a <code>File</code> value
   * @param ws the workbook settings
   */
  public Chart(MsoDrawingRecord mso, ObjRecord obj, 
               int sp, int ep, File f, WorkbookSettings ws)
  {
    msoDrawingRecord = mso;
    objRecord = obj;
    startpos = sp;
    endpos = ep;
    file = f;
    workbookSettings = ws;
    initialized = false;

    // Note:  mso and obj values can be null if we are creating a chart
    // which takes up an entire worksheet.  Check that both are null or both
    // not null though
    Assert.verify((mso != null && obj != null) || 
                  (mso == null && obj == null));
  }

  /**
   * Gets the entire binary record for the chart as a chunk of binary data
   *
   * @return the bytes
   */
  public byte[] getBytes()
  {
    if (!initialized)
    {
      initialize();
    }

    return data;
  }

  /**
   * Initializes the charts byte data
   */
  private void initialize()
  {
    byte[] msodata = null;
    byte[] objdata = null;
    byte[] chartdata = null;

    if (msoDrawingRecord != null && objRecord != null)
    {
      // Chart is part of a worksheet with many other data items
      msodata = msoDrawingRecord.getRecord().getData();
      objdata = objRecord.getRecord().getData();
      chartdata = file.read(startpos, endpos - startpos);
      
      // Create a humungous array to contain everything
      data = new byte[msodata.length + 4 +
                      objdata.length + 4 +
                      chartdata.length];
    }
    else
    {
      // Worksheet consistss of a chart only
      chartdata = file.read(startpos, endpos - startpos);
      
      // Create a humungous array to contain everything
      data = new byte[chartdata.length];

    }

    int pos = 0;
    if (msoDrawingRecord != null && objRecord != null)
    {
      IntegerHelper.getTwoBytes(msoDrawingRecord.getRecord().getCode(), 
                                data, pos);
      IntegerHelper.getTwoBytes(msoDrawingRecord.getRecord().getLength(), 
                                data, pos+2);
      System.arraycopy(msodata, 0, data, pos+4, msodata.length);
      pos += msodata.length + 4;
    
      IntegerHelper.getTwoBytes(objRecord.getRecord().getCode(), 
                                data, pos);
      IntegerHelper.getTwoBytes(objRecord.getRecord().getLength(), 
                                data, pos + 2);
      System.arraycopy(objdata, 0, data, pos + 4, objdata.length);
      pos += objdata.length + 4;
    }

    System.arraycopy(chartdata, 0, data, pos, chartdata.length);
            
    // Get rid of the chart data
    chartdata = null;

    if (!workbookSettings.getGCDisabled())
    {
      System.gc();
    }

    initialized = true;
  }

  /**
   * Rationalizes the sheets xf index mapping
   * @param xfMapping the index mapping for XFRecords
   * @param fontMapping the index mapping for fonts
   * @param formatMapping the index mapping for formats
   */
  public void rationalize(IndexMapping xfMapping, 
                          IndexMapping fontMapping, 
                          IndexMapping formatMapping)
  {
    if (!initialized)
    {
      initialize();
    }

    // Read through the array, looking for the data types
    // This is a total hack bodge for now - it will eventually need to be
    // integrated properly with the .  Do a hack bodge
    // for now
    int pos = 0;
    int code = 0;
    int length = 0;
    Type type = null;
    while (pos < data.length)
    {
      code = IntegerHelper.getInt(data[pos], data[pos+1]);
      length = IntegerHelper.getInt(data[pos+2], data[pos+3]);

      type = Type.getType(code);

      if (type == Type.FONTX)
      {
        int fontind = IntegerHelper.getInt(data[pos+4], data[pos+5]);
        IntegerHelper.getTwoBytes(fontMapping.getNewIndex(fontind),
                                  data, pos+4);
      }
      else if (type == Type.FBI)
      {
        int fontind = IntegerHelper.getInt(data[pos+12], data[pos+13]);
        IntegerHelper.getTwoBytes(fontMapping.getNewIndex(fontind),
                                  data, pos+12);
      }
      else if (type == Type.IFMT)
      {
        int formind = IntegerHelper.getInt(data[pos+4], data[pos+5]);
        IntegerHelper.getTwoBytes(formatMapping.getNewIndex(formind),
                                  data, pos+4);
      }

      pos += length+4;
    }
  }
}





