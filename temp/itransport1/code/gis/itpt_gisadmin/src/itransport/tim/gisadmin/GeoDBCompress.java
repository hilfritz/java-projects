package itransport.tim.gisadmin;

import com.esri.sde.sdk.client.SeConnection;
import com.esri.sde.sdk.client.SeException;
import com.esri.sde.sdk.client.SeInstance;
import com.esri.sde.sdk.client.SeInstance.SeInstanceUsers;
import com.esri.sde.sdk.client.SeObjectId;
import com.esri.sde.sdk.client.SeState;
import com.esri.sde.sdk.client.SeTable;
import com.esri.sde.sdk.client.SeTable.SeTableIndexDefs;
import com.esri.sde.sdk.client.SeVersion;
import java.io.PrintStream;
import java.util.Vector;

public class GeoDBCompress
{
  private static SeConnection myConn = null;

  public static void main(String[] paramArrayOfString)
  {
    if (listAllProcess() > 0)
      KillAllProcess();
    compressDB();
  }

  private static void compressDB()
  {
    try
    {
      System.out.println("Try to connect a SDE Server.");
      while (myConn == null) {
        try {
          myConn = new SeConnection("136.10.1.112", 5151, "none", "sde", "sde123");
          System.out.println("Connecting...");
        } catch (SeException localSeException1) {
          myConn = null;
          try {
            myConn = new SeConnection("136.10.1.142", 5151, "none", "sde", "sde123");
            System.out.println("Connecting...");
          } catch (SeException localSeException2) {
            myConn = null;
          }
        }
      }

      System.out.println("Connection is establised.");

      SeVersion localSeVersion = null;
      localSeVersion = new SeVersion(myConn, "sde.DEFAULT");
      myConn.freeAllLocks();
      System.out.println("Compressing Database...");
      SeState[] arrayOfSeState = myConn.getStateList("OWNER = 'SDE'");
      for (int i = 0; i < arrayOfSeState.length; ++i) {
        arrayOfSeState[i].compressTree();
        System.out.println(arrayOfSeState[i].getOwner() + " : " + arrayOfSeState[i].getId().toString() + " is compressed");
      }
      System.out.println("Finished.");

      myConn.close();
      System.out.println("Connection Closed.");
    }
    catch (Exception localException) {
      localException.printStackTrace();
      try {
        myConn.close();
        System.out.println("Connection Closed.");
      } catch (SeException localSeException3) {
        localException.printStackTrace();
      }
    }
  }

  private static void analyzeDB()
  {
    try {
      System.out.println("Try to connect a SDE Server.");
      myConn = new SeConnection("tcserver", 5151, "none", "gisdbo", "gisdbo");
      System.out.println("Connection is establised.");

      Vector localVector = myConn.getTables(30);
      for (int i = 0; i < localVector.size(); ++i) {
        SeTable localSeTable = (SeTable)localVector.get(i);
        String str1 = localSeTable.getOwner();
        String str2 = localSeTable.getName();
        if ((str1.equalsIgnoreCase("GISDBO")) && (str2.length() > 3) && (str2.substring(0, 3).equalsIgnoreCase("GIS"))) {
          System.out.println("table : " + str2);
          SeTable.SeTableIndexDefs[] arrayOfSeTableIndexDefs = localSeTable.describeIndexes();
          if (arrayOfSeTableIndexDefs != null) {
            for (int j = 0; j < arrayOfSeTableIndexDefs.length; ++j) {
              System.out.println("index : " + arrayOfSeTableIndexDefs[j].getIndexName());
              localSeTable.updateDBMSStats(arrayOfSeTableIndexDefs[j].getIndexName(), "COMPUTE", 1);
            }
          }
        }
      }

      myConn.close();
      System.out.println("Connection Closed.");
    }
    catch (Exception localException) {
      localException.printStackTrace();
      try {
        myConn.close();
        System.out.println("Connection Closed.");
      } catch (SeException localSeException) {
        localException.printStackTrace();
      }
    }
  }

  private static int listAllProcess()
  {
    try
    {
      System.out.println("Try to create a SDE instance.");
      SeInstance localSeInstance = null;
      while (localSeInstance == null) {
        try {
          localSeInstance = new SeInstance("136.10.1.112", 5151);
        } catch (SeException localSeException1) {
          localSeInstance = null;
          try {
            localSeInstance = new SeInstance("136.10.1.142", 5151);
          } catch (SeException localSeException2) {
            localSeInstance = null;
          }
        }
      }

      System.out.println("SDE instance is created. ");
      System.out.println("Listing all on-line users. ");
      SeInstance.SeInstanceUsers[] arrayOfSeInstanceUsers = localSeInstance.getUsers();
      if (arrayOfSeInstanceUsers.length > 0) {
        for (int i = 0; i < arrayOfSeInstanceUsers.length; ++i) {
          System.out.println(arrayOfSeInstanceUsers[i].getServerPid() + " | " + arrayOfSeInstanceUsers[i].getUserName() + " | " + arrayOfSeInstanceUsers[i].getNodeName());
        }
      }
      System.out.println(" ");
      return arrayOfSeInstanceUsers.length; } catch (Exception localException) {
    }
    return 0;
  }

  private static void KillProcess(int paramInt)
  {
    try {
      System.out.println("Try to create a SDE instance.");
      SeInstance localSeInstance = new SeInstance("tcserver", 5151);
      System.out.println("Killing selected process: " + paramInt);
      localSeInstance.killProcess(paramInt, "sde");
      System.out.println("Finished.");
      localSeInstance = null;
    } catch (SeException localSeException) {
      localSeException.printStackTrace();
    }
  }

  private static void KillAllProcess() {
    try {
      System.out.println("Try to create a SDE instance.");
      SeInstance localSeInstance = null;
      while (localSeInstance == null) {
        try {
          localSeInstance = new SeInstance("136.10.1.112", 5151);
        } catch (SeException localSeException2) {
          localSeInstance = null;
          try {
            localSeInstance = new SeInstance("136.10.1.142", 5151);
          } catch (SeException localSeException3) {
            localSeInstance = null;
          }
        }
      }
      System.out.println("Killing all process...");
      localSeInstance.killAllProcesses("sde123");
      System.out.println("Finished.");
      localSeInstance = null;
    } catch (SeException localSeException1) {
      localSeException1.printStackTrace();
    }
  }
}