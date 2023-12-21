// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   Incident.java

package itransport.tim.diss.mysqlbean;

import java.sql.Timestamp;

public class Incident
{
    private int mIRID_;
    private int mZoneID_;
    private int mType_;
    private Timestamp mStartDate_;
    private Timestamp mEndDate_;
    private String mRoadname_;
    private int mDir_;
    private float mUpPt_;
    private float mDnPt_;
    private int mUpLink_;
    private int mDnLink_;
    private double mStartXCoor_;
    private double mStartYCoor_;
    private double mEndXCoor_;
    private double mEndYCoor_;
    private int mUpNodeID_;
    private int mDnNodeID_;
    private String mUpNodeDesc_;
    private String mDnNodeDesc_;
    private int mDistToUpNode_;
    private int mLocType_;
    private int mLocCode_;
    private String mLocDetail_;
    private String mLaneBlk_;
    private int mSource_;
    private boolean mCongStatus_;
    private Timestamp mCongtStartDate_;
    private Timestamp mCongtEndDate_;
    private float mQEndPt_;
    private double mQEndXCoor_;
    private double mQEndYCoor_;
    private Timestamp mTimeOfRemoval_;
    private int mTypeDetail_;
    private int mNoOfFatal_;
    private int mNoOfSerious_;
    private int mNoOfSlight_;
    private String mMsg_;
    private String mComments_;
    private int mVeriState_;
    private Timestamp mDispatchVRS_;
    private Timestamp mDispatchLTM_;
    private int mNbOfVeh_;
    private Timestamp mZeroTimeStamp_;
    private int mDisplayID_;
    private int mCauseID_;
    private int mImportant_;
    private String mOtherSource_;
    private String mCamID_;
    private float mLinkUpNodeDist_;
    private int mUpNodeSiteID_;
    private int mDnNodeSiteID_;
    private double mMaxQLength_;
    private double mTunelX_;
    private double mTunnelY_;
    private String mFaxComments_;
    
    

    public Incident(int ir, int zID, int type, Timestamp sdate, Timestamp edate, String rd, int dir, 
            float upt, float dpt, int ulink, int dlink, double sXCoor, double sYCoor, double eXCoor, double eYCoor, int uNodeId, int dNodeId, 
            String uNodeDesc, String dNodeDesc, int dist2UpNode, int loctype, int loccode, String locdetail, String laneblk, 
            int src, boolean cstatus, Timestamp csdate, Timestamp cedate, float qept, double qeXCoor, 
            double qeYCoor, Timestamp tremoval, int detail, int nfatal, int nserious, int nslight, 
            String msg, String comments, int veriState, Timestamp dispatchVRS, Timestamp dispatchLTM, int nbOfVeh,
            int displayID, int causeID, int important, String otherSource, String camID, float linkUpNodeDist, int upNodeSiteID, int dnNodeSiteID,
            double maxQLength, double tunnelX, double tunnelY, String faxComments)
    {
        mIRID_ = ir;
        mZoneID_ = zID;
        mType_ = type;
        mStartDate_ = sdate;
        mEndDate_ = edate;
        mRoadname_ = rd;
        mDir_ = dir;
        mUpPt_ = upt;
        mDnPt_ = dpt;
        mUpLink_ = ulink;
        mDnLink_ = dlink;
        mStartXCoor_ = sXCoor;
        mStartYCoor_ = sYCoor;
        mEndXCoor_ = eXCoor;
        mEndYCoor_ = eYCoor;
        mUpNodeID_ = uNodeId;
        mDnNodeID_ = dNodeId;
        mUpNodeDesc_ = uNodeDesc;
        mDnNodeDesc_ = dNodeDesc;
        mDistToUpNode_ = dist2UpNode;
        mLocType_ = loctype;
        mLocCode_ = loccode;
        mLocDetail_ = locdetail;
        mLaneBlk_ = laneblk;
        mSource_ = src;
        mCongStatus_ = cstatus;
        mCongtStartDate_ = csdate;
        mCongtEndDate_ = cedate;
        mQEndPt_ = qept;
        mQEndXCoor_ = qeXCoor;
        mQEndYCoor_ = qeYCoor;
        mTimeOfRemoval_ = tremoval;
        mTypeDetail_ = detail;
        mNoOfFatal_ = nfatal;
        mNoOfSerious_ = nserious;
        mNoOfSlight_ = nslight;
        mMsg_ = msg;
        mComments_ = comments;
        mVeriState_ = veriState;
        mDispatchVRS_ = dispatchVRS;
        mDispatchLTM_ = dispatchLTM;
        mZeroTimeStamp_ = new Timestamp(0L);
        mNbOfVeh_ = nbOfVeh;
        mDisplayID_ = displayID;
        mCauseID_ = causeID;
        mImportant_ = important;
        mOtherSource_ = otherSource;
        mCamID_ = camID;
        mLinkUpNodeDist_ = linkUpNodeDist;
        mUpNodeSiteID_ = upNodeSiteID;
        mDnNodeSiteID_ = dnNodeSiteID;
        mMaxQLength_ = maxQLength;
        mTunelX_ = tunnelX;
        mTunnelY_ = tunnelY;
        mFaxComments_ = faxComments;
    }

