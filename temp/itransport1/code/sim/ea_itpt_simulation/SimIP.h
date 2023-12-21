
#if !defined(AFX_SIMIP_H__C7396B93_EA32_40D4_808A_7316A4411E80__INCLUDED_)
#define AFX_SIMIP_H__C7396B93_EA32_40D4_808A_7316A4411E80__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "IPCmd.h" 
#include <vector>
#include "IPAction.h" 

using std::vector;

/**
 * <p>Title: SimIP</p>
 * <p>Description: Object to store IP data, contains sub object IPCmd</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSimIP  
{
public:
	CSimIP();
	virtual ~CSimIP();
	CSimIP(CORBA::Long IRID, CORBA::Long IPID, CTime startCTime, const itransport::IPCmdList& _ifm_ip);
	//Methods
	void setIRID(CORBA::Long newIRID);
	void setIPID(CORBA::Long newIPID);
	void setEndCTime(CTime newCTime);
	void setStartCTime(CTime newCTime);

	long getIRID();
	long getIPID();
	CTime getStartCTime();
	CTime getEndCTime();
	int getStartTimeInSec();
	int getEndTimeInSec();
	int getNumCmds();
	void printAllCmds();
	void addIPCmd(CIPCmd newCmd);
	CIPCmd getIPCmd(int index);
	//Added SimHo  20050329.  For conversion of IPCmds to Actions
	int getNumActions();
	void addIPAction(CIPAction newAction);
	CIPAction getIPAction(int index);
	void printAllActions();
	void printAction(int index);
	void printCmd(int index);

private:
	// Variables of structIPCmd
	long IR_ID;
	long IP_ID;
	vector< CIPCmd > vtr_Cmds;
	CTime START_TIME;
	CTime END_TIME;
	//Added SimHo  20050329.  For conversion of IPCmds to Actions
	vector< CIPAction > vtr_Actions;

};

#endif // !defined(AFX_SIMIP_H__C7396B93_EA32_40D4_808A_7316A4411E80__INCLUDED_)
