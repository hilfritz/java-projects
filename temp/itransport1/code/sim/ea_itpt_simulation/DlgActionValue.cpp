// DlgActionValue.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "DlgActionValue.h"
#include "AddActionValue.h"
#include "ReportCtrl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


///////////////////////////////////////////// Global
CList <CIPAction,CIPAction&>CDlgActionValue::vtr_IPAction_; //This is only used during initialisation of Dlg, after that shall not be updated
CList <CIPAction,CIPAction&>CDlgActionValue::vtr_IPActionToInsert_; //Temp vector to hold objs to insert
CList <CIPAction,CIPAction&>CDlgActionValue::vtr_IPActionToDelete_; //Temp vector to hold objs to delete
CReportCtrl	CDlgActionValue::m_ListActionValue;  //List holding contents in table, for display purposes
CString CDlgActionValue::eqtType_;
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
CDlgActionValue::CDlgActionValue(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgActionValue::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgActionValue)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CDlgActionValue::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgActionValue)
	DDX_Control(pDX, IDC_LIST_ACTIONVALUE, m_ListActionValue);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgActionValue, CDialog)
	//{{AFX_MSG_MAP(CDlgActionValue)
	ON_BN_CLICKED(ID_BTN_ADD, OnBtnAdd)
	ON_BN_CLICKED(ID_BTN_CANCEL, OnBtnCancel)
	ON_BN_CLICKED(ID_BTN_DELETE, OnBtnDelete)
	ON_BN_CLICKED(ID_BTN_EDIT, OnBtnEdit)
	ON_WM_CLOSE()
	ON_BN_CLICKED(ID_BTN_OK, OnBtnOk)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgActionValue message handlers

BOOL CDlgActionValue::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
		//[1] Set window title
	SetWindowText(eqtType_); 

	//[2] Fill in List Control with vtr of IP Actions
	m_ListActionValue.SetGridLines(TRUE);
	m_ListActionValue.SetHeadings("ActType, 80; CmdList, 80; New Value, 80; Comp Level,80; Veh Class,80; From Lane, 80; To Lane,80");

	//Note: this vector is only used here when init dialog, after that will use ListCtrl to keep track of contents
	//so that no need synch btw list and vector
	POSITION pos=vtr_IPAction_.GetHeadPosition();
	for(int r=0;r<vtr_IPAction_.GetCount();r++){
		CIPAction ipAct=vtr_IPAction_.GetNext(pos);
		insertRowToList(r,ipAct);
	}
	vtr_IPAction_.RemoveAll(); //Added protection, clear contents so that this vector is not used anymore

	UpdateData(false);	//IMPORTANT - Means transfer data from member to Dialog

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}//end OnInitDialog

