// AddActionValue.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "AddActionValue.h"
#include "DlgActionValue.h"
#include "IPAction.h"
#include "DBConnect.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CAddActionValue dialog


CAddActionValue::CAddActionValue(CWnd* pParent /*=NULL*/)
	: CDialog(CAddActionValue::IDD, pParent)
{
	//{{AFX_DATA_INIT(CAddActionValue)
	m_ActionType = _T("");
	m_CompLevel = 0.0f;
	m_Flane = 0;
	m_Line1 = _T("");
	m_Line2 = _T("");
	m_Line1a = _T("");
	m_Line1b = _T("");
	m_Line2a = _T("");
	m_Line2b = _T("");
	m_Line3 = _T("");
	m_Line3a = _T("");
	m_Line3b = _T("");
	m_NewValue = 0.0f;
	m_Tlane = 0;
	m_LblNewValue = _T("");
	m_LblTlane = _T("");
	m_LblFlane = _T("");
	m_LblLine1 = _T("");
	m_LblLine1a = _T("");
	m_LblLine1b = _T("");
	m_LblLine2 = _T("");
	m_LblLine2a = _T("");
	m_LblLine2b = _T("");
	m_LblLine3 = _T("");
	m_LblLine3a = _T("");
	m_LblLine3b = _T("");
	m_LblCompLevel = _T("");
	m_VehClass = -1;
	m_LblIRTypeVisi = _T("");
	m_Line1c = _T("");
	m_Line1d = _T("");
	m_Line1e = _T("");
	m_Line1f = _T("");
	m_Line1g = _T("");
	m_Line1h = _T("");
	m_Line1i = _T("");
	m_Line2c = _T("");
	m_Line2d = _T("");
	m_Line2e = _T("");
	m_Line2f = _T("");
	m_Line2g = _T("");
	m_Line2h = _T("");
	m_Line2i = _T("");
	m_Line3c = _T("");
	m_Line3d = _T("");
	m_Line3e = _T("");
	m_Line3f = _T("");
	m_Line3g = _T("");
	m_Line3h = _T("");
	m_Line3i = _T("");
	m_LblLine1c = _T("");
	m_LblLine1d = _T("");
	m_LblLine1e = _T("");
	m_LblLine1f = _T("");
	m_LblLine1g = _T("");
	m_LblLine1h = _T("");
	m_LblLine1i = _T("");
	m_LblLine2c = _T("");
	m_LblLine2d = _T("");
	m_LblLine2e = _T("");
	m_LblLine2f = _T("");
	m_LblLine2g = _T("");
	m_LblLine2h = _T("");
	m_LblLine2i = _T("");
	m_LblLine3c = _T("");
	m_LblLine3d = _T("");
	m_LblLine3e = _T("");
	m_LblLine3f = _T("");
	m_LblLine3g = _T("");
	m_LblLine3h = _T("");
	m_LblLine3i = _T("");
	//}}AFX_DATA_INIT
}


void CAddActionValue::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAddActionValue)
	DDX_CBString(pDX, IDC_COMBO_CHGTYPE, m_ActionType);
	DDV_MaxChars(pDX, m_ActionType, 100);
	DDX_Text(pDX, IDC_EDIT_COMPLEVEL, m_CompLevel);
	DDX_Text(pDX, IDC_EDIT_FLANE, m_Flane);
	DDX_Text(pDX, IDC_EDIT_LINE1, m_Line1);
	DDX_Text(pDX, IDC_EDIT_LINE2, m_Line2);
	DDX_Text(pDX, IDC_EDIT_LINE1A, m_Line1a);
	DDX_Text(pDX, IDC_EDIT_LINE1B, m_Line1b);
	DDX_Text(pDX, IDC_EDIT_LINE2A, m_Line2a);
	DDX_Text(pDX, IDC_EDIT_LINE2B, m_Line2b);
	DDX_Text(pDX, IDC_EDIT_LINE3, m_Line3);
	DDX_Text(pDX, IDC_EDIT_LINE3A, m_Line3a);
	DDX_Text(pDX, IDC_EDIT_LINE3B, m_Line3b);
	DDX_Text(pDX, IDC_EDIT_NEWVALUE, m_NewValue);
	DDX_Text(pDX, IDC_EDIT_TLANE, m_Tlane);
	DDX_Text(pDX, IDC_LBL_NEWVALUE, m_LblNewValue);
	DDX_Text(pDX, IDC_LBL_TLANE, m_LblTlane);
	DDX_Text(pDX, IDC_LBL_FLANE, m_LblFlane);
	DDX_Text(pDX, IDC_LBL_LINE1, m_LblLine1);
	DDX_Text(pDX, IDC_LBL_LINE1A, m_LblLine1a);
	DDX_Text(pDX, IDC_LBL_LINE1B, m_LblLine1b);
	DDX_Text(pDX, IDC_LBL_LINE2, m_LblLine2);
	DDX_Text(pDX, IDC_LBL_LINE2A, m_LblLine2a);
	DDX_Text(pDX, IDC_LBL_LINE2B, m_LblLine2b);
	DDX_Text(pDX, IDC_LBL_LINE3, m_LblLine3);
	DDX_Text(pDX, IDC_LBL_LINE3A, m_LblLine3a);
	DDX_Text(pDX, IDC_LBL_LINE3B, m_LblLine3b);
	DDX_Text(pDX, IDC_LBL_COMPLEVEL, m_LblCompLevel);
	DDX_CBIndex(pDX, IDC_COMBO_VEHCLASS, m_VehClass);
	DDX_Text(pDX, IDC_LBL_IRTYPEVIS, m_LblIRTypeVisi);
	DDX_Text(pDX, IDC_EDIT_LINE1C, m_Line1c);
	DDX_Text(pDX, IDC_EDIT_LINE1D, m_Line1d);
	DDX_Text(pDX, IDC_EDIT_LINE1E, m_Line1e);
	DDX_Text(pDX, IDC_EDIT_LINE1F, m_Line1f);
	DDX_Text(pDX, IDC_EDIT_LINE1G, m_Line1g);
	DDX_Text(pDX, IDC_EDIT_LINE1H, m_Line1h);
	DDX_Text(pDX, IDC_EDIT_LINE1I, m_Line1i);
	DDX_Text(pDX, IDC_EDIT_LINE2C, m_Line2c);
	DDX_Text(pDX, IDC_EDIT_LINE2D, m_Line2d);
	DDX_Text(pDX, IDC_EDIT_LINE2E, m_Line2e);
	DDX_Text(pDX, IDC_EDIT_LINE2F, m_Line2f);
	DDX_Text(pDX, IDC_EDIT_LINE2G, m_Line2g);
	DDX_Text(pDX, IDC_EDIT_LINE2H, m_Line2h);
	DDX_Text(pDX, IDC_EDIT_LINE2I, m_Line2i);
	DDX_Text(pDX, IDC_EDIT_LINE3C, m_Line3c);
	DDX_Text(pDX, IDC_EDIT_LINE3D, m_Line3d);
	DDX_Text(pDX, IDC_EDIT_LINE3E, m_Line3e);
	DDX_Text(pDX, IDC_EDIT_LINE3F, m_Line3f);
	DDX_Text(pDX, IDC_EDIT_LINE3G, m_Line3g);
	DDX_Text(pDX, IDC_EDIT_LINE3H, m_Line3h);
	DDX_Text(pDX, IDC_EDIT_LINE3I, m_Line3i);
	DDX_Text(pDX, IDC_LBL_LINE1C, m_LblLine1c);
	DDX_Text(pDX, IDC_LBL_LINE1D, m_LblLine1d);
	DDX_Text(pDX, IDC_LBL_LINE1E, m_LblLine1e);
	DDX_Text(pDX, IDC_LBL_LINE1F, m_LblLine1f);
	DDX_Text(pDX, IDC_LBL_LINE1G, m_LblLine1g);
	DDX_Text(pDX, IDC_LBL_LINE1H, m_LblLine1h);
	DDX_Text(pDX, IDC_LBL_LINE1I, m_LblLine1i);
	DDX_Text(pDX, IDC_LBL_LINE2C, m_LblLine2c);
	DDX_Text(pDX, IDC_LBL_LINE2D, m_LblLine2d);
	DDX_Text(pDX, IDC_LBL_LINE2E, m_LblLine2e);
	DDX_Text(pDX, IDC_LBL_LINE2F, m_LblLine2f);
	DDX_Text(pDX, IDC_LBL_LINE2G, m_LblLine2g);
	DDX_Text(pDX, IDC_LBL_LINE2H, m_LblLine2h);
	DDX_Text(pDX, IDC_LBL_LINE2I, m_LblLine2i);
	DDX_Text(pDX, IDC_LBL_LINE3C, m_LblLine3c);
	DDX_Text(pDX, IDC_LBL_LINE3D, m_LblLine3d);
	DDX_Text(pDX, IDC_LBL_LINE3E, m_LblLine3e);
	DDX_Text(pDX, IDC_LBL_LINE3f, m_LblLine3f);
	DDX_Text(pDX, IDC_LBL_LINE3G, m_LblLine3g);
	DDX_Text(pDX, IDC_LBL_LINE3H, m_LblLine3h);
	DDX_Text(pDX, IDC_LBL_LINE3I, m_LblLine3i);
	//}}AFX_DATA_MAP
}//DoDataExchange


BEGIN_MESSAGE_MAP(CAddActionValue, CDialog)
	//{{AFX_MSG_MAP(CAddActionValue)
	ON_CBN_SELENDOK(IDC_COMBO_CHGTYPE, OnSelendokComboChgtype)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CAddActionValue message handlers