    public int getIRID()
    {
        return mIRID_;
    }

    public int getZoneID()
    {
        return mZoneID_;
    }

    public int getType()
    {
        return mType_;
    }

    public String getRoadname()
    {
        return mRoadname_;
    }

    public int getDir()
    {
        return mDir_;
    }

    public float getUpPt()
    {
        return mUpPt_;
    }

    public float getDnPt()
    {
        return mDnPt_;
    }

    public int getUplink()
    {
        return mUpLink_;
    }

    public int getDnlink()
    {
        return mDnLink_;
    }

    public double getStartXCoor()
    {
        return mStartXCoor_;
    }

    public double getStartYCoor()
    {
        return mStartYCoor_;
    }

    public double getEndXCoor()
    {
        return mEndXCoor_;
    }

    public double getEndYCoor()
    {
        return mEndYCoor_;
    }

    public int getUpNodeID()
    {
        return mUpNodeID_;
    }

    public int getDnNodeID()
    {
        return mDnNodeID_;
    }

    public String getUpNodeDesc()
    {
        return mUpNodeDesc_;
    }

    public String getDnNodeDesc()
    {
        return mDnNodeDesc_;
    }

    public int getDistToUpNode()
    {
        return mDistToUpNode_;
    }

    public int getLocType()
    {
        return mLocType_;
    }

    public int getLocCode()
    {
        return mLocCode_;
    }

    public String getLocDetail()
    {
        return mLocDetail_;
    }

    public String getLaneBlk()
    {
        return mLaneBlk_;
    }

    public int getSource()
    {
        return mSource_;
    }

    public boolean getCongStatus()
    {
        return mCongStatus_;
    }

    public float getQEndPt()
    {
        return mQEndPt_;
    }

    public double getQEndXCoor()
    {
        return mQEndXCoor_;
    }

    public double getQEndYCoor()
    {
        return mQEndYCoor_;
    }

    public int getTypeDetail()
    {
        return mTypeDetail_;
    }

    public int getNoOfFatal()
    {
        return mNoOfFatal_;
    }

    public int getNoOfSerious()
    {
        return mNoOfSerious_;
    }

    public int getNoOfSlight()
    {
        return mNoOfSlight_;
    }

    public String getMsg()
    {
        return mMsg_;
    }

    public String getComments()
    {
        return mComments_;
    }

    public int getVeriState()
    {
        return mVeriState_;
    }

    public String getStartDate()
    {
        if(mStartDate_ == null || mStartDate_.equals(mZeroTimeStamp_))
            return "";
        else
            return mStartDate_.toString();
    }
    
