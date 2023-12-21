
#if !defined(AFX_GLIDESITE_H__27FA845F_464C_4836_B1B3_1B8237D5BDD2__INCLUDED_)
#define AFX_GLIDESITE_H__27FA845F_464C_4836_B1B3_1B8237D5BDD2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include <vector>
using std::vector;

/**
 * <p>Title: GlideSite</p>
 * <p>Description: Object to store glide signaldata</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CGlideSite  
{
public:
	CGlideSite();
	virtual ~CGlideSite();
	CGlideSite(int siteid,int itptNodeid,int aimsunNodeid,CString region,int ssno,int ppOffset, int lpOffset);
	void setSiteID(int newID);
	void setItptNodeID(int newID);
	void setAimsunNodeID(int newID);
	void setRegionName(CString newRC);
	void setSSNo(int newSS);
	void setLPOffset(int newvalue);
	void setPPOffset(int newvalue);
	void addLPOffset(int newvalue);
	void setPhaseA(int newvalue);
	void setPhaseB(int newvalue);
	void setPhaseC(int newvalue);
	void setPhaseD(int newvalue);
	void setPhaseE(int newvalue);
	void setPhaseF(int newvalue);
	void setPhaseG(int newvalue);

	//For processed offset
	void setStaticOffsetValue(int dayCat,int newvalue);
	int getStaticOffsetValue(int dayCat);
	void setStaticPhaseTiming(int dayCat,int ptA,int ptB,int ptC,int ptD,int ptE,int ptF,int ptG);
	int  getStaticSignalPhaseTiming(int dayCat, int index);

	int getSiteID();
	int getItptNodeID();
	int getAimsunNodeID();
	CString getRegionName();
	int getSSNo();
	int getLPOffset();
	int getPPOffset();
	int getPhaseA();
	int getPhaseB();
	int getPhaseC();
	int getPhaseD();
	int getPhaseE();
	int getPhaseF();
	int getPhaseG();
	void printStaticSignalTimingWkday();
	void printStaticSignalTimingSat();
	void printStaticSignalTimingSun();

	//To collect historical data for analysis
	void addCumCycleLength(int dayCat,int cycleLength);
	void addSplitPlanCtr(int dayCat,int spID);
	int computeAveCycleLength(int dayCat);
	int computeMostFrequentSPID(int dayCat);
	void resetSplitPlanCtr(int dayCat);
	void resetCumCycleLength(int dayCat);

	void addOffsetPlanCtr(int dayCat,int cycleLength);
	void addLinkPlanCtr(int dayCat,int spID);
	int computeMostFrequentLPID(int dayCat);
	int computeMostFrequentOPID(int dayCat);
	void resetLinkPlanCtr(int dayCat);
	void resetOffsetPlanCtr(int dayCat);

private:
	int site_ID; //GLIDE Site ID, also node name in AIMSUN
	int itpt_NodeID;
	int aimsun_NodeID;
	CString regionName;
	int subsystemNo;
	//For processing of Offset
	int lp_Offset; //between SS
	int pp_Offset; //Internal within SS

	//IMPORTANT - this is live timing from OPE DB. Used for SIMOpeEngine
	int pt_A; //Iphase time of A
	int pt_B; 
	int pt_C; 
	int pt_D; 
	int pt_E; 
	int pt_F; 
	int pt_G; 
	//Processed Offset, stored in file
	int wkdayAM_Offset;
	int wkdayInter_Offset;
	int wkdayPM_Offset;
	int wkdayNight_Offset;
	int satAM_Offset;
	int satInter_Offset;
	int satPM_Offset;
	int satNight_Offset;
	int sunAM_Offset;
	int sunInter_Offset;
	int sunPM_Offset;
	int sunNight_Offset;

	//Static Signal timing stored in file, For SDE use. Indexed by Phase A,B,C,D,E,F,G
	vector<int> wkdayAM_pt;
	vector<int> wkdayInter_pt;
	vector<int> wkdayPM_pt;
	vector<int> wkdayNight_pt;
	vector<int> satAM_pt;
	vector<int> satInter_pt;
	vector<int> satPM_pt;
	vector<int>satNight_pt;
	vector<int> sunAM_pt;
	vector<int> sunInter_pt;
	vector<int> sunPM_pt;
	vector<int> sunNight_pt;

	//To collect historical data for analysis
	long cumCL_wkdayAM;
	long cumCL_wkdayPM;
	long cumCL_wkdayInter;
	long cumCL_wkdayNight;
	long cumCL_satAM;
	long cumCL_satPM;
	long cumCL_satInter;
	long cumCL_satNight;
	long cumCL_sunAM;
	long cumCL_sunPM;
	long cumCL_sunInter;
	long cumCL_sunNight;
	vector<int>  ctrSP_wkdayAM; //Indexed by SP ID
	vector<int>  ctrSP_wkdayInter;
	vector<int>  ctrSP_wkdayPM;
	vector<int>  ctrSP_wkdayNight;
	vector<int>  ctrSP_satAM;
	vector<int>  ctrSP_satInter;
	vector<int>  ctrSP_satPM;
	vector<int>  ctrSP_satNight;
	vector<int>  ctrSP_sunAM;
	vector<int>  ctrSP_sunInter;
	vector<int>  ctrSP_sunPM;
	vector<int>  ctrSP_sunNight;

	vector<int>  ctrLP_wkdayAM; //Indexed by LP ID
	vector<int>  ctrLP_wkdayInter;
	vector<int>  ctrLP_wkdayPM;
	vector<int>  ctrLP_wkdayNight;
	vector<int>  ctrLP_satAM;
	vector<int>  ctrLP_satInter;
	vector<int>  ctrLP_satPM;
	vector<int>  ctrLP_satNight;
	vector<int>  ctrLP_sunAM;
	vector<int>  ctrLP_sunInter;
	vector<int>  ctrLP_sunPM;
	vector<int>  ctrLP_sunNight;

	vector<int>  ctrOP_wkdayAM; //Indexed by OP ID
	vector<int>  ctrOP_wkdayInter;
	vector<int>  ctrOP_wkdayPM;
	vector<int>  ctrOP_wkdayNight;
	vector<int>  ctrOP_satAM;
	vector<int>  ctrOP_satInter;
	vector<int>  ctrOP_satPM;
	vector<int>  ctrOP_satNight;
	vector<int>  ctrOP_sunAM;
	vector<int>  ctrOP_sunInter;
	vector<int>  ctrOP_sunPM;
	vector<int>  ctrOP_sunNight;

};

#endif // !defined(AFX_GLIDESITE_H__27FA845F_464C_4836_B1B3_1B8237D5BDD2__INCLUDED_)