void CAddActionValue::OnOK() 
{
	// TODO: Add extra validation here
	CString msg;
	//IMPORTANT - the values below MUST be set correctly
	CString cmdList="";	
	int irType=CSimPty::NA_IR_TYPE;
	int irVisi=CSimPty::NA_IR_VISI;
	int ori=CSimPty::DEF_ACT_CENTROID;
	int des=CSimPty::DEF_ACT_CENTROID;
	int fLane=CSimPty::NA_IR_LANEID;
	int tLane=CSimPty::NA_IR_LANEID;
	float spdLim=CSimPty::NA_LK_SPD;
	CString key,value,condition;
	int rampStatus=CSimPty::KPE_RAMP_OPEN;
	char* token;
	char seps[]="|";  //IMPORTANT - special token to separate msg
	char* strInput;

	UpdateData(true); //Get data from dialog to member

	//Format separate lines to 1 CMD_LIST. IMPORTANT - no trailing and leading spaces, must be trimmed
	m_Line1.TrimLeft();
	m_Line1.TrimRight();
	m_Line2.TrimLeft();
	m_Line2.TrimRight();
	m_Line3.TrimLeft();
	m_Line3.TrimRight();
	m_Line1a.TrimLeft();
	m_Line1a.TrimRight();
	m_Line2a.TrimLeft();
	m_Line2a.TrimRight();
	m_Line3a.TrimLeft();
	m_Line3a.TrimRight();
	m_Line1b.TrimLeft();
	m_Line1b.TrimRight();
	m_Line2b.TrimLeft();
	m_Line2b.TrimRight();
	m_Line3b.TrimLeft();
	m_Line3b.TrimRight();
	m_Line1c.TrimLeft();
	m_Line1c.TrimRight();
	m_Line2c.TrimLeft();
	m_Line2c.TrimRight();
	m_Line3c.TrimLeft();
	m_Line3c.TrimRight();
	m_Line1d.TrimLeft();
	m_Line1d.TrimRight();
	m_Line2d.TrimLeft();
	m_Line2d.TrimRight();
	m_Line3d.TrimLeft();
	m_Line3d.TrimRight();
	m_Line1e.TrimLeft();
	m_Line1e.TrimRight();
	m_Line2e.TrimLeft();
	m_Line2e.TrimRight();
	m_Line3e.TrimLeft();
	m_Line3e.TrimRight();
	m_Line1f.TrimLeft();
	m_Line1f.TrimRight();
	m_Line2f.TrimLeft();
	m_Line2f.TrimRight();
	m_Line3f.TrimLeft();
	m_Line3f.TrimRight();
	m_Line1g.TrimLeft();
	m_Line1g.TrimRight();
	m_Line2g.TrimLeft();
	m_Line2g.TrimRight();
	m_Line3g.TrimLeft();
	m_Line3g.TrimRight();
	m_Line1h.TrimLeft();
	m_Line1h.TrimRight();
	m_Line2h.TrimLeft();
	m_Line2h.TrimRight();
	m_Line3h.TrimLeft();
	m_Line3h.TrimRight();
	m_Line1i.TrimLeft();
	m_Line1i.TrimRight();
	m_Line2i.TrimLeft();
	m_Line2i.TrimRight();
	m_Line3i.TrimLeft();
	m_Line3i.TrimRight();

	if(eqtType_==CSimPty::HDR_IRTYPE || eqtType_==CSimPty::HDR_IRVIS){
		//[2] Must derive from buffer. Special processing	
		CComboBox* pComboIRTypeVisi = (CComboBox*) GetDlgItem(IDC_COMBO_IRTYPEVIS);
		pComboIRTypeVisi->GetLBText(pComboIRTypeVisi->GetCurSel(),value);  //Get selected text
		if(eqtType_==CSimPty::HDR_IRTYPE) {
			key=CSimPty::getKeyFromBuffer(CDBConnect::TB_IR_TYPE,value);  //Get key based on value
			irType=atoi(key);
		}
		else if(eqtType_==CSimPty::HDR_IRVIS){
			key=CSimPty::getKeyFromBuffer(CDBConnect::TB_IR_VISIBILITY,value);  //Get key based on value
			irVisi=atoi(key);
		}
		cmdList=key;  //IMPORTANT - no longer get from m_Line1
	}
	
	else if(eqtType_==CSimPty::IP_CTR_LUS){
		cmdList=m_Line1; //Pic Code
	}
	else if(eqtType_==CSimPty::IP_CTR_TED){
		//IMPORTANT - SimHo 20050921 Checked with IFM code, synchronised
		//Any 1 line got toggle, the rest must have toggle delimiter even if blank
		if(m_Line1a.GetLength()>0 || m_Line2a.GetLength()>0 || m_Line3a.GetLength()>0){
				cmdList=m_Line1+CSimPty::IP_CMD_TOGGLEDELIM+m_Line1a;
				cmdList+=CSimPty::IP_CMD_LINEDELIM; //IMPORTANT- this is a must
				cmdList+=m_Line2+CSimPty::IP_CMD_TOGGLEDELIM+m_Line2a;
				cmdList+=CSimPty::IP_CMD_LINEDELIM;
				cmdList+=m_Line3+CSimPty::IP_CMD_TOGGLEDELIM+m_Line3a;
		}
		else{
				cmdList=m_Line1;
				cmdList+=CSimPty::IP_CMD_LINEDELIM; //IMPORTANT- this is a must
				cmdList+=m_Line2;
				cmdList+=CSimPty::IP_CMD_LINEDELIM;
				cmdList+=m_Line3;
		}
	}
	else if(eqtType_==CSimPty::IP_CTR_TTD){
		//IMPORTANT - SimHo 20050921 Checked with IFM code, synchronised
		//Special - TTD got more possiblities
		if(m_Line1.GetLength()>0 && m_Line1a.GetLength()>0 && m_Line1b.GetLength()>0){//  1/1A/1B
			cmdList=m_Line1 + CSimPty::IP_CMD_TOGGLEDELIM + 
							m_Line1a + CSimPty::IP_CMD_TOGGLEDELIM + 
							m_Line1b;
		}
		else if(m_Line1.GetLength()>0 && m_Line1a.GetLength()>0 && m_Line1b.GetLength()<=0){// 1/1A
			cmdList=m_Line1 + CSimPty::IP_CMD_TOGGLEDELIM + m_Line1a;
		}
		else if(m_Line1.GetLength()>0 && m_Line1a.GetLength()<=0 && m_Line1b.GetLength()>0){// 1/1B
			cmdList=m_Line1 + CSimPty::IP_CMD_TOGGLEDELIM + m_Line1b;
		}
		else if(m_Line1.GetLength()<=0 && m_Line1a.GetLength()>0 && m_Line1b.GetLength()>0){// 1A/1B
			cmdList=m_Line1a + CSimPty::IP_CMD_TOGGLEDELIM + m_Line1b;
		}
		else if(m_Line1.GetLength()>0 && m_Line1a.GetLength()<=0 && m_Line1b.GetLength()<=0){// 1
			cmdList=m_Line1;
		}
		else if(m_Line1.GetLength()<=0 && m_Line1a.GetLength()>0 && m_Line1b.GetLength()<=0){// 1A
			cmdList=m_Line1a;
		}
		else if(m_Line1.GetLength()<=0 && m_Line1a.GetLength()<=0 && m_Line1b.GetLength()>0){// 1B
			cmdList=m_Line1b;
		}
		//else ""
	}
	else if(eqtType_==CSimPty::IP_CTR_TID || eqtType_==CSimPty::IP_CTR_TMD){
		//IMPORTANT - SimHo 20050921 Checked with IFM code, synchronised
		//Any 1 line got toggle, the rest must have toggle delimiter even if blank
		if(m_Line1a.GetLength()>0 || m_Line2a.GetLength()>0){
				cmdList=m_Line1+CSimPty::IP_CMD_TOGGLEDELIM+m_Line1a;
				cmdList+=CSimPty::IP_CMD_LINEDELIM; //IMPORTANT- this is a must
				cmdList+=m_Line2+CSimPty::IP_CMD_TOGGLEDELIM+m_Line2a;
		}
		else{
				cmdList=m_Line1;
				cmdList+=CSimPty::IP_CMD_LINEDELIM; //IMPORTANT- this is a must
				cmdList+=m_Line2;
		}
	}
	//For KPE. Different way o f storing msg - 1,2,3/1a,2a,3a 
	else if(eqtType_==CSimPty::IP_CTR_KPETID || eqtType_==CSimPty::IP_CTR_KPEAVMS ||
				eqtType_==CSimPty::IP_CTR_KPEEVMS){//3 line 10 page

		if(m_Line1.GetLength()>0 || m_Line2.GetLength()>0 || m_Line3.GetLength()>0){ //pg1
				cmdList=m_Line1;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3;
		}
		if(m_Line1a.GetLength()>0 || m_Line2a.GetLength()>0 || m_Line3a.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1a;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2a; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3a;
		}
		if(m_Line1b.GetLength()>0 || m_Line2b.GetLength()>0 || m_Line3b.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1b;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2b; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3b;
		}
		if(m_Line1c.GetLength()>0 || m_Line2c.GetLength()>0 || m_Line3c.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1c;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2c; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3c;
		}
		if(m_Line1d.GetLength()>0 || m_Line2d.GetLength()>0 || m_Line3d.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1d;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2d; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3d;
		}
		if(m_Line1e.GetLength()>0 || m_Line2e.GetLength()>0 || m_Line3e.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1e;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2e; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3e;
		}
		if(m_Line1f.GetLength()>0 || m_Line2f.GetLength()>0 || m_Line3f.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1f;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2f; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3f;
		}
		if(m_Line1g.GetLength()>0 || m_Line2g.GetLength()>0 || m_Line3g.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1g;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2g; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3g;
		}
		if(m_Line1h.GetLength()>0 || m_Line2h.GetLength()>0 || m_Line3h.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1h;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2h; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3h;
		}
		if(m_Line1i.GetLength()>0 || m_Line2i.GetLength()>0 || m_Line3i.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1i;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2i; 
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line3i;
		}
	}//KPETID, KPEAVMS, KPEEVMS
	else if(eqtType_==CSimPty::IP_CTR_KPETVMS){//2 line 10 page
		if(m_Line1.GetLength()>0 || m_Line2.GetLength()>0){ //pg1
				cmdList=m_Line1;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2; 
		}
		if(m_Line1a.GetLength()>0 || m_Line2a.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1a;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2a; 
		}
		if(m_Line1b.GetLength()>0 || m_Line2b.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1b;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2b; 
		}
		if(m_Line1c.GetLength()>0 || m_Line2c.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1c;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2c; 
		}
		if(m_Line1d.GetLength()>0 || m_Line2d.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1d;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2d; 
		}
		if(m_Line1e.GetLength()>0 || m_Line2e.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1e;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2e; 
		}
		if(m_Line1f.GetLength()>0 || m_Line2f.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1f;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2f; 
		}
		if(m_Line1g.GetLength()>0 || m_Line2g.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1g;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2g; 
		}
		if(m_Line1h.GetLength()>0 || m_Line2h.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1h;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2h; 
		}
		if(m_Line1i.GetLength()>0 || m_Line2i.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1i;
				cmdList+=CSimPty::IP_CMD_LINEDELIM+m_Line2i; 
		}
	}//KPETVMS
	else if(eqtType_==CSimPty::IP_CTR_KPEVSL){//1 line 10 page
		if(m_Line1.GetLength()>0){ //pg1
				cmdList=m_Line1;
		}
		if(m_Line1a.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1a;
		}
		if(m_Line1b.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1b;
		}
		if(m_Line1c.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1c;
		}
		if(m_Line1d.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1d;
		}
		if(m_Line1e.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1e;
		}
		if(m_Line1f.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1f;
		}
		if(m_Line1g.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1g;
		}
		if(m_Line1h.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1h;
		}
		if(m_Line1i.GetLength()>0){//pg2
				cmdList+=CSimPty::IP_CMD_TOGGLEDELIM;
				cmdList+=m_Line1i;
		}
	}//KPEVSL
	else if(eqtType_==CSimPty::IP_CTR_KPETLED){//1 line 1 page
		if(m_Line1.GetLength()>0){ //pg1
				cmdList=m_Line1;
		}
	}//KPETLED
	else if(eqtType_==CSimPty::IP_CTR_KPETFS ||
				eqtType_==CSimPty::IP_CTR_KPEBARRIER ||
				 eqtType_==CSimPty::IP_CTR_KPELUS){//IMPORTANT - no longer get from m_Line1
		//[2] Must derive from buffer. Special processing	
		CComboBox* pComboIRTypeVisi = (CComboBox*) GetDlgItem(IDC_COMBO_IRTYPEVIS);
		pComboIRTypeVisi->GetLBText(pComboIRTypeVisi->GetCurSel(),value);  //Get selected text
		
		if(eqtType_==CSimPty::IP_CTR_KPETFS){
			condition=CSimPty::IP_CTR_KPETFS;
			key=CSimPty::getKeyFromBufferWithCondition(CSimPty::KPE_CODEMAP_DIS,value,condition);  //Get key based on value
		}
		else if(eqtType_==CSimPty::IP_CTR_KPEBARRIER){
			condition=CSimPty::IP_CTR_KPEBARRIER;
			key=CSimPty::getKeyFromBufferWithCondition(CSimPty::KPE_CODEMAP_STA,value,condition);  //Get key based on value
		}
		else if(eqtType_==CSimPty::IP_CTR_KPELUS){
			condition=CSimPty::IP_CTR_KPELUS;
			key=CSimPty::getKeyFromBufferWithCondition(CSimPty::KPE_CODEMAP_DIS,value,condition);  //Get key based on value
		}
		
		if(key.GetLength()>0){//Tokenize bcos key=Eqttype|Attribute
			strInput=_strdup(LPCTSTR(key));
			token = strtok(strInput, seps); //Separate using "|"
			token = strtok(NULL, seps); //Next token
			cmdList=token;
		}
		else{//just take the value as it is
			cmdList=value;
		}
	}//IP_CTR_KPETFS or IP_CTR_KPEBARRIER

	//For different action types there are different meanings for the fields
	if(m_ActionType==CSimPty::IP_ACT_FORCETURN){
		//If already set for HDR_IRTYPE, do not override here.  This is an optional field
		if(irType==CSimPty::NA_IR_TYPE) irType=(int) m_NewValue; 
		ori=m_Flane;
		des=m_Tlane;
	}
	else if(m_ActionType==CSimPty::IP_ACT_CHGSPD){
		spdLim=m_NewValue;
		fLane=m_Flane;
		tLane=m_Tlane;
	}
	else if(m_ActionType==CSimPty::IP_ACT_LANECLOSE){
		if(irType==CSimPty::NA_IR_TYPE) irType=(int) m_NewValue; //If already set for HDR_IRTYPE, do not override here
		fLane=m_Flane;
		tLane=m_Tlane;
	}
	else if(m_ActionType==CSimPty::IP_ACT_GREENRAMP || 
				m_ActionType==CSimPty::IP_ACT_FLOWRAMP){
		rampStatus=(int) m_NewValue;
		fLane=m_Flane;
		tLane=m_Tlane;
	}

	ipAct_.setActType(m_ActionType);
	ipAct_.setCmdList(cmdList);
	ipAct_.setCompLevel(m_CompLevel);
	ipAct_.setOri(ori);
	ipAct_.setDes(des);
	ipAct_.setFLane(fLane);
	ipAct_.setTLane(tLane);
	ipAct_.setIRType(irType); 
	ipAct_.setIRVisibility(irVisi);
	ipAct_.setSpdLimRed(spdLim);
	ipAct_.setVehType(m_VehClass);
	ipAct_.setRampStatus(rampStatus);

	//Set some default first, this will be set later when IP received
	ipAct_.setFLink(CSimPty::NA_LINKID);
	ipAct_.setTLink(CSimPty::NA_LINKID);
	
	//[2] Print for Testing
	msg.Format("eqtType_=%s",eqtType_);
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnOK",msg);
	msg.Format("cmdList=%s",ipAct_.getCmdList());
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnOK",msg);
	msg.Format("ActionType=%s",ipAct_.getActType());
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnOK",msg);	
	msg.Format("CompLevel=%g",ipAct_.getCompLevel());
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnOK",msg);
	msg.Format("Flane=%d, Ori=%d",ipAct_.getFLane(),ipAct_.getOri());
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnOK",msg);
	msg.Format("Tlane=%d, Des=%d",ipAct_.getTLane(),ipAct_.getDes());
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnOK",msg);
	msg.Format("SpdLim=%g, IRtype=%d, IRVis=%d, RampStatus=%d",
		ipAct_.getSpdLimRed(),ipAct_.getIRType(),ipAct_.getIRVisibility(), ipAct_.getRampStatus());
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnOK",msg);
	msg.Format("VehClass=%d",ipAct_.getVehType());
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnOK",msg);
	
	//[3] Pass back to Main Dialog first
	if(isNewObj_==true){
		CDlgActionValue::insertSimActionValueToDB(eqtType_,ipAct_);
	}
	else{
		CDlgActionValue::editSimActionValueToDB(eqtType_,ipAct_);
	}
	CDialog::OnOK();
}//end OnOK

