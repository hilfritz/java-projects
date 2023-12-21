
#if !defined(AFX_IPCMD_H__D6D25605_E70F_46FB_AE61_FD5916A3562C__INCLUDED_)
#define AFX_IPCMD_H__D6D25605_E70F_46FB_AE61_FD5916A3562C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

/**
 * <p>Title: IPCmd</p>
 * <p>Description: Object to store IP Command data</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20060102     6.3				Sim Ho		Added 4 attributes for KPE
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CIPCmd  
{
public:
	CIPCmd();
	virtual ~CIPCmd();
	CIPCmd(const itransport::structIPCmd& _ipcmd);

	void setCmdID(CORBA::Long newCmdID);
	void setSysID(CORBA::String_var newSysid);
	void setEqtCtrType(CORBA::String_var newCtrType);
	void setEqtSiteID(CORBA::String_var newSiteID);
	void setCmdParam(CORBA::String_var newCmdParam);
	void setCmdStatus(CORBA::String_var newCmdStatus);
	void setOpeStatus(CORBA::String_var newOpeStatus);
	void setTaggingStatus(CORBA::String_var newTagStatus);
	void setAck(CORBA::Long newAck);
	//Overloaded methods
	void setSysID(CString newSysid);
	void setEqtCtrType(CString newCtrType);
	void setEqtSiteID(CString newSiteID);
	void setCmdParam(CString newCmdParam);
	void setCmdStatus(CString newCmdStatus);
	void setOpeStatus(CString newOpeStatus);
	void setTaggingStatus(CString newTagStatus);
	
	long getCmdID();
	CString getSysID();
	CString getEqtCtrType();
	CString getEqtSiteID();
	CString getCmdParam();
	CString getCmdStatus();
	CString getOpeStatus();
	CString getTaggingStatus();
	long getAck();

	//for KPE
	int getLocType();
	int getLocCode();
	int getDir();
	CString getRdname();
	void setLocType(int newValue);
	void setLocCode(int newValue);
	void setDir(int newValue);
	void setRdname(CString newValue);

private:
	long CMD_ID;
	CString SYS_ID;
	CString CTRL_TYPE;
	CString SITE_ID;
	CString CMD_PARAM;
	CString CMD_STATUS;
	CString OPE_STATUS;
	CString TAGGING_STATUS;
	long ACK;

	//For KPE, no IR, so have to assume some IR param in the IP cmd
	int LOCTYPE;
	int LOCCODE;
	int DIR;
	CString RDNAME;
};

#endif // !defined(AFX_IPCMD_H__D6D25605_E70F_46FB_AE61_FD5916A3562C__INCLUDED_)
