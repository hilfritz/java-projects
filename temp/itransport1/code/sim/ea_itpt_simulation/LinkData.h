
#if !defined(AFX_LINKDATA_H__06EF7CF7_D0DE_475C_886A_A519C606CA51__INCLUDED_)
#define AFX_LINKDATA_H__06EF7CF7_D0DE_475C_886A_A519C606CA51__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "time.h"

/**
 * <p>Title: LinkData</p>
 * <p>Description: Object to store Link data</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CLinkData  
{
public:
	CLinkData();
	virtual ~CLinkData();
	CLinkData::CLinkData(long sectID, long externalID,float linklength,int vehType,CTime initime,CTime endtime, float speed, int vol,int traveltime);
	void setSectionID(long newID);
	void setExternalID(long newID);
	void setInitialTime(int newtime);
	void setEndTime(int newtime);
	void setTravelTime(int newtime);
	void setInitialCTime(CTime newCtime);
	void setEndCTime(CTime newCtime);
	void setSpeed(float newspd);
	void setLinkLength(float newlength);
	void setVolume(int newvol);
	void setVehType(int newtype);
	void setUserDefCost(float newvalue);
	void setNumLane(int newvalue);
	//for OD Match
	void setVolumeDev(float newvol);
	void setVolumeMin(int newvol);
	void setVolumeMax(int newvol);
	void setDetExtID(CString newid);

	long getSectionID();
	long getExternalID();
	int getInitialTime();  //only want in seconds, don't want date part
	int getEndTime();  //only want in seconds, don't want date part
	CTime getInitialCTime();  //only want in seconds, don't want date part
	CTime getEndCTime();  //only want in seconds, don't want date part
	float getSpeed();
	int getVolume();
	int getVehType();
	float getLinkLength();
	int getTravelTime();
	float getUserDefCost();
	int getNumLane();
	//for OD Match
	float getVolumeDev();
	int getVolumeMin();
	int getVolumeMax();
	CString getDetExtID();
private:
	long section_ID;
	long external_ID;
	CTime ini_time; //includes date data as well
	CTime end_time; 
	float speed;
	int volume;
	int veh_type; //Link Data can be separated into different veh types' volume.  0= ALL Veh Types
	float link_length; //so that can compute TT based on spd
	int traveltime; //in seconds
	//For ERP
	float userDefCost;
	//For Eway Linkage
	int numLane;
	//More for OD matcher
	float devVolume;  //Deviation in volume across days
	int minVolume; //Minimum Volume across days
	int maxVolume; //Maximum Volume across days
	CString det_ExternalID;  //Associated detector on this link
};

#endif // !defined(AFX_LINKDATA_H__06EF7CF7_D0DE_475C_886A_A519C606CA51__INCLUDED_)