void CAddActionValue::OnCancel() 
{
	// TODO: Add extra cleanup here	
	CDialog::OnCancel();
}

BOOL CAddActionValue::OnInitDialog() 
{
	// TODO: Add extra initialization here
	CString msg;
	try{
		CDialog::OnInitDialog();  //will show dialog
		CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnInitDialog","Called");

		//[1] Set window title
		SetWindowText(eqtType_); 

		//[2] Set the Edit text box = CMD_LIST according to Eqt type
		setCmdListEditBox(ipAct_);

		//[3] Set Default Action Type if new.  Cannot use combo box selection cos no effect to other fields		
		setActTypeComboBox(ipAct_);

		//Do again although already done inside methods
		UpdateData(false);	//IMPORTANT - Means transfer data from member to Dialog

		return TRUE;  // return TRUE unless you set the focus to a control
	}
	catch(...){
		CLogger::writeLog(CLogger::ERR,"CAddActionValue","OnInitDialog","Error");
		return FALSE; // EXCEPTION: OCX Property Pages should return FALSE
	}	
}//end OnInitDialog



//Called when ActType Combo box is selected and value changed
void CAddActionValue::OnSelendokComboChgtype() 
{
	CString msg;
	try{
		// TODO: Add your control notification handler code here
		UpdateData(true); //First Get data from Dialog to Member first
		msg.Format("User selected m_ActionType=%s, reset GUI to default values",m_ActionType);
		CLogger::writeLog(CLogger::DBG,"CAddActionValue","OnSelendokComboChgtype",msg);

		ipAct_.setActType(m_ActionType);
		//Reset to default according to ActionType
		if(m_ActionType==CSimPty::IP_ACT_CHGSPD){
			ipAct_.setCompLevel(CSimPty::DEF_ACT_COMPLEVEL); //IMPORTANT - No CL for Spd Chg Action type.  Value is 100
			ipAct_.setFLane(CSimPty::NA_IR_LANEID);  //-1
			ipAct_.setTLane(CSimPty::NA_IR_LANEID); //-1
			ipAct_.setOri(CSimPty::DEF_ACT_CENTROID); //0
			ipAct_.setDes(CSimPty::DEF_ACT_CENTROID); //0
			ipAct_.setIRType(CSimPty::NA_IR_TYPE); //-1
			ipAct_.setIRVisibility(CSimPty::NA_IR_VISI); //-1
			ipAct_.setSpdLimRed(CSimPty::DEF_ACT_SPDLIMRED);  //20.0
			ipAct_.setRampStatus(CSimPty::KPE_RAMP_OPEN);  //0
			ipAct_.setVehType(CSimPty::VEH_ALL);
	//		ipAct_.setFLink(CSimPty::NA_LINKID); //No need reset cos will never change in this dlg box
	//		ipAct_.setTLink(CSimPty::NA_LINKID);
		}
		else if(m_ActionType==CSimPty::IP_ACT_FORCETURN){
			ipAct_.setCompLevel(CSimPty::DEF_ACT_COMPLEVEL); //IMPORTANT - No CL for Spd Chg Action type.  Value is 100
			ipAct_.setFLane(CSimPty::NA_IR_LANEID);  //-1
			ipAct_.setTLane(CSimPty::NA_IR_LANEID); //-1
			ipAct_.setOri(CSimPty::DEF_ACT_CENTROID); //0
			ipAct_.setDes(CSimPty::DEF_ACT_CENTROID); //0
			ipAct_.setIRType(CSimPty::NA_IR_TYPE); //-1
			ipAct_.setIRVisibility(CSimPty::NA_IR_VISI); //-1
			ipAct_.setSpdLimRed(CSimPty::NA_LK_SPD);  //-1.0
			ipAct_.setRampStatus(CSimPty::KPE_RAMP_OPEN);  //0
			ipAct_.setVehType(CSimPty::VEH_ALL);
	//		ipAct_.setFLink(CSimPty::NA_LINKID); //No need reset cos will never change in this dlg box
	//		ipAct_.setTLink(CSimPty::NA_LINKID);
		}
		else if(m_ActionType==CSimPty::IP_ACT_LANECLOSE){
			ipAct_.setCompLevel(CSimPty::NA_ACT_COMPLEVEL); //-1
			ipAct_.setFLane(CSimPty::NA_IR_LANEID);  //-1
			ipAct_.setTLane(CSimPty::NA_IR_LANEID); //-1
			ipAct_.setOri(CSimPty::DEF_ACT_CENTROID); //0
			ipAct_.setDes(CSimPty::DEF_ACT_CENTROID); //0
			ipAct_.setIRType(CSimPty::NA_IR_TYPE); //-1
			ipAct_.setIRVisibility(CSimPty::NA_IR_VISI); //-1
			ipAct_.setSpdLimRed(CSimPty::NA_LK_SPD);  //-1
			ipAct_.setRampStatus(CSimPty::KPE_RAMP_OPEN);  //0
			ipAct_.setVehType(CSimPty::VEH_ALL);
	//		ipAct_.setFLink(CSimPty::NA_LINKID); //No need reset cos will never change in this dlg box
	//		ipAct_.setTLink(CSimPty::NA_LINKID);
		}
		else if(m_ActionType==CSimPty::IP_ACT_GREENRAMP ||
					m_ActionType==CSimPty::IP_ACT_FLOWRAMP){
			ipAct_.setCompLevel(CSimPty::DEF_ACT_COMPLEVEL); //100
			ipAct_.setFLane(CSimPty::NA_IR_LANEID);  //-1
			ipAct_.setTLane(CSimPty::NA_IR_LANEID); //-1
			ipAct_.setOri(CSimPty::DEF_ACT_CENTROID); //0
			ipAct_.setDes(CSimPty::DEF_ACT_CENTROID); //0
			ipAct_.setIRType(CSimPty::NA_IR_TYPE); //-1
			ipAct_.setIRVisibility(CSimPty::NA_IR_VISI); //-1
			ipAct_.setSpdLimRed(CSimPty::NA_LK_SPD);  //-1
			ipAct_.setRampStatus(CSimPty::KPE_RAMP_OPEN);  //0
			ipAct_.setVehType(CSimPty::VEH_ALL);
	//		ipAct_.setFLink(CSimPty::NA_LINKID); //No need reset cos will never change in this dlg box
	//		ipAct_.setTLink(CSimPty::NA_LINKID);
		}
		else{
			throw exception("Unknown Action Type. Please select from combo box.");
		}
		//Set the GUI env
		setActTypeComboBox(ipAct_);

		//Already done but can do again just in case
		UpdateData(false); //Transfer data from member to dialog
	}
	catch(exception &e){
			AfxMessageBox(e.what(),MB_ICONSTOP|MB_OK);
	}
	catch(...){
			AfxMessageBox("Unknown error in selecting Action type",MB_ICONSTOP|MB_OK);
	}
}//end OnSelendokComboChgtype

