#if !defined(AFX_SIMIR_H__D9A3372F_BAEC_42A0_BAD1_819C45443218__INCLUDED_)
#define AFX_SIMIR_H__D9A3372F_BAEC_42A0_BAD1_819C45443218__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <vector>
#include "IPAction.h" 

using std::vector;

/**
 * <p>Title: SimIR</p>
 * <p>Description: Object to store IR data</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSimIR  
{
public:
		CSimIR();
		virtual ~CSimIR();
		CSimIR(const itransport::structSIMIR& _inc);

		//Assignment methods for public use. If Corba, then use constructor and private methods
		void setCongtStatus(int newStatus);
		void setVeriState(int newVeristate);
		void setType(int newType);
		void setTypeDetail(int newTypeDet);
		void setVisibility(int newVis);
		void setLocCode(int newLocCode);
		void setLocType(int newLocType);
		void setDir(int newVis);
		void setLaneBlockage(CString newLaneBlk);
		void setRoadname(CString newRd);
		void setLocDetail(CString newLocDetail);
		void setCTimeOfRemoval(CTime newTime);
		void setCongtStartCTime(CTime newTime);
		void setCongtEndCTime(CTime newTime);
		void setStartCTime(CTime newTime);
		void setEndCTime(CTime newTime);
		//Assignment methods that can be shared bcos same type
		void setIRID(CORBA::Long newIRID);
		void setDnNodeID(CORBA::Long newID);
		void setDnPoint(CORBA::Float newKm);
		void setQEndPoint(CORBA::Float newKm);
		void setUpNodeID(CORBA::Long newID);
		void setUpPoint(CORBA::Float newKm);
		void setCause(CORBA::Long newIRID);
		//Need to process, then set
		void setListLinkID(const char* newList);
		void setListIRLength(const char* newList);
		void setListDistToUpnode(const char* newList);

		long getIRID();
		CTime getCongtEndCTime();
		CTime getCongtStartCTime();
		long getDnNodeID();
		float getDnPoint();
		CTime getEndCTime();
		CString getLaneBlockage();
		float getQEndPoint();
		CTime getStartCTime();
		CTime getCTimeOfRemoval();
		CString getRoadname();
		long getUpNodeID();
		float getUpPoint();
		int getTypeDetail();
		int getVisibility();
		int getLocCode();
		int getLocType();
		int getType();
		int getCongtStatus();
		int getVeriState();
		CString getLocDetail();
		int getDir();
		long getCause();

		//Special processing b4 sending to AIMSUN
		float computeTotLengthInMeter();
		int getStartTimeInSec();
		int getEndTimeInSec();
		int getCongtStartTimeInSec();
		int getCongtEndTimeInSec();
		void printAttributes();
		
		//For multiple link IR
		int getNumLinkIDInList();
		long getLinkIDFromList(int index);
		float getLengthFromList(int index);
		float getDistToUpnodeFromList(int index);
		CString getLanesBlockInString();  //do some processing on Lane Blockage
		void getLinkLengthDistListInString(CList<CString, LPCSTR>*vtr_List);

		//Added SimHo  20050614.  For conversion of IR to Actions
		int getNumActions();
		void addIPAction(CIPAction newAction);
		CIPAction getIPAction(int index);
		void printAllActions();
		void printAction(int index);


private:
		// Variables of structSIMIR
		long IR_ID;
		CTime START_TIME;
		CTime END_TIME;
		float UP_POINT;
		float DN_POINT;
		long UP_NODE_ID;
		long DN_NODE_ID;
		CString LANE_BLOCKAGE;
		CTime CONGT_START_TIME;
		CTime CONGT_END_TIME;
		float Q_END_POINT;
		CTime TIME_OF_REMOVAL;
		CString ROADNAME;
		int TYPE_DETAIL;
		int TYPE;
		int VERISTATE;
		int VISIBILITY;//visibility for weather
		int LOC_TYPE;
		int LOC_CODE;
		int CONGT_STATUS;
		CString LOC_DETAIL;
		int DIR;
		long CAUSE; //linked IRID
		//Unused variables
//		BYTE ZONE_ID;		
//		CArray<IR_Partner,IR_Partner> Partner;

		//To cater for IR spanning across multiple links
		//Order of links is from Downstream(1st Link)  to Upstream (Last Link)
		vector< long> vtr_LinkID;
		vector< float > vtr_IRLength;
		vector< float > vtr_DistToUpnode;

		//Added SimHo  20050614  For conversion of IR to Actions
		vector< CIPAction > vtr_Actions;

		//Methods used internally bcos Corba assigned constructor
		void setCongtEndTime(CORBA::LongLong newTime);
		void setCongtStartTime(CORBA::LongLong newTime);
		void setCongtStatus(CORBA::Octet newStatus);
		void setVeriState(CORBA::Octet newVeristate);
		void setEndTime(CORBA::LongLong newTime);
		void setLaneBlockage(CORBA::String_var newLaneBlk);
		void setStartTime(CORBA::LongLong newTime);
		void setTimeOfRemoval(CORBA::LongLong newTime);
		void setType(CORBA::Octet newType);
		void setTypeDetail(CORBA::Octet newTypeDet);
		void setVisibility(CORBA::Octet newVis);
		void setLocCode(CORBA::Octet newLocCode);
		void setLocType(CORBA::Octet newLocType);
		void setRoadname(CORBA::String_var newRd);
		void setLocDetail(CORBA::String_var newLocDetail);
		void setDir(CORBA::Octet newVis);
};

#endif // !defined(AFX_SIMIR_H__D9A3372F_BAEC_42A0_BAD1_819C45443218__INCLUDED_)
