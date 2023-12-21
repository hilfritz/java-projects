// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   EwayTravelTime.java

package itransport.tim.diss.mysqlbean.traveltime;

import java.io.*;
import java.util.Hashtable;
import java.util.Vector;

// Referenced classes of package itransport.tim.diss.mysqlbean.traveltime:
//            EwaySegTravelTime, LinkTTData, RoadLine

public class EwayTravelTime
{

    private int mDir_;
    private String mEwayName_;
    private String mFarEndPoint_;
    private Vector mSegTTDataVect_;

    public EwayTravelTime(String path, String filename, Hashtable RoadHash)
    {
        mFarEndPoint_ = "";
        mEwayName_ = filename.substring(0, filename.length() - 4);
        mDir_ = Integer.parseInt(mEwayName_.substring(mEwayName_.length() - 1));
        mEwayName_ = mEwayName_.substring(0, mEwayName_.length() - 1);
        mSegTTDataVect_ = new Vector();
        readEwyData(String.valueOf(path) + String.valueOf(filename), RoadHash);
    }

    public EwayTravelTime(String ewayName, int dir, String farEnd, Vector segttVect)
    {
        mEwayName_ = ewayName;
        mDir_ = dir;
        mFarEndPoint_ = farEnd;
        mSegTTDataVect_ = segttVect;
    }

    public String getFarEndPoint()
    {
        return mFarEndPoint_;
    }

    public String getExpressName()
    {
        return mEwayName_;
    }

    public int getDir()
    {
        return mDir_;
    }

    public Vector getEwayTravelTime()
    {
        return mSegTTDataVect_;
    }

    private void readEwyData(String filename, Hashtable roadHash)
    {
        int nLinks = 0;
        int linkID = 0;
        String location = "";
        EwaySegTravelTime segTT = null;
        LinkTTData linkTTData[] = null;
        System.out.print(String.valueOf(String.valueOf((new StringBuffer("Selected segment data file <")).append(filename).append("> read....."))));
        try
        {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            for(String input = br.readLine(); input != null; input = br.readLine())
            {
                if(!input.startsWith("*"))
                    continue;
                location = input.substring(1);
                if(segTT != null)
                    segTT.setEndPt(location);
                input = br.readLine();
                if(input != null && input.startsWith("**"))
                    mFarEndPoint_ = input.substring(2, input.length());
                for(input = br.readLine(); input != null && input.trim().length() == 0; input = br.readLine());
                if(input == null || input.trim().length() == 0)
                    break;
                nLinks = Integer.parseInt(input);
                segTT = new EwaySegTravelTime(nLinks);
                segTT.setStartPt(location);
                linkTTData = segTT.getLinkTTData();
                for(int i = 0; i < nLinks; i++)
                {
                    input = br.readLine();
                    linkID = Integer.parseInt(input);
                    linkTTData[i] = new LinkTTData(linkID, getLinkLength(linkID, roadHash));
                }

                mSegTTDataVect_.addElement(segTT);
            }

            br.close();
            System.out.print("completed\n");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    private double getLinkLength(int linkId, Hashtable roadHash)
    {
        RoadLine rl = null;
        double len = 0.0D;
        rl = (RoadLine)roadHash.get(new Integer(linkId));
        if(rl == null)
            rl = (RoadLine)roadHash.get(new Integer(linkId - 1));
        if(rl != null)
            len = rl.getLength();
        return len;
    }

    public void updateEwayTT(Hashtable spHash)
    {
        int defaultSpeed = 60;
        int maxSpeed = 90;
        int speed = 0;
        Integer intSpeed = null;
        double travelTime = 0.0D;
        EwaySegTravelTime segTT = null;
        LinkTTData linkTTData[] = null;
        for(int i = 0; i < mSegTTDataVect_.size(); i++)
        {
            segTT = (EwaySegTravelTime)mSegTTDataVect_.elementAt(i);
            linkTTData = segTT.getLinkTTData();
            for(int j = 0; j < linkTTData.length; j++)
            {
                speed = defaultSpeed;
                if(spHash != null)
                {
                    intSpeed = (Integer)spHash.get(new Integer(linkTTData[j].getID()));
                    if(intSpeed != null)
                    {
                        speed = intSpeed.intValue();
                        if(speed < 0)
                            speed = -speed;
                    }
                }
                if(speed == 0)
                    speed = defaultSpeed;
                if(speed > maxSpeed)
                    speed = maxSpeed;
                travelTime = (linkTTData[j].getLength() / (double)0xf4240 / (double)speed) * (double)60;
                linkTTData[j].setTT(travelTime);
            }

        }

    }
}