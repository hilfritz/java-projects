#if !defined(AFX_ERPZONE_H__7565ECCC_0B02_4DD0_A7A9_5C6722D79C99__INCLUDED_)
#define AFX_ERPZONE_H__7565ECCC_0B02_4DD0_A7A9_5C6722D79C99__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

/**
 * <p>Title: ErpZone</p>
 * <p>Description: Object to store Erp data</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

class CErpZone  
{
public:
	CErpZone();
	virtual ~CErpZone();
	CErpZone(CString zoneID,CTime startTime,CTime endTIme,float chgCar,float chgLgv,float chgHgv);
	
	void setZoneID(CString newID);
	void setStartCTime(CTime newTime);
	void setEndCTime(CTime newTime);
	void setChgCar(float newChg);
	void setChgLgv(float newChg);
	void setChgHgv(float newChg);

	CString getZoneID();
	CTime getStartCTime();
	CTime getEndCTime();
	float getChgCar();
	float getChgLgv();
	float getChgHgv();
	float computeAveUserDefCost();
	int getStartTimeInSec();
	int getEndTimeInSec();
private:
	CString zoneID;
	CTime startTime;
	CTime endTime;
	float chgCar;
	float chgLgv;
	float chgHgv;
	float aveUseDefCost;
};

#endif // !defined(AFX_ERPZONE_H__7565ECCC_0B02_4DD0_A7A9_5C6722D79C99__INCLUDED_)