//Public method called by Parent Dialog
void CAddActionValue::setEqtTypeForGUIEnv(CString eqtType,bool isNewObj,CIPAction ipact){
	CString msg;
	eqtType_=eqtType;
	isNewObj_=isNewObj;
	ipAct_.copyAction(&ipact);  //if new object, Paren Dlg will pass in an obj with default values

	if(isNewObj_==false){
		msg.Format("EDIT EqtType=%s, ActType=%s, Cmd=%s",eqtType_,ipAct_.getActType(),ipAct_.getCmdList());
	}
	else{ //new obj
		msg.Format("NEW EqtType=%s, ActType=%s, Cmd=%s",eqtType_, ipAct_.getActType(),ipAct_.getCmdList());
	}
	CLogger::writeLog(CLogger::DBG,"CAddActionValue","setEqtTypeForGUIEnv",msg);
}//setEqtTypeForGUIEnv

//Can be called OnInit or when user selected a new Act Type. IpAct will contain values or default values respectively
void CAddActionValue::setActTypeComboBox(CIPAction ipAct) 
{
	CString msg;
	CEdit* pEditCompLevel;
	CEdit* pEditFlane;
	CEdit* pEditTlane;
	CEdit* pEditNewValue;
	CComboBox* pComboVehClass;
	pEditCompLevel = (CEdit*) GetDlgItem(IDC_EDIT_COMPLEVEL);
	pEditFlane = (CEdit*) GetDlgItem(IDC_EDIT_FLANE);
	pEditTlane = (CEdit*) GetDlgItem(IDC_EDIT_TLANE);
	pEditNewValue = (CEdit*) GetDlgItem(IDC_EDIT_NEWVALUE);
	pComboVehClass = (CComboBox*) GetDlgItem(IDC_COMBO_VEHCLASS);

	m_ActionType=ipAct.getActType();
	m_VehClass=ipAct.getVehType();
	pComboVehClass->SetCurSel(ipAct.getVehType());

	if(m_ActionType==CSimPty::IP_ACT_CHGSPD){
		m_CompLevel=ipAct.getCompLevel(); //IMPORTANT - Cannot specify CL for Spd Chg Action type.  Value is 100
		m_Flane=ipAct.getFLane();
		m_Tlane=ipAct.getTLane();
		m_NewValue=ipAct.getSpdLimRed(); 
		//Graphical stuff
		m_LblCompLevel="Compliance Level (NA)";  //Must be 100.0
		pEditCompLevel->EnableWindow(FALSE);
		m_LblFlane="From Lane (NA)"; //-1
		pEditFlane->EnableWindow(FALSE);
		m_LblTlane="To Lane (NA)"; //-1
		pEditTlane->EnableWindow(FALSE);
		m_LblNewValue="New Speed Limit";
		pEditNewValue->EnableWindow(TRUE);
	}
	//IMPORTANT - fields have diff meaning for FORCETURN
	else if(m_ActionType==CSimPty::IP_ACT_FORCETURN){
		m_CompLevel=ipAct.getCompLevel();
		m_Flane=ipAct.getOri(); //0 means all centroids
		m_Tlane=ipAct.getDes();
		m_NewValue=ipAct.getIRType();  //May have ir type, this is an optional field

		m_LblCompLevel="Compliance Level";
		pEditCompLevel->EnableWindow(TRUE);
		m_LblFlane="Origin Centroid";
		pEditFlane->EnableWindow(TRUE);
		m_LblTlane="Destination Centroid";
		pEditTlane->EnableWindow(TRUE);
		m_LblNewValue="IR Type (Optional)";
		pEditNewValue->EnableWindow(TRUE);
	}
	else if(m_ActionType==CSimPty::IP_ACT_LANECLOSE){
		m_CompLevel=ipAct.getCompLevel(); 
		m_Flane=ipAct.getFLane();
		m_Tlane=ipAct.getTLane();
		m_NewValue=ipAct.getIRType();

		m_LblCompLevel="Compliance Level (NA)";
		pEditCompLevel->EnableWindow(FALSE);
		m_LblFlane="From Lane (Optional)";  //no need set bcos this shall be derived from eqtid if it is an LUS
		pEditFlane->EnableWindow(TRUE);
		m_LblTlane="To Lane (Optional)";
		pEditTlane->EnableWindow(TRUE);
		m_LblNewValue="IR Type (Optional)";
		pEditNewValue->EnableWindow(TRUE);
	}
	else if(m_ActionType==CSimPty::IP_ACT_GREENRAMP ||
				m_ActionType==CSimPty::IP_ACT_FLOWRAMP){
		m_CompLevel=ipAct.getCompLevel(); 
		m_Flane=ipAct.getFLane();
		m_Tlane=ipAct.getTLane();
		m_NewValue=ipAct.getRampStatus();

		m_LblCompLevel="Compliance Level (NA)";
		pEditCompLevel->EnableWindow(FALSE);
		m_LblFlane="From Lane (Optional)";  //no need set bcos this shall be derived from eqtid if it is an LUS
		pEditFlane->EnableWindow(TRUE);
		m_LblTlane="To Lane (Optional)";
		pEditTlane->EnableWindow(TRUE);
		m_LblNewValue="Ramp Status";
		pEditNewValue->EnableWindow(TRUE);
	}
	else{
		msg.Format("Unknown Action Type, unable to set combo box env");
		CLogger::writeLog(CLogger::ERR,"CAddActionValue","setActTypeComboBox",msg);
		throw new exception(msg);
	}
	UpdateData(false);	//IMPORTANT - Means transfer data from member to Dialog
}//end setActTypeComboBox

