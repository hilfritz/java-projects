package itransport.tim.gisadmin;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.StringTokenizer;
import oracle.jdbc.OracleDriver;

public class EmasLinkMapping
{
  private String _Service_ID = null;
  private String _user_Name = null;
  private String _pass_Word = null;
  private Connection _conn = null;
  private ArrayList _linkList = new ArrayList();
  private ArrayList _kmList = new ArrayList();
  private int _uplink = 0;
  private int _dnlink = 0;
  private int _startMark = 0;
  private int _endMark = 0;
  private float _startPoint = 0.0F;
  private float _endPoint = 0.0F;
  private int _dir = 1;
  private String _eway_name = null;

  private void getConnection(String[] paramArrayOfString)
  {
    PreparedStatement localPreparedStatement = null;
    try
    {
      DriverManager.registerDriver(new OracleDriver());

      this._conn = DriverManager.getConnection("jdbc:oracle:oci8:@" + paramArrayOfString[0], paramArrayOfString[1], paramArrayOfString[2]);
      localPreparedStatement = this._conn.prepareStatement("truncate table dbo.EMAS_LINK_MAPPING reuse storage");
      localPreparedStatement.executeUpdate();
      localPreparedStatement = this._conn.prepareStatement("truncate table dbo.EWAY_KM_LINK_MAPPING reuse storage");
      localPreparedStatement.executeUpdate();
      this._conn.commit();
    }
    catch (Exception localException1)
    {
      try
      {
        localException1.printStackTrace();
        this._conn.rollback();
        localPreparedStatement.close();
        this._conn.close();
        System.exit(0);
      }
      catch (Exception localException2)
      {
      }
    }
    finally {
      localPreparedStatement = null;
    }
  }

  private void closeConnection()
  {
    try
    {
      this._conn.close();
    }
    catch (Exception localException)
    {
      localException.printStackTrace();
      System.exit(0);
    }
    finally
    {
      this._Service_ID = null;
      this._user_Name = null;
      this._pass_Word = null;
      this._conn = null;
      this._linkList = null;
      this._kmList = null;
    }
  }

  public static void main(String[] paramArrayOfString)
  {
    if (paramArrayOfString.length != 4)
    {
      System.out.println("Please provide with Oracle service ID, user name, pass word and EMAS_LINK_MAPPING.txt!");
      System.exit(0);
    }
    else
    {
      EmasLinkMapping localEmasLinkMapping = new EmasLinkMapping();
      System.out.println("Connect to Database...");
      localEmasLinkMapping.getConnection(paramArrayOfString);
      System.out.println("Processing Main Road...");
      localEmasLinkMapping.doMainRoad(paramArrayOfString[3]);
      System.out.println("Processing Entrance/Exit...");
      localEmasLinkMapping.doEntExit();
      System.out.println("Processing KM-LINK Maping...");
      localEmasLinkMapping.doMapping(paramArrayOfString[3]);
      System.out.println("Disconnect from database...");
      localEmasLinkMapping.closeConnection();
    }
  }

  private void doMainRoad(String paramString)
  {
    String str = null;
    BufferedReader localBufferedReader = null;
    try
    {
      localBufferedReader = new BufferedReader(new FileReader(paramString));
      while ((str = localBufferedReader.readLine()) != null)
      {
        if ((!str.startsWith("#")) || (str.trim().length() != 7))
          continue;
        if (str.indexOf("1") != -1)
        {
          this._dir = 1;
        }
        else
        {
          this._dir = 2;
        }
        this._linkList = new ArrayList();
        this._kmList = new ArrayList();
        this._uplink = 0;
        this._dnlink = 0;
        this._startMark = 0;
        this._endMark = 0;
        this._startPoint = 0.0F;
        this._endPoint = 0.0F;
        processInput(localBufferedReader);
      }

      localBufferedReader.close();
    }
    catch (Exception localException)
    {
      localException.printStackTrace();
    }
    finally
    {
      str = null;
      localBufferedReader = null;
    }
  }

