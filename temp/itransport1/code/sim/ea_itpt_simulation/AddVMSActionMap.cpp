// AddVMSActionMap.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "AddVMSActionMap.h"
#include "DlgMainActionMap.h"
#include "DBConnect.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CAddVMSActionMap dialog


CAddVMSActionMap::CAddVMSActionMap(CWnd* pParent /*=NULL*/)
	: CDialog(CAddVMSActionMap::IDD, pParent)
{
	//{{AFX_DATA_INIT(CAddVMSActionMap)
	m_EqtID = _T("");
	m_EqtKm = 0.0f;
	m_EqtLink = 0;
	m_FLink = 0;
	m_TLink = 0;
	//}}AFX_DATA_INIT
}


void CAddVMSActionMap::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAddVMSActionMap)
	DDX_Text(pDX, IDC_EDIT_EQTID, m_EqtID);
	DDX_Text(pDX, IDC_EDIT_EQTKM, m_EqtKm);
	DDX_Text(pDX, IDC_EDIT_EQTLINK, m_EqtLink);
	DDX_Text(pDX, IDC_EDIT_FLINK, m_FLink);
	DDX_Text(pDX, IDC_EDIT_TLINK, m_TLink);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CAddVMSActionMap, CDialog)
	//{{AFX_MSG_MAP(CAddVMSActionMap)
	ON_CBN_SELENDOK(IDC_COMBO_INCRD, OnSelendokComboIncrd)
	ON_CBN_SELENDOK(IDC_COMBO_INCDIR, OnSelendokComboIncdir)
	ON_CBN_SELENDOK(IDC_COMBO_LOCCODE, OnSelendokComboLoccode)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CAddVMSActionMap message handlers

void CAddVMSActionMap::OnOK() 
{
	// TODO: Add extra validation here
	CString msg;
	CString value="";
	CString key="";
	char* token;
	char seps[]="|";  //IMPORTANT - special token to separate msg
	char* strInput;
	CString condition;
	CString incRd=" "; //Must be at least a blank space
	CString incLocDet=" ";
	int incDir=CSimPty::NA_IR_DIR;
	int incLocType=CSimPty::NA_IR_LOCTYPE;
	int incLocCode=CSimPty::NA_IR_LOCCODE;

	try{

		UpdateData(true); //Get data from dialog to member

		//IMPORTANT - no trailing and leading spaces, must be trimmed
		m_EqtID.TrimLeft();

		//[1] Get directly from member variable
		ipAct_.setEqtID(m_EqtID);
		ipAct_.setKmMark(m_EqtKm);
		ipAct_.setEqtLink(m_EqtLink);
		ipAct_.setFLink(m_FLink);
		ipAct_.setTLink(m_TLink);
		ipAct_.setIsStoredInDB(true); //coming from Dialog, must be stored in DB

		//[2] Must derive from buffer. Special processing	
		CComboBox* pComboLocCode = (CComboBox*) GetDlgItem(IDC_COMBO_LOCCODE);
		CComboBox* pComboIncRd = (CComboBox*) GetDlgItem(IDC_COMBO_INCRD);
		CComboBox* pComboIncDir = (CComboBox*) GetDlgItem(IDC_COMBO_INCDIR);
		CComboBox* pComboIncLocDetail = (CComboBox*) GetDlgItem(IDC_COMBO_INCLOCDET);

		//2a Inc Loc Type and Code
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK","## 2a Get Select: LocType|Code");
		pComboLocCode->GetLBText(pComboLocCode->GetCurSel(),value);  //Get selected text
		key=CSimPty::getKeyFromBuffer(CDBConnect::TB_IR_LOC_CODE,value);  //Get key based on value
		if(key.GetLength()>0){
			//tokenize
			strInput=_strdup(LPCTSTR(key));
			incLocType = atoi(strtok(strInput, seps)); 
			incLocCode = atoi(strtok(NULL, seps)); //Next token
		}
		else{//unable to translate ComboBox txt to LocType and Code. Then assume user has entered in code form & directly decode
			strInput=_strdup(LPCTSTR(value));  //LocType|LocCode
			incLocType = atoi(strtok(strInput, seps)); 
			incLocCode = atoi(strtok(NULL, seps)); //Next token
		}
		ipAct_.setIncLocType(incLocType);
		ipAct_.setIncLocCode(incLocCode);

		//2b Inc Rd
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK","## 2b Get Select: IncRd");
		int curSel=pComboIncRd->GetCurSel();
		msg.Format("CurSel=%d",curSel);
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		if(pComboIncRd->GetCurSel()>=0)
			pComboIncRd->GetLBText(pComboIncRd->GetCurSel(),incRd);  //Get selected text
		else incRd=" ";
		ipAct_.setIncRd(incRd);

		//2c Inc Dir
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK","## 2c Get Select: IncDir");
		pComboIncDir->GetLBText(pComboIncDir->GetCurSel(),value);  //Get selected text
		condition.Format("%s",incRd);
		key=CSimPty::getKeyFromBufferWithCondition(CDBConnect::TB_IR_DIR,value,condition);  //Get key based on value
		if(key.GetLength()>0){  //Rd|Dir
			strInput=_strdup(LPCTSTR(key));
			token = strtok(strInput, seps); //Separate using ","
			token = strtok(NULL, seps); //Next token
			incDir=atoi(token);
		}
		else{
			incDir=atoi(value);  //Just take whatever value is given by user
		}
		ipAct_.setIncDir(incDir);

		//2d Inc Loc Detail
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK","## 2d Get Select: LocDet");
		pComboIncLocDetail->GetLBText(pComboIncLocDetail->GetCurSel(),value);  //Get selected text
		condition.Format("%s|%d|%d",incRd,incDir,ipAct_.getIncLocCode());
		key=CSimPty::getKeyFromBufferWithCondition(CDBConnect::TB_EWAY_ENT_EXT_DESC,value,condition);  //Get key based on value
		if(key.GetLength()>0){//Rd|Dir|locdetail
			strInput=_strdup(LPCTSTR(key)); //Rd|Dir|LocCode|LocDet
			token = strtok(strInput, seps); //Separate using ","
			token = strtok(NULL, seps); //Next token
			token = strtok(NULL, seps); //Next token
			token = strtok(NULL, seps); //Next token
			incLocDet=token;
		}
		else{
			incLocDet=value;  //Just take whatever value is given by user
		}
		ipAct_.setIncLocDetail(incLocDet);


		//[2] Print for Testing
		msg.Format("eqtType_=%s",eqtType_);
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("m_EqtID=%s",ipAct_.getEqtID());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("m_EqtKm=%g",ipAct_.getKmMark());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("m_EqtLink=%ld",ipAct_.getEqtLink());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("Derived IncRd=%s",ipAct_.getIncRd());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("Derived IncDir=%d",ipAct_.getIncDir());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("Derived IncLoctype=%d",ipAct_.getIncLocType());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("Derived IncLoccode=%d",ipAct_.getIncLocCode());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("Derived IncLocdetail=%s",ipAct_.getIncLocDetail());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("m_FLink=%ld",ipAct_.getFLink());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		msg.Format("m_TLink=%ld",ipAct_.getTLink());
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnOK",msg);
		
		//[3] Pass back to Main Dialog first
		if(isNewObj_==true){
			CDlgMainActionMap::insertSimActionMapToDB(eqtType_,ipAct_);
		}
		else{
			CDlgMainActionMap::editSimActionMapToDB(eqtType_,ipAct_);
		}
		CDialog::OnOK();
	}
	catch(exception &e){
		CLogger::writeLog(CLogger::ERR,"CAddVMSActionMap","OnOK",e.what());
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CAddVMSActionMap","OnOK","Unknown exception");
	}
}//end OnOK

void CAddVMSActionMap::OnCancel() 
{
	// TODO: Add extra cleanup here
	
	CDialog::OnCancel();
}

BOOL CAddVMSActionMap::OnInitDialog() 
{
	// TODO: Add extra initialization here
	CString msg;
	try{
		CDialog::OnInitDialog();  //will show dialog

		//[1] Set window title
		SetWindowText(eqtType_);
		
		//[2] For text and number fields, just set the assoc variables
		m_EqtID=ipAct_.getEqtID();
		m_EqtKm=ipAct_.getKmMark();
		m_EqtLink=ipAct_.getEqtLink();
		m_FLink=ipAct_.getFLink();
		m_TLink=ipAct_.getTLink();
		
		UpdateData(false);	//Means transfer data from member to Dialog


		CComboBox* pComboLocCode = (CComboBox*) GetDlgItem(IDC_COMBO_LOCCODE);
		CComboBox* pComboIncRd = (CComboBox*) GetDlgItem(IDC_COMBO_INCRD);
		CComboBox* pComboincDir = (CComboBox*) GetDlgItem(IDC_COMBO_INCDIR);
		CComboBox* pComboincLocDet = (CComboBox*) GetDlgItem(IDC_COMBO_INCLOCDET);
		CString key,value,condition;
		bool isDisplayKey=false;

		//[3] Set the Combo Box Contents
		//3a LocCode
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnInitDialog","## 3a Set Content: Loc Code");
		CSimPty::setComboBoxContent(CDBConnect::TB_IR_LOC_CODE,pComboLocCode,isDisplayKey); //use value
		//3b IR Rd
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnInitDialog","##  3b Set Content: Set Rd");
		CSimPty::setComboBoxContent(CDBConnect::TB_EWAY_CONFIG,pComboIncRd,isDisplayKey); //use value
		//3c IR Dir
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnInitDialog","##  3c Set Content: Set Dir");
		condition.Format("%s",ipAct_.getIncRd());
		CSimPty::setComboBoxContentWithCondition(CDBConnect::TB_IR_DIR,pComboincDir,isDisplayKey,condition); //use value
		if(pComboincDir->GetCount()==0){ //if unable to get any Dir values, put in some default
			msg.Format("%d",CSimPty::NA_IR_DIR);
			pComboincDir->AddString(msg);
			msg.Format("%d",CSimPty::IR_DIR_FT);
			pComboincDir->AddString(msg);
			msg.Format("%d",CSimPty::IR_DIR_TF);
			pComboincDir->AddString(msg);
		}
		//3d Inc loc Detail
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnInitDialog","##  3d Set Content:  LocDet");
		condition.Format("%s|%d|%d",ipAct_.getIncRd(),ipAct_.getIncDir(),ipAct_.getIncLocCode());  //onln show ent or exi on this rd and dir
		CSimPty::setComboBoxContentWithCondition(CDBConnect::TB_EWAY_ENT_EXT_DESC,pComboincLocDet,isDisplayKey,condition); //use value

		//[4] Select the combo box selection. IMPORTANT - combo box no assoc variable
		int selectok=0;
		//4a  LocCode
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnInitDialog","##  4a Select Content:  LocCode");
		key.Format("%d|%d",ipAct_.getIncLocType(),ipAct_.getIncLocCode());
		value=CSimPty::getValueFromBuffer(CDBConnect::TB_IR_LOC_CODE,key);
		if(value.GetLength()>0){
			selectok=pComboLocCode->SelectString(0,value);
		}
		if(value.GetLength()<=0 || selectok<0) {//IMPORTANT - unable to find match to the corresp desc, just display the value in the field
			pComboLocCode->InsertString(0,key);
			pComboLocCode->SetCurSel(0);
		}

		//4b IR Rd
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnInitDialog","##  4b Select Content:  Rd");
		value=ipAct_.getIncRd(); //Could be blank, then unable to select
		selectok=pComboIncRd->SelectString(0,value); 
		if(selectok<0) {//IMPORTANT - unable to find match to the corresp desc, just display the value in the field
			pComboIncRd->InsertString(0,value);
			pComboIncRd->SetCurSel(0);
		}

		//4c IR Dir
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnInitDialog","##  4c Select Content:  Dir");
		key.Format("%s|%d",ipAct_.getIncRd(),ipAct_.getIncDir());
		value=CSimPty::getValueFromBuffer(CDBConnect::TB_IR_DIR,key);
		if(value.GetLength()>0){
			selectok=pComboincDir->SelectString(0,value);
		}
		if(value.GetLength()<=0 || selectok<0) {
			msg.Format("%d",ipAct_.getIncDir());  //Should be able to select cos got default
			selectok=pComboincDir->SelectString(0,msg);
			if(selectok<0){//unable to select then we put in the value
				pComboincDir->InsertString(0,msg);  //just put the value in
				pComboincDir->SetCurSel(0);
			}
		}

		//4d Inc loc Detail
//		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnInitDialog","##  4d Select Content:  LocDet");
		key.Format("%s|%d|%d|%s",ipAct_.getIncRd(),ipAct_.getIncDir(),ipAct_.getIncLocCode(),ipAct_.getIncLocDetail());
		value=CSimPty::getValueFromBuffer(CDBConnect::TB_EWAY_ENT_EXT_DESC,key);
		if(value.GetLength()>0)
			selectok=pComboincLocDet->SelectString(0,value);
		if(value.GetLength()<=0 || selectok<0){
			pComboincLocDet->InsertString(0,ipAct_.getIncLocDetail());
			pComboincLocDet->SetCurSel(0);
		}

		//IMPORTANT - In this case, combo box no assoc member variable, no need to transfer back
//		UpdateData(true);	// Means transfer data from Dialog to member

		return TRUE;  // return TRUE unless you set the focus to a control
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CAddVMSActionMap","OnInitDialog","Error");
		return FALSE; // EXCEPTION: OCX Property Pages should return FALSE
	}	
}

//Public method called by Parent Dialog
void CAddVMSActionMap::setEqtTypeForGUIEnv(CString eqtType,bool isNewObj,CIPActionMap ipact){
	CString msg;
	eqtType_=eqtType;
	isNewObj_=isNewObj;
	ipAct_.copyActionMap(&ipact);  //if new object, Paren Dlg will pass in an obj with default values

	if(isNewObj_==false){
		msg.Format("EDIT EqtType=%s, EqtID=%s",eqtType_,ipAct_.getEqtID());
	}
	else{ //new obj
		msg.Format("NEW EqtType=%s, EqtID=%s",eqtType_, ipAct_.getEqtID());
	}
	CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","setEqtTypeForGUIEnv",msg);
}//setEqtTypeForGUIEnv




void CAddVMSActionMap::OnSelendokComboIncrd() 
{
	CString msg;
	CString key,value;
	CString incRd;
	CString condition;
	bool isDisplayKey=false;
	char* token;
	char seps[]="|";  //IMPORTANT - special token to separate msg
	char* strInput;
	int incLocCode=0;

	try{
		CComboBox* pComboIncLocTypeCode = (CComboBox*) GetDlgItem(IDC_COMBO_LOCCODE);
		CComboBox* pComboIncRd = (CComboBox*) GetDlgItem(IDC_COMBO_INCRD);
		CComboBox* pComboIncDir = (CComboBox*) GetDlgItem(IDC_COMBO_INCDIR);
		CComboBox* pComboIncLocDet = (CComboBox*) GetDlgItem(IDC_COMBO_INCLOCDET);

		pComboIncLocTypeCode->GetLBText(pComboIncLocTypeCode->GetCurSel(),value);  //Get selected text
		key=CSimPty::getKeyFromBuffer(CDBConnect::TB_IR_LOC_CODE,value);  //Get key based on value
		//tokenize
		strInput=_strdup(LPCTSTR(key));
		token = strtok(strInput, seps); //Separate using ","
		token = strtok(NULL, seps); //Next token
		incLocCode=atoi(token);

		pComboIncRd->GetLBText(pComboIncRd->GetCurSel(),incRd);  //Get selected text
		
		//Dir list depends on Rd
		condition.Format("%s",incRd);
		msg.Format("User selected Rd=%s, reset inc Dir",condition);
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnSelendokComboIncrd",msg);
		CSimPty::setComboBoxContentWithCondition(CDBConnect::TB_IR_DIR,pComboIncDir,isDisplayKey,condition);
		pComboIncDir->SetCurSel(0);  //Arbritary set to first direction
		
		//Loc detail list depends on Rd and Dir, and loc code
		pComboIncDir->GetLBText(pComboIncDir->GetCurSel(),value);  //Get selected text
		key=CSimPty::getKeyFromBufferWithCondition(CDBConnect::TB_IR_DIR,value,incRd);  //Get key based on value
		condition.Format("%s|%d",key,incLocCode); //Rd|Dir|LocCode
		msg.Format("User selected Rd|DirLocCode=%s, reset inc loc detail",condition);
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnSelendokComboIncrd",msg);
		
		CSimPty::setComboBoxContentWithCondition(CDBConnect::TB_EWAY_ENT_EXT_DESC,pComboIncLocDet,isDisplayKey,condition);
		pComboIncLocDet->SetCurSel(0);  //Arbritary set to first direction
	}
	catch(...){
		throw;
	}
}//OnSelendokComboIncrd

void CAddVMSActionMap::OnSelendokComboIncdir() 
{
	CString msg;
	CString key,value;
	CString incRd;
	int incLocCode;
	CString condition;
	bool isDisplayKey=false;
	char* token;
	char seps[]="|";  //IMPORTANT - special token to separate msg
	char* strInput;
	try{
		CComboBox* pComboIncLocTypeCode = (CComboBox*) GetDlgItem(IDC_COMBO_LOCCODE);
		CComboBox* pComboIncRd = (CComboBox*) GetDlgItem(IDC_COMBO_INCRD);
		CComboBox* pComboIncDir = (CComboBox*) GetDlgItem(IDC_COMBO_INCDIR);
		CComboBox* pComboIncLocDet = (CComboBox*) GetDlgItem(IDC_COMBO_INCLOCDET);

		pComboIncLocTypeCode->GetLBText(pComboIncLocTypeCode->GetCurSel(),value);  //Get selected text
		key=CSimPty::getKeyFromBuffer(CDBConnect::TB_IR_LOC_CODE,value);  //Get key based on value
		//tokenize
		strInput=_strdup(LPCTSTR(key));
		token = strtok(strInput, seps); //Separate using ","
		token = strtok(NULL, seps); //Next token
		incLocCode=atoi(token);

		pComboIncRd->GetLBText(pComboIncRd->GetCurSel(),incRd);  //Get selected text
	
		//Loc detail list depends on Rd and Dir
		pComboIncDir->GetLBText(pComboIncDir->GetCurSel(),value);  //Get selected text
		key=CSimPty::getKeyFromBufferWithCondition(CDBConnect::TB_IR_DIR,value,incRd);  //Get key based on value
		
		condition.Format("%s|%d",key,incLocCode); //Rd|Dir
		msg.Format("User selected condition=%s, reset inc loc detail",condition);
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnSelendokComboIncdir",msg);
		CSimPty::setComboBoxContentWithCondition(CDBConnect::TB_EWAY_ENT_EXT_DESC,
			pComboIncLocDet,isDisplayKey,condition);
		pComboIncLocDet->SetCurSel(0);
	}
	catch(...){
		throw;
	}	
}//OnSelendokComboIncdir

void CAddVMSActionMap::OnSelendokComboLoccode() 
{
	CString msg;
	CString key,value;
	CString incRd="";
	CString condition;
	bool isDisplayKey=false;
	char* token;
	char seps[]="|";  //IMPORTANT - special token to separate msg
	char* strInput;
	int incLocCode=0;
	int incLocType=0;

	try{
		CComboBox* pComboIncLocTypeCode = (CComboBox*) GetDlgItem(IDC_COMBO_LOCCODE);
		CComboBox* pComboIncRd = (CComboBox*) GetDlgItem(IDC_COMBO_INCRD);
		CComboBox* pComboIncDir = (CComboBox*) GetDlgItem(IDC_COMBO_INCDIR);
		CComboBox* pComboIncLocDet = (CComboBox*) GetDlgItem(IDC_COMBO_INCLOCDET);

		pComboIncLocTypeCode->GetLBText(pComboIncLocTypeCode->GetCurSel(),value);  //Get selected text
		key=CSimPty::getKeyFromBuffer(CDBConnect::TB_IR_LOC_CODE,value);  //Get key based on value
		//tokenize
		strInput=_strdup(LPCTSTR(key));
		token = strtok(strInput, seps); //Separate using ","
		incLocType=atoi(token);
		token = strtok(NULL, seps); //Next token
		incLocCode=atoi(token);

		//Rd list depends on loc type
		if(incLocType==CSimPty::IR_LOCTYPE_EWAY || incLocType==CSimPty::IR_LOCTYPE_TUN
			|| incLocType==CSimPty::IR_LOCTYPE_EA){
			CSimPty::setComboBoxContent(CDBConnect::TB_EWAY_CONFIG,pComboIncRd,isDisplayKey);
			pComboIncRd->SetCurSel(0);  //Arbritary set value
		}
		else if(incLocType==CSimPty::IR_LOCTYPE_ART){
			pComboIncRd->ResetContent();
		}
		
		//Dir list depends on Rd
		pComboIncRd->GetLBText(pComboIncRd->GetCurSel(),incRd);  //Get selected text
		condition.Format("%s",incRd);
		msg.Format("User selected Rd=%s, reset inc Dir",condition);
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnSelendokComboLoccode",msg);
		CSimPty::setComboBoxContentWithCondition(CDBConnect::TB_IR_DIR,pComboIncDir,isDisplayKey,condition);
		
		//Loc detail list depends on Rd and Dir, and inc loc code
		pComboIncDir->GetLBText(pComboIncRd->GetCurSel(),value);  //Get selected text
		key=CSimPty::getKeyFromBufferWithCondition(CDBConnect::TB_IR_DIR,value,incRd);  //Get key based on value
		condition.Format("%s|%d",key,incLocCode); //Rd|Dir|LocCode
		msg.Format("User selected Rd|DirLocCode=%s, reset inc loc detail",condition);
		CLogger::writeLog(CLogger::DBG,"CAddVMSActionMap","OnSelendokComboLoccode",msg);		
		CSimPty::setComboBoxContentWithCondition(CDBConnect::TB_EWAY_ENT_EXT_DESC,pComboIncLocDet,isDisplayKey,condition);
		pComboIncLocDet->SetCurSel(0);  //Arbritary set to first direction
	}
	catch(...){
		throw;
	}	
}//OnSelendokComboLoccode