//Called on Init Dialog. Can be empyt(if new obj) or with cmd list (if editing obj)
void CAddActionValue::setCmdListEditBox(CIPAction ipAct) 
{
	CString msg;
	CString cmdList;
	int ctr1,ctr2;
	char* strInput1;
	char* strInput2;
	char* token1;
	char* token2;
	char toggleSeps[]="/";
	char lineSeps[]=",";
	toggleSeps[0]=CSimPty::IP_CMD_TOGGLEDELIM.GetAt(0);  //IMPORTANT - special token to separate msg
	lineSeps[0]=CSimPty::IP_CMD_LINEDELIM.GetAt(0);  //IMPORTANT - special token to separate msg
	CString key,value;
	int numLines=0;
	int numPages=0;
	BOOL isEnable=FALSE;
	CString condition="";
	int selectok=0;

	try{
		CEdit*  pEditLane1 = (CEdit*) GetDlgItem(IDC_EDIT_LINE1);
		CEdit* pEditLane2 = (CEdit*) GetDlgItem(IDC_EDIT_LINE2);
		CEdit* pEditLane3 = (CEdit*) GetDlgItem(IDC_EDIT_LINE3);
		CEdit* pEditLane1a = (CEdit*) GetDlgItem(IDC_EDIT_LINE1A);
		CEdit* pEditLane2a = (CEdit*) GetDlgItem(IDC_EDIT_LINE2A);
		CEdit* pEditLane3a = (CEdit*) GetDlgItem(IDC_EDIT_LINE3A);
		CEdit* pEditLane1b = (CEdit*) GetDlgItem(IDC_EDIT_LINE1B);
		CEdit* pEditLane2b = (CEdit*) GetDlgItem(IDC_EDIT_LINE2B);
		CEdit* pEditLane3b = (CEdit*) GetDlgItem(IDC_EDIT_LINE3B);
		CEdit* pEditLane1c = (CEdit*) GetDlgItem(IDC_EDIT_LINE1C);  //kpe
		CEdit* pEditLane2c = (CEdit*) GetDlgItem(IDC_EDIT_LINE2C);
		CEdit* pEditLane3c = (CEdit*) GetDlgItem(IDC_EDIT_LINE3C);
		CEdit* pEditLane1d = (CEdit*) GetDlgItem(IDC_EDIT_LINE1D);
		CEdit* pEditLane2d = (CEdit*) GetDlgItem(IDC_EDIT_LINE2D);
		CEdit* pEditLane3d = (CEdit*) GetDlgItem(IDC_EDIT_LINE3D);
		CEdit* pEditLane1e = (CEdit*) GetDlgItem(IDC_EDIT_LINE1E);
		CEdit* pEditLane2e = (CEdit*) GetDlgItem(IDC_EDIT_LINE2E);
		CEdit* pEditLane3e = (CEdit*) GetDlgItem(IDC_EDIT_LINE3E);
		CEdit* pEditLane1f = (CEdit*) GetDlgItem(IDC_EDIT_LINE1F);
		CEdit* pEditLane2f = (CEdit*) GetDlgItem(IDC_EDIT_LINE2F);
		CEdit* pEditLane3f = (CEdit*) GetDlgItem(IDC_EDIT_LINE3F);
		CEdit* pEditLane1g = (CEdit*) GetDlgItem(IDC_EDIT_LINE1G);
		CEdit* pEditLane2g = (CEdit*) GetDlgItem(IDC_EDIT_LINE2G);
		CEdit* pEditLane3g = (CEdit*) GetDlgItem(IDC_EDIT_LINE3G);
		CEdit* pEditLane1h = (CEdit*) GetDlgItem(IDC_EDIT_LINE1H);
		CEdit* pEditLane2h = (CEdit*) GetDlgItem(IDC_EDIT_LINE2H);
		CEdit* pEditLane3h = (CEdit*) GetDlgItem(IDC_EDIT_LINE3H);
		CEdit* pEditLane1i = (CEdit*) GetDlgItem(IDC_EDIT_LINE1I);
		CEdit* pEditLane2i = (CEdit*) GetDlgItem(IDC_EDIT_LINE2I);
		CEdit* pEditLane3i = (CEdit*) GetDlgItem(IDC_EDIT_LINE3I);

		CComboBox* pComboIRTypeVisi = (CComboBox*) GetDlgItem(IDC_COMBO_IRTYPEVIS);

		//[2] Get the Edit text box = CMD_LIST
		//If it cmd list is not blankj, must tokenize into various fields
		m_Line1=""; //reset everything first
		m_Line2="";
		m_Line3="";
		m_Line1a="";
		m_Line2a="";
		m_Line3a="";
		m_Line1b="";
		m_Line2b="";
		m_Line3b="";
		m_Line1c="";
		m_Line2c="";
		m_Line3c="";
		m_Line1d="";
		m_Line2d="";
		m_Line3d="";
		m_Line1e="";
		m_Line2e="";
		m_Line3e="";
		m_Line1f="";
		m_Line2f="";
		m_Line3f="";
		m_Line1g="";
		m_Line2g="";
		m_Line3g="";
		m_Line1h="";
		m_Line2h="";
		m_Line3h="";
		m_Line1i="";
		m_Line2i="";
		m_Line3i="";
		cmdList=ipAct_.getCmdList();

		//Determine num of lines and pages
		if(eqtType_==CSimPty::HDR_IRTYPE || eqtType_==CSimPty::HDR_IRVIS){
			numLines=0;
			numPages=0;
		}
		else if(eqtType_==CSimPty::IP_CTR_LUS){
			numLines=1;
			numPages=1;
		}
		else if(eqtType_==CSimPty::IP_CTR_TED){
			numLines=3;
			numPages=2;
		}
		else if(eqtType_==CSimPty::IP_CTR_TID || eqtType_==CSimPty::IP_CTR_TMD){
			numLines=2;
			numPages=2;
		}
		else if(eqtType_==CSimPty::IP_CTR_TTD){
			numLines=1;
			numPages=3;
		}		
		else if(eqtType_==CSimPty::IP_CTR_KPETID || eqtType_==CSimPty::IP_CTR_KPEAVMS ||
					eqtType_==CSimPty::IP_CTR_KPEEVMS){ //3 lines, 10 page
			numLines=3;
			numPages=10;
		}
		else if(eqtType_==CSimPty::IP_CTR_KPETVMS){ //2 lines, 10 pages
			numLines=2;
			numPages=10;
		}
		else if(eqtType_==CSimPty::IP_CTR_KPEVSL){ //10 page
			numLines=1;
			numPages=10;
		}
		else if(eqtType_==CSimPty::IP_CTR_KPETLED){ 
			numLines=1;
			numPages=1;
		}
		else if(eqtType_==CSimPty::IP_CTR_KPETFS || eqtType_==CSimPty::IP_CTR_KPEBARRIER ||
					eqtType_==CSimPty::IP_CTR_KPELUS){ 
			numLines=0;
			numPages=0;
		}

		//not blank, then can Tokenize
		if(cmdList.GetLength()>0){
			if(eqtType_==CSimPty::HDR_IRTYPE || eqtType_==CSimPty::HDR_IRVIS){
				bool isDisplayKey=false;
				if(eqtType_.Compare(CSimPty::HDR_IRTYPE)==0){
					msg.Format("eqtType_=%s, isDisplayKey=%s",eqtType_,isDisplayKey);
					CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);

					CSimPty::setComboBoxContent(CDBConnect::TB_IR_TYPE,pComboIRTypeVisi,isDisplayKey); //use value
					
					//[4] Select the combo box selection. IMPORTANT - combo box no assoc variable
					key.Format("%d",ipAct_.getIRType());
					value=CSimPty::getValueFromBuffer(CDBConnect::TB_IR_TYPE,key);
					pComboIRTypeVisi->SelectString(0,value);
				}
				else if(eqtType_.Compare(CSimPty::HDR_IRVIS)==0){
					CSimPty::setComboBoxContent(CDBConnect::TB_IR_VISIBILITY,pComboIRTypeVisi,isDisplayKey); //use value
					//[4] Select the combo box selection. IMPORTANT - combo box no assoc variable
					key.Format("%d",ipAct_.getIRVisibility());
					value=CSimPty::getValueFromBuffer(CDBConnect::TB_IR_VISIBILITY,key);
					pComboIRTypeVisi->SelectString(0,value);
				}
			}
			else if(eqtType_==CSimPty::IP_CTR_LUS){
				m_Line1=cmdList;
			}
			else if(eqtType_==CSimPty::IP_CTR_TED){
				//First separate by Line.  Must separate differently bcos may have blanks in btw, strtok will skip blanks
				strInput1=_strdup(LPCTSTR(cmdList)); //Converting from CString to char*
				token1 = strtok(strInput1, lineSeps);
				ctr1=0;
				while( token1 != NULL ) 	// While there are tokens in "string"
				{
					if(ctr1==0) m_Line1=token1;
					else if(ctr1==1) m_Line2=token1;
					else if(ctr1==2) m_Line3=token1;
					token1 = strtok(NULL, lineSeps); //next token
					++ctr1;  //count actual num of lines
				}
				if(cmdList.Find(CSimPty::IP_CMD_TOGGLEDELIM)>=0){//got toggle
					for(int line=1;line<=ctr1;line++){
						ctr2=0;
						if(line==1) strInput2=_strdup(LPCTSTR(m_Line1)); //Converting from CString to char*
						else if(line==2) strInput2=_strdup(LPCTSTR(m_Line2)); //Converting from CString to char*
						else if(line==3) strInput2=_strdup(LPCTSTR(m_Line3)); //Converting from CString to char*
						token2 = strtok(strInput2, toggleSeps);
						while( token2 != NULL ) 	// While there are tokens in "string"
						{
							if(line==1){
								if(ctr2==0) m_Line1=token2;
								else if(ctr2==1) m_Line1a=token2;
							}
							else if(line==2){
								if(ctr2==0) m_Line2=token2;
								else if(ctr2==1) m_Line2a=token2;
							}
							else if(line==3){
								if(ctr2==0) m_Line3=token2;
								else if(ctr2==1) m_Line3a=token2;
							}
							token2 = strtok(NULL, toggleSeps); //next token
							++ctr2;  //count actual num of pages
						}
					}//finish all lines
				}//get toggle
			}//TED
			else if(eqtType_==CSimPty::IP_CTR_TID || eqtType_==CSimPty::IP_CTR_TMD){
				//First separate by Line.  Must separate differently bcos may have blanks in btw, strtok will skip blanks
				strInput1=_strdup(LPCTSTR(cmdList)); //Converting from CString to char*
				token1 = strtok(strInput1, lineSeps);
				ctr1=0;
				while( token1 != NULL ) 	// While there are tokens in "string"
				{
					if(ctr1==0) m_Line1=token1;
					else if(ctr1==1) m_Line2=token1;
					token1 = strtok(NULL, lineSeps); //next token
					++ctr1;
				}
//				msg.Format("m_Line1=%s, m_Line2=%s, ctr1=%d",m_Line1,m_Line2,ctr1);
//				CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);

				if(cmdList.Find(CSimPty::IP_CMD_TOGGLEDELIM)>=0){//got toggle
					for(int line=1;line<=ctr1;line++){
						ctr2=0;
						if(line==1) strInput2=_strdup(LPCTSTR(m_Line1)); //Converting from CString to char*
						else if(line==2) strInput2=_strdup(LPCTSTR(m_Line2)); //Converting from CString to char*
						token2 = strtok(strInput2, toggleSeps);
						while( token2 != NULL ) 	// While there are tokens in "string"
						{
							if(line==1){
								if(ctr2==0) m_Line1=token2;
								else if(ctr2==1) m_Line1a=token2;
//								msg.Format("line=%d, m_Line1=%s, m_Line1a=%s",line,m_Line1,m_Line1a);
//								CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
							}
							else if(line==2){
								if(ctr2==0) m_Line2=token2;
								else if(ctr2==1) m_Line2a=token2;
//								msg.Format("line=%d, m_Line2=%s, m_Line2a=%s",line,m_Line2,m_Line2a);
//								CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
							}
							token2 = strtok(NULL, toggleSeps); //next token
							++ctr2;
						}
					}//finish all lines
				}//get toggle
			}//TID or TMD
			else if(eqtType_==CSimPty::IP_CTR_TTD){
				//Special got many combinations bcos toggle structure not fixed
				//OUTSTANDING - unable to differentiate btw 1, 1A, 1B when no toggle
				m_Line1=cmdList;  
				msg.Format("TTD: m_Line1=%s",m_Line1);
				CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
				if(cmdList.Find(CSimPty::IP_CMD_TOGGLEDELIM)>=0){//got toggle
					ctr2=0;
					strInput2=_strdup(LPCTSTR(m_Line1)); //Converting from CString to char*
					token2 = strtok(strInput2, toggleSeps);
					while( token2 != NULL ) 	// While there are tokens in "string"
					{
						//OUTSTANDING - got more combinations e.g 1A/1B, 1/1B but unable to differentiate here
						if(ctr2==0) m_Line1=token2;
						else if(ctr2==1) m_Line1a=token2;
						else if(ctr2==2) m_Line1b=token2;
						msg.Format("TTD: ctr2=%d, m_Line1=%s, 1a=%s,1b=%s",ctr2, m_Line1,m_Line1a,m_Line1b);
						CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
						token2 = strtok(NULL, toggleSeps); //next token
						++ctr2;
					}
				}//get toggle
			}//TTD

			//IMPORTANT !! - KPE equipment msg structure is different, lines first then Toggle e.g. L1,L2,L3/L1a,L2a,L3a
			else if(eqtType_==CSimPty::IP_CTR_KPETID || eqtType_==CSimPty::IP_CTR_KPEAVMS ||
						eqtType_==CSimPty::IP_CTR_KPEEVMS){ //3 lines, 10 page
				//First separate by Page.  Must separate differently bcos may have blanks in btw, strtok will skip blanks
				strInput1=_strdup(LPCTSTR(cmdList)); //Converting from CString to char*
				token1 = strtok(strInput1, toggleSeps);
				ctr1=0;
				while( token1 != NULL ) 	// While there are tokens in "string"
				{
					if(ctr1==0) m_Line1=token1;
					else if(ctr1==1) m_Line1a=token1;
					else if(ctr1==2) m_Line1b=token1;
					else if(ctr1==3) m_Line1c=token1;
					else if(ctr1==4) m_Line1d=token1;
					else if(ctr1==5) m_Line1e=token1;
					else if(ctr1==6) m_Line1f=token1;
					else if(ctr1==7) m_Line1g=token1;
					else if(ctr1==8) m_Line1h=token1;
					else if(ctr1==9) m_Line1i=token1;
					token1 = strtok(NULL, toggleSeps); //next token
					++ctr1; //May not have values for full 10 pages
				}
				msg.Format("m_Line1=%s, m_Line1a=%s, ctr1(pg)=%d",m_Line1,m_Line1a,ctr1);
				CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);

				if(cmdList.Find(CSimPty::IP_CMD_LINEDELIM)>=0){//got line delim
					for(int page=1;page<=ctr1;page++){
						ctr2=0;
						if(page==1) strInput2=_strdup(LPCTSTR(m_Line1)); //Converting from CString to char*
						else if(page==2) strInput2=_strdup(LPCTSTR(m_Line1a)); //Converting from CString to char*
						else if(page==3) strInput2=_strdup(LPCTSTR(m_Line1b)); //Converting from CString to char*
						else if(page==4) strInput2=_strdup(LPCTSTR(m_Line1c)); //Converting from CString to char*
						else if(page==5) strInput2=_strdup(LPCTSTR(m_Line1d)); //Converting from CString to char*
						else if(page==6) strInput2=_strdup(LPCTSTR(m_Line1e)); //Converting from CString to char*
						else if(page==7) strInput2=_strdup(LPCTSTR(m_Line1f)); //Converting from CString to char*
						else if(page==8) strInput2=_strdup(LPCTSTR(m_Line1g)); //Converting from CString to char*
						else if(page==9) strInput2=_strdup(LPCTSTR(m_Line1h)); //Converting from CString to char*
						else if(page==10) strInput2=_strdup(LPCTSTR(m_Line1i)); //Converting from CString to char*
						
						token2 = strtok(strInput2, lineSeps);
						while( token2 != NULL ) 	// While there are tokens in "string"
						{
							if(page==1){
								if(ctr2==0) m_Line1=token2;
								else if(ctr2==1) m_Line2=token2;
								else if(ctr2==2) m_Line3=token2;
//								msg.Format("page=%d, m_Line1=%s, m_Line2=%s, m_Line3=%s",page,m_Line1,m_Line2,m_Line3);
//								CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
							}
							else if(page==2){
								if(ctr2==0) m_Line1a=token2;
								else if(ctr2==1) m_Line2a=token2;
								else if(ctr2==2) m_Line3a=token2;
							}
							else if(page==3){
								if(ctr2==0) m_Line1b=token2;
								else if(ctr2==1) m_Line2b=token2;
								else if(ctr2==2) m_Line3b=token2;
							}
							else if(page==4){
								if(ctr2==0) m_Line1c=token2;
								else if(ctr2==1) m_Line2c=token2;
								else if(ctr2==2) m_Line3c=token2;
							}
							else if(page==5){
								if(ctr2==0) m_Line1d=token2;
								else if(ctr2==1) m_Line2d=token2;
								else if(ctr2==2) m_Line3d=token2;
							}
							else if(page==6){
								if(ctr2==0) m_Line1e=token2;
								else if(ctr2==1) m_Line2e=token2;
								else if(ctr2==2) m_Line3e=token2;
							}
							else if(page==7){
								if(ctr2==0) m_Line1f=token2;
								else if(ctr2==1) m_Line2f=token2;
								else if(ctr2==2) m_Line3f=token2;
							}
							else if(page==8){
								if(ctr2==0) m_Line1g=token2;
								else if(ctr2==1) m_Line2g=token2;
								else if(ctr2==2) m_Line3g=token2;
							}
							else if(page==9){
								if(ctr2==0) m_Line1h=token2;
								else if(ctr2==1) m_Line2h=token2;
								else if(ctr2==2) m_Line3h=token2;
							}
							else if(page==10){
								if(ctr2==0) m_Line1i=token2;
								else if(ctr2==1) m_Line2i=token2;
								else if(ctr2==2) m_Line3i=token2;
							}
							token2 = strtok(NULL, lineSeps); //next token
							++ctr2;
						}
					}//finish all pages
				}//get Lines
			}//KPETID, IP_CTR_KPEAVMS,IP_CTR_KPEEVMS
			else if(eqtType_==CSimPty::IP_CTR_KPETVMS){ //2 lines, 10 pages
				//First separate by Page.  Must separate differently bcos may have blanks in btw, strtok will skip blanks
				strInput1=_strdup(LPCTSTR(cmdList)); //Converting from CString to char*
				token1 = strtok(strInput1, toggleSeps);
				ctr1=0;
				while( token1 != NULL ) 	// While there are tokens in "string"
				{
					if(ctr1==0) m_Line1=token1;
					else if(ctr1==1) m_Line1a=token1;
					else if(ctr1==2) m_Line1b=token1;
					else if(ctr1==3) m_Line1c=token1;
					else if(ctr1==4) m_Line1d=token1;
					else if(ctr1==5) m_Line1e=token1;
					else if(ctr1==6) m_Line1f=token1;
					else if(ctr1==7) m_Line1g=token1;
					else if(ctr1==8) m_Line1h=token1;
					else if(ctr1==9) m_Line1i=token1;
					token1 = strtok(NULL, toggleSeps); //next token
					++ctr1; //May not have values for full 10 pages
				}
//				msg.Format("m_Line1=%s, m_Line1a=%s, ctr1(pg)=%d",m_Line1,m_Line1a,ctr1);
//				CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);

				if(cmdList.Find(CSimPty::IP_CMD_LINEDELIM)>=0){//got line delim
					for(int page=1;page<=ctr1;page++){
						ctr2=0;
						if(page==1) strInput2=_strdup(LPCTSTR(m_Line1)); //Converting from CString to char*
						else if(page==2) strInput2=_strdup(LPCTSTR(m_Line1a)); //Converting from CString to char*
						else if(page==3) strInput2=_strdup(LPCTSTR(m_Line1b)); //Converting from CString to char*
						else if(page==4) strInput2=_strdup(LPCTSTR(m_Line1c)); //Converting from CString to char*
						else if(page==5) strInput2=_strdup(LPCTSTR(m_Line1d)); //Converting from CString to char*
						else if(page==6) strInput2=_strdup(LPCTSTR(m_Line1e)); //Converting from CString to char*
						else if(page==7) strInput2=_strdup(LPCTSTR(m_Line1f)); //Converting from CString to char*
						else if(page==8) strInput2=_strdup(LPCTSTR(m_Line1g)); //Converting from CString to char*
						else if(page==9) strInput2=_strdup(LPCTSTR(m_Line1h)); //Converting from CString to char*
						else if(page==10) strInput2=_strdup(LPCTSTR(m_Line1i)); //Converting from CString to char*
						
						token2 = strtok(strInput2, lineSeps);
						while( token2 != NULL ) 	// While there are tokens in "string"
						{
							if(page==1){
								if(ctr2==0) m_Line1=token2;
								else if(ctr2==1) m_Line2=token2;
//								msg.Format("page=%d, m_Line1=%s, m_Line2=%s, m_Line3=%s",page,m_Line1,m_Line2,m_Line3);
//								CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
							}
							else if(page==2){
								if(ctr2==0) m_Line1a=token2;
								else if(ctr2==1) m_Line2a=token2;
							}
							else if(page==3){
								if(ctr2==0) m_Line1b=token2;
								else if(ctr2==1) m_Line2b=token2;
							}
							else if(page==4){
								if(ctr2==0) m_Line1c=token2;
								else if(ctr2==1) m_Line2c=token2;
							}
							else if(page==5){
								if(ctr2==0) m_Line1d=token2;
								else if(ctr2==1) m_Line2d=token2;
							}
							else if(page==6){
								if(ctr2==0) m_Line1e=token2;
								else if(ctr2==1) m_Line2e=token2;
							}
							else if(page==7){
								if(ctr2==0) m_Line1f=token2;
								else if(ctr2==1) m_Line2f=token2;
							}
							else if(page==8){
								if(ctr2==0) m_Line1g=token2;
								else if(ctr2==1) m_Line2g=token2;
							}
							else if(page==9){
								if(ctr2==0) m_Line1h=token2;
								else if(ctr2==1) m_Line2h=token2;
							}
							else if(page==10){
								if(ctr2==0) m_Line1i=token2;
								else if(ctr2==1) m_Line2i=token2;
							}
							token2 = strtok(NULL, lineSeps); //next token
							++ctr2;
						}
					}//finish all pages
				}//get Lines
			}//KPETVMS
			else if(eqtType_==CSimPty::IP_CTR_KPEVSL){ //10 page
				//First separate by Page.  Must separate differently bcos may have blanks in btw, strtok will skip blanks
				strInput1=_strdup(LPCTSTR(cmdList)); //Converting from CString to char*
				token1 = strtok(strInput1, toggleSeps);
				ctr1=0;
				while( token1 != NULL ) 	// While there are tokens in "string"
				{
					if(ctr1==0) m_Line1=token1;
					else if(ctr1==1) m_Line1a=token1;
					else if(ctr1==2) m_Line1b=token1;
					else if(ctr1==3) m_Line1c=token1;
					else if(ctr1==4) m_Line1d=token1;
					else if(ctr1==5) m_Line1e=token1;
					else if(ctr1==6) m_Line1f=token1;
					else if(ctr1==7) m_Line1g=token1;
					else if(ctr1==8) m_Line1h=token1;
					else if(ctr1==9) m_Line1i=token1;
					token1 = strtok(NULL, toggleSeps); //next token
					++ctr1; //May not have values for full 10 pages
				}
//				msg.Format("m_Line1=%s, m_Line1a=%s, ctr1(pg)=%d",m_Line1,m_Line1a,ctr1);
//				CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);

				if(cmdList.Find(CSimPty::IP_CMD_LINEDELIM)>=0){//got line delim
					for(int page=1;page<=ctr1;page++){
						ctr2=0;
						if(page==1) strInput2=_strdup(LPCTSTR(m_Line1)); //Converting from CString to char*
						else if(page==2) strInput2=_strdup(LPCTSTR(m_Line1a)); //Converting from CString to char*
						else if(page==3) strInput2=_strdup(LPCTSTR(m_Line1b)); //Converting from CString to char*
						else if(page==4) strInput2=_strdup(LPCTSTR(m_Line1c)); //Converting from CString to char*
						else if(page==5) strInput2=_strdup(LPCTSTR(m_Line1d)); //Converting from CString to char*
						else if(page==6) strInput2=_strdup(LPCTSTR(m_Line1e)); //Converting from CString to char*
						else if(page==7) strInput2=_strdup(LPCTSTR(m_Line1f)); //Converting from CString to char*
						else if(page==8) strInput2=_strdup(LPCTSTR(m_Line1g)); //Converting from CString to char*
						else if(page==9) strInput2=_strdup(LPCTSTR(m_Line1h)); //Converting from CString to char*
						else if(page==10) strInput2=_strdup(LPCTSTR(m_Line1i)); //Converting from CString to char*
						
						token2 = strtok(strInput2, lineSeps);
						while( token2 != NULL ) 	// While there are tokens in "string"
						{
							if(page==1){
								if(ctr2==0) m_Line1=token2;
//								msg.Format("page=%d, m_Line1=%s, m_Line2=%s, m_Line3=%s",page,m_Line1,m_Line2,m_Line3);
//								CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
							}
							else if(page==2){
								if(ctr2==0) m_Line1a=token2;
							}
							else if(page==3){
								if(ctr2==0) m_Line1b=token2;
							}
							else if(page==4){
								if(ctr2==0) m_Line1c=token2;
							}
							else if(page==5){
								if(ctr2==0) m_Line1d=token2;
							}
							else if(page==6){
								if(ctr2==0) m_Line1e=token2;
							}
							else if(page==7){
								if(ctr2==0) m_Line1f=token2;
							}
							else if(page==8){
								if(ctr2==0) m_Line1g=token2;
							}
							else if(page==9){
								if(ctr2==0) m_Line1h=token2;
							}
							else if(page==10){
								if(ctr2==0) m_Line1i=token2;
							}
							token2 = strtok(NULL, lineSeps); //next token
							++ctr2;
						}
					}//finish all pages
				}//get Lines
			}//KPEVSL
			else if(eqtType_==CSimPty::IP_CTR_KPETLED){ //1 line, 1 pg
				m_Line1=cmdList;
			}//KPETLED
			else if(eqtType_.Compare(CSimPty::IP_CTR_KPETFS)==0){
				bool isDisplayKey=false; //we want desc, not key
				msg.Format("eqtType_=%s, isDisplayKey=%s",eqtType_,isDisplayKey);
				CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
				//Special for TFS, use DIS
				condition=eqtType_;
				CSimPty::setComboBoxContentWithCondition(CSimPty::KPE_CODEMAP_DIS,pComboIRTypeVisi,isDisplayKey,condition); //use value
				
				//[4] Select the combo box selection. IMPORTANT - combo box no assoc variable
				key.Format("%s|%s",eqtType_,cmdList);
				value=CSimPty::getValueFromBuffer(CSimPty::KPE_CODEMAP_DIS,key);
				selectok=pComboIRTypeVisi->SelectString(0,value);
				if(selectok<0) {//IMPORTANT - unable to find match to the corresp desc, just display the value in the field
					pComboIRTypeVisi->InsertString(0,cmdList);
					pComboIRTypeVisi->SetCurSel(0);
				}
			}//end IP_CTR_KPETFS
			else if(eqtType_.Compare(CSimPty::IP_CTR_KPEBARRIER)==0){
				bool isDisplayKey=false; //we want desc, not key
				msg.Format("eqtType_=%s, isDisplayKey=%s",eqtType_,isDisplayKey);
				CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
				//Special for Barrier, use STA
				condition=eqtType_;
				CSimPty::setComboBoxContentWithCondition(CSimPty::KPE_CODEMAP_STA,pComboIRTypeVisi,isDisplayKey,condition); //use value
				
				//[4] Select the combo box selection. IMPORTANT - combo box no assoc variable
				key.Format("%s|%s",eqtType_,cmdList);
				value=CSimPty::getValueFromBuffer(CSimPty::KPE_CODEMAP_STA,key);
				selectok=pComboIRTypeVisi->SelectString(0,value);
				if(selectok<0) {//IMPORTANT - unable to find match to the corresp desc, just display the value in the field
					pComboIRTypeVisi->InsertString(0,cmdList);
					pComboIRTypeVisi->SetCurSel(0);
				}
			}//end IP_CTR_KPEBARRIER
			else if(eqtType_.Compare(CSimPty::IP_CTR_KPELUS)==0){
				bool isDisplayKey=false; //we want desc, not key
				msg.Format("eqtType_=%s, isDisplayKey=%s",eqtType_,isDisplayKey);
				CLogger::writeLog(CLogger::DBG,"CAddActionValue","setCmdListEditBox",msg);
				//Special for KPELUS, use DIS
				condition=eqtType_;
				CSimPty::setComboBoxContentWithCondition(CSimPty::KPE_CODEMAP_DIS,pComboIRTypeVisi,isDisplayKey,condition); //use value
				
				//[4] Select the combo box selection. IMPORTANT - combo box no assoc variable
				key.Format("%s|%s",eqtType_,cmdList);
				value=CSimPty::getValueFromBuffer(CSimPty::KPE_CODEMAP_DIS,key);
				selectok=pComboIRTypeVisi->SelectString(0,value);
				if(selectok<0) {//IMPORTANT - unable to find match to the corresp desc, just display the value in the field
					pComboIRTypeVisi->InsertString(0,cmdList);
					pComboIRTypeVisi->SetCurSel(0);
				}
			}//end IP_CTR_KPELUS

		}//Not blank cmd list
		//if blank all fields will be blank

		//[B] Graphical stuff.  Need to enable and disable some boxes accroding to eqt type
		for(int p=1;p<=10;p++){
			for(int n=1;n<=3;n++){
				if(p<=numPages && n<=numLines){ //Applicable
					msg="";
					isEnable=TRUE;
				}
				else{//NA fields
					msg=" (NA)";
					isEnable=FALSE;
				}

				if(p==1 && n==1) {
					m_LblLine1="L1"+msg;
					pEditLane1->EnableWindow(isEnable);
				}
				else if(p==1 && n==2) {
					m_LblLine2="L2"+msg;
					pEditLane2->EnableWindow(isEnable);
				}
				else if(p==1 && n==3) {
					m_LblLine3="L3"+msg;
					pEditLane3->EnableWindow(isEnable);
				}
				else if(p==2 && n==1) {
					m_LblLine1a="L1a"+msg;
					pEditLane1a->EnableWindow(isEnable);
				}
				else if(p==2 && n==2) {
					m_LblLine2a="L2a"+msg;
					pEditLane2a->EnableWindow(isEnable);
				}
				else if(p==2 && n==3) {
					m_LblLine3a="L3a"+msg;
					pEditLane3a->EnableWindow(isEnable);
				}
				else if(p==3 && n==1) {
					m_LblLine1b="L1b"+msg;
					pEditLane1b->EnableWindow(isEnable);
				}
				else if(p==3 && n==2) {
					m_LblLine2b="L2b"+msg;
					pEditLane2b->EnableWindow(isEnable);
				}
				else if(p==3 && n==3) {
					m_LblLine3b="L3b"+msg;
					pEditLane3b->EnableWindow(isEnable);
				}
				else if(p==4 && n==1) {
					m_LblLine1c="L1c"+msg;
					pEditLane1c->EnableWindow(isEnable);
				}
				else if(p==4 && n==2) {
					m_LblLine2c="L2c"+msg;
					pEditLane2c->EnableWindow(isEnable);
				}
				else if(p==4 && n==3) {
					m_LblLine3c="L3c"+msg;
					pEditLane3c->EnableWindow(isEnable);
				}
				else if(p==5 && n==1) {
					m_LblLine1d="L1d"+msg;
					pEditLane1d->EnableWindow(isEnable);
				}
				else if(p==5 && n==2) {
					m_LblLine2d="L2d"+msg;
					pEditLane2d->EnableWindow(isEnable);
				}
				else if(p==5 && n==3) {
					m_LblLine3d="L3d"+msg;
					pEditLane3d->EnableWindow(isEnable);
				}
				else if(p==6 && n==1) {
					m_LblLine1e="L1e"+msg;
					pEditLane1e->EnableWindow(isEnable);
				}
				else if(p==6 && n==2) {
					m_LblLine2e="L2e"+msg;
					pEditLane2e->EnableWindow(isEnable);
				}
				else if(p==6 && n==3) {
					m_LblLine3e="L3e"+msg;
					pEditLane3e->EnableWindow(isEnable);
				}
				else if(p==7 && n==1) {
					m_LblLine1f="L1f"+msg;
					pEditLane1f->EnableWindow(isEnable);
				}
				else if(p==7 && n==2) {
					m_LblLine2f="L2f"+msg;
					pEditLane2f->EnableWindow(isEnable);
				}
				else if(p==7 && n==3) {
					m_LblLine3f="L3f"+msg;
					pEditLane3f->EnableWindow(isEnable);
				}
				else if(p==8 && n==1) {
					m_LblLine1g="L1g"+msg;
					pEditLane1g->EnableWindow(isEnable);
				}
				else if(p==8 && n==2) {
					m_LblLine2g="L2g"+msg;
					pEditLane2g->EnableWindow(isEnable);
				}
				else if(p==8 && n==3) {
					m_LblLine3g="L3g"+msg;
					pEditLane3g->EnableWindow(isEnable);
				}
				else if(p==9 && n==1) {
					m_LblLine1h="L1h"+msg;
					pEditLane1h->EnableWindow(isEnable);
				}
				else if(p==9 && n==2) {
					m_LblLine2h="L2h"+msg;
					pEditLane2h->EnableWindow(isEnable);
				}
				else if(p==9 && n==3) {
					m_LblLine3h="L3h"+msg;
					pEditLane3h->EnableWindow(isEnable);
				}
				else if(p==10 & n==1) {
					m_LblLine1i="L1i"+msg;
					pEditLane1i->EnableWindow(isEnable);
				}
				else if(p==10 && n==2) {
					m_LblLine2i="L2i"+msg;
					pEditLane2i->EnableWindow(isEnable);
				}
				else if(p==10 && n==3) {
					m_LblLine3i="L3i"+msg;
					pEditLane3i->EnableWindow(isEnable);
				}
			}//run thru all lines
		}//run thru all pages
		m_LblIRTypeVisi="IR Type";
		pComboIRTypeVisi->EnableWindow(FALSE);

		//Special exceptions to above rule
		if(eqtType_==CSimPty::HDR_IRTYPE || eqtType_==CSimPty::HDR_IRVIS){
			if(eqtType_==CSimPty::HDR_IRTYPE) m_LblIRTypeVisi="IR Type";
			else if(eqtType_==CSimPty::HDR_IRVIS) m_LblIRTypeVisi="IR Visibility";
			pComboIRTypeVisi->EnableWindow(TRUE);
		}
		else if(eqtType_==CSimPty::IP_CTR_LUS ||
			        eqtType_==CSimPty::IP_CTR_KPEVSL){
			m_LblLine1="Pic Code";
		}
		else if(eqtType_==CSimPty::IP_CTR_KPETFS){
			m_LblIRTypeVisi="Signal State";
			pComboIRTypeVisi->EnableWindow(TRUE);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPEBARRIER){
			m_LblIRTypeVisi="Barrier Status";
			pComboIRTypeVisi->EnableWindow(TRUE);
		}
		else if(eqtType_==CSimPty::IP_CTR_KPELUS){
			m_LblIRTypeVisi="Pic Code";
			pComboIRTypeVisi->EnableWindow(TRUE);
		}

		UpdateData(false);	//IMPORTANT - Means transfer data from member to Dialog
	}
	catch(exception &e){
		throw;
	}
}//end setCmdListEditBox