  private void processInput(BufferedReader paramBufferedReader)
  {
    String str = null;
    StringTokenizer localStringTokenizer = null;
    float f = 0.0F;
    try
    {
      while ((str = paramBufferedReader.readLine()) != null)
      {
        if (str.trim().equals("#"))
        {
          break;
        }

        localStringTokenizer = new StringTokenizer(str, ",");
        if (localStringTokenizer.countTokens() == 3)
        {
          this._linkList.add(new Integer(localStringTokenizer.nextToken()));
          f = Float.parseFloat(localStringTokenizer.nextToken());
          this._kmList.add(new Float(f));
          if (this._uplink == 0)
          {
            this._uplink = Integer.parseInt(localStringTokenizer.nextToken());
            this._startPoint = f;
          }
          else
          {
            this._dnlink = Integer.parseInt(localStringTokenizer.nextToken());
            this._endPoint = f;
            this._endMark = getMidPoint();
            writeToDB();
            this._uplink = this._dnlink;
            this._startMark = this._endMark;
            this._startPoint = this._endPoint;
          }
        }
        else
        {
          this._linkList.add(new Integer(localStringTokenizer.nextToken()));
          this._kmList.add(new Float(localStringTokenizer.nextToken()));
        }
      }

      this._endMark = this._kmList.size();
      writeToDB();
    }
    catch (Exception localException)
    {
      localException.printStackTrace();
    }
    finally
    {
      str = null;
      localStringTokenizer = null;
    }
  }

  private int getMidPoint()
  {
    float f1 = 0.0F;
    int i = 0;
    float f2 = (this._startPoint + this._endPoint) / 2.0F;
    for (i = this._startMark; i < this._kmList.size(); ++i)
    {
      f1 = ((Float)this._kmList.get(i)).floatValue();
      if (this._dir == 1)
      {
        if (f1 <= f2)
          continue;
        break;
      }

      if (f1 < f2) {
        break;
      }

    }

    return i;
  }

  private void writeToDB()
  {
    String str = "insert into dbo.EMAS_LINK_MAPPING(EQUIP_LINK_ID,EMAS_LINK) values(";
    PreparedStatement localPreparedStatement = null;
    try
    {
      str = str + this._uplink + ", DBO.LINK_TBL(";
      for (int i = this._startMark; i < this._endMark; ++i)
      {
        str = str + ((Integer)this._linkList.get(i)).intValue() + ",";
      }
      str = str.substring(0, str.length() - 1);
      str = str + "))";
      localPreparedStatement = this._conn.prepareStatement(str);
      localPreparedStatement.executeUpdate();
      this._conn.commit();
      localPreparedStatement.close();
    }
    catch (SQLException localSQLException)
    {
      System.out.println(localSQLException.getMessage());
      try
      {
        localSQLException.printStackTrace();
        this._conn.rollback();
        localPreparedStatement.close();
        this._conn.close();
        System.exit(0);
      }
      catch (Exception localException)
      {
        localException.printStackTrace();
      }
    }
    finally
    {
      str = null;
      localPreparedStatement = null;
    }
  }

