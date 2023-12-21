// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:27 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   EwaySegTravelTime.java

package itransport.tim.diss.mysqlbean.traveltime;

// Referenced classes of package itransport.tim.diss.mysqlbean.traveltime:
//            LinkTTData

public class EwaySegTravelTime {

	private int			mDBSegTT_;
	private String		mStartPt_;
	private String		mEndPt_;
	private LinkTTData	mLinkTTDataVect_[];

	public EwaySegTravelTime(int nlink) {
		mStartPt_ = "";
		mEndPt_ = "";
		mLinkTTDataVect_ = new LinkTTData[nlink];
	}

	public EwaySegTravelTime(String startpt, String endpt, int tt) {
		mStartPt_ = startpt;
		mEndPt_ = endpt;
		mDBSegTT_ = tt;
	}

	public void setStartPt(String start_pt) {
		mStartPt_ = start_pt;
	}

	public void setEndPt(String end_pt) {
		mEndPt_ = end_pt;
	}

	public String getStartPt() {
		return mStartPt_;
	}

	public String getEndPt() {
		return mEndPt_;
	}

	public int getDBSegTT() {
		return mDBSegTT_;
	}

	public LinkTTData[] getLinkTTData() {
		return mLinkTTDataVect_;
	}

	public int getRawSegTT() {
		double tt = 0.0D;
		LinkTTData data = null;
		for (int i = 0; i < mLinkTTDataVect_.length; i++)
			tt += mLinkTTDataVect_[i].getTT();

		if (tt < (double) 0)
			tt = 1.0D;
		return (int) (tt + 0.80000000000000004D);
	}

	public int getStartLinkId() {
		if (mLinkTTDataVect_.length > 0) {
			return mLinkTTDataVect_[0].getID();
		} else {
			return -1;
		}
	}

	public int getEndLinkId() {
		if (mLinkTTDataVect_.length > 0) {
			return mLinkTTDataVect_[mLinkTTDataVect_.length - 1].getID();
		} else {
			return -1;
		}
	}
}