void CDlgActionValue::OnBtnAdd() 
{
	try{
		// TODO: Add your control notification handler code here
		CAddActionValue addActionValueDlg;  //Sub dialog to add 1 Sim Action Value
		CIPAction emptyObj;
		addActionValueDlg.setEqtTypeForGUIEnv(eqtType_,true,emptyObj);
		addActionValueDlg.DoModal();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","OnBtnAdd",e.what());
		AfxMessageBox("Unable to Add Sim Action Value",MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","OnBtnAdd","Unknown exception");
		AfxMessageBox("Unable to Add Sim Action Value",MB_ICONSTOP|MB_OK);
	}
}//end OnBtnAdd

void CDlgActionValue::OnBtnDelete() 
{
	CString msg;
	try{
		CIPAction objToDelete;
		POSITION posInList;
		int indexInList ;
		// TODO: Add your control notification handler code here
		if(m_ListActionValue.GetSelectedItemCount()==0){
			msg="No items selected, please highlight an item to delete";
			CLogger::writeLog(CLogger::DBG,"CDlgActionValue","OnBtnDelete",msg);
			AfxMessageBox(msg,MB_ICONSTOP|MB_OK);
		}
		else{
			posInList = m_ListActionValue.GetFirstSelectedItemPosition();
			while (posInList!=NULL) {//Can delete multiple objects at 1 go
				indexInList = m_ListActionValue.GetNextSelectedItem(posInList); 

				constructIPActionObj(indexInList,&objToDelete);
				vtr_IPActionToDelete_.AddTail(objToDelete); //Add to this temp vector
			}//pos not null
			msg.Format("vtr_IPActionToDelete_ size=%d",vtr_IPActionToDelete_.GetCount());
			CLogger::writeLog(CLogger::DBG,"CDlgActionValue","OnBtnDelete",msg);

			//Delete from DB
			((CSimulationApp*)AfxGetApp())->deleteSimActionValueFromDB(eqtType_,&vtr_IPActionToDelete_);

			//Delete from m_ListActionValue. To update display
			m_ListActionValue.DeleteAllSelectedItems();
		}
		//Clear vtr
		msg.Format("Deleted %d Sim Action Values for EqtType=%s",vtr_IPActionToDelete_.GetCount(),eqtType_);
		vtr_IPActionToDelete_.RemoveAll();
		//Inform user delete complete
		AfxMessageBox(msg,MB_ICONINFORMATION|MB_OK);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","OnBtnDelete",e.what());
		AfxMessageBox("Unable to Delete Sim Action Value",MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","OnBtnDelete","Unknown exception");
		AfxMessageBox("Unable to Delete Sim Action Value",MB_ICONSTOP|MB_OK);
	}
}//end OnBtnDelete

void CDlgActionValue::OnBtnEdit() 
{
	CString msg;
	CIPAction objToEdit;
	POSITION posInList;
	int indexInList;
	try{
		// TODO: Add your control notification handler code here
		if(m_ListActionValue.GetSelectedItemCount()==0){
			msg="No items selected, please highlight an item to edit";
			throw exception(msg);
		}
		else if(m_ListActionValue.GetSelectedItemCount()>1){
			msg="Too many items selected, please highlight one item to edit";
			throw exception(msg);
		}
		else{
			posInList = m_ListActionValue.GetFirstSelectedItemPosition();
			indexInList = m_ListActionValue.GetNextSelectedItem(posInList);
			//Copy contents from list to obj
			constructIPActionObj(indexInList,&objToEdit);

			msg.Format("ListIndex=%d to edit, Open a dialog to edit",indexInList);
			CLogger::writeLog(CLogger::DBG,"CDlgActionValue","OnBtnEdit",msg);
			 //Sub dialog to add 1 Sim Action Value
			CAddActionValue editActionValueDlg; 
			editActionValueDlg.setEqtTypeForGUIEnv(eqtType_,false,objToEdit);
			editActionValueDlg.DoModal();
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","OnBtnEdit",e.what());
		AfxMessageBox(e.what(),MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","OnBtnEdit","Unknown exception");
		AfxMessageBox("Unable to Edit Sim Action Value",MB_ICONSTOP|MB_OK);
	}	
}//end OnBtnEdit

void CDlgActionValue::setEqtTypeForGUIEnv(CString eqtType){
	CString msg;
	eqtType_=eqtType;
	msg.Format("eqtType=%s",eqtType_);
	CLogger::writeLog(CLogger::DBG,"CDlgActionValue","setEqtTypeForGUIEnv",msg);

	//Get the vtr of actions for this Eqt Type.  Only used for init dialog, later vtr will not be updated anymore
	vtr_IPAction_.RemoveAll(); //clear first,ensure empty
	((CSimulationApp*)AfxGetApp())->getVtrIPAction(eqtType_,&vtr_IPAction_);	
}//setEqtType

void CDlgActionValue::insertRowToList(int rowIndex,CIPAction ipAct)
{
	CString msg;
	CString strNewValue;
	CString strCL;
	CString strFlane;
	CString strTlane;
	CString strVehType;

	strCL.Format("%g",ipAct.getCompLevel());
	strVehType.Format("%d",ipAct.getVehType());
	if(ipAct.getActType()==CSimPty::IP_ACT_CHGSPD){
		strNewValue.Format("%g",ipAct.getSpdLimRed());
		strFlane.Format("%d",ipAct.getFLane());
		strTlane.Format("%d",ipAct.getTLane());
	}
	else if(ipAct.getActType()==CSimPty::IP_ACT_FORCETURN){
		strNewValue.Format("%d",ipAct.getIRType());  //Optional field, may or may not have value
		strFlane.Format("%d",ipAct.getOri());
		strTlane.Format("%d",ipAct.getDes());
	}
	else if(ipAct.getActType()==CSimPty::IP_ACT_LANECLOSE){
		strNewValue.Format("%d",ipAct.getIRType()); //Optional field, may or may not have value
		strFlane.Format("%d",ipAct.getFLane());
		strTlane.Format("%d",ipAct.getTLane());
	}
	else if(ipAct.getActType()==CSimPty::IP_ACT_FLOWRAMP || 
				ipAct.getActType()==CSimPty::IP_ACT_GREENRAMP){
		strNewValue.Format("%d",ipAct.getRampStatus()); //Optional field, may or may not have value
		strFlane.Format("%d",ipAct.getFLane());
		strTlane.Format("%d",ipAct.getTLane());
	}
	else{
		msg.Format("Unknown Acttype=%s",ipAct.getActType());
		throw exception(msg);
	}

	//Must be in string
	int isOk=m_ListActionValue.InsertItem(rowIndex,RGB(255,0,0), ipAct.getActType(), ipAct.getCmdList(),
			strNewValue,strCL,strVehType,strFlane,strTlane);
	if (isOk==-1){
		msg.Format("Unable to insert row=%d from list",rowIndex);
	}
	else{
		m_ListActionValue.UnSelectAllItems();
		m_ListActionValue.SelectItem(rowIndex,FALSE); //Highlight inserted row
		msg.Format("Inserted row=%d from list",rowIndex);
	}
	CLogger::writeLog(CLogger::TEST,"CDlgActionValue","deleteRowFromList",msg);

}//end insertRowToList

void CDlgActionValue::deleteRowFromList(int rowIndex)
{
	CString msg;
	int isOk=m_ListActionValue.DeleteItem(rowIndex);
	if (isOk==0)
		msg.Format("Unable to delete row=%d from list",rowIndex);
	else
		msg.Format("Deleted row=%d from list",rowIndex);
	CLogger::writeLog(CLogger::TEST,"CDlgActionValue","deleteRowFromList",msg);
}//end deleteRowFromList



void CDlgActionValue::OnClose() 
{
	// TODO: Add your message handler code here and/or call default
	int option=AfxMessageBox("Do you wish to pause Engine and reload buffer for changes to take effect?",MB_ICONQUESTION|MB_YESNO);
	if(option==IDYES){
		((CSimulationApp*)AfxGetApp())->OnReloadpty();
	}
	else{
		AfxMessageBox("Changes in DB have not taken any effect on simulation.\nPlease reload buffer for changes to take effect.",MB_ICONINFORMATION|MB_OK);
	}
	CDialog::OnClose();
}

void CDlgActionValue::OnBtnCancel() 
{
	// TODO: Add your control notification handler code here
/*	int option=AfxMessageBox("Do you wish to pause Engine and reload buffer for changes to take effect?",MB_ICONQUESTION|MB_YESNO);
	if(option==IDYES){
		((CSimulationApp*)AfxGetApp())->OnReloadpty();
	}	
	else{
		AfxMessageBox("Changes in DB have not taken any effect on simulation",MB_ICONINFORMATION|MB_OK);
	}*/
	AfxMessageBox("Changes in DB have not taken any effect on simulation.\nPlease reload buffer for changes to take effect.",MB_ICONINFORMATION|MB_OK);
	CDialog::OnCancel();
}

void CDlgActionValue::OnBtnOk() 
{
	// TODO: Add your control notification handler code here
	int option=AfxMessageBox("Do you wish to pause Engine and reload buffer for changes to take effect?",MB_ICONQUESTION|MB_YESNO);
	if(option==IDYES){
		((CSimulationApp*)AfxGetApp())->OnReloadpty();
	}
	else{
		AfxMessageBox("Changes in DB have not taken any effect on simulation.\nPlease reload buffer for changes to take effect.",MB_ICONINFORMATION|MB_OK);
	}
	CDialog::OnOK();
}


//Called from sub dialog after OnOk
void CDlgActionValue::insertSimActionValueToDB(CString eqtType,CIPAction newObj)
{
	CString msg;
	try{
		CIPAction copyNewObj;
		copyNewObj.copyAction(&newObj);  //better to copy out
		vtr_IPActionToInsert_.AddTail(copyNewObj); //Add to this temp vector

		//Add to DB
		((CSimulationApp*)AfxGetApp())->insertSimActionValueToDB(eqtType,&vtr_IPActionToInsert_);

		//Update display, add to last row
		int lastRow=m_ListActionValue.GetItemCount();
		insertRowToList(lastRow,copyNewObj);
		
		msg.Format("Inserted %d SimActionValue for EqtType=%s",vtr_IPActionToInsert_.GetCount(),eqtType);
		vtr_IPActionToInsert_.RemoveAll(); //After doing clear vector for next round
		AfxMessageBox(msg,MB_ICONINFORMATION|MB_OK);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","insertSimActionValueToDB",e.what());
		AfxMessageBox("Unable to Insert Sim Action Value",MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","insertSimActionValueToDB","Exception caught");
		AfxMessageBox("Unable to Insert Sim Action Value",MB_ICONSTOP|MB_OK);
	}
}//end insertSimActionValueToDB

//Called from sub dialog when OnOk
void CDlgActionValue::editSimActionValueToDB(CString eqtType,CIPAction editedObj)
{
	CString msg;
	try{
		POSITION posInList;
		int indexInList ;
		CIPAction copyEditedObj,originalObj;
		//[1] Copy obj  to insert
		copyEditedObj.copyAction(&editedObj);
		vtr_IPActionToInsert_.AddTail(copyEditedObj); //Add to this temp vector

		//[2] Get the original object to delete
		posInList = m_ListActionValue.GetFirstSelectedItemPosition();
		if(posInList!=NULL){
			indexInList = m_ListActionValue.GetNextSelectedItem(posInList);
			
			constructIPActionObj(indexInList,&originalObj);
			vtr_IPActionToDelete_.AddTail(originalObj); //Add to this temp vector
		}
		else{
			throw exception("No Item selected to edit");
		}
		msg.Format("Going to Delete %d item and insert %d item for Eqt=%s",vtr_IPActionToDelete_.GetCount(),vtr_IPActionToInsert_.GetCount(),eqtType);

		//[3] Delete the original IPAction, then insert a new one.  IPAction to delete shld have been added previously
		((CSimulationApp*)AfxGetApp())->deleteSimActionValueFromDB(eqtType,&vtr_IPActionToDelete_);
		((CSimulationApp*)AfxGetApp())->insertSimActionValueToDB(eqtType,&vtr_IPActionToInsert_);

		//[4] Update List display
		deleteRowFromList(indexInList); 
		insertRowToList(indexInList,copyEditedObj);  //Update List display

		msg.Format("Edited %d Sim Action Values for EqtType=%s",vtr_IPActionToInsert_.GetCount(),eqtType);
		vtr_IPActionToInsert_.RemoveAll(); //After doing clear vector for next round
		vtr_IPActionToDelete_.RemoveAll(); //After doing clear vector for next round
		AfxMessageBox(msg,MB_ICONINFORMATION|MB_OK);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","editSimActionValueToDB",e.what());
		AfxMessageBox("Unable to Edit Sim Action Value",MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","editSimActionValueToDB","Exception caught");
		AfxMessageBox("Unable to Edit Sim Action Value",MB_ICONSTOP|MB_OK);
	}
}//end editSimActionValueToDB

//Get contents from List, and put into object
void CDlgActionValue::constructIPActionObj(int row,CIPAction *editedObj)
{
	CString msg;
	CString actType;
	//IMPORTANT - default values must be correct
	CString cmdList="";	
	int irType=CSimPty::NA_IR_TYPE;
	int irVisi=CSimPty::NA_IR_VISI;
	int ori=CSimPty::DEF_ACT_CENTROID;
	int des=CSimPty::DEF_ACT_CENTROID;
	int fLane=CSimPty::NA_IR_LANEID;
	int tLane=CSimPty::NA_IR_LANEID;
	float spdLim=CSimPty::NA_LK_SPD;
	float compLevel=CSimPty::DEF_ACT_COMPLEVEL;
	int vehType=CSimPty::VEH_ALL;
	int rampStatus=CSimPty::KPE_RAMP_OPEN; 

	//Get data from list item.  These are definite items
	actType=m_ListActionValue.GetItemText(row,0);
	cmdList=m_ListActionValue.GetItemText(row,1);
	compLevel=atof(m_ListActionValue.GetItemText(row,3));
	vehType=atoi(m_ListActionValue.GetItemText(row,4));

	if(eqtType_==CSimPty::HDR_IRTYPE){
		irType=atoi(cmdList);
	}
	else if(eqtType_==CSimPty::HDR_IRVIS){
		irVisi=atoi(cmdList);
	}

	//From Action Type
	if(actType==CSimPty::IP_ACT_FORCETURN){
		//If it is an IRTYPE, ir type would have been set from cmd list, do not override bcos this is an optional field
		if(irType==CSimPty::NA_IR_TYPE)  irType=atoi(m_ListActionValue.GetItemText(row,2)); //New Value
		ori=atoi(m_ListActionValue.GetItemText(row,5));
		des=atoi(m_ListActionValue.GetItemText(row,6));
	}
	else if(actType==CSimPty::IP_ACT_CHGSPD){
		spdLim=atof(m_ListActionValue.GetItemText(row,2)); //New Value
		fLane=atoi(m_ListActionValue.GetItemText(row,5));
		tLane=atoi(m_ListActionValue.GetItemText(row,6));
	}
	else if(actType==CSimPty::IP_ACT_LANECLOSE){
		if(irType==CSimPty::NA_IR_TYPE) irType=atoi(m_ListActionValue.GetItemText(row,2)); //New Value
		fLane=atoi(m_ListActionValue.GetItemText(row,5));
		tLane=atoi(m_ListActionValue.GetItemText(row,6));
	}
	else if(actType==CSimPty::IP_ACT_GREENRAMP ||
		actType==CSimPty::IP_ACT_FLOWRAMP){
		rampStatus=atoi(m_ListActionValue.GetItemText(row,2)); //New Value
		fLane=atoi(m_ListActionValue.GetItemText(row,5));
		tLane=atoi(m_ListActionValue.GetItemText(row,6));
	}
	
	editedObj->setActType(actType);
	editedObj->setCmdList(cmdList);
	editedObj->setCompLevel(compLevel);
	editedObj->setFLane(fLane);
	editedObj->setTLane(tLane);
	editedObj->setOri(ori);
	editedObj->setDes(des);
	editedObj->setSpdLimRed(spdLim);
	editedObj->setRampStatus(rampStatus);
	editedObj->setIRType(irType); 
	editedObj->setIRVisibility(irVisi);
	editedObj->setFLink(CSimPty::NA_LINKID);
	editedObj->setTLink(CSimPty::NA_LINKID);
	editedObj->setVehType(vehType);

}//end constructIPActionObj