  private void doEntExit()
  {
    String str1 = "insert into dbo.EMAS_LINK_MAPPING (EQUIP_LINK_ID,EMAS_LINK) values (";
    String str2 = "select distinct LINK_ID from dbo.EMAS_EQUIP_MAPPING where LINK_ID not in (select EQUIP_LINK_ID from dbo.EMAS_LINK_MAPPING)";
    PreparedStatement localPreparedStatement1 = null;
    PreparedStatement localPreparedStatement2 = null;
    ResultSet localResultSet = null;
    int i = 0;
    String str3 = null;
    try
    {
      localPreparedStatement1 = this._conn.prepareStatement(str2);
      localResultSet = localPreparedStatement1.executeQuery();
      while (localResultSet.next())
      {
        i = localResultSet.getInt(1);
        str3 = str1 + i + ",dbo.LINK_TBL(" + i + "))";
        localPreparedStatement2 = this._conn.prepareStatement(str3);
        localPreparedStatement2.executeUpdate();
        localPreparedStatement2.close();
      }
      this._conn.commit();
      localResultSet.close();
      localPreparedStatement2.close();
      localPreparedStatement1.close();
    }
    catch (SQLException localSQLException)
    {
      System.out.println(localSQLException.getMessage());
      try
      {
        localSQLException.printStackTrace();
        this._conn.rollback();
        localResultSet.close();
        localPreparedStatement2.close();
        localPreparedStatement1.close();
        this._conn.close();
        System.exit(0);
      }
      catch (Exception localException)
      {
        localException.printStackTrace();
      }
    }
    finally
    {
      str1 = null;
      str2 = null;
      localPreparedStatement1 = null;
      localPreparedStatement2 = null;
      localResultSet = null;
      str3 = null;
    }
  }

  private void doMapping(String paramString)
  {
    String str = null;
    BufferedReader localBufferedReader = null;
    try
    {
      localBufferedReader = new BufferedReader(new FileReader(paramString));
      while ((str = localBufferedReader.readLine()) != null)
      {
        if ((!str.startsWith("#")) || (str.trim().length() != 7))
          continue;
        this._eway_name = str.substring(1, 4);
        if (str.indexOf("1") != -1)
        {
          this._dir = 1;
        }
        else
        {
          this._dir = 2;
        }
        writeKMMapping(localBufferedReader);
      }

      localBufferedReader.close();
    }
    catch (Exception localException)
    {
      localException.printStackTrace();
    }
    finally
    {
      str = null;
      localBufferedReader = null;
    }
  }

  private void writeKMMapping(BufferedReader paramBufferedReader)
  {
    String str = null;
    StringTokenizer localStringTokenizer = null;
    PreparedStatement localPreparedStatement1 = null; PreparedStatement localPreparedStatement2 = null;
    ResultSet localResultSet = null;
    float f = 0.0F;
    int i = 0; int j = 0;
    try
    {
      localPreparedStatement1 = this._conn.prepareStatement("insert into dbo.EWAY_KM_LINK_MAPPING (EWAY_NAME,DIR,KM_MARK,LINK_ID,NO_OF_LANE) values (?,?,?,?,?)");
      localPreparedStatement2 = this._conn.prepareStatement("select NO_OF_LANE from gisdbo.GIS_CARRIAGEWAY where LINK_ID=?");
      while ((str = paramBufferedReader.readLine()) != null)
      {
        if (str.trim().equals("#"))
        {
          break;
        }

        localStringTokenizer = new StringTokenizer(str, ",");
        i = Integer.parseInt(localStringTokenizer.nextToken());
        f = Float.parseFloat(localStringTokenizer.nextToken());
        localPreparedStatement2.setInt(1, i);
        localResultSet = localPreparedStatement2.executeQuery();
        localResultSet.next();
        try {
          j = localResultSet.getInt(1);
        } catch (Exception localException1) {
          j = 1;
        }
        localResultSet.close();
        localPreparedStatement1.setString(1, this._eway_name);
        localPreparedStatement1.setInt(2, this._dir);
        localPreparedStatement1.setFloat(3, f);
        localPreparedStatement1.setInt(4, i);
        localPreparedStatement1.setInt(5, j);
        localPreparedStatement1.execute();
      }

      this._conn.commit();
      localPreparedStatement1.close();
    }
    catch (SQLException localSQLException)
    {
      localSQLException.printStackTrace();
    }
    catch (Exception localException2)
    {
      localException2.printStackTrace();
    }
    finally
    {
      str = null;
      localStringTokenizer = null;
      localResultSet = null;
      localPreparedStatement2 = null;
      localPreparedStatement1 = null;
    }
  }
}