    public Timestamp getStartDateTimeStamp() {
        if(mStartDate_ == null || mStartDate_.equals(mZeroTimeStamp_))
            return null;
        else
            return mStartDate_;
    }

    public String getEndDate()
    {
        if(mEndDate_ == null || mEndDate_.equals(mZeroTimeStamp_))
            return "";
        else
            return mEndDate_.toString();
    }
    
    public Timestamp getEndDateTimeStamp() {
        if(mEndDate_ == null || mEndDate_.equals(mZeroTimeStamp_))
            return null;
        else
            return mEndDate_;
    }

    public String getCongtStartDate()
    {
        if(mCongtStartDate_ == null || mCongtStartDate_.equals(mZeroTimeStamp_))
            return "";
        else
            return mCongtStartDate_.toString();
    }
    
    public Timestamp getCongtStartDateTimeStamp()
    {
        if(mCongtStartDate_ == null || mCongtStartDate_.equals(mZeroTimeStamp_))
            return null;
        else
            return mCongtStartDate_;
    }

    public String getCongtEndDate()
    {
        if(mCongtEndDate_ == null || mCongtEndDate_.equals(mZeroTimeStamp_))
            return "";
        else
            return mCongtEndDate_.toString();
    }
    
    public Timestamp getCongtEndDateTimeStamp()
    {
        if(mCongtEndDate_ == null || mCongtEndDate_.equals(mZeroTimeStamp_))
            return null;
        else
            return mCongtEndDate_;
    }

    public String getTimeOfRemoval()
    {
        if(mTimeOfRemoval_ == null || mTimeOfRemoval_.equals(mZeroTimeStamp_))
            return "";
        else
            return mTimeOfRemoval_.toString();
    }
    
    public Timestamp getTimeOfRemovalTimeStamp()
    {
        if(mTimeOfRemoval_ == null || mTimeOfRemoval_.equals(mZeroTimeStamp_))
            return null;
        else
            return mTimeOfRemoval_;
    }

    public String getDispatchVRS()
    {
        if(mDispatchVRS_ == null || mDispatchVRS_.equals(mZeroTimeStamp_))
            return "";
        else
            return mDispatchVRS_.toString();
    }
    
    public Timestamp getDispatchVRSTimeStamp()
    {
        if(mDispatchVRS_ == null || mDispatchVRS_.equals(mZeroTimeStamp_))
            return null;
        else
            return mDispatchVRS_;
    }

    public String getDispatchLTM()
    {
        if(mDispatchLTM_ == null || mDispatchLTM_.equals(mZeroTimeStamp_))
            return "";
        else
            return mDispatchLTM_.toString();
    }
    
    public Timestamp getDispatchLTMTimeStamp()
    {
        if(mDispatchLTM_ == null || mDispatchLTM_.equals(mZeroTimeStamp_))
            return null;
        else
            return mDispatchLTM_;
    }
    
    public int getNbOfVeh()
    {
        return mNbOfVeh_;
    }

	public int getDisplayID() {
		return mDisplayID_;
	}
	
	public int getCauseID() {
		return mCauseID_;
	}

	public int getImportant() {
		return mImportant_;
	}

	public String getOtherSource() {
		return mOtherSource_;
	}

	public String getCamID() {
		return mCamID_;
	}

	public float getLinkUpNodeDist() {
		return mLinkUpNodeDist_;
	}

	public int getUpNodeSiteID() {
		return mUpNodeSiteID_;
	}

	public int getDnNodeSiteID() {
		return mDnNodeSiteID_;
	}

	public double getMaxQLength() {
		return mMaxQLength_;
	}

	public double getTunnelX() {
		return mTunelX_;
	}

	public double getTunnelY() {
		return mTunnelY_;
	}

	public String getFaxComments() {
		return mFaxComments_;
	}

}