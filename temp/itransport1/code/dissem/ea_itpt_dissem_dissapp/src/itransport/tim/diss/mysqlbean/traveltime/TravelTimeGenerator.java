// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   TravelTimeGenerator.java

package itransport.tim.diss.mysqlbean.traveltime;

import itransport.tim.diss.mysqlbean.MySqlSvc;
import java.io.*;
import java.util.*;

// Referenced classes of package itransport.tim.diss.mysqlbean.traveltime:
//            EwayTravelTime, RoadLine, EwaySegTravelTime

public class TravelTimeGenerator
{

    private String mExpSym_[] = {
        "aye1", "aye2", "bke1", "bke2", "cte1", "cte2", "ecp1", "ecp2", "kje1", "kje2", 
        "pie1", "pie2", "sle1", "sle2", "tpe1", "tpe2"
    };
    private EwayTravelTime mEwayTT_[];
    private Hashtable mRoadHash_;
    private MySqlSvc mSqlSvc_;
    private Properties mDissemProp_;

    public TravelTimeGenerator(MySqlSvc sqlsvc, String dataDir)
    {
        mRoadHash_ = new Hashtable(35000);
        mSqlSvc_ = sqlsvc;
        initRoadHash(String.valueOf(String.valueOf(dataDir)).concat("/roadltasegment.txt"));
        String filename[] = new String[mExpSym_.length];
        mEwayTT_ = new EwayTravelTime[mExpSym_.length];
        for(int i = 0; i < mExpSym_.length; i++)
        {
            filename[i] = String.valueOf(String.valueOf(mExpSym_[i].toUpperCase())).concat(".txt");
            mEwayTT_[i] = new EwayTravelTime(String.valueOf(String.valueOf(dataDir)).concat("/"), filename[i], mRoadHash_);
        }

        mRoadHash_ = null;
    }

    public boolean initRoadHash(String filename)
    {
        int no = 0;
        int noCoord = 0;
        int nToken = 0;
        String input = "";
        String token = "";
        String idStr = "";
        String roadCat = "";
        String roadCode = "";
        String roadName = "";
        System.out.print(String.valueOf(String.valueOf((new StringBuffer("Road segment data file <")).append(filename).append("> read....."))));
        try
        {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            input = br.readLine();
            input = br.readLine();
            input = br.readLine();
            input = br.readLine();
            input = br.readLine();
            input = br.readLine();
            no = Integer.parseInt(input);
            for(int i = 0; i < no; i++)
            {
                input = br.readLine();
                StringTokenizer sTokenizer = new StringTokenizer(input, " ");
                nToken = sTokenizer.countTokens();
                idStr = sTokenizer.nextToken();
                roadCat = sTokenizer.nextToken();
                if(nToken > 2)
                    roadCode = sTokenizer.nextToken();
                if(nToken > 3)
                {
                    roadName = sTokenizer.nextToken();
                    for(int j = 4; j < nToken; j++)
                        roadName = String.valueOf(roadName) + String.valueOf(" ".concat(String.valueOf(String.valueOf(sTokenizer.nextToken()))));

                }
                do
                {
                    input = br.readLine();
                    if(nToken == 3 && input.length() > 5)
                    {
                        roadName = input.trim();
                        input = br.readLine();
                    }
                } while(input.equals(" "));
                noCoord = Integer.parseInt(input);
                float floatX[] = new float[noCoord];
                float floatY[] = new float[noCoord];
                for(int j = 0; j < noCoord; j++)
                {
                    input = br.readLine();
                    sTokenizer = new StringTokenizer(input, " ");
                    token = sTokenizer.nextToken();
                    int x = Integer.parseInt(token);
                    token = sTokenizer.nextToken();
                    int y = Integer.parseInt(token);
                    floatX[j] = x;
                    floatY[j] = y;
                }

                RoadLine rl = new RoadLine(Integer.parseInt(idStr), floatX, floatY, roadCode, roadCat, roadName.toUpperCase());
                Integer indexID = new Integer(rl.getLinkID());
                mRoadHash_.put(indexID, rl);
            }

            br.close();
            System.out.print("completed\n");
        }
        catch(RuntimeException re)
        {
            re.printStackTrace();
            boolean flag = false;
            return flag;
        }
        catch(Exception e)
        {
            e.printStackTrace();
            boolean flag1 = false;
            return flag1;
        }
        return true;
    }

    public void UpdateTravelTime(Hashtable spHash)
    {
        int result[] = null;
        Vector segTTVect = null;
        Vector sqlStmt = new Vector();
        EwaySegTravelTime segTT = null;
        String singleStmt = "";
        String queryStmt[] = null;
        System.out.println("*****Update Travel Time into DB*****");
        for(int i = 0; i < mExpSym_.length; i++)
        {
            mEwayTT_[i].updateEwayTT(spHash);
            segTTVect = mEwayTT_[i].getEwayTravelTime();
            for(int k = 0; k < segTTVect.size(); k++)
            {
                segTT = (EwaySegTravelTime)segTTVect.elementAt(k);
                singleStmt = (new StringBuffer("INSERT INTO TRAVEL_TIME VALUES('")).append(k).append("', '").append(mEwayTT_[i].getExpressName()).append("', '").append(mEwayTT_[i].getDir()).append("', '").append(mEwayTT_[i].getFarEndPoint()).append("', '").append(segTT.getStartPt()).append("', '").append(segTT.getEndPt()).append("', '").append(segTT.getRawSegTT()).append("', '").append(segTT.getStartLinkId()).append("', '").append(segTT.getEndLinkId()).append("')").toString();
                sqlStmt.addElement(singleStmt);
            }

        }

        queryStmt = new String[sqlStmt.size()];
        for(int j = 0; j < sqlStmt.size(); j++)
            queryStmt[j] = (String)sqlStmt.elementAt(j);

        mSqlSvc_.connect();
        mSqlSvc_.executeUpdate("TRUNCATE TRAVEL_TIME");
        result = mSqlSvc_.executeBatch(queryStmt);
        mSqlSvc_.disconnect();
    }
}