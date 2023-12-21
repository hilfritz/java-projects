
#if !defined(AFX_IPACTION_H__3B4CDE7E_EC47_4A7D_9039_A11C25FD34F3__INCLUDED_)
#define AFX_IPACTION_H__3B4CDE7E_EC47_4A7D_9039_A11C25FD34F3__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

/**
 * <p>Title: IPAction</p>
 * <p>Description: Object to store IP action</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CIPAction  
{
public:
	CIPAction();
	virtual ~CIPAction();
	CIPAction(CString eqtID, CString type,CString cmdlist, int vehtype,int flane,int tlane,int ori,int des,float spdlim,float complevel,long flink,long tlink,int irtype, int irvis, int rampstatus);
	void copyAction(CIPAction* oriAct);
	void setActType(CString type);
	void setCmdList(CString cmd);
	void setVehType(int vehtype);
	void setFLane(int value);
	void setTLane(int value);
	void setOri(int value);
	void setDes(int value);
	void setSpdLimRed(float value);
	void setCompLevel(float value);
	void setFLink(long value);
	void setTLink(long value);
	void setIRType(int value);
	void setIRVisibility(int value);
	
	CString getActType();
	CString getCmdList();
	int getVehType();
	int getFLane();
	int getTLane();
	int getOri();
	int getDes();
	float getSpdLimRed();
	float getCompLevel();
	long getFLink();
	long getTLink();
	int getIRType();
	int getIRVisibility();
	//for easier checking SimHo 20050203
	CString getEqtSiteID();
	void setEqtSiteID(CString newSiteID);
	int getRampStatus();
	void setRampStatus(int newValue);

private:
	CString ACT_TYPE;
	CString CMD_LIST;
	int VEH_TYPE;
	int FLANE;
	int TLANE;
	int ORI_CENTROID;
	int DES_CENTROID;
	float SPDLIM_REDUCE;  //Spd Lim Reduction in %
	float COMPLEVEL;
	//Additional Attributes not known at start of constructing object
	long FLINK;
	long TLINK;
	int IRTYPE;
	int IRVISI;
	CString SITE_ID; //for easier checking
	int RAMPSTATUS;
};

#endif // !defined(AFX_IPACTION_H__3B4CDE7E_EC47_4A7D_9039_A11C25FD34F3__INCLUDED_)
