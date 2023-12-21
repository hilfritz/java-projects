
#if !defined(AFX_DAYCATPARAM_H__119774D9_D90F_4077_8D64_041D8613CD50__INCLUDED_)
#define AFX_DAYCATPARAM_H__119774D9_D90F_4077_8D64_041D8613CD50__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

/**
 * <p>Title: DayCatParam</p>
 * <p>Description: Object to store Day Category information</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CDayCatParam  
{
public:
	CDayCatParam();
	CDayCatParam(int dayCatHr, CString scenarioList, CString probnetList, CString pdtPssExpList, CString pdtSssExpList, CString aeiExpList, CString odList);
	virtual ~CDayCatParam();


	CString getPDTPssExpIDList();
	CString getPDTSssExpIDList();
	CString getAEIExpIDList();
	CString getScenarioList();
	CString getProbNetList();

	CString getAllODList();  //full list
	int getODFromList(int zoneID, int vehType);


private:
	void setCatAndHourOfDay(int dayCat);
	void setPDTPssExpIDList(CString newList);
	void setPDTSssExpIDList(CString newList);
	void setAEIExpIDList(CString newList);
	void setScenarioList(CString newList);
	void setProbNetList(CString newList);
	void setODList(CString newList);


	int DAYCAT_HROFDAY;
	//No need to put into vectors because no need to replace, these are constants
	//Note need different PDT for PSS and SSS to prevent override of result in DB
	CString PDT_PSS_EXP_LIST;  //Island,Z1,Z2.Z3,Z4,Z5
	CString PDT_SSS_EXP_LIST;  //Island,Z1,Z2.Z3,Z4,Z5
	CString AEI_EXP_LIST; //Z1,Z2.Z3,Z4,Z5
	CString ZONE_SCENARIO; //Island,Z1,Z2.Z3,Z4,Z5
	CString ZONE_PROBNET; //Island, Z1,Z2.Z3,Z4,Z5

	//These vectors store the default OD for each time period loaded from pty file.  Should not be changed
	vector<int> vtr_CarOD;  //Indexed by Island,Z1,Z2,Z3,Z4,Z5
	vector<int> vtr_LgvOD;  //Indexed by Island,Z1,Z2,Z3,Z4,Z5
	vector<int> vtr_HgvOD;  //Indexed by Island,Z1,Z2,Z3,Z4,Z5
};

#endif // !defined(AFX_DAYCATPARAM_H__119774D9_D90F_4077_8D64_041D8613CD50__INCLUDED_)
