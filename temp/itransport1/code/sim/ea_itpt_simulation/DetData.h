#if !defined(AFX_DETDATA_H__6F9867BE_0DFC_4E1F_83FB_F8BF2A179FAC__INCLUDED_)
#define AFX_DETDATA_H__6F9867BE_0DFC_4E1F_83FB_F8BF2A179FAC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "time.h"

/**
 * <p>Title: DetData</p>
 * <p>Description: Object to store detector data</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class CDetData  
{
public:
	CDetData();
	virtual ~CDetData();
	CDetData::CDetData(long det_ID, CString externalID,CString det_Name,int vehType,CTime initime,CTime endtime, float speed, int count,float occ,float density,float headway);
	void setDetectorID(long newID);
	void setExternalID(CString newID);
	void setDetName(CString newName);
	void setInitialTime(int newtime);
	void setEndTime(int newtime);
	void setInitialCTime(CTime newCtime);
	void setEndCTime(CTime newCtime);
	void setVehType(int newtype);
	void setSpeed(float newspd);
	void setCount(int newcount);
	void setOccupancy(float newvalue);
	void setDensity(float newvalue);
	void setHeadway(float newvalue);	

	long getDetectorID();
	CString getExternalID();
	CString getDetName();
	int getInitialTime();  //only want in seconds, don't want date part
	int getEndTime();  //only want in seconds, don't want date part
	float getSpeed();
	int getCount();
	int getVehType();
	float getOccupancy();
	float getDensity();
	float getHeadway();

private:
	long det_ID;
	CString external_ID;
	CString det_Name;
	CTime ini_time; //includes date data as well
	CTime end_time; 
	int veh_type; //Detector Data can be separated into different veh types' volume.  0= ALL Veh Types
	float speed;
	int count; //veh count
	float occ; 
	float density; //% of occupancy
	float headway; //Ave hw btw veh (sec)
};

#endif // !defined(AFX_DETDATA_H__6F9867BE_0DFC_4E1F_83FB_F8BF2A179FAC__INCLUDED_)
