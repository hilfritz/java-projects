// IPActionMap.h: interface for the CIPActionMap class.
//

#if !defined(AFX_IPACTIONMAP_H__50EAD8D8_31D9_498E_9DF2_3946B70E6CBC__INCLUDED_)
#define AFX_IPACTIONMAP_H__50EAD8D8_31D9_498E_9DF2_3946B70E6CBC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

//////////////////////////////////////////////////////////////////////
/**
 * <p>Title: IPActionMap</p>
 * <p>Description: Object to store VMS assoc link data</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20051010		6.0				Sim Ho		After Fault Free enhancement
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CIPActionMap  
{
public:
	CIPActionMap();
	virtual ~CIPActionMap();
	CIPActionMap(CString eqtID,float km, CString incRd, int incDir, int incLoctype,int incLoccode, CString incLocdetail, long eqtLink, long Flink, long Tlink, bool isStored);
	void setEqtID(CString value);
	void setKmMark(float value);
	void setFLink(long value);
	void setTLink(long value);
	void setEqtLink(long value);
	void setIncRd(CString value);
	void setIncLocType(int value);
	void setIncLocCode(int value);
	void setIncDir(int value);
	void setIncLocDetail(CString value);
	void setIsStoredInDB(bool isStored);

	CString getEqtID();
	float getKmMark();
	long getFLink();
	long getTLink();
	long getEqtLink();
	CString getIncRd();
	int getIncLocType();
	int getIncLocCode();
	int getIncDir();
	CString getIncLocDetail();
	CString getEqtType();
	bool getIsStoredInDB();

	void copyActionMap(CIPActionMap* oriAct);

private:
	CString EQT_ID;
	float KM_MARK;
	long FLINK;
	long TLINK;
	long EQTLINK;
	CString INC_RD;
	int INC_LOCTYPE;
	int INC_LOCCODE;
	int INC_DIR;
	CString INC_LOCDETAIL;
	CString EQT_TYPE; //derived from the eqt ID
	bool isStoredInDB;
};

#endif // !defined(AFX_IPACTIONMAP_H__50EAD8D8_31D9_498E_9DF2_3946B70E6CBC__INCLUDED_)
