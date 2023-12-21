// DlgMainActionMap.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "DlgMainActionMap.h"
#include "AddVMSActionMap.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

///////////////////////////////////////////// Global
CList <CIPActionMap,CIPActionMap&>CDlgMainActionMap::vtr_IPActionMap_; //This is only used during initialisation of Dlg, after that shall not be updated
CList <CIPActionMap,CIPActionMap&>CDlgMainActionMap::vtr_IPActionMapToInsert_; //Temp vector to hold objs to insert
CList <CIPActionMap,CIPActionMap&>CDlgMainActionMap::vtr_IPActionMapToDelete_; //Temp vector to hold objs to delete
CReportCtrl	CDlgMainActionMap::m_ListActionMap;  //List holding contents in table, for display purposes
CString CDlgMainActionMap::eqtType_;

/////////////////////////////////////////////////////////////////////////////
// CDlgMainActionMap dialog


CDlgMainActionMap::CDlgMainActionMap(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgMainActionMap::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgMainActionMap)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CDlgMainActionMap::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgMainActionMap)
	DDX_Control(pDX, IDC_LIST_ACTIONVALUE, m_ListActionMap);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgMainActionMap, CDialog)
	//{{AFX_MSG_MAP(CDlgMainActionMap)
	ON_BN_CLICKED(IDC_BTN_ADD, OnBtnAdd)
	ON_BN_CLICKED(IDC_BTN_DELETE, OnBtnDelete)
	ON_BN_CLICKED(IDC_BTN_EDIT, OnBtnEdit)
	ON_WM_CLOSE()
	ON_BN_CLICKED(ID_BTN_OK, OnBtnOk)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgMainActionMap message handlers

void CDlgMainActionMap::OnBtnAdd() 
{
	try{
		// TODO: Add your control notification handler code here
		CAddVMSActionMap addActionMapDlg;  //Sub dialog to add 1 Sim Action Value
		CIPActionMap emptyObj;
		if(eqtType_==CSimPty::IP_CTR_LUS){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_LUS);
		}
		else if(eqtType_==CSimPty::IP_CTR_TID){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_TID);
		}
		else if(eqtType_==CSimPty::IP_CTR_TMD){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_TMD);
		}
		else if(eqtType_==CSimPty::IP_CTR_TTD){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_TTD);
		}
		else if(eqtType_==CSimPty::IP_CTR_TED){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_TED);
		}
		//KPE
		else if(eqtType_==CSimPty::IP_CTR_KPELUS){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPELUS);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPETID){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPETID);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPEAVMS){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPEAVMS);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPEEVMS){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPEEVMS);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPETVMS){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPETVMS);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPETLED){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPETLED);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPETFS){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPETFS);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPEVSL){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPEVSL);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPEBARRIER){
			emptyObj.setEqtID(CSimPty::EQTSUFFIX_KPEBARRIER);
		}

		emptyObj.setKmMark(CSimPty::NA_IR_KM);
		emptyObj.setEqtLink(CSimPty::NA_LINKID);
		emptyObj.setFLink(CSimPty::NA_LINKID);
		emptyObj.setTLink(CSimPty::NA_LINKID);
		emptyObj.setIncRd(" "); //Must be at least blank space
		emptyObj.setIncDir(CSimPty::NA_IR_DIR);
		emptyObj.setIncLocType(CSimPty::NA_IR_LOCTYPE);
		emptyObj.setIncLocCode(CSimPty::NA_IR_LOCCODE);
		emptyObj.setIncLocDetail(" ");
		emptyObj.setIsStoredInDB(true);
		
		addActionMapDlg.setEqtTypeForGUIEnv(eqtType_,true,emptyObj);
		addActionMapDlg.DoModal();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","OnBtnAdd",e.what());
		AfxMessageBox("Unable to Add Sim Action Value",MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgActionValue","OnBtnAdd","Unknown exception");
		AfxMessageBox("Unable to Add Sim Action Value",MB_ICONSTOP|MB_OK);
	}	
}

void CDlgMainActionMap::OnBtnDelete() 
{
	CString msg;
	try{
		CIPActionMap objToDelete;
		POSITION posInList;
		int indexInList ;
		// TODO: Add your control notification handler code here
		if(m_ListActionMap.GetSelectedItemCount()==0){
			msg="No items selected, please highlight an item to delete";
			CLogger::writeLog(CLogger::DBG,"CDlgMainActionMap","OnBtnDelete",msg);
			AfxMessageBox(msg,MB_ICONSTOP|MB_OK);
		}
		else{
			posInList = m_ListActionMap.GetFirstSelectedItemPosition();
			while (posInList!=NULL) {//Can delete multiple objects at 1 go
				indexInList = m_ListActionMap.GetNextSelectedItem(posInList); 

				constructIPActionMapObj(indexInList,&objToDelete);
				vtr_IPActionMapToDelete_.AddTail(objToDelete); //Add to this temp vector
			}//pos not null
			msg.Format("vtr_IPActionMapToDelete_ size=%d",vtr_IPActionMapToDelete_.GetCount());
			CLogger::writeLog(CLogger::DBG,"CDlgMainActionMap","OnBtnDelete",msg);

			//Delete from DB
			((CSimulationApp*)AfxGetApp())->deleteSimActionMapFromDB(eqtType_,&vtr_IPActionMapToDelete_);

			//Delete from m_ListActionValue. To update display
			m_ListActionMap.DeleteAllSelectedItems();
		}
		//Clear vtr
		msg.Format("Deleted %d Sim Action Maps for EqtType=%s",vtr_IPActionMapToDelete_.GetCount(),eqtType_);
		vtr_IPActionMapToDelete_.RemoveAll();
		//Inform user delete complete
		AfxMessageBox(msg,MB_ICONINFORMATION|MB_OK);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgMainActionMap","OnBtnDelete",e.what());
		AfxMessageBox("Unable to Delete Sim Action Map",MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgMainActionMap","OnBtnDelete","Unknown exception");
		AfxMessageBox("Unable to Delete Sim Action Map",MB_ICONSTOP|MB_OK);
	}	
}

void CDlgMainActionMap::OnBtnEdit() 
{
	CString msg;
	CIPActionMap objToEdit;
	POSITION posInList;
	int indexInList;
	try{
		// TODO: Add your control notification handler code here
		if(m_ListActionMap.GetSelectedItemCount()==0){
			msg="No items selected, please highlight an item to edit";
			throw exception(msg);
		}
		else if(m_ListActionMap.GetSelectedItemCount()>1){
			msg="Too many items selected, please highlight one item to edit";
			throw exception(msg);
		}
		else{
			posInList = m_ListActionMap.GetFirstSelectedItemPosition();
			indexInList = m_ListActionMap.GetNextSelectedItem(posInList);
			//Copy contents from list to obj
			constructIPActionMapObj(indexInList,&objToEdit);

			msg.Format("ListIndex=%d to edit, Open a dialog to edit",indexInList);
			CLogger::writeLog(CLogger::DBG,"CDlgMainActionMap","OnBtnEdit",msg);
			 //Sub dialog to add 1 Sim Action Value
			CAddVMSActionMap editActionMapDlg; 
			editActionMapDlg.setEqtTypeForGUIEnv(eqtType_,false,objToEdit);
			editActionMapDlg.DoModal();
		}
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgMainActionMap","OnBtnEdit",e.what());
		AfxMessageBox(e.what(),MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgMainActionMap","OnBtnEdit","Unknown exception");
		AfxMessageBox("Unable to Edit Sim Action Value",MB_ICONSTOP|MB_OK);
	}		
}

void CDlgMainActionMap::OnCancel() 
{
	// TODO: Add your control notification handler code here
/*	int option=AfxMessageBox("Do you wish to pause Engine and reload buffer for changes to take effect?",MB_ICONQUESTION|MB_YESNO);
	if(option==IDYES){
		((CSimulationApp*)AfxGetApp())->OnReloadpty();
	}	
	else{
		AfxMessageBox("Changes in DB have not taken any effect on simulation",MB_ICONINFORMATION|MB_OK);
	}*/
	AfxMessageBox("Changes in DB have not taken any effect on simulation\nPlease reload buffer for changes to take effect.",MB_ICONINFORMATION|MB_OK);
	CDialog::OnCancel();
}

BOOL CDlgMainActionMap::OnInitDialog() 
{
	CString msg;
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
		//[1] Set window title
	SetWindowText(eqtType_); 

	//[2] Fill in List Control with vtr of IP Actions
	m_ListActionMap.SetGridLines(TRUE);
	m_ListActionMap.SetHeadings("EqtID, 80; Km, 80; EqtLink,80; IncRd, 80; IncDir,80; IncLocType,80; IncLocCode, 80; IncLocDetail,80; FLink,80; TLink,80");

	//Note: this vector is only used here when init dialog, after that will use ListCtrl to keep track of contents
	//so that no need synch btw list and vector
	POSITION pos=vtr_IPActionMap_.GetHeadPosition();
	for(int r=0;r<vtr_IPActionMap_.GetCount();r++){
		CIPActionMap ipAct=vtr_IPActionMap_.GetNext(pos);
		insertRowToList(r,ipAct);
	}
	vtr_IPActionMap_.RemoveAll(); //Added protection, clear contents so that this vector is not used anymore
	msg.Format("Count=%d, %d",vtr_IPActionMap_.GetCount(),m_ListActionMap.GetItemCount());
	CLogger::writeLog(CLogger::DBG,"CDlgMainActionMap","setEqtTypeForGUIEnv",msg);

	UpdateData(false);	//IMPORTANT - Means transfer data from member to Dialog

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}//OnInitDialog

void CDlgMainActionMap::OnClose() 
{
	// TODO: Add your message handler code here and/or call default
	int option=AfxMessageBox("Do you wish to pause Engine and reload buffer for changes to take effect?",MB_ICONQUESTION|MB_YESNO);
	if(option==IDYES){
		((CSimulationApp*)AfxGetApp())->OnReloadpty();
	}
	else{
		AfxMessageBox("Changes in DB have not taken any effect on simulation",MB_ICONINFORMATION|MB_OK);
	}
	CDialog::OnClose();
}

void CDlgMainActionMap::OnBtnOk() 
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

void CDlgMainActionMap::setEqtTypeForGUIEnv(CString eqtType){
	CString msg;
	eqtType_=eqtType;
	msg.Format("eqtType=%s",eqtType_);
	CLogger::writeLog(CLogger::DBG,"CDlgMainActionMap","setEqtTypeForGUIEnv",msg);

	//Get the vtr of actions for this Eqt Type.  Only used for init dialog, later vtr will not be updated anymore
	vtr_IPActionMap_.RemoveAll(); //clear first,ensure empty
	((CSimulationApp*)AfxGetApp())->getVtrIPActionMap(eqtType_,&vtr_IPActionMap_);	
}//setEqtType

//Get contents from List, and put into object
void CDlgMainActionMap::constructIPActionMapObj(int row,CIPActionMap *editedObj)
{
	CString msg;
	CString actType;
	//IMPORTANT - default values must be correct
	CString eqtID="";	
	float kmMark=CSimPty::NA_IR_KM;
	long eqtLink=CSimPty::NA_LINKID;
	CString incRd=" ";
	int incDir=CSimPty::NA_IR_DIR;
	int incLoctype=CSimPty::NA_IR_LOCTYPE;
	int incLoccode=CSimPty::NA_IR_LOCCODE;
	CString incLocdetail=" ";
	long fLink=CSimPty::NA_LINKID;
	long tLink=CSimPty::NA_LINKID;

	//Get data from list item.  These are definite items
	eqtID=m_ListActionMap.GetItemText(row,0);
	kmMark=atof(m_ListActionMap.GetItemText(row,1));
	eqtLink=atol(m_ListActionMap.GetItemText(row,2));
	incRd=m_ListActionMap.GetItemText(row,3);
	incDir=atoi(m_ListActionMap.GetItemText(row,4));
	incLoctype=atoi(m_ListActionMap.GetItemText(row,5));
	incLoccode=atoi(m_ListActionMap.GetItemText(row,6));
	incLocdetail=m_ListActionMap.GetItemText(row,7);
	fLink=atol(m_ListActionMap.GetItemText(row,8));
	tLink=atol(m_ListActionMap.GetItemText(row,9));

	editedObj->setEqtID(eqtID);
	editedObj->setKmMark(kmMark);
	editedObj->setEqtLink(eqtLink);
	editedObj->setIncRd(incRd);
	editedObj->setIncDir(incDir);
	editedObj->setIncLocType(incLoctype);
	editedObj->setIncLocCode(incLoccode);
	editedObj->setIncLocDetail(incLocdetail);
	editedObj->setFLink(fLink);
	editedObj->setTLink(tLink);
	editedObj->setIsStoredInDB(true);

}//end constructIPActionMapObj

void CDlgMainActionMap::deleteRowFromList(int rowIndex)
{
	CString msg;
	int isOk=m_ListActionMap.DeleteItem(rowIndex);
	if (isOk==0)
		msg.Format("Unable to delete row=%d from list",rowIndex);
	else
		msg.Format("Deleted row=%d from list",rowIndex);
	CLogger::writeLog(CLogger::TEST,"CDlgMainActionMap","deleteRowFromList",msg);
}//end deleteRowFromList

//Called from sub dialog when OnOk
void CDlgMainActionMap::editSimActionMapToDB(CString eqtType,CIPActionMap editedObj)
{
	CString msg;
	try{
		POSITION posInList;
		int indexInList ;
		CIPActionMap copyEditedObj,originalObj;
		//[1] Copy obj  to insert
		copyEditedObj.copyActionMap(&editedObj);
		vtr_IPActionMapToInsert_.AddTail(copyEditedObj); //Add to this temp vector

		//[2] Get the original object to delete
		posInList = m_ListActionMap.GetFirstSelectedItemPosition();
		if(posInList!=NULL){
			indexInList = m_ListActionMap.GetNextSelectedItem(posInList);
			
			constructIPActionMapObj(indexInList,&originalObj);
			vtr_IPActionMapToDelete_.AddTail(originalObj); //Add to this temp vector
		}
		else{
			throw exception("No Item selected to edit");
		}
		msg.Format("Going to Delete %d item and insert %d item for Eqt=%s",vtr_IPActionMapToDelete_.GetCount(),vtr_IPActionMapToInsert_.GetCount(),eqtType);

		//[3] Delete the original IPAction, then insert a new one.  IPAction to delete shld have been added previously
		((CSimulationApp*)AfxGetApp())->deleteSimActionMapFromDB(eqtType,&vtr_IPActionMapToDelete_);
		((CSimulationApp*)AfxGetApp())->insertSimActionMapToDB(eqtType,&vtr_IPActionMapToInsert_);

		//[4] Update List display
		deleteRowFromList(indexInList); 
		insertRowToList(indexInList,copyEditedObj);  //Update List display

		msg.Format("Edited %d Sim Action Values for EqtType=%s",vtr_IPActionMapToInsert_.GetCount(),eqtType);
		vtr_IPActionMapToInsert_.RemoveAll(); //After doing clear vector for next round
		vtr_IPActionMapToDelete_.RemoveAll(); //After doing clear vector for next round
		AfxMessageBox(msg,MB_ICONINFORMATION|MB_OK);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgMainActionMap","editSimActionMapToDB",e.what());
		AfxMessageBox("Unable to Edit Sim Action Value",MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgMainActionMap","editSimActionMapToDB","Exception caught");
		AfxMessageBox("Unable to Edit Sim Action Value",MB_ICONSTOP|MB_OK);
	}
}//end editSimActionMapToDB

void CDlgMainActionMap::insertRowToList(int rowIndex,CIPActionMap ipAct)
{
	CString msg;
	CString strKm;
	CString strEqtLink;
	CString strFLink;
	CString strTLink;
	CString strIncDir;
	CString strIncLoctype;
	CString strIncLoccode;

	strKm.Format("%g",ipAct.getKmMark());
	strEqtLink.Format("%ld",ipAct.getEqtLink());
	strFLink.Format("%ld",ipAct.getFLink());
	strTLink.Format("%ld",ipAct.getTLink());
	strIncDir.Format("%d",ipAct.getIncDir());
	strIncLoctype.Format("%d",ipAct.getIncLocType());
	strIncLoccode.Format("%d",ipAct.getIncLocCode());

	//Must be in string
	int isOk=m_ListActionMap.InsertItem(rowIndex,RGB(255,0,0),
			ipAct.getEqtID(), strKm,strEqtLink,ipAct.getIncRd(),strIncDir,
			strIncLoctype,strIncLoccode,ipAct.getIncLocDetail(),strFLink,strTLink);
	if (isOk==-1){
		msg.Format("Unable to insert row=%d from list",rowIndex);
	}
	else{
		m_ListActionMap.UnSelectAllItems();
		m_ListActionMap.SelectItem(rowIndex,FALSE); //Highlight inserted row
		msg.Format("Inserted row=%d from list",rowIndex);
	}
	CLogger::writeLog(CLogger::TEST,"CDlgMainActionMap","insertRowToList",msg);

}//end insertRowToList

//Called from sub dialog after OnOk
void CDlgMainActionMap::insertSimActionMapToDB(CString eqtType,CIPActionMap newObj)
{
	CString msg;
	try{
		CIPActionMap copyNewObj;
		copyNewObj.copyActionMap(&newObj);  //better to copy out
		vtr_IPActionMapToInsert_.AddTail(copyNewObj); //Add to this temp vector

		//Add to DB
		((CSimulationApp*)AfxGetApp())->insertSimActionMapToDB(eqtType,&vtr_IPActionMapToInsert_);

		//Update display, add to last row
		int lastRow=m_ListActionMap.GetItemCount();
		insertRowToList(lastRow,copyNewObj);
		
		msg.Format("Inserted %d SimActionValue for EqtType=%s",vtr_IPActionMapToInsert_.GetCount(),eqtType);
		vtr_IPActionMapToInsert_.RemoveAll(); //After doing clear vector for next round
		AfxMessageBox(msg,MB_ICONINFORMATION|MB_OK);
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CDlgMainActionMap","insertSimActionMapToDB",e.what());
		AfxMessageBox("Unable to Insert Sim Action Value",MB_ICONSTOP|MB_OK);
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CDlgMainActionMap","insertSimActionMapToDB","Exception caught");
		AfxMessageBox("Unable to Insert Sim Action Value",MB_ICONSTOP|MB_OK);
	}
}//end insertSimActionMapToDB

