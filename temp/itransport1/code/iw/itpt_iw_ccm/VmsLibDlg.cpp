// VmsLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "VmsLibDlg.h"
#include "VmsLibCateDlg.h"
#include "MainFrm.h"
#include "VmsUtil.h"
#include "StringUtil.h"
#include "PictoUtil.h"
#include "FunctionControl.h"
#include "IWErrorLog.h"

//#define TIME_OUT_INTERVAL	60000	//*YL*
// modified by Yinghe
#define TIME_OUT_INTERVAL	20000	//*YL*

#define	PIC_IN_LIST_WIDTH_s		30
#define	PIC_IN_LIST_HEIGHT_s	30

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

const short DEFAULT_EWAY_CODE = 255;
static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CVmsLibDlg dialog

CVmsLibDlg::CVmsLibDlg(CWnd* pParent /*=NULL*/)
: CControllableDialog(CVmsLibDlg::IDD, pParent), m_pImageListEa(NULL), m_pImageListEmas(NULL)
{
	//{{AFX_DATA_INIT(CVmsLibDlg)
	m_SearchString = _T("");
	m_sCurrentSelTemplate = _T("");
	m_sCurrentSelVMS =_T("");
	m_sCurrentSelSystem = _T("EMAS");
	m_sCurrentSelLocation = _T("");
	m_bShowAll = FALSE;
	//}}AFX_DATA_INIT

	bFromEqtCtrl = FALSE;

	ST_VMS_LIB vmsLibItem;
	vmsLibItem.sSystem=_T("None");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("Blank");
	vmsLibItem.iControlDlgID=IDD_DLG_BLANK;
	vmsLibItem.pWnd=&m_BlankDlg;
	stVmsLib.push_back(vmsLibItem);

// 	vmsLibItem.sSystem=_T("EMAS");
// 	vmsLibItem.sLocation=_T("");
// 	vmsLibItem.sName=_T("TID");
// 	vmsLibItem.iControlDlgID=IDD_DLG_TID_LIB;
// 	vmsLibItem.pWnd=&m_TIDLibDlg;
// 	stVmsLib.push_back(vmsLibItem);
// 
// 	vmsLibItem.sSystem=_T("EMAS");
// 	vmsLibItem.sLocation=_T("");
// 	vmsLibItem.sName=_T("TMD");
// 	vmsLibItem.iControlDlgID=IDD_DLG_TMD_LIB;
// 	vmsLibItem.pWnd=&m_TMDLibDlg;
// 	stVmsLib.push_back(vmsLibItem);
// 
// 	vmsLibItem.sSystem=_T("EMAS");
// 	vmsLibItem.sLocation=_T("");
// 	vmsLibItem.sName=_T("TED");
// 	vmsLibItem.iControlDlgID=IDD_DLG_TED_LIB;
// 	vmsLibItem.pWnd=&m_TEDLibDlg;
// 	stVmsLib.push_back(vmsLibItem);
// 
// 	vmsLibItem.sSystem=_T("EMAS");
// 	vmsLibItem.sLocation=_T("");
// 	vmsLibItem.sName=_T("TTD");
// 	vmsLibItem.iControlDlgID=IDD_DLG_TTD_LIB;
// 	vmsLibItem.pWnd=&m_TTDLibDlg;
// 	stVmsLib.push_back(vmsLibItem);

	vmsLibItem.sSystem=_T("EMAS");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("ST_AVMS");           //WangDa added for WVT version
	vmsLibItem.iControlDlgID=IDD_DLG_ST_SVMS_LIB;
	vmsLibItem.pWnd=&m_STSVMSLibDlg;
	stVmsLib.push_back(vmsLibItem);

	vmsLibItem.sSystem=_T("EMAS");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("ST_TMD");           //WangDa added for WVT version
	vmsLibItem.iControlDlgID=IDD_DLG_ST_BVMS_LIB;
	vmsLibItem.pWnd=&m_STBVMSLibDlg;
	stVmsLib.push_back(vmsLibItem);
  
	vmsLibItem.sSystem = _T("EMAS");         //WangDa added for WVT version
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName = _T("ST_EVMS");
	vmsLibItem.iControlDlgID = IDD_DLG_ST_EVMS_LIB;
	vmsLibItem.pWnd = &m_STEVMSLibDlg;
	stVmsLib.push_back(vmsLibItem);

	vmsLibItem.sSystem=_T("EMAS");
	vmsLibItem.sLocation=_T("SGT");
	vmsLibItem.sName=_T("ST_AVMS");           //Zhenbiao added for SGT version
	vmsLibItem.iControlDlgID=IDD_DLG_ST_COLOR_AVMS_LIB;
	vmsLibItem.pWnd=&m_SGTAVMSLibDlg;
	stVmsLib.push_back(vmsLibItem);
	//aListTempSupport.Add(vmsLibItem);

	vmsLibItem.sSystem=_T("EMAS");
	vmsLibItem.sLocation=_T("SGT");
	vmsLibItem.sName=_T("ST_EVMS");           //Zhenbiao added for SGT version
	vmsLibItem.iControlDlgID=IDD_DLG_ST_COLOR_EVMS_LIB;
	vmsLibItem.pWnd=&m_SGTEVMSLibDlg;
	stVmsLib.push_back(vmsLibItem);
	//aListTempSupport.Add(vmsLibItem);

/*	vmsLibItem.sSystem = _T("EMAS");         //WangDa TSD removed for WVT version
	vmsLibItem.sName = _T("ST_TSD");
	vmsLibItem.iControlDlgID = IDD_DLG_TSD_LIB;
	vmsLibItem.pWnd = &m_TSDLibDlg;
	stVmsLib.push_back(vmsLibItem);
*/

	vmsLibItem.sSystem=_T("EMAS");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("TIP");
	vmsLibItem.iControlDlgID=IDD_DLG_TIP_LIB;
	vmsLibItem.pWnd=&m_TIPLibDlg;
	stVmsLib.push_back(vmsLibItem);
	aListTempSupport.Add(vmsLibItem);

	vmsLibItem.sSystem=_T("EMAS");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("TEP");
	vmsLibItem.iControlDlgID=IDD_DLG_TEP_LIB;
	vmsLibItem.pWnd=&m_TEPLibDlg;
	stVmsLib.push_back(vmsLibItem);
	aListTempSupport.Add(vmsLibItem);

	vmsLibItem.sSystem=_T("EMAS");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("TTP");
	vmsLibItem.iControlDlgID=IDD_DLG_TTP_LIB;
	vmsLibItem.pWnd=&m_TTPLibDlg;
	stVmsLib.push_back(vmsLibItem);
	aListTempSupport.Add(vmsLibItem);

	vmsLibItem.sSystem=_T("EMAS Arterial");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("RVMS");
	vmsLibItem.iControlDlgID=IDD_DLG_RVMS_LIB;
	vmsLibItem.pWnd=&m_RVMSLibDlg;
	stVmsLib.push_back(vmsLibItem);
	aListTempSupport.Add(vmsLibItem);

	vmsLibItem.sSystem=_T("EMAS Arterial");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("CVMS");
	vmsLibItem.iControlDlgID=IDD_DLG_CVMS_LIB;
	vmsLibItem.pWnd=&m_CVMSLibDlg;
	stVmsLib.push_back(vmsLibItem);
	aListTempSupport.Add(vmsLibItem);

	vmsLibItem.sSystem=_T("PGS");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("VMS1");
	vmsLibItem.iControlDlgID=IDD_DLG_VMS1_LIB;
	vmsLibItem.pWnd=&m_VMS1LibDlg;
	stVmsLib.push_back(vmsLibItem);

	vmsLibItem.sSystem=_T("PGS");
	vmsLibItem.sLocation=_T("");
	vmsLibItem.sName=_T("VMS2");
	vmsLibItem.iControlDlgID=IDD_DLG_VMS2_LIB;
	vmsLibItem.pWnd=&m_VMS2LibDlg;
	stVmsLib.push_back(vmsLibItem);
/*
	CFunctionControl functionControl;
	if (functionControl.IsFunctionValid("DEV_DEBUG"))
	{
		vmsLibItem.sSystem=_T("EMAS");
		vmsLibItem.sName=_T("EVMS");
		vmsLibItem.iControlDlgID=IDD_DLG_EVMS_LIB;
		vmsLibItem.pWnd=&m_STEVMSLibDlg;
		stVmsLib.push_back(vmsLibItem);
	}
	*/
	iTotalVmsLib = stVmsLib.size();

	iInitEquipType = -1;
	lCurrentSelExpressway = DEFAULT_EWAY_CODE; //xALLx		not select yet
	lCurrentSelCategory = -1;	//xALLx		not select yet
	m_sCurrentSelVMS = "";

	m_sRecords = "0";
	m_currentMessage = _T("");
}

CControllableDialog* CVmsLibDlg::GetLibDlg(CString eqtLocation, CString eqtType)
{
	CIWErrorLog log;
	for (int i = 1; i < stVmsLib.size(); ++i)
	{
		if (eqtType.CompareNoCase(stVmsLib[i].sName)==0)
		{
			if (eqtLocation.CompareNoCase(_T("SGT"))==0)
			{
				if (eqtLocation.CompareNoCase(stVmsLib[i].sLocation)==0)
				{
					log.TraceFormat("CVmsLibDlg::GetLibDlg","SGT---%s|%s|%s", stVmsLib[i].sSystem, stVmsLib[i].sLocation, stVmsLib[i].sName);
					return stVmsLib[i].pWnd;
				}
			}
			else
			{
				log.TraceFormat("CVmsLibDlg::GetLibDlg","Non SGT---%s|%s|%s", stVmsLib[i].sSystem, stVmsLib[i].sLocation, stVmsLib[i].sName);
				return stVmsLib[i].pWnd;
			}
		}
			
	}
	return NULL;
}

CVmsLibDlg::~CVmsLibDlg()
{
	delete m_pImageListEa;
}

void CVmsLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVmsLibDlg)
	DDX_Control(pDX, IDC_UPDATED_CATE, m_updatedCategory);
	DDX_Control(pDX, IDC_SYSTEM_TYPE, m_system_type);
	DDX_Control(pDX, IDC_TEMPLATE_LBL, m_templateLbl);
	DDX_Control(pDX, IDC_TEMPLATE_TYPE, m_template_type);
	DDX_Control(pDX, IDC_CHECK_ALL, m_ShowAll);
	DDX_Control(pDX, IDC_LIST, m_VmsList);
	DDX_Control(pDX, IDC_CATEGORY_TYPE, m_category_type);
	DDX_Control(pDX, IDC_EXPRESSWAY_TYPE, m_expressway_type);
	DDX_Control(pDX, IDC_CATE_EDIT, m_CateEdit);
	DDX_Control(pDX, IDC_TAB, m_TabCtl);
	DDX_Control(pDX, IDC_EQUIPMENT, m_Equip);
	DDX_Text(pDX, IDC_SEARCH_STRING, m_SearchString);
	DDV_MaxChars(pDX, m_SearchString, 24);
	DDX_Text(pDX, IDC_COUNT, m_sRecords);
	DDX_Check(pDX, IDC_CHECK_ALL, m_bShowAll);
	DDX_Control(pDX, IDC_PROGRESS, m_progress);
	//}}AFX_DATA_MAP
}

void CVmsLibDlg::InitResponseDialog(CControllableDialog *pDlg)
{
	m_BlankDlg.InitResponseDialog(pDlg);
	m_TIDLibDlg.InitResponseDialog(pDlg);
	m_TMDLibDlg.InitResponseDialog(pDlg);
	m_TEDLibDlg.InitResponseDialog(pDlg);
	m_TTDLibDlg.InitResponseDialog(pDlg);
//	m_TSDLibDlg.InitResponseDialog(pDlg);		//WangDa TSD removed for WVT version
	m_RVMSLibDlg.InitResponseDialog(pDlg);
	m_CVMSLibDlg.InitResponseDialog(pDlg);
	m_STEVMSLibDlg.InitResponseDialog(pDlg);     //WangDa added for WVT version
	m_TIPLibDlg.InitResponseDialog(pDlg);
	m_TEPLibDlg.InitResponseDialog(pDlg);
	m_TTPLibDlg.InitResponseDialog(pDlg);
	m_STBVMSLibDlg.InitResponseDialog(pDlg);
	m_STSVMSLibDlg.InitResponseDialog(pDlg);
	m_SGTAVMSLibDlg.InitResponseDialog(pDlg);
	m_SGTEVMSLibDlg.InitResponseDialog(pDlg);
}

BEGIN_MESSAGE_MAP(CVmsLibDlg, CDialog)
	//{{AFX_MSG_MAP(CVmsLibDlg)
	ON_CBN_SELCHANGE(IDC_EQUIPMENT, OnSelchangeEquipment)
	ON_BN_CLICKED(IDC_CATE_EDIT, OnCateEdit)
	ON_NOTIFY(NM_CLICK, IDC_LIST, OnClickList)
	ON_NOTIFY(NM_RCLICK, IDC_LIST, OnRClickList)
	ON_CBN_SELCHANGE(IDC_EXPRESSWAY_TYPE, OnSelchangeExpresswayType)
	ON_CBN_SELCHANGE(IDC_CATEGORY_TYPE, OnSelchangeCategoryType)
	ON_WM_CLOSE()
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_LIST, OnItemchangedList)
	ON_NOTIFY(LVN_KEYDOWN, IDC_LIST, OnKeydownList)
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	ON_WM_TIMER()
	ON_BN_CLICKED(IDC_SEARCH, OnSearch)
	ON_BN_CLICKED(IDC_CHECK_ALL, OnCheckAll)
	ON_CBN_SELCHANGE(IDC_TEMPLATE_TYPE, OnSelchangeTemplateType)
	ON_CBN_SELCHANGE(IDC_SYSTEM_TYPE, OnSelchangeSystemType)
	ON_BN_CLICKED(IDC_UPDATED_CATE, OnUpdatedCate)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CVmsLibDlg message handlers

BOOL CVmsLibDlg::OnInitDialog()
{
	Log.Trace("CVmsLibDlg::OnInitDialog","start");
	//try {
		CControllableDialog::OnInitDialog();		//*YL*

		//Init position
		RECT rc;
		GetWindowRect(&rc);
		SetWindowPos(NULL, (FRAME_DEFAULT_X-rc.right+rc.left)/2,
				(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2, rc.right-rc.left,
				rc.bottom-rc.top, SWP_SHOWWINDOW);

		aVmsLibUpdatedRecord.RemoveAll();	//clear updating record
		InitImgLists();
		InitList();
		InitTab();
		InitData();

		m_CateEdit.EnableWindow(m_FunctionControl.IsFunctionValid("UPDATE_VMS_LIB_CATE"));

		switch(pApp->nCurrentWorkMode)
		{
			case PLATFORM_MODE:
				m_ShowAll.ShowWindow(SW_SHOW);
				break;
			case FALLBACK_MODE:
				m_ShowAll.ShowWindow(SW_HIDE);
				break;
		}

		if(iInitEquipType != -1)
		{
			m_system_type.EnableWindow(FALSE);
			m_CateEdit.ShowWindow(SW_HIDE);
			m_ShowAll.ShowWindow(SW_HIDE);
			SetWindowText("VMS library selection");
		}

		GetDlgItem(IDOK)->EnableWindow(FALSE);

		bKeyMove = FALSE;

		if (m_FunctionControl.IsFunctionValid("DEV_DEBUG"))
			m_updatedCategory.ShowWindow(TRUE);
		else
			m_updatedCategory.ShowWindow(FALSE);


		return TRUE;  // return TRUE unless you set the focus to a control
		// EXCEPTION: OCX Property Pages should return FALSE
	//}
	//catch (...) {
		//Log.InsertExceptionError("CVmsLibDlg::OnInitDialog()", "Unknown Exception");
		//return FALSE;
	//}
}

/**
 * @brief GUI handler, called when the equipment combo box changes
 *
 * @post Switch to appropriate sub-dialog via m_TabCtl
 * @post m_sCurrentSelVMS stores the name of newly selected equipment
 * @post category combo box is updated
 * @post m_VmsList is refreshed
 */
void CVmsLibDlg::OnSelchangeEquipment()
{
	m_sCurrentSelVMS = GetSelectedName(m_Equip);
	if(!m_sCurrentSelVMS.IsEmpty()) //An equipment is selected
	{
		//Switch to appropriate sub-dialog
		if (m_sCurrentSelLocation.CompareNoCase("SGT")==0)
		{
			m_TabCtl.SelectTabByName(m_sCurrentSelLocation + m_sCurrentSelVMS);
		}
		else
		{
			m_TabCtl.SelectTabByName("" + m_sCurrentSelVMS);
		}
		
		LoadCateList(m_sCurrentSelVMS, m_bShowAll, &aTabelCATG_CODE_LAB);
		lCurrentSelCategory = GetSelectedCategory();
		
		LoadTemplateList(m_sCurrentSelVMS, validTemplateIdList);
		m_sCurrentSelTemplate = GetSelectedName(m_template_type);

		SetEnableTemplateCombo();
		RefreshList();
	}
	else
	{
		m_TabCtl.SelectTab(0);
	}
}

void CVmsLibDlg::LoadSystemList()
{
	m_system_type.ResetContent();
	m_system_type.AddString("EMAS");
	m_system_type.AddString("EMAS Arterial");
	m_system_type.AddString("PGS");
	m_system_type.SetCurSel(0);
}

void CVmsLibDlg::InitImgLists()
{
	GetPictgmImgList_STSVMS(&m_ImageList_STSVMS, PIC_IN_LIST_WIDTH_SVMS, PIC_IN_LIST_HEIGHT_SVMS);
	GetPictgmImgList_STSVMS(&m_ImageList_s_STSVMS, PIC_IN_LIST_WIDTH_s, PIC_IN_LIST_HEIGHT_s);

	GetPictgmImgList_STBVMS(&m_ImageList_STBVMS, PIC_IN_LIST_WIDTH_BVMS,PIC_IN_LIST_HEIGHT_BVMS);
	GetPictgmImgList_STBVMS(&m_ImageList_s_STBVMS, PIC_IN_LIST_WIDTH_s,PIC_IN_LIST_HEIGHT_s);
	
	GetPictgmImgList_STEVMS(&m_ImageList_STEVMS, PIC_IN_LIST_HEIGHT_BVMS,PIC_IN_LIST_HEIGHT_BVMS);      //WangDa added for WVT version
	GetPictgmImgList_STEVMS(&m_ImageList_s_STEVMS,PIC_IN_LIST_WIDTH_s,PIC_IN_LIST_HEIGHT_s);
	/*FB crashes below*/
	GetPictgmImgList(&m_ImageList, PIC_IN_LIST_WIDTH, PIC_IN_LIST_HEIGHT);
	GetPictgmImgList(&m_ImageList_s, PIC_IN_LIST_WIDTH_s, PIC_IN_LIST_HEIGHT_s);

	m_VmsList.SetExtendedStyle(m_VmsList.GetExtendedStyle() |
			LVS_EX_FULLROWSELECT | LVS_EX_GRIDLINES | LVS_EX_SUBITEMIMAGES);
	m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
}

void CVmsLibDlg::InitList()
{
	CReportCtrl *pList = &m_VmsList;

	pList->SetGridLines(TRUE);
	pList->InsertColumn(1, "Item0", LVCFMT_CENTER, 10);
	pList->InsertColumn(2, "No.", LVCFMT_CENTER, 50);
	pList->InsertColumn(3, ":", LVCFMT_CENTER, 30);
	pList->InsertColumn(4, "Message", LVCFMT_CENTER, 495);
	pList->HideHeaderColumn("Item0", TRUE);
}

void CVmsLibDlg::InitTab()
{
	CPoint point;
	RECT rc, rc2;

	m_TabCtl.GetWindowRect(&rc);
	this->GetWindowRect(&rc2);
	point.x = rc.left - rc2.left;
	point.y = rc.top - rc2.top;
	m_TabCtl.SetTopLeftCorner(point);

	if(iInitEquipType != -1) //VMS library selection
	{
		stVmsLib[iInitEquipType].pWnd->Create(stVmsLib[iInitEquipType].iControlDlgID, this);
		//stVmsLib[iInitEquipType].pWnd->DoAction("Shrink", "");
		m_TabCtl.AddTab (stVmsLib[iInitEquipType].pWnd, stVmsLib[iInitEquipType].sLocation + stVmsLib[iInitEquipType].sName, 0);
	}
	else //VMS library configuration
	{
		for (int i=0; i<iTotalVmsLib; i++)
		{
			stVmsLib[i].pWnd->Create(stVmsLib[i].iControlDlgID, this);
			m_TabCtl.AddTab (stVmsLib[i].pWnd, stVmsLib[i].sLocation + stVmsLib[i].sName, i);
		}
	}
	m_TabCtl.SelectTab(0);
}

void CVmsLibDlg::OnCateEdit()
{
	CVmsLibCateDlg vmsLibCateDlg;
	vmsLibCateDlg.iCateID = GetSelectedCategory();

	int iRet = vmsLibCateDlg.DoModal();

	if (iRet == 1000) {
		// added a new category
	}

	if (iRet == 2000) {
		// modified a category
	}

	if (iRet >= 3000) {
		// removed a category, ID = iRet - 3000

		// refresh local data
		int i, iSize;
		long iRemovedCateID = iRet - 3000;
		//update aListTID
		iSize = aListTID.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListTID[i].lCategoryLabel == iRemovedCateID) aListTID.RemoveAt(i);
		}
		//update aListTMD
		iSize = aListTMD.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListTMD[i].lCategoryLabel == iRemovedCateID) aListTMD.RemoveAt(i);
		}
		//update aListTED
		iSize = aListTED.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListTED[i].lCategoryLabel == iRemovedCateID) aListTED.RemoveAt(i);
		}
		//update aListTTD
		iSize = aListTTD.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListTTD[i].lCategoryLabel == iRemovedCateID) aListTTD.RemoveAt(i);
		}

		iSize = aListSVMS.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListSVMS[i].lCategoryLabel == iRemovedCateID) aListSVMS.RemoveAt(i);
		}

		iSize = aListBVMS.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListBVMS[i].lCategoryLabel == iRemovedCateID) aListBVMS.RemoveAt(i);
		}

		//update aListRVMS
		iSize = aListRVMS.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListRVMS[i].lCategoryLabel == iRemovedCateID) aListRVMS.RemoveAt(i);
		}

		//update aListCVMS
		iSize = aListRVMS.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListCVMS[i].lCategoryLabel == iRemovedCateID) aListCVMS.RemoveAt(i);
		}

		//update aListVMS1
		iSize = aListVMS1.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListVMS1[i].lCategoryLabel == iRemovedCateID) aListVMS1.RemoveAt(i);
		}

		//update aListVMS2
		iSize = aListVMS2.GetSize();
		for (i = iSize - 1; i >=0; i--) {
			if (aListVMS2[i].lCategoryLabel == iRemovedCateID) aListVMS2.RemoveAt(i);
		}
		//update aListEVMS
		iSize = aListEVMS.GetSize();          //WangDa added for WVT version
		for (i = iSize -1; i >= 0; i--) {
			if(aListEVMS[i].lCategoryLabel == iRemovedCateID) aListEVMS.RemoveAt(i);
		}
		//update aListTSD
//		iSize = aListTSD.GetSize();           //WangDa TSD removed for WVT version
//		for (i = iSize - 1; i >= 0; i--){
//			if(aListTSD[i].lCategoryLabel == iRemovedCateID) aListTSD.RemoveAt(i);
//		}
		//update aVmsLibUpdatedRecord
		iSize = aVmsLibUpdatedRecord.GetSize();
		GetDlgItem(IDOK)->EnableWindow(FALSE);
		for (i = iSize - 1; i >=0; i--) {
			if (aVmsLibUpdatedRecord[i].lCategory == iRemovedCateID) {
				aVmsLibUpdatedRecord.RemoveAt(i);
			}
			else {
				if (aVmsLibUpdatedRecord[i].bModified == TRUE) GetDlgItem(IDOK)->EnableWindow(TRUE);
			}
		}
	}

	//refresh category list
	OnSelchangeEquipment();

	//refresh display
	RefreshList();
}

void CVmsLibDlg::OnCancel()
{
	int i, iSize = aVmsLibUpdatedRecord.GetSize();
	int iAnswer = IDNO;

	for (i = iSize - 1; i >= 0; i--) {
		if (aVmsLibUpdatedRecord[i].bModified == TRUE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "Data has been changed, do you want to save them before closing the window ?";
			ErrorDlg.nType = 2;
			iAnswer = ErrorDlg.DoModal();
			break;
		}
	}

	if (iAnswer == IDYES)
		OnOK();
	else
		CDialog::OnCancel();
}

void CVmsLibDlg::DoAction(CString sType, CString sCommand, CString sLocation)
{
	Log.TraceFormat("CVmsLibDlg::DoAction", "start. Type - [%s], Command - [%s], Location - [%s]", sType, sCommand, sLocation);
	if ((sType.Compare("Init") == 0) && (sLocation.CompareNoCase("")==0)) {
		for (int i=1; i<iTotalVmsLib; i++) {
			if(stVmsLib[i].sName.Compare(sCommand) == 0) {
				bFromEqtCtrl = TRUE;
				iInitEquipType = i;
				m_sCurrentSelVMS = sCommand; //VMS type
				m_sCurrentSelSystem = stVmsLib[i].sSystem;
				//AfxMessageBox("System = " + m_sCurrentSelSystem);
				return;
			}
		}
	}

	if ((sType.Compare("Init") == 0) && (sLocation.CompareNoCase("SGT")==0)) {
		for (int i=1; i<iTotalVmsLib; i++) {
			if((stVmsLib[i].sName.Compare(sCommand) == 0) 
				&& (stVmsLib[i].sLocation.CompareNoCase("SGT")==0)) {
				bFromEqtCtrl = TRUE;
				iInitEquipType = i;
				m_sCurrentSelVMS = sCommand; //VMS type
				m_sCurrentSelSystem = stVmsLib[i].sSystem;
				m_sCurrentSelLocation = stVmsLib[i].sLocation;
				//AfxMessageBox("System = " + m_sCurrentSelSystem);
				return;
			}
		}
	}

	if (sType.Compare("Edit") == 0) {
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		RecordModification();
		RefreshList();

		if (sCommand.GetLength() > 0) {
			int iSelID = atoi(sCommand) - 1;

			CReportCtrl *pList = &m_VmsList;

			pList->SelectItem(iSelID);
			pList->EnsureVisible(iSelID, TRUE);
			pList->SetColumnWidth(1, LVSCW_AUTOSIZE);
			pList->SetColumnWidth(2, LVSCW_AUTOSIZE);
		}
	}

	if (sType.Compare("Lock") == 0) {
		m_Equip.EnableWindow(FALSE);
		m_category_type.EnableWindow(FALSE);
		m_expressway_type.EnableWindow(FALSE);
		m_ShowAll.EnableWindow(FALSE);
		m_CateEdit.EnableWindow(FALSE);
		m_VmsList.EnableWindow(FALSE);
		m_system_type.EnableWindow(FALSE);
		m_template_type.EnableWindow(FALSE);
	}
	
	if (sType.Compare("Unlock") == 0) {
		m_Equip.EnableWindow(TRUE);
		m_category_type.EnableWindow(TRUE);
		m_expressway_type.EnableWindow(TRUE);
		m_ShowAll.EnableWindow(TRUE);
		m_CateEdit.EnableWindow(TRUE);
		m_VmsList.EnableWindow(TRUE);
		m_system_type.EnableWindow(TRUE);
		m_template_type.EnableWindow(TRUE);
		RefreshList();
		if (sCommand.GetLength() > 0) {
			int iSelID = atoi(sCommand) - 1;
			CReportCtrl *pList = &m_VmsList;
			pList->SelectItem(iSelID);
			pList->EnsureVisible(iSelID, TRUE);
		}
	}

	Log.Trace("CVmsLibDlg::DoAction", "end.");
}

void CVmsLibDlg::OnClickList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList = &m_VmsList;

	int ct = pList->GetSelectedCount();
	if (ct > 0) {
		iSelListIdx = pList->GetSelectionMark();
		sSubItemIndex = m_VmsList.GetItemText(iSelListIdx, SUBITEM_INDEX);
		m_currentMessage = m_VmsList.GetItemText(iSelListIdx, SUBITEM_MESSAGE);

		Log.TraceFormat("CVmsLibDlg::OnClickList", "sSubItemIndex-%s", sSubItemIndex);
		Log.TraceFormat("CVmsLibDlg::OnClickList", "m_currentMessage-%s", m_currentMessage);

		if (sSubItemIndex.GetLength() > 0)
			EquipSingleSelection(sSubItemIndex);
	}
	else {
		EquipNoSelection();
	}

	*pResult = 0;
}

void CVmsLibDlg::OnRClickList(NMHDR* pNMHDR, LRESULT* pResult)
{
	if (m_FunctionControl.IsFunctionValid("DEV_DEBUG"))
	{
		CReportCtrl *pList = &m_VmsList;

		int ct = pList->GetSelectedCount();
		if (ct > 0) {
			iSelListIdx = pList->GetSelectionMark();
			sSubItemIndex = m_VmsList.GetItemText(iSelListIdx, SUBITEM_INDEX);
			m_currentMessage = m_VmsList.GetItemText(iSelListIdx, SUBITEM_MESSAGE);
			if (sSubItemIndex.GetLength() > 0);
			ShowDebugMessage(sSubItemIndex);
		}

		*pResult = 0;
	}
}

void CVmsLibDlg::ShowDebugMessage(CString sID)
{
	CString strVMSEq = m_sCurrentSelVMS;
	CString strLocaton = m_sCurrentSelLocation;

	if (bFromEqtCtrl == TRUE) GetDlgItem(IDOK)->EnableWindow(TRUE);

	CControllableDialog* dlg = NULL;
	dlg = GetLibDlg(strLocaton, strVMSEq);
	if (dlg != NULL)
		dlg->DoAction("ShowDebugMessage", sID);
}

void CVmsLibDlg::EquipSingleSelection(CString sID)
{
	CIWErrorLog log;
	CString strVMSEq = m_sCurrentSelVMS;
	CString strLocaton = m_sCurrentSelLocation;
	log.TraceFormat("CVmsLibDlg::EquipSingleSelection","%s|%s", strVMSEq, strLocaton);

	if (bFromEqtCtrl == TRUE) GetDlgItem(IDOK)->EnableWindow(TRUE);

	CControllableDialog* dlg = NULL;
	dlg = GetLibDlg(strLocaton, strVMSEq);
	if (dlg != NULL)
		dlg->DoAction("EquipSingleSelection", sID);
}

void CVmsLibDlg::EquipNoSelection()
{
	CIWErrorLog log;
	CString strVMSEq = m_sCurrentSelVMS;
	CString strLocaton = m_sCurrentSelLocation;
	log.TraceFormat("CVmsLibDlg::EquipNoSelection","%s|%s", strVMSEq, strLocaton);

	if (bFromEqtCtrl == TRUE) GetDlgItem(IDOK)->EnableWindow(FALSE); //*YL*

	CControllableDialog* dlg = NULL;
	dlg = GetLibDlg(strLocaton, strVMSEq);
	if (dlg != NULL) {
		if (iInitEquipType != -1) //Selection
			dlg->DoAction("EquipNoSelection", "selection");
		else
			dlg->DoAction("EquipNoSelection", "configuration");
	}
}

/*************************************************************************
 *
 * OnOK()
 *
 * Parameters:
 *
 * Return Value:
 *
 * Description:
 *  This function Update the VMS Library
 *  yxb modified at 22/07/2005; add exception catching
 *  yxb modified at 01/03/2006  log time out info
 *	
 *  Yang xiaobo modified at 01/04/2006
 *  New GUI message pool function, a progress bar added in GUI dialogs box and new worker thread handling function
 *  To avoid GUI dialog box main thread frozen while the work thread process updating work.
 *  A progress bar will show process status of worker thread updating work.
 ************************************************************************/

void CVmsLibDlg::OnOK()
{
	// write data to OIE
	int i, iSizeRecord = aVmsLibUpdatedRecord.GetSize();
	CString sEWay, sCate, sExceptionMsg, sEquipment, msg;
	
	GetDlgItem(IDOK)->EnableWindow(FALSE);
	GetDlgItem(IDCANCEL)->EnableWindow(FALSE);
	
	msg.Format("start. Updated record count - [%d]", iSizeRecord);
	m_Log.InsertIPLog(_T("CVmsLibDlg::OnOK()"), msg);
	
	SetCapture();
	
	BeginWaitCursor();

	bool result = true;

	if(iInitEquipType != -1) //VMS library selection
	{
		CVMSSaveSelection saveVMSDlg;

		try
		{
			for (i = 0; i < iSizeRecord; i++) {
				if (aVmsLibUpdatedRecord[i].bModified == TRUE) {
					int nResponse = saveVMSDlg.DoModal();
					if (nResponse == IDOK)
					{
						lTmpSelExpressway = aVmsLibUpdatedRecord[i].lExpressway;
						lTmpSelCategory = aVmsLibUpdatedRecord[i].lCategory;
						sEquipment = aVmsLibUpdatedRecord[i].sEquipment;
						CFunctionControl funcCtrl;
						if (funcCtrl.IsFunctionValid("DEV_DEBUG")) {
							CString sCurrentSelCategory;
							int iSize = aTabelCATG_CODE_LAB.GetSize();
							for (int j=1; j<iSize; j++) {
								if (lTmpSelCategory == aTabelCATG_CODE_LAB[j].lCATEGORY_LABEL)
									sCurrentSelCategory = aTabelCATG_CODE_LAB[j].sCATEGORY_NAME;
							}
							
							msg.Format("Equipment = %s;\nLocation code = %d;\nCategory = %s",
								sEquipment, lTmpSelExpressway, sCurrentSelCategory);
							
							AfxMessageBox(msg);
						}

						//boolean isSGTLibrary = sEWay.CompareNoCase("SGT");
						boolean isSGTLibrary = aVmsLibUpdatedRecord[i].lExpressway == 14;
						
						Log.TraceFormat("CVmsLibDlg::OnOK()", "Equipment type code - [%s]", sEquipment);
						if (sEquipment.CompareNoCase("TID") == 0){
							result = TriggerUpdate_TIDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if (sEquipment.CompareNoCase("TMD") == 0){
							result = TriggerUpdate_TMDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if (sEquipment.CompareNoCase("TED") == 0){
							result = TriggerUpdate_TEDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if (sEquipment.CompareNoCase("TTD") == 0){
							result = TriggerUpdate_TTDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if ((sEquipment.CompareNoCase("ST_AVMS") == 0) && !isSGTLibrary){		//WangDa modified for WVT version
							result = TriggerUpdate_STAVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if ((sEquipment.CompareNoCase("ST_AVMS") == 0) && isSGTLibrary){
							result = TriggerUpdate_STColorAVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if (sEquipment.CompareNoCase("ST_TMD") == 0){		//WangDa modified for WVT version
							result = TriggerUpdate_STTMDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if ((sEquipment.CompareNoCase("ST_EVMS") == 0) && !isSGTLibrary){		//WangDa added for WVT version
							result = TriggerUpdate_STEVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if ((sEquipment.CompareNoCase("ST_EVMS") == 0) && isSGTLibrary){
							result = TriggerUpdate_STColorEVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if(sEquipment.CompareNoCase("TIP") == 0){
							result = TriggerUpdate_TIPLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if(sEquipment.CompareNoCase("TEP") == 0){
							result = TriggerUpdate_TEPLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if(sEquipment.CompareNoCase("TTP") == 0){
							result = TriggerUpdate_TTPLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if (sEquipment.CompareNoCase("RVMS") == 0){
							result = TriggerUpdate_RVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if (sEquipment.CompareNoCase("CVMS") == 0){
							result = TriggerUpdate_CVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if (sEquipment.CompareNoCase("VMS1") == 0){
							result = TriggerUpdate_VMS1Library(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else if (sEquipment.CompareNoCase("VMS2") == 0){
							result = TriggerUpdate_VMS2Library(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
						}
						else{
							Log.WarningFormat("CVmsLibDlg::OnOK()", "Unknown equipment type code - [%s]", sEquipment);
						}
					}
				}
			}
		}
		catch(...)
		{
			sExceptionMsg = "VMS messages " + sEquipment + sEWay + sCate + " update failed ! ";
			m_Log.InsertExceptionError(_T("Exception:|CVmsLibDlg::OnOK"), sExceptionMsg );
			return;
		}
		
		if (result == true)
		{
			m_Log.Message("CVmsLibDlg::OnOK", "VMS library update successful.");
		}
		else
		{
			m_Log.InsertExceptionError("Exception:|CVmsLibDlg::OnOK", "VMS library update failed!");
			return;
		}
	}
	else //VMS library configuration
	{
		try
		{
			for (i = 0; i < iSizeRecord; i++) {
				if (aVmsLibUpdatedRecord[i].bModified == TRUE) {
					lTmpSelExpressway = aVmsLibUpdatedRecord[i].lExpressway;
					lTmpSelCategory = aVmsLibUpdatedRecord[i].lCategory;
					sEquipment = aVmsLibUpdatedRecord[i].sEquipment;
					CFunctionControl funcCtrl;
					if (funcCtrl.IsFunctionValid("DEV_DEBUG")) {
						CString sCurrentSelCategory;
						int iSize = aTabelCATG_CODE_LAB.GetSize();
						for (int j=1; j<iSize; j++) {
							if (lTmpSelCategory == aTabelCATG_CODE_LAB[j].lCATEGORY_LABEL)
								sCurrentSelCategory = aTabelCATG_CODE_LAB[j].sCATEGORY_NAME;
						}
						
						msg.Format("Equipment = %s;\nLocation code = %d;\nCategory = %s",
							sEquipment, lTmpSelExpressway, sCurrentSelCategory);
						
						AfxMessageBox(msg);
					}

					//boolean isSGTLibrary = sEWay.CompareNoCase("SGT");
					boolean isSGTLibrary = aVmsLibUpdatedRecord[i].lExpressway == 14;
					
					Log.TraceFormat("CVmsLibDlg::OnOK()", "Equipment type code - [%s]", sEquipment);
					if (sEquipment.CompareNoCase("TID") == 0){
						result = TriggerUpdate_TIDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if (sEquipment.CompareNoCase("TMD") == 0){
						result = TriggerUpdate_TMDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if (sEquipment.CompareNoCase("TED") == 0){
						result = TriggerUpdate_TEDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if (sEquipment.CompareNoCase("TTD") == 0){
						result = TriggerUpdate_TTDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if ((sEquipment.CompareNoCase("ST_AVMS") == 0) && !isSGTLibrary){		//WangDa modified for WVT version
						result = TriggerUpdate_STAVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if ((sEquipment.CompareNoCase("ST_AVMS") == 0) && isSGTLibrary){
						result = TriggerUpdate_STColorAVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if (sEquipment.CompareNoCase("ST_TMD") == 0){		//WangDa modified for WVT version
						result = TriggerUpdate_STTMDLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if ((sEquipment.CompareNoCase("ST_EVMS") == 0) && !isSGTLibrary){		//WangDa added for WVT version
						result = TriggerUpdate_STEVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if ((sEquipment.CompareNoCase("ST_EVMS") == 0) && isSGTLibrary){
						result = TriggerUpdate_STColorEVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if(sEquipment.CompareNoCase("TIP") == 0){
						result = TriggerUpdate_TIPLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if(sEquipment.CompareNoCase("TEP") == 0){
						result = TriggerUpdate_TEPLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if(sEquipment.CompareNoCase("TTP") == 0){
						result = TriggerUpdate_TTPLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if (sEquipment.CompareNoCase("RVMS") == 0){
						result = TriggerUpdate_RVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if (sEquipment.CompareNoCase("CVMS") == 0){
						result = TriggerUpdate_CVMSLibrary(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if (sEquipment.CompareNoCase("VMS1") == 0){
						result = TriggerUpdate_VMS1Library(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else if (sEquipment.CompareNoCase("VMS2") == 0){
						result = TriggerUpdate_VMS2Library(aVmsLibUpdatedRecord[i], sEWay, sCate) && result;
					}
					else{
						Log.WarningFormat("CVmsLibDlg::OnOK()", "Unknown equipment type code - [%s]", sEquipment);
					}
				}
			}
		}
		catch(...)
		{
			sExceptionMsg = "VMS messages " + sEquipment + sEWay + sCate + " update failed ! ";
			m_Log.InsertExceptionError(_T("Exception:|CVmsLibDlg::OnOK"), sExceptionMsg );
			return;
		}
		
		if (result == true)
		{
			m_Log.Message("CVmsLibDlg::OnOK", "VMS library update successful.");
		}
		else
		{
			m_Log.InsertExceptionError("Exception:|CVmsLibDlg::OnOK", "VMS library update failed!");
			return;
		}
	}

	aVmsLibUpdatedRecord.RemoveAll();
	GetDlgItem(IDOK)->EnableWindow(TRUE);
	GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
	
	ReleaseCapture();
	EndWaitCursor();
	//AfxGetApp()->DoWaitCursor(-1);
	
	CDialog::OnOK();
	m_Log.InsertIPLog("CVmsLibDlg::OnOK", "end.");
}

bool CVmsLibDlg::TriggerUpdate_TIDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListTIDs.RemoveAll();
	iSizeList = aListTID.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListTID[j].lExpwayCode)
			&& (item.lCategory == aListTID[j].lCategoryLabel)) {
			aListTIDs.Add(aListTID[j]);
			//aListTID.RemoveAt(j);
		}
	}
	
	tTid = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "TID update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TIDLibrary"), _T("VMS messages under <TID> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_TIDLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	tTid = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TIDLibrary"), _T("VMS messages under <TID> <" + sEWay + "> <" + sCate + "> update failed !"));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <TID> <" + sEWay
			+ "> <" + sCate + "> update failed ! iThreadRetVal =  " + StringUtil::toString(iThreadRetVal);
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TIDLibrary"), _T("VMS messages under <TID> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_TMDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save	
	aListTMDs.RemoveAll();
	iSizeList = aListTMD.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListTMD[j].lExpwayCode)
			&& (item.lCategory == aListTMD[j].lCategoryLabel)) {
			aListTMDs.Add(aListTMD[j]);
			//aListTMD.RemoveAt(j);
		}
	}
	//save
	
	tTmd = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "TMD update process in progress...please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TMDLibrary"), _T("VMS messages under <TMD> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_TMDLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	tTmd = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TMDLibrary"), _T("VMS messages under <TMD> <" + sEWay + "> <" + sCate + "> update time out ! "));
		
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <TMD> <" + sEWay + "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TMDLibrary"), _T("VMS messages under <TMD> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_TEDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListTEDs.RemoveAll();
	iSizeList = aListTED.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListTED[j].lExpwayCode)
			&& (item.lCategory == aListTED[j].lCategoryLabel)) {
			aListTEDs.Add(aListTED[j]);
			//aListTED.RemoveAt(j);
		}
	}
	//save
	
	tTed = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "TED update process in progress...please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TEDLibrary"), _T("VMS messages under <TED> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_TEDLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	tTed = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TEDLibrary"), _T("VMS messages under <TED> <" + sEWay + "> <" + sCate + "> update time out ! "));
		
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <TED> <" + sEWay + "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TEDLibrary"), _T("VMS messages under <TED> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_TTDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save	
	aListTTDs.RemoveAll();
	iSizeList = aListTTD.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListTTD[j].lExpwayCode)
			&& (item.lCategory == aListTTD[j].lCategoryLabel)) {
			aListTTDs.Add(aListTTD[j]);
			//aListTTD.RemoveAt(j);
		}
	}
	//save
	
	// CWinThread *t;
	tTtd = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "TTD update process in progress...please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TTDLibrary"), _T("VMS messages under <TTD> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_TTDLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	tTtd = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TTDLibrary"), _T("VMS messages under <TTD> <" + sEWay + "> <" + sCate + "> update time out ! "));
		
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <TTD> <" + sEWay + "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TTDLibrary"), _T("VMS messages under <TTD> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_STColorAVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;
	
	//prepare data to save
	aListSGTAVMSs.RemoveAll();
	iSizeList = aListSGTAVMS.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListSGTAVMS[j].lExpwayCode)
			&& (item.lCategory == aListSGTAVMS[j].lCategoryLabel)) {
			aListSGTAVMSs.Add(aListSGTAVMS[j]);
		}
	}
	
	tSvms = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);

	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "ST_AVMS update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STColorAVMSLibrary"), _T("VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_SVMSColorLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	//////////////////////////////////////////////////////////////
	
	tSvms = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STColorAVMSLibrary"), _T("VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> update failed !"));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STColorAVMSLibrary"), _T("VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_STAVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListSVMSs.RemoveAll();
	iSizeList = aListSVMS.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListSVMS[j].lExpwayCode)
			&& (item.lCategory == aListSVMS[j].lCategoryLabel)) {
			aListSVMSs.Add(aListSVMS[j]);
		}
	}
	
	tSvms = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "ST_AVMS update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STAVMSLibrary"), _T("VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_SVMSLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	//////////////////////////////////////////////////////////////
	
	tSvms = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STAVMSLibrary"), _T("VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> update failed !"));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STAVMSLibrary"), _T("VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_STTMDLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListBVMSs.RemoveAll();
	iSizeList = aListBVMS.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListBVMS[j].lExpwayCode)
			&& (item.lCategory == aListBVMS[j].lCategoryLabel)) {
			aListBVMSs.Add(aListBVMS[j]);
		}
	}
	
	tBvms = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "ST_TMD update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STTMDLibrary"), _T("VMS messages under <ST_TMD> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_BVMSLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	/////////////////////////////////////
	/////////////////////////
	
	tBvms = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STTMDLibrary"), _T("VMS messages under <ST_TMD> <" + sEWay + "> <" + sCate + "> update failed !"));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <ST_TMD> <" + sEWay + "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STTMDLibrary"), _T("VMS messages under <ST_TMD> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_STEVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListEVMSs.RemoveAll();
	iSizeList = aListEVMS.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListEVMS[j].lExpwayCode)
			&& (item.lCategory == aListEVMS[j].lCategoryLabel)) {
			aListEVMSs.Add(aListEVMS[j]);
		}
	}
	
	tEvms = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "EVMS update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STEVMSLibrary"), _T("VMS messages under <ST_EVMS> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_EVMSLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	//////////////////////////////////////////////////////////////
	
	tEvms = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STEVMSLibrary"), _T("VMS messages under <ST_EVMS> <" + sEWay + "> <" + sCate + "> update failed !"));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <ST_EVMS> <" + sEWay + "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STEVMSLibrary"), _T("VMS messages under <ST_EVMS> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_STColorEVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;
	
	//prepare data to save
	aListSGTEVMSs.RemoveAll();
	iSizeList = aListSGTEVMS.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListSGTEVMS[j].lExpwayCode)
			&& (item.lCategory == aListSGTEVMS[j].lCategoryLabel)) {
			aListSGTEVMSs.Add(aListSGTEVMS[j]);
		}
	}
	
	tEvms = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "EVMS update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STColorEVMSLibrary"), _T("VMS messages under <ST_EVMS> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread = AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_EVMSColorLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	//////////////////////////////////////////////////////////////
	
	tEvms = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STColorEVMSLibrary"), _T("VMS messages under <ST_EVMS> <" + sEWay + "> <" + sCate + "> update failed !"));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <ST_EVMS> <" + sEWay + "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_STColorEVMSLibrary"), _T("VMS messages under <ST_EVMS> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}


bool CVmsLibDlg::TriggerUpdate_TIPLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;
	
	//prepare data to save
	aListTIPs.RemoveAll();
	iSizeList = aListTIP.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListTIP[j].lEacCode)
			&& (item.lCategory == aListTIP[j].lCategoryLabel)) {
			aListTIPs.Add(aListTIP[j]);
		}
	}
	
	tTip = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	Log.TraceFormat("CVmsLibDlg::TriggerUpdate_TIPLibrary", "ExpressWay index - [%d], Category index - [%d]", item.lExpressway, item.lCategory);
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "TIP update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TIPLibrary"), _T("VMS messages under <TIP> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread =
		AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_TIPLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	tTip = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TIPLibrary"), _T("VMS messages under <TIP> <" + sEWay + "> <" + sCate + "> update failed ! iThreadRetVal = " + StringUtil::toString(iThreadRetVal)));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <TIP> <" + sEWay
			+ "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TIPLibrary"), _T("VMS messages under <TIP> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_TEPLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;
	
	//prepare data to save
	aListTEPs.RemoveAll();
	iSizeList = aListTEP.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListTEP[j].lEacCode)
			&& (item.lCategory == aListTEP[j].lCategoryLabel)) {
			aListTEPs.Add(aListTEP[j]);
		}
	}
	
	tTep = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "TEP update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TEPLibrary"), _T("VMS messages under <TEP> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread =
		AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_TEPLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	tTep = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TEPLibrary"), _T("VMS messages under <TEP> <" + sEWay + "> <" + sCate + "> update failed ! iThreadRetVal = " + StringUtil::toString(iThreadRetVal)));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <TEP> <" + sEWay
			+ "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TEPLibrary"), _T("VMS messages under <TEP> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_TTPLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;
	
	//prepare data to save
	aListTTPs.RemoveAll();
	iSizeList = aListTTP.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListTTP[j].lEacCode)
			&& (item.lCategory == aListTTP[j].lCategoryLabel)) {
			aListTTPs.Add(aListTTP[j]);
		}
	}
	
	tTtp = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "TTP update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TTPLibrary"), _T("VMS messages under <TTP> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread =
		AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_TTPLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	tTtp = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TTPLibrary"), _T("VMS messages under <TTP> <" + sEWay + "> <" + sCate + "> update failed ! iThreadRetVal =  " + StringUtil::toString(iThreadRetVal)));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <TTP> <" + sEWay
			+ "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_TTPLibrary"), _T("VMS messages under <TTP> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_RVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListRVMSs.RemoveAll();
	iSizeList = aListRVMS.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListRVMS[j].lEacCode)
			&& (item.lCategory == aListRVMS[j].lCategoryLabel)) {
			aListRVMSs.Add(aListRVMS[j]);
		}
	}
	
	tRvms = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	Log.TraceFormat("CVmsLibDlg::TriggerUpdate_RVMSLibrary", "ExpressWay index - [%d], Category index - [%d]", item.lExpressway, item.lCategory);
	sEWay = GetEacName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "RVMS update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_RVMSLibrary"), _T("VMS messages under <RVMS> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread =
		AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_RVMSLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	tRvms = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_RVMSLibrary"), _T("VMS messages under <RVMS> <" + sEWay + "> <" + sCate + "> update failed ! iThreadRetVal =  " + StringUtil::toString(iThreadRetVal)));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <RVMS> <" + sEWay
			+ "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_RVMSLibrary"), _T("VMS messages under <RVMS> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_CVMSLibrary(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListCVMSs.RemoveAll();
	iSizeList = aListCVMS.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListCVMS[j].lEacCode)
			&& (item.lCategory == aListCVMS[j].lCategoryLabel)) {
			aListCVMSs.Add(aListCVMS[j]);
		}
	}
	
	tCvms = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetEacName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "CVMS update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_CVMSLibrary"), _T("VMS messages under <CVMS> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread =
		AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_CVMSLibrary,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	tCvms = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_CVMSLibrary"), _T("VMS messages under <CVMS> <" + sEWay + "> <" + sCate + "> update failed ! iThreadRetVal = " + StringUtil::toString(iThreadRetVal)));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <CVMS> <" + sEWay
			+ "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_CVMSLibrary"), _T("VMS messages under <CVMS> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_VMS1Library(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListVMS1s.RemoveAll();
	iSizeList = aListVMS1.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListVMS1[j].lAreaCode)
			&& (item.lCategory == aListVMS1[j].lCategoryLabel)) {
			aListVMS1s.Add(aListVMS1[j]);
		}
	}
	
	tVms1 = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "VMS1 update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_VMS1Library"), _T("VMS messages under <VMS1> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread =
		AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_VMS1Library,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	tVms1 = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_VMS1Library"), _T("VMS messages under <VMS1> <" + sEWay + "> <" + sCate + "> update failed ! iThreadRetVal = " + StringUtil::toString(iThreadRetVal)));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <VMS1> <" + sEWay
			+ "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_VMS1Library"), _T("VMS messages under <VMS1> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

bool CVmsLibDlg::TriggerUpdate_VMS2Library(ST_VMS_LIB_UPDATED item, CString& sEWay, CString& sCate)
{
	int j, iSizeList;

	//prepare data to save
	aListVMS2s.RemoveAll();
	iSizeList = aListVMS2.GetSize();
	for (j = 0; j < iSizeList; j++) {
		if ((item.lExpressway == aListVMS2[j].lAreaCode)
			&& (item.lCategory == aListVMS2[j].lCategoryLabel)) {
			aListVMS2s.Add(aListVMS2[j]);
		}
	}
	
	tVms2 = CTime::GetCurrentTime();
	pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
	
	sEWay = GetExpresswayName(item.lExpressway);
	sCate = GetCategoryName(item.lCategory);
	////////////////////////////////////////////////////////////
	m_progress.SetRange(0, TIME_OUT_INTERVAL/1000);
	m_progress.m_str = "VMS2 update process in progress... please wait";
	m_progress.SetStep(1);
	SetTimer(0, 1000, NULL);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	
	m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_VMS2Library"), _T("VMS messages under <VMS2> <" + sEWay + "> <" + sCate + "> worker thread start "));
	
	m_pWorkerThread =
		AfxBeginThread(pFrame->m_OIVmsLibConfig.UpdateList_VMS2Library,
		this, THREAD_PRIORITY_NORMAL, 0, CREATE_SUSPENDED, NULL);
	
	WaitForThreadToTerminate(m_pWorkerThread->m_hThread);
	
	KillTimer(0);
	m_progress.ResetStartTime();
	m_progress.SetPos(0);
	tVms2 = NULL;
	
	if (iThreadRetVal == 0 || iThreadRetVal == 99 ) {
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_VMS2Library"), _T("VMS messages under <VMS2> <" + sEWay + "> <" + sCate + "> update failed !"));
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "VMS messages under <VMS2> <" + sEWay
			+ "> <" + sCate + "> update failed ! ";
		ErrorDlg.DoModal();
		
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDCANCEL)->EnableWindow(TRUE);
		return false;
	}
	else
	{
		m_Log.InsertIPLog(_T("CVmsLibDlg::TriggerUpdate_VMS2Library"), _T("VMS messages under <VMS2> <" + sEWay + "> <" + sCate + "> worker thread end "));
		return true;
	}
}

/**
 * @brief GUI handler, called when expressway name is changed
 *
 * @post lCurrentSelExpressway stores the newly selected expressway code
 * @post if selected equipment is fixed (called from equip control dialog), update category list.
 * @post if selected equipment is not fixed (called from configuration menu), equipment list is updated
 *
 * @see OnSelchangeEquipment()
 */
void CVmsLibDlg::OnSelchangeExpresswayType()
{
	m_sCurrentSelSystem = GetSelectedName(m_system_type);
	m_sCurrentSelLocation = GetSelectedName(m_expressway_type);
	lCurrentSelExpressway = GetExpresswayTypeCode(m_sCurrentSelSystem, m_sCurrentSelLocation);

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			LoadEwayVMSCateList(m_sCurrentSelSystem, lCurrentSelExpressway, &aTabelEwayVMSCate);

			if(iInitEquipType != -1 ) {
				OnSelchangeEquipment();
			}
			else {
				LoadEquipmentList(m_sCurrentSelSystem, m_bShowAll, lCurrentSelExpressway);
				m_sCurrentSelVMS = GetSelectedName(m_Equip);

				LoadCateList(m_sCurrentSelVMS, m_bShowAll, &aTabelCATG_CODE_LAB);
				lCurrentSelCategory = GetSelectedCategory();

				LoadTemplateList(m_sCurrentSelVMS, validTemplateIdList);
				m_sCurrentSelTemplate = GetSelectedName(m_template_type);
			}
			break;

		case FALLBACK_MODE:
			break;
	}

	int iSize = aTabelEwayVMSCate.GetSize();
	
	for (int i = 0; i < iSize; i++) {
		Log.TraceFormat("CVmsLibDlg::OnSelchangeExpresswayType", "%ld|%s", 
			aTabelEwayVMSCate[i].lEWAY_CODE, aTabelEwayVMSCate[i].sVMS_TYPE);
	}


	SetEnableTemplateCombo();
	RefreshList();
}

long CVmsLibDlg::GetExpresswayTypeCode(CString systemType, CString locationType)
{
	Log.TraceFormat("CVmsLibDlg::GetExpresswayTypeCode", "SystemType - [%s], Location Type - [%s].", systemType, locationType);
	
	long ewayTypeCode = DEFAULT_EWAY_CODE;
	if (systemType.CompareNoCase("EMAS") == 0)
	{
		for (int i = 0; i < aTableEWAY_CODE_LAB.GetSize(); i++)
		{
			if (locationType.CompareNoCase(aTableEWAY_CODE_LAB[i].sEWAY_LAB) == 0)
			{
				ewayTypeCode = aTableEWAY_CODE_LAB[i].lEWAY_CODE;
			}
		}
	}
	else if (systemType.CompareNoCase("EMAS Arterial") == 0)
	{
		for (int i = 0; i < aTableEAC_ID_DESC.GetSize(); i++)
		{
			if (locationType.CompareNoCase(aTableEAC_ID_DESC[i].sEAC_DESC) == 0)
			{
				ewayTypeCode = aTableEAC_ID_DESC[i].lEAC_CODE;
			}
		}
	}
	else if (systemType.CompareNoCase("PGS") == 0)
	{
		for (int i = 0; i < aTablePGS_AREA_DESC.GetSize(); i++)
		{
			if (locationType.CompareNoCase(aTablePGS_AREA_DESC[i].sPGS_AREA_NAME) == 0)
			{
				ewayTypeCode = aTablePGS_AREA_DESC[i].lPGS_AREA_CODE;
			}
		}
	}

	Log.TraceFormat("CVmsLibDlg::GetExpresswayTypeCode", "Eway code - [%ld], Location Type - [%s].", ewayTypeCode, locationType);
	return ewayTypeCode;
}

/**
 * @brief Called when user change the selection of category combo box
 *
 * @post lCurrentSelCategory contains the label of the new selection
 * @post m_VmsList is refreshed
 */
void CVmsLibDlg::OnSelchangeCategoryType()
{
	lCurrentSelCategory = GetSelectedCategory();

	LoadTemplateList(m_sCurrentSelVMS, validTemplateIdList);
	m_sCurrentSelTemplate = GetSelectedName(m_template_type);

	SetEnableTemplateCombo();
	RefreshList();
}

long CVmsLibDlg::GetSelectedCategory()
{
	CString category = GetSelectedName(m_category_type);
	if(category.CompareNoCase("") != 0)
	{
		for (int i=0; i<aTabelCATG_CODE_LAB.GetSize(); i++)
		{
			if (category == aTabelCATG_CODE_LAB[i].sCATEGORY_NAME)
			{
				return aTabelCATG_CODE_LAB[i].lCATEGORY_LABEL;
			}
		}
	}

	return -1;
}

/**
 * @brief Called when user changes the selection of template combo box
 *
 * @note Call this after calling m_template_type.SetCurSel()
 * @post m_sCurrentSelTemplate stores the current selected template name
 * @post m_VmsList is refreshed
 */
void CVmsLibDlg::OnSelchangeTemplateType()
{
	m_sCurrentSelTemplate = GetSelectedName(m_template_type);
	RefreshList();
}

/**
 * @brief Refresh m_VmsList
 *
 * @depend m_sCurrentSelVMS
 * @depend lCurrentSelExpressway
 * @depend lCurrentSelCategory
 * @depend m_SearchString
 *
 * @details This method loads all items with type m_sCurrentSelVMS;
 * @details filter based on lCurrentSelExpressway, lCurrentSelCategory and m_SearchString;
 * @details and add them to m_VmsList
 *
 * @post m_VmsList stores the list of vms library items specifed by 4 mentioned depedencies
 */
void CVmsLibDlg::RefreshList()
{
	CReportCtrl *pList = &m_VmsList;

	UpdateData(TRUE);

	EquipNoSelection();	//clear current status

	if (bFromEqtCtrl != TRUE) {
		m_TIDLibDlg.DoAction("EnableOperation", "FALSE");
		m_TMDLibDlg.DoAction("EnableOperation", "FALSE");
		m_TEDLibDlg.DoAction("EnableOperation", "FALSE");
		m_TTDLibDlg.DoAction("EnableOperation", "FALSE");

		m_STSVMSLibDlg.DoAction("EnableOperation", "FALSE");     //WangDa added for WVT version
		m_STBVMSLibDlg.DoAction("EnableOperation", "FALSE");
//		m_TSDLibDlg.DoAction("EnableOperation","FALSE");		//WangDa TSD removed for WVT version
		m_STEVMSLibDlg.DoAction("EnableOperation","FALSE");
		m_TIPLibDlg.DoAction("EnableOperation","FALSE");
		m_TEPLibDlg.DoAction("EnableOperation","FALSE");
		m_TTPLibDlg.DoAction("EnableOperation","FALSE");
		m_SGTAVMSLibDlg.DoAction("EnableOperation","FALSE");
		m_SGTEVMSLibDlg.DoAction("EnableOperation","FALSE");
	}

	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();	//clear list
	iIndex_Bas = 0;
	iList_Count = 0;

	Log.TraceFormat("CVmsLibDlg::RefreshList()", "VMS - [%s], Eway - [%ld], Category - [%ld]",
		m_sCurrentSelVMS, lCurrentSelExpressway, lCurrentSelCategory);
	if ((m_sCurrentSelVMS != "") && (lCurrentSelExpressway != DEFAULT_EWAY_CODE) && (lCurrentSelCategory != -1)) {
		//get equipment name
		CString strVMSEq = m_sCurrentSelVMS;
		CString strVMSLocation = m_sCurrentSelLocation;

		// refresh the list according to sExpresswayType & sCategoryType
		if (strVMSEq.CompareNoCase("TID") == 0){
			RefreshTIDList(pList);
		}
		else if (strVMSEq.CompareNoCase("TMD") == 0){
			RefreshTMDList(pList);
		}
		else if (strVMSEq.CompareNoCase("TED") == 0){
			RefreshTEDList(pList);
		}
		else if (strVMSEq.CompareNoCase("TTD") == 0){
			RefreshTTDList(pList);
		}
		else if ((strVMSEq.CompareNoCase("ST_AVMS") == 0) && (strVMSLocation.CompareNoCase("SGT")!=0)){		//WangDa modified for WVT version
			RefreshSTAVMSList(pList);
		}
		else if (strVMSEq.CompareNoCase("ST_TMD") == 0){		//WangDa modified for WVT version
			RefreshSTTMDList(pList);
		}
		else if ((strVMSEq.CompareNoCase("ST_EVMS") == 0) && (strVMSLocation.CompareNoCase("SGT")!=0)){		//WangDa modified for WVT version
			RefreshSTEVMSList(pList);
		}
		else if ((strVMSEq.CompareNoCase("ST_AVMS") == 0) && (strVMSLocation.CompareNoCase("SGT")==0)){		//Zhenbiao modified for SGT version
			RefreshSGTAVMSList(pList);
		}
		else if ((strVMSEq.CompareNoCase("ST_EVMS") == 0) && (strVMSLocation.CompareNoCase("SGT")==0)){		//Zhenbiao modified for SGT version
			RefreshSGTEVMSList(pList);
		}
		else if (strVMSEq.CompareNoCase("TIP") == 0){
			RefreshTIPList(pList);
		}
		else if (strVMSEq.CompareNoCase("TEP") == 0){
			RefreshTEPList(pList);
		}
		else if (strVMSEq.CompareNoCase("TTP") == 0){
			RefreshTTPList(pList);
		}
		else if (strVMSEq.CompareNoCase("RVMS") == 0){
			RefreshRVMSList(pList);
		}
		else if (strVMSEq.CompareNoCase("CVMS") == 0){
			RefreshCVMSList(pList);
		}
		else if (strVMSEq.CompareNoCase("VMS1") == 0){
			RefreshVMS1List(pList);
		}
		else if (strVMSEq.CompareNoCase("VMS2") == 0){
			RefreshVMS2List(pList);
		}
		else{
			Log.TraceFormat("CVmsLibDlg::RefreshList()", "Unknown equipment type code - [%s]", strVMSEq);
		}
	}
	
	int nRec =	pList->GetItemCount();
	m_sRecords.Format("%d", nRec);
	UpdateData(FALSE);
	
	pList->SetColumnWidth(1, LVSCW_AUTOSIZE);
	pList->SetColumnWidth(2, LVSCW_AUTOSIZE);
	pList->SetRedraw(TRUE);
}

void CVmsLibDlg::RefreshTIDList(CReportCtrl * pList)
{
	if (IsNewVmsMsgLibData() == TRUE) {
		// read data from OIE via corba
		CWinThread *t;
		tTid = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_TIDLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tTid = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sEWay = GetExpresswayName(lCurrentSelExpressway);
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <TID> <" + sEWay + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	int iSize = aListTID.GetSize();
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	//int ct = 0;
	for (int i = 0; i < iSize; i++) {
		stTTID = aListTID[i];
		if (stTTID.lExpwayCode != lCurrentSelExpressway)
			continue;
		if (stTTID.lCategoryLabel != lCurrentSelCategory)
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTTID.lSeq_No = ++j;
		if ((bFromEqtCtrl == TRUE) && (stTTID.lInhibition == TRUE))
			continue;
		
		aListTID[i].lSeq_No = stTTID.lSeq_No;
		
		CString sIdx;
		sIdx.Format("%d", stTTID.lSeq_No);
		
		CString sMsg = stTTID.toString();
		if (!IsKeywordMatch(sMsg))
			continue;
		
		pList->InsertItem(0, "", sIdx, "", sMsg);
		pItem.mask = LVIF_IMAGE;
		pItem.iItem = 0;
		pItem.iSubItem = 2;
		pItem.state = 0;
		pItem.stateMask = 0;
		pItem.pszText = "";
		pItem.cchTextMax = 0;
		pItem.iImage = GetPctgmLoc(stTTID.rGraphicCode);
		pItem.lParam = 0;
		pItem.iIndent  = 0;
		pList->SetItem(&pItem);
	}
	pList->Sort(SUBITEM_INDEX, TRUE);
	if (bFromEqtCtrl != TRUE) m_TIDLibDlg.DoAction("EnableOperation", "TRUE");
}

void CVmsLibDlg::RefreshTMDList(CReportCtrl * pList)
{
	if (IsNewVmsMsgLibData() == TRUE) {
		// read data from OIE via corba
		CWinThread *t;
		tTmd = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_TMDLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tTmd = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			//ErrorDlg.DoModal();
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sEWay = GetExpresswayName(lCurrentSelExpressway);
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <TMD> <" + sEWay + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	int iSize = aListTMD.GetSize();
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	//int ct = 0;
	for (int i = 0; i < iSize; i++) {
		stTTMD = aListTMD[i];
		if (stTTMD.lExpwayCode != lCurrentSelExpressway) continue;
		if (stTTMD.lCategoryLabel != lCurrentSelCategory) continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTTMD.lSeq_No = ++j;
		if ((bFromEqtCtrl == TRUE) && (stTTMD.lInhibition == TRUE)) continue;
		aListTMD[i].lSeq_No = stTTMD.lSeq_No;
		CString sIdx, sMsg, sTemp;
		sIdx.Format("%d", stTTMD.lSeq_No);
		CString sSlash = "";
		if ((stTTMD.sLine1a.GetLength() > 0) || (stTTMD.sLine2a.GetLength() > 0)) sSlash = "/";
		sMsg = stTTMD.sLine1 + sSlash + stTTMD.sLine1a;
		sMsg += ", ";
		sMsg += stTTMD.sLine2 + sSlash + stTTMD.sLine2a;
		m_SearchString.TrimLeft();
		m_SearchString.TrimRight();
		if(!m_SearchString.IsEmpty())
		{
			sTemp = sMsg;
			sTemp.MakeUpper();
			if (-1 == sTemp.Find((LPCTSTR)m_SearchString)) continue;
		}
		
		pList->InsertItem(0, "", sIdx, "", sMsg);
		//Insert image subitem
		pItem.mask = LVIF_IMAGE;
		pItem.iItem = 0;
		pItem.iSubItem = 2;
		pItem.state = 0;
		pItem.stateMask = 0;
		pItem.pszText = "";
		pItem.cchTextMax = 0;
		pItem.iImage = GetPctgmLoc(stTTMD.rGraphicCode);
		pItem.lParam = 0;
		pItem.iIndent  = 0;
		pList->SetItem(&pItem);
	}
	pList->Sort(SUBITEM_INDEX, TRUE);
	if (bFromEqtCtrl != TRUE) m_TMDLibDlg.DoAction("EnableOperation", "TRUE");
}

void CVmsLibDlg::RefreshTEDList(CReportCtrl * pList)
{
	if (IsNewVmsMsgLibData() == TRUE) {
		// read data from OIE via corba
		CWinThread *t;
		tTed = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_TEDLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tTed = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		//Load failed
		if (iThreadRetVal == 0) {
			CString sEWay = GetExpresswayName(lCurrentSelExpressway);
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <TED> <" + sEWay + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	int iSize = aListTED.GetSize();
	long j = 0;
	BOOL bFoundBas = FALSE;
	//int ct = 0;
	for (int i = 0; i < iSize; i++) {
		stTTED = aListTED[i];
		if (stTTED.lExpwayCode != lCurrentSelExpressway) continue;
		if (stTTED.lCategoryLabel != lCurrentSelCategory) continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTTED.lSeq_No = ++j;
		if ((bFromEqtCtrl == TRUE) && (stTTED.lInhibition == TRUE)) continue;
		aListTED[i].lSeq_No = stTTED.lSeq_No;
		CString sIdx, sMsg, sTemp;
		sIdx.Format("%d", stTTED.lSeq_No);
		CString sSlash = "";
		if ((stTTED.sLine1a.GetLength() > 0) ||
			(stTTED.sLine2a.GetLength() > 0) ||
			(stTTED.sLine3a.GetLength() > 0)) sSlash = "/";
		sMsg = stTTED.sLine1 + sSlash + stTTED.sLine1a;
		sMsg += ", ";
		sMsg += stTTED.sLine2 + sSlash + stTTED.sLine2a;
		sMsg += ", ";
		sMsg += stTTED.sLine3 + sSlash + stTTED.sLine3a;
		
		m_SearchString.TrimLeft();
		m_SearchString.TrimRight();
		if(!m_SearchString.IsEmpty())
		{
			sTemp = sMsg;
			sTemp.MakeUpper();
			if (-1 == sTemp.Find((LPCTSTR)m_SearchString)) continue;
		}
		
		pList->InsertItem(0, "", sIdx, "-", sMsg);
	}
	pList->Sort(SUBITEM_INDEX, TRUE);
	if (bFromEqtCtrl != TRUE) m_TEDLibDlg.DoAction("EnableOperation", "TRUE");
}

void CVmsLibDlg::RefreshTTDList(CReportCtrl * pList)
{
	if (IsNewVmsMsgLibData() == TRUE) {
		// read data from OIE via corba
		CWinThread *t;
		tTtd = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_TTDLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tTtd = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sEWay = GetExpresswayName(lCurrentSelExpressway);
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <TTD> <" + sEWay + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	int iSize = aListTTD.GetSize();
	long j = 0;
	BOOL bFoundBas = FALSE;
	//int ct = 0;
	for (int i = 0; i < iSize; i++) {
		stTTTD = aListTTD[i];
		if (stTTTD.lExpwayCode != lCurrentSelExpressway) continue;
		if (stTTTD.lCategoryLabel != lCurrentSelCategory) continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTTTD.lSeq_No = ++j;
		if ((bFromEqtCtrl == TRUE) && (stTTTD.lInhibition == TRUE)) continue;
		aListTTD[i].lSeq_No = stTTTD.lSeq_No;
		CString sIdx, sMsg, sTemp;
		sIdx.Format("%d", stTTTD.lSeq_No);
		sMsg = stTTTD.sLine1;
		if (stTTTD.sLine1a.GetLength() > 0) {
			sMsg = sMsg + "/" + stTTTD.sLine1a;
		}
		else {
			if (stTTTD.sLine1b.GetLength() > 0) sMsg += "/";
		}
		if (stTTTD.sLine1b.GetLength() > 0) sMsg = sMsg + "/" + stTTTD.sLine1b;
		
		m_SearchString.TrimLeft();
		m_SearchString.TrimRight();
		if(!m_SearchString.IsEmpty()) {
			sTemp = sMsg;
			sTemp.MakeUpper();
			if (-1 == sTemp.Find((LPCTSTR)m_SearchString)) continue;
		}
		
		pList->InsertItem(0, "", sIdx, "-", sMsg);
	}
	pList->Sort(SUBITEM_INDEX, TRUE);
	if (bFromEqtCtrl != TRUE) m_TTDLibDlg.DoAction("EnableOperation", "TRUE");
}

void CVmsLibDlg::RefreshSTAVMSList(CReportCtrl * pList)
{
	if (IsNewVmsMsgLibData() == TRUE) {
		// read data from OIE via corba
		CWinThread *t;
		tSvms = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_SVMSLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tSvms = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sEWay = GetExpresswayName(lCurrentSelExpressway);
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <ST_AVMS> <" + sEWay + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	//m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	m_VmsList.SetImageList(&m_ImageList_s_STSVMS, LVSIL_SMALL);
	int iSize = aListSVMS.GetSize();
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	
	CString sPic, sPicCode;
	
	for (int i = 0; i < iSize; i++) {
		stTSVMS = aListSVMS[i];
		if (stTSVMS.lExpwayCode != lCurrentSelExpressway) continue;
		if (stTSVMS.lCategoryLabel != lCurrentSelCategory) continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTSVMS.lSeq_No = ++j;
		if ((bFromEqtCtrl == TRUE) && (stTSVMS.lInhibition == TRUE)) continue;
		
		aListSVMS[i].lSeq_No = stTSVMS.lSeq_No;
		CString sIdx, sMsg, sTemp;
		
		sIdx.Format("%d", stTSVMS.lSeq_No);
		
		CString sSlash = "";
		sMsg = stTSVMS.sPage_Msg;
		
		m_SearchString.TrimLeft();
		m_SearchString.TrimRight();
		if(!m_SearchString.IsEmpty())
		{
			sTemp = sMsg;
			sTemp.MakeUpper();
			if (-1 == sTemp.Find((LPCTSTR)m_SearchString)) continue;
		}
		/*-------------WangDa added for WVT version--------*/
		unsigned int PicCode;
		int index = sMsg.Find("|",0);
		if (index == -1)
		{
			PicCode = atoi(sMsg.Left(index));
		}
		else{
			int count = 0;
			while(index>0){
				index = sMsg.Find("|",index+1);
				count++;
			}
			
			if (count == 3)
			{
				index = sMsg.Find("|",0);
				PicCode = atoi(sMsg.Left(index));
			}
			else 
			{
				PicCode = 0;
			}
		}
		/*-------------------------------------------------*/
		pList->InsertItem(0, "", sIdx, "", sMsg);
		pItem.mask = LVIF_IMAGE;
		pItem.iItem = 0;
		pItem.iSubItem = 2;
		pItem.state = 0;
		pItem.stateMask = 0;
		pItem.pszText = "";
		pItem.cchTextMax = 0;
		pItem.iImage = GetPctgmLoc_STSVMS(PicCode);   //WangDa modified for WVT version
		pItem.lParam = 0;
		pItem.iIndent  = 0;
		pList->SetItem(&pItem);
	}
	pList->Sort(SUBITEM_INDEX, TRUE);
	if (bFromEqtCtrl != TRUE) m_STSVMSLibDlg.DoAction("EnableOperation", "TRUE");
}

void CVmsLibDlg::RefreshSTTMDList(CReportCtrl * pList)
{
	if (IsNewVmsMsgLibData() == TRUE) {
		// read data from OIE via corba
		CWinThread *t;
		tBvms = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_BVMSLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tBvms = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sEWay = GetExpresswayName(lCurrentSelExpressway);
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <ST_TMD> <" + sEWay + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	int iSize = aListBVMS.GetSize();
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	
	CString sPic, sPicCode;
	
	for (int i = 0; i < iSize; i++) {
		stTBVMS = aListBVMS[i];
		if (stTBVMS.lExpwayCode != lCurrentSelExpressway) continue;
		if (stTBVMS.lCategoryLabel != lCurrentSelCategory) continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTBVMS.lSeq_No = ++j;
		if ((bFromEqtCtrl == TRUE) && (stTBVMS.lInhibition == TRUE)) continue;
		
		aListBVMS[i].lSeq_No = stTBVMS.lSeq_No;
		CString sIdx, sMsg, sTemp;
		
		sIdx.Format("%d", stTBVMS.lSeq_No);
		
		CString sSlash = "";
		//	if ((stTSVMS.sLine1a.GetLength() > 0) || (stTSVMS.
		sMsg = stTBVMS.sPage_Msg;
		//display in list
		
		m_SearchString.TrimLeft();
		m_SearchString.TrimRight();
		if(!m_SearchString.IsEmpty()) {
			sTemp = sMsg;
			sTemp.MakeUpper();
			if (-1 == sTemp.Find((LPCTSTR)m_SearchString)) continue;
		}
		/*-------------WangDa added for WVT version--------*/
		unsigned int PicCode;
		int index = sMsg.Find("|",0);
		if (index == -1)
		{
			PicCode = atoi(sMsg.Left(index));
		}
		else{
			int count = 0;
			while(index>0){
				index = sMsg.Find("|",index+1);
				count++;
			}
			
			if (count == 3)
			{
				index = sMsg.Find("|",0);
				PicCode = atoi(sMsg.Left(index));
			}
			else 
			{
				PicCode = 0;
			}
		}
		/*-------------------------------------------------*/
		pList->InsertItem(0, "", sIdx, "", sMsg);
		pItem.mask = LVIF_IMAGE;
		pItem.iItem = 0;
		pItem.iSubItem = 2;
		pItem.state = 0;
		pItem.stateMask = 0;
		pItem.pszText = "";
		pItem.cchTextMax = 0;
		
		pItem.iImage = GetPctgmLoc_STBVMS(0);     //WangDa modified for WVT version
		
		pItem.lParam = 0;
		pItem.iIndent  = 0;
		pList->SetItem(&pItem);
	}
	pList->Sort(SUBITEM_INDEX, TRUE);
	if (bFromEqtCtrl != TRUE) m_STBVMSLibDlg.DoAction("EnableOperation", "TRUE");
}

void CVmsLibDlg::RefreshSTEVMSList(CReportCtrl * pList)
{
	if (IsNewVmsMsgLibData() == TRUE) {
		// read data from OIE via corba
		CWinThread *t;
		tEvms = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_EVMSLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tEvms = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sEWay = GetExpresswayName(lCurrentSelExpressway);
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <EVMS> <" + sEWay + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	//m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	m_VmsList.SetImageList(&m_ImageList_s_STEVMS, LVSIL_SMALL);
	int iSize = aListEVMS.GetSize();
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	
	CString sPic, sPicCode;
	
	for (int i = 0; i < iSize; i++) {
		stTEVMS = aListEVMS[i];
		if (stTEVMS.lExpwayCode != lCurrentSelExpressway) continue;
		if (stTEVMS.lCategoryLabel != lCurrentSelCategory) continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTEVMS.lSeq_No = ++j;
		if ((bFromEqtCtrl == TRUE) && (stTEVMS.lInhibition == TRUE)) continue;
		
		aListEVMS[i].lSeq_No = stTEVMS.lSeq_No;
		CString sIdx, sMsg, sTemp;
		
		sIdx.Format("%d", stTEVMS.lSeq_No);
		
		CString sSlash = "";
		sMsg = stTEVMS.sPage_Msg;
		
		/*-------------WangDa added for WVT version--------*/
		unsigned int PicCode;
		int index = sMsg.Find("|",0);
		if (index == -1)
		{
			PicCode = atoi(sMsg.Left(index));
		}
		else{
			int count = 0;
			while(index>0){
				index = sMsg.Find("|",index+1);
				count++;
			}
			
			if (count == 3)
			{
				index = sMsg.Find("|",0);
				PicCode = atoi(sMsg.Left(index));
			}
			else 
			{
				PicCode = 0;
			}
		}
		/*-------------------------------------------------*/
		m_SearchString.TrimLeft();
		m_SearchString.TrimRight();
		if(!m_SearchString.IsEmpty())
		{
			sTemp = sMsg;
			sTemp.MakeUpper();
			if (-1 == sTemp.Find((LPCTSTR)m_SearchString)) continue;
		}
		
		pList->InsertItem(0, "", sIdx, "", sMsg);
		pItem.mask = LVIF_IMAGE;
		pItem.iItem = 0;
		pItem.iSubItem = 2;
		pItem.state = 0;
		pItem.stateMask = 0;
		pItem.pszText = "";
		pItem.cchTextMax = 0;
		
		pItem.iImage = GetPctgmLoc_STEVMS(PicCode);		//WangDa modified for WVT version
		pItem.lParam = 0;
		pItem.iIndent  = 0;
		pList->SetItem(&pItem);
	}
	pList->Sort(SUBITEM_INDEX, TRUE);
	if (bFromEqtCtrl != TRUE) m_STEVMSLibDlg.DoAction("EnableOperation", "TRUE");
}

void CVmsLibDlg::RefreshSGTAVMSList(CReportCtrl * pList) 
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tTip = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_STColoredAVMSLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tTip = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <SGT_AVMS> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}

	//m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	m_VmsList.SetImageList(&m_ImageList_s_STSVMS, LVSIL_SMALL);
	int iSize = aListSGTAVMS.GetSize();

	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;

	for (int k = 0; k < aListSGTAVMS.GetSize(); k++) {
		CGlobeVar::ST_T_COLORVMS sgtAVMS;
		sgtAVMS = aListSGTAVMS[k];
		
		if ((sgtAVMS.lExpwayCode == lCurrentSelExpressway) &&
			(sgtAVMS.lCategoryLabel == lCurrentSelCategory))
			iList_Count++;
	}

	for (int i = 0; i < aListSGTAVMS.GetSize(); i++) {
		CGlobeVar::ST_T_COLORVMS sgtAVMS;
		sgtAVMS = aListSGTAVMS[i];
		if ((sgtAVMS.lExpwayCode != lCurrentSelExpressway) ||
			(sgtAVMS.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		sgtAVMS.lSeq_No = ++j;
		aListSGTAVMS[i].lSeq_No = sgtAVMS.lSeq_No;

		CString sIdx, sMsg, sTemp;
		CString sSlash = "";

		sMsg = vms::RemoveSTColorCode(sgtAVMS.sPage_Msg);

		unsigned int PicCode;
		int index = sMsg.Find("|",0);
		if (index == -1)
		{
			PicCode = atoi(sMsg.Left(index));
		}
		else{
			int count = 0;
			while(index>0){
				index = sMsg.Find("|",index+1);
				count++;
			}
			
			if (count == 3)
			{
				index = sMsg.Find("|",0);
				PicCode = atoi(sMsg.Left(index));
			}
			else 
			{
				PicCode = 0;
			}
		}
		
		if  (!IsKeywordMatch(sMsg))
			continue;

		sIdx.Format("%d", sgtAVMS.lSeq_No);
		pList->InsertItem(0, "", sIdx, "", sMsg);
		if (m_ImageList_s_STSVMS.GetImageCount() != 0)
		{
			pItem.mask = LVIF_IMAGE;
			pItem.iItem = 0;
			pItem.iSubItem = 2;
			pItem.state = 0;
			pItem.stateMask = 0;
			pItem.pszText = "";
			pItem.cchTextMax = 0;
			pItem.iImage = GetPctgmLoc_STSVMS(PicCode);
			pItem.lParam = 0;
			pItem.iIndent  = 0;
			pList->SetItem(&pItem);
		}
		
	}
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_SGTAVMSLibDlg.DoAction("Reset", "");
}

void CVmsLibDlg::RefreshSGTEVMSList(CReportCtrl * pList) 
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tTip = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_STColoredEVMSLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tTip = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <SGT_EVMS> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	//m_VmsList.SetImageList(&m_ImageList_s, LVSIL_SMALL);
	m_VmsList.SetImageList(&m_ImageList_s_STEVMS, LVSIL_SMALL);
	int iSize = aListSGTEVMS.GetSize();
	
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;

	for (int k = 0; k < aListSGTEVMS.GetSize(); k++) {
		CGlobeVar::ST_T_COLORVMS sgtEVMS;
		sgtEVMS = aListSGTEVMS[k];

		if ((sgtEVMS.lExpwayCode == lCurrentSelExpressway) &&
			(sgtEVMS.lCategoryLabel == lCurrentSelCategory))
		iList_Count++;
	}

	for (int i = 0; i < aListSGTEVMS.GetSize(); i++) {
		CGlobeVar::ST_T_COLORVMS sgtEVMS;
		sgtEVMS = aListSGTEVMS[i];
		if ((sgtEVMS.lExpwayCode != lCurrentSelExpressway) ||
			(sgtEVMS.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		sgtEVMS.lSeq_No = ++j;
		aListSGTEVMS[i].lSeq_No = sgtEVMS.lSeq_No;


		CString sIdx, sMsg, sTemp;
		CString sSlash = "";
		
		sMsg = vms::RemoveSTColorCode(sgtEVMS.sPage_Msg);


		unsigned int PicCode;
		int index = sMsg.Find("|",0);
		if (index == -1)
		{
			PicCode = atoi(sMsg.Left(index));
		}
		else{
			int count = 0;
			while(index>0){
				index = sMsg.Find("|",index+1);
				count++;
			}
			
			if (count == 3)
			{
				index = sMsg.Find("|",0);
				PicCode = atoi(sMsg.Left(index));
			}
			else 
			{
				PicCode = 0;
			}
		}

		if  (!IsKeywordMatch(sMsg))
			continue;
	
		sIdx.Format("%d", sgtEVMS.lSeq_No);
		pList->InsertItem(0, "", sIdx, "", sMsg);

		pItem.mask = LVIF_IMAGE;
		pItem.iItem = 0;
		pItem.iSubItem = 2;
		pItem.state = 0;
		pItem.stateMask = 0;
		pItem.pszText = "";
		pItem.cchTextMax = 0;
		pItem.iImage = GetPctgmLoc_STEVMS(PicCode);
		pItem.lParam = 0;
		pItem.iIndent  = 0;
		pList->SetItem(&pItem);
		
	}
	
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_SGTEVMSLibDlg.DoAction("Reset", "");
}

void CVmsLibDlg::RefreshTIPList(CReportCtrl * pList)
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tTip = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_TIPLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tTip = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <TIP> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	LoadEmasFGPictoListByTemplate(m_sCurrentSelTemplate);
	pList->SetImageList(m_pImageListEmas, LVSIL_SMALL);
	//Refresh internal buffer - aListTIP
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	CString selTemplateId = vms::getTemplateId(m_sCurrentSelTemplate);
	for (int i = 0; i < aListTIP.GetSize(); ++i)
	{
		CGlobeVar::ST_T_TIP stTIP;
		stTIP = aListTIP[i];
		if ((stTIP.lEacCode != lCurrentSelExpressway) ||
			(stTIP.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTIP.lSeq_No = ++j;
		aListTIP[i].lSeq_No = stTIP.lSeq_No;
		
		//Refresh m_VmsList
		CString sTipMessage = vms::toString(stTIP);
		CString templaetId = vms::decodeEmasTemplateId(sTipMessage);
		if (selTemplateId != templaetId)
		{
			//Log.Trace("CVmsLibDlg::RefreshTIPList", "Template id does not match. Selected TemplateId - [%s], TIP TemplateId - [%s].", selTemplateId, templaetId);
			continue;
		}
		else if (!IsKeywordMatch(sTipMessage))
		{
			//Log.Trace("CVmsLibDlg::RefreshTIPList", "Filter key word does not match.");
			continue;
		}
		else if (vms::getTemplateId(m_sCurrentSelTemplate) == "")
		{
			//Log.Trace("CVmsLibDlg::RefreshTIPList", "No template selected.");
			continue;
		}
		else
		{
			CString sIdx;
			sIdx.Format("%d", stTIP.lSeq_No);
			pList->InsertItem(0, "", sIdx, "", vms::extractContentEMASVMS(vms::toString(stTIP)));
			if (m_pImageListEmas->GetImageCount() != 0)
			{
				pItem.mask = LVIF_IMAGE;
				pItem.iItem = 0;
				pItem.iSubItem = 2;
				pItem.state = 0;
				pItem.stateMask = 0;
				pItem.pszText = "";
				pItem.cchTextMax = 0;
				pItem.iImage = GetPctgmLocEmas(stTIP.rPicCode1);
				pItem.lParam = 0;
				pItem.iIndent  = 0;
				pList->SetItem(&pItem);
			}
		}
	}
	
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_TIPLibDlg.DoAction("Reset", "");
}

void CVmsLibDlg::RefreshTEPList(CReportCtrl * pList)
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tTep = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_TEPLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tTep = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <TEP> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	LoadEmasFGPictoListByTemplate(m_sCurrentSelTemplate);
	pList->SetImageList(m_pImageListEmas, LVSIL_SMALL);
	//Refresh internal buffer - aListTEP
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	CString selTemplateId = vms::getTemplateId(m_sCurrentSelTemplate);
	for (int i = 0; i < aListTEP.GetSize(); ++i)
	{
		CGlobeVar::ST_T_TEP stTEP;
		stTEP = aListTEP[i];
		if ((stTEP.lEacCode != lCurrentSelExpressway) ||
			(stTEP.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTEP.lSeq_No = ++j;
		aListTEP[i].lSeq_No = stTEP.lSeq_No;
		
		//Refresh m_VmsList
		CString sTepMessage = vms::toString(stTEP);
		CString templaetId = vms::decodeEmasTemplateId(sTepMessage);
		if (selTemplateId != templaetId)
		{
			//Log.Trace("CVmsLibDlg::RefreshTEPList", "Template id does not match. Selected TemplateId - [%s], TEP TemplateId - [%s].", selTemplateId, templaetId);
			continue;
		}
		else if (!IsKeywordMatch(sTepMessage))
		{
			//Log.Trace("CVmsLibDlg::RefreshTEPList", "Filter key word does not match.");
			continue;
		}
		else if (vms::getTemplateId(m_sCurrentSelTemplate) == "")
		{
			//Log.Trace("CVmsLibDlg::RefreshTEPList", "No template selected.");
			continue;
		}
		else
		{
			CString sIdx;
			sIdx.Format("%d", stTEP.lSeq_No);
			pList->InsertItem(0, "", sIdx, "", vms::extractContentEMASVMS(vms::toString(stTEP)));
			if (m_pImageListEmas->GetImageCount() != 0)
			{
				pItem.mask = LVIF_IMAGE;
				pItem.iItem = 0;
				pItem.iSubItem = 2;
				pItem.state = 0;
				pItem.stateMask = 0;
				pItem.pszText = "";
				pItem.cchTextMax = 0;
				pItem.iImage = GetPctgmLocEmas(stTEP.rPicCode1);
				pItem.lParam = 0;
				pItem.iIndent  = 0;
				pList->SetItem(&pItem);
			}
		}
	}
	
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_TEPLibDlg.DoAction("Reset", "");
}

void CVmsLibDlg::RefreshTTPList(CReportCtrl * pList)
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tRvms = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_TTPLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tRvms = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <TTP> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	//AfxMessageBox("After loading TTP");
	
	LoadEmasFGPictoListByTemplate(m_sCurrentSelTemplate);
	pList->SetImageList(m_pImageListEmas, LVSIL_SMALL);
	//Refresh internal buffer - aListTTP
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	CString selTemplateId = vms::getTemplateId(m_sCurrentSelTemplate);
	for (int i = 0; i < aListTTP.GetSize(); ++i)
	{
		CGlobeVar::ST_T_TTP stTTP;
		stTTP = aListTTP[i];
		if ((stTTP.lEacCode != lCurrentSelExpressway) ||
			(stTTP.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stTTP.lSeq_No = ++j;
		aListTTP[i].lSeq_No = stTTP.lSeq_No;
		
		//Refresh m_VmsList
		CString sTepMessage = vms::toString(stTTP);
		CString templaetId = vms::decodeEmasTemplateId(sTepMessage);
		if (selTemplateId != templaetId)
		{
			//Log.Trace("CVmsLibDlg::RefreshTTPList", "Template id does not match. Selected TemplateId - [%s], TIP TemplateId - [%s].", selTemplateId, templaetId);
			continue;
		}
		else if  (!IsKeywordMatch(sTepMessage))
		{
			//Log.Trace("CVmsLibDlg::RefreshTTPList", "Filter key word does not match.");
			continue;
		}
		else if (vms::getTemplateId(m_sCurrentSelTemplate) == "")
		{
			//Log.Trace("CVmsLibDlg::RefreshTTPList", "No template selected.");
			continue;
		}
		else
		{
			CString sIdx;
			sIdx.Format("%d", stTTP.lSeq_No);
			pList->InsertItem(0, "", sIdx, "", vms::extractContentEMASVMS(vms::toString(stTTP)));
			if (m_pImageListEmas->GetImageCount() != 0)
			{
				pItem.mask = LVIF_IMAGE;
				pItem.iItem = 0;
				pItem.iSubItem = 2;
				pItem.state = 0;
				pItem.stateMask = 0;
				pItem.pszText = "";
				pItem.cchTextMax = 0;
				pItem.iImage = GetPctgmLocEmas(stTTP.rPicCode1);
				pItem.lParam = 0;
				pItem.iIndent  = 0;
				pList->SetItem(&pItem);
			}
		}
	} //end for
	
	//AfxMessageBox("After insert item");
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_TTPLibDlg.DoAction("Reset", "");
}

void CVmsLibDlg::RefreshRVMSList(CReportCtrl * pList)
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tRvms = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_RVMSLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tRvms = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <RVMS> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	//AfxMessageBox("After loading RVMS");
	
	LoadEaPictoListByTemplate(m_sCurrentSelTemplate);
	pList->SetImageList(m_pImageListEa, LVSIL_SMALL);
	//Refresh internal buffer - aListRVMS
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	for (int i = 0; i < aListRVMS.GetSize(); ++i)
	{
		CGlobeVar::ST_T_RVMS stRVMS;
		stRVMS = aListRVMS[i];
		if ((stRVMS.lEacCode != lCurrentSelExpressway) ||
			(stRVMS.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stRVMS.lSeq_No = ++j;
		aListRVMS[i].lSeq_No = stRVMS.lSeq_No;
		
		//Refresh m_VmsList
		CString sIdx;
		sIdx.Format("%d", stRVMS.lSeq_No);
		if  (IsKeywordMatch(vms::toString(stRVMS)) &&
			(vms::getTemplateId(m_sCurrentSelTemplate) ==
			vms::decodeTemplateId(vms::toString(stRVMS))))
		{
			if (vms::getTemplateId(m_sCurrentSelTemplate) != "")  {
				pList->InsertItem(0, "", sIdx, "", vms::extractContentEAVMS(vms::toString(stRVMS)));
				
				if (m_pImageListEa->GetImageCount() != 0)
				{
					pItem.mask = LVIF_IMAGE;
					pItem.iItem = 0;
					pItem.iSubItem = 2;
					pItem.state = 0;
					pItem.stateMask = 0;
					pItem.pszText = "";
					pItem.cchTextMax = 0;
					pItem.iImage = GetPctgmLocEa(stRVMS.rPicCode1);
					pItem.lParam = 0;
					pItem.iIndent  = 0;
					pList->SetItem(&pItem);
				}
			}
		}
	} //end for
	
	//AfxMessageBox("After insert item");
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_RVMSLibDlg.DoAction("Reset", "");
}

void CVmsLibDlg::RefreshCVMSList(CReportCtrl * pList)
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tCvms = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_CVMSLibrary, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tCvms = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <CVMS> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	LoadEaPictoListByTemplate(m_sCurrentSelTemplate);
	pList->SetImageList(m_pImageListEa, LVSIL_SMALL);
	//Refresh internal buffer - aListCVMS
	long j = 0;
	BOOL bFoundBas = FALSE;
	LVITEM pItem;
	for (int i = 0; i < aListCVMS.GetSize(); ++i)
	{
		CGlobeVar::ST_T_CVMS stCVMS;
		stCVMS = aListCVMS[i];
		if ((stCVMS.lEacCode != lCurrentSelExpressway) ||
			(stCVMS.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stCVMS.lSeq_No = ++j;
		aListCVMS[i].lSeq_No = stCVMS.lSeq_No;
		
		//Refresh m_VmsList
		CString sIdx;
		sIdx.Format("%d", stCVMS.lSeq_No);
		if  (IsKeywordMatch(vms::toString(stCVMS)) &&
			(vms::getTemplateId(m_sCurrentSelTemplate) ==
			vms::decodeTemplateId(vms::toString(stCVMS)))) {
			if (vms::getTemplateId(m_sCurrentSelTemplate) != "")  {
				pList->InsertItem(0, "", sIdx, "", vms::extractContentEAVMS(vms::toString(stCVMS)));
				
				if (m_pImageListEa->GetImageCount() != 0)
				{
					pItem.mask = LVIF_IMAGE;
					pItem.iItem = 0;
					pItem.iSubItem = 2;
					pItem.state = 0;
					pItem.stateMask = 0;
					pItem.pszText = "";
					pItem.cchTextMax = 0;
					pItem.iImage = GetPctgmLocEa(stCVMS.rPicCode1);
					pItem.lParam = 0;
					pItem.iIndent  = 0;
					pList->SetItem(&pItem);
				}
			}
		}
	}
	
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_CVMSLibDlg.DoAction("Reset", "");
}

void CVmsLibDlg::RefreshVMS1List(CReportCtrl * pList)
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tVms1 = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_VMS1Library, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tVms1 = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <VMS1> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	//pFrame->m_OIVmsLibConfig.Get_VMS1Library(this);
	//RecordNewDataInBuffer();
	
	//Refresh internal buffer - aListVMS1
	long j = 0;
	BOOL bFoundBas = FALSE;
	for (int i = 0; i < aListVMS1.GetSize(); ++i)
	{
		CGlobeVar::ST_T_VMS1 stVMS1;
		stVMS1 = aListVMS1[i];
		if ((stVMS1.lAreaCode != lCurrentSelExpressway) ||
			(stVMS1.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stVMS1.lSeq_No = ++j;
		aListVMS1[i].lSeq_No = stVMS1.lSeq_No;
		
		//Refresh m_VmsList
		CString sIdx;
		sIdx.Format("%d", stVMS1.lSeq_No);
		if  (IsKeywordMatch(vms::toString(stVMS1))) {
			pList->InsertItem(0, "", sIdx, "",
				vms::extractContentPGSVMS(vms::toString(stVMS1)));
		}
	}
	
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_VMS1LibDlg.DoAction("Reset", "");
}

void CVmsLibDlg::RefreshVMS2List(CReportCtrl * pList)
{
	//Reload data from OIE if safe to do so
	if (IsNewVmsMsgLibData() == TRUE) {
		CWinThread *t;
		tVms2 = CTime::GetCurrentTime();
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		t = AfxBeginThread(pFrame->m_OIVmsLibConfig.Get_VMS2Library, this);
		DWORD rt = WaitForSingleObject(t->m_hThread, TIME_OUT_INTERVAL);
		tVms2 = NULL;
		
		if (rt == WAIT_TIMEOUT) {
			iThreadRetVal = 0;
		}
		if (iThreadRetVal == 0) {
			CString sCate = GetCategoryName(lCurrentSelCategory);
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Library Configuration";
			ErrorDlg.m_sMsg = "VMS messages under <VMS2> <" + m_sCurrentSelLocation + "> <" + sCate + "> load failed ! ";
			ErrorDlg.DoModal();
		}
		if (iThreadRetVal == 1) {
			RecordNewDataInBuffer();
		}
	}
	
	//Refresh internal buffer - aListCVMS
	long j = 0;
	BOOL bFoundBas = FALSE;
	for (int i = 0; i < aListVMS2.GetSize(); ++i)
	{
		CGlobeVar::ST_T_VMS2 stVMS2;
		stVMS2 = aListVMS2[i];
		if ((stVMS2.lAreaCode != lCurrentSelExpressway) ||
			(stVMS2.lCategoryLabel != lCurrentSelCategory))
			continue;
		if (bFoundBas == FALSE) {
			iIndex_Bas = i;
			bFoundBas = TRUE;
		}
		stVMS2.lSeq_No = ++j;
		aListVMS2[i].lSeq_No = stVMS2.lSeq_No;
		
		//Refresh m_VmsList
		CString sIdx;
		sIdx.Format("%d", stVMS2.lSeq_No);
		if  (IsKeywordMatch(vms::toString(stVMS2))) {
			pList->InsertItem(0, "", sIdx, "",
				vms::extractContentPGSVMS(vms::toString(stVMS2)));
		}
	}
	
	pList->Sort(SUBITEM_INDEX, TRUE);
	m_VMS2LibDlg.DoAction("Reset", "");
}

/**
 * @brief Load image list to m_pImageListEa, image size is based on template name
 *
 * @param templateName
 */
void CVmsLibDlg::LoadEaPictoListByTemplate(CString templateName)
{
	int width, height;
	vms::getMainPictoSize(templateName, width, height);

	//Retrieve image header from global data
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>* pictogramList = NULL;
	pictogramList = pFrame->m_Globe.RetrievePictogramData("EA", "VMS");
	if (pictogramList == NULL)
	{
		AfxMessageBox("Failed to load pictogram list");
		return;
	}
	aPictogramEaData.Copy(*pictogramList);

	//Filter based on image size
	PictoUtil::FilterImageHeaderList(aPictogramEaData, width, height);

	//Load to image list
	delete m_pImageListEa;
	m_pImageListEa = new CImageList();
	PictoUtil::LoadImageList(m_pImageListEa, aPictogramEaData, width, height);
}

void CVmsLibDlg::LoadEmasFGPictoListByTemplate(CString templateName)
{
	Log.TraceFormat("CVmsLibDlg::LoadEmasPictoListByTemplate", "start. TemplateName - [%s]", templateName);
	int width, height;
	vms::getMainPictoSize(templateName, width, height);
	Log.TraceFormat("CVmsLibDlg::LoadEmasPictoListByTemplate", "TemplateName - [%s], Width - [%d],  Height - [%d]", templateName, width, height);

	//Retrieve image header from global data
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>* pictogramList = NULL;
	pictogramList = pFrame->m_Globe.RetrievePictogramData("EMAS", "FGVMS");
	if (pictogramList == NULL)
	{
		AfxMessageBox("Failed to load pictogram list");
		return;
	}

	aPictogramEmasData.RemoveAll();
	aPictogramEmasData.Copy(*pictogramList);

	//Filter based on image size
	PictoUtil::FilterImageHeaderList(aPictogramEmasData, width, height);
	aPictogramEmasData.FreeExtra();

	//Load to image list
	delete m_pImageListEmas;
	m_pImageListEmas = new CImageList();
	PictoUtil::LoadImageList(m_pImageListEmas, aPictogramEmasData, width, height);
	Log.TraceFormat("CVmsLibDlg::LoadEmasPictoListByTemplate", "end. Loaded image count - [%d]", m_pImageListEmas->GetImageCount());
}

void CVmsLibDlg::InitData()
{
	Log.TraceFormat("CVmsLibDlg::InitData", "start: Equipment - [%s], Location - [%s]", m_sCurrentSelVMS, m_sCurrentSelLocation);
	sUserID = pFrame->GetCurrentUserID();
	LoadSystemList();

	if(iInitEquipType == -1 )
	{
		OnSelchangeSystemType();
	}
	else
	{
		m_system_type.SetCurSel(m_system_type.FindString(-1, m_sCurrentSelSystem));
		if (m_sCurrentSelSystem.CompareNoCase("EMAS") == 0) {
			LoadEwayList(sUserID, &aTableEWAY_CODE_LAB);
		}
		else if (m_sCurrentSelSystem.CompareNoCase("EMAS Arterial") == 0) {
			LoadEacList(sUserID, &aTableEAC_ID_DESC);
		}
		else if (m_sCurrentSelSystem.CompareNoCase("PGS") == 0) {
			LoadPgsList(sUserID, &aTablePGS_AREA_DESC);
		}

		if (m_sCurrentSelLocation.CompareNoCase("SGT")==0)
		{
			m_expressway_type.SetCurSel(m_expressway_type.FindString(-1, m_sCurrentSelLocation));
			m_expressway_type.EnableWindow(FALSE);
			lCurrentSelExpressway = GetExpresswayTypeCode(m_sCurrentSelSystem, m_sCurrentSelLocation);

			LoadEwayVMSCateList(m_sCurrentSelSystem, lCurrentSelExpressway, &aTabelEwayVMSCate);
		}
		else
		{
			m_sCurrentSelLocation = GetSelectedName(m_expressway_type);
			lCurrentSelExpressway = GetExpresswayTypeCode(m_sCurrentSelSystem, m_sCurrentSelLocation);	
		}

		LoadEquipmentList(m_sCurrentSelSystem, true, lCurrentSelExpressway);
		m_Equip.SetCurSel(m_Equip.FindString(-1, m_sCurrentSelVMS));
		m_Equip.EnableWindow(FALSE);
		
		OnSelchangeEquipment();
	}
}

void CVmsLibDlg::ReloadComboBoxes(CString systemType)
{
	Log.TraceFormat("CVmsLibDlg::ReloadComboBoxes", "start. System - [%s]", systemType);
	sUserID = pFrame->GetCurrentUserID();
	if (systemType.CompareNoCase("EMAS") == 0) {
		LoadEwayList(sUserID, &aTableEWAY_CODE_LAB);
	}
	else if (systemType.CompareNoCase("EMAS Arterial") == 0) {
		LoadEacList(sUserID, &aTableEAC_ID_DESC);
	}
	else if (systemType.CompareNoCase("PGS") == 0) {
		LoadPgsList(sUserID, &aTablePGS_AREA_DESC);
	}

	m_sCurrentSelLocation = GetSelectedName(m_expressway_type);
	lCurrentSelExpressway = GetExpresswayTypeCode(m_sCurrentSelSystem, m_sCurrentSelLocation);

	LoadEquipmentList(systemType, m_bShowAll, lCurrentSelExpressway);
	m_sCurrentSelVMS = GetSelectedName(m_Equip);

	LoadCateList(m_sCurrentSelVMS, m_bShowAll, &aTabelCATG_CODE_LAB);
	lCurrentSelCategory = GetSelectedCategory();

	LoadTemplateList(m_sCurrentSelVMS, validTemplateIdList);
	m_sCurrentSelTemplate = GetSelectedName(m_template_type);

	SetEnableTemplateCombo();
}

CString CVmsLibDlg::GetSelectedName(CComboBox& combo)
{
	int index = combo.GetCurSel();
	CString name = "";
	if (index >= 0)
	{
		combo.GetLBText(index, name);
	}

	return name;
}

void CVmsLibDlg::GetTemplateIdList(CStringArray& aList)
{
	GetTemplateIdList(m_sCurrentSelVMS, aList);
}

void CVmsLibDlg::ResetTemplateList()
{
	m_template_type.ResetContent();
}

CString CVmsLibDlg::GetExpresswayName(long lSelExpressway)
{
	CString sResult = "";
	int iSize = aTableEWAY_CODE_LAB.GetSize();
	for (int i = 0; i < iSize; i++) {
		stEway_Config_VMS_Lib = aTableEWAY_CODE_LAB[i];
		long EWAY_CODE = stEway_Config_VMS_Lib.lEWAY_CODE;
		CString sEWAY_LAB = stEway_Config_VMS_Lib.sEWAY_LAB;
		if (EWAY_CODE == lSelExpressway) {
			sResult = sEWAY_LAB;
			break;
		}
	}
	return sResult;
}

CString CVmsLibDlg::GetEacName(long lSelEac)
{
	CString sResult = "";
	int iSize = aTableEAC_ID_DESC.GetSize();
	for (int i = 0; i < iSize; i++) {
		stEac_Config_VMS_Lib = aTableEAC_ID_DESC[i];
		long EAC_CODE = stEac_Config_VMS_Lib.lEAC_CODE;
		CString sEAC_DESC = stEac_Config_VMS_Lib.sEAC_DESC;
		if (EAC_CODE == lSelEac) {
			sResult = sEAC_DESC;
			break;
		}
	}
	return sResult;
}

CString CVmsLibDlg::GetCategoryName(long lSelCategory)
{
	CString sResult = "";
	int iSize = aTabelCATG_CODE_LAB.GetSize();
	for (int i = 0; i < iSize; i++) {
		stVMSMsgCateStruct = aTabelCATG_CODE_LAB[i];
		long lCATEGORY_LABEL = stVMSMsgCateStruct.lCATEGORY_LABEL;
		CString sCATEGORY_NAME = stVMSMsgCateStruct.sCATEGORY_NAME;
		if (lCATEGORY_LABEL == lSelCategory) {
			sResult = sCATEGORY_NAME;
			break;
		}
	}
	return sResult;
}

void CVmsLibDlg::GetPictgmImgList(CImageList* m_ImageListTmp, int iW, int iH)
{
	CBitmap*    pImage = NULL;
	HBITMAP     hBitmap = NULL;
	HPALETTE    hPal = NULL;
	HDC			hMemDC = NULL;
	HGDIOBJ		hOldObj = NULL;

	CFile		ImgFile;
	CString		strPath, sDimension;
	int			nWidth, nHeight;
	int i;
	int iImageNumber;

	aPictogramData.Copy(*(pFrame->m_Globe.RetrievePictogramData("EMAS", "VMS")));
	iImageNumber = aPictogramData.GetSize();
	m_ImageListTmp->Create(iW, iH, ILC_COLOR24, 0, 1);
	// set the size of the image list
	m_ImageListTmp->SetImageCount(iImageNumber);

	// make the image list
	for(i = 0; i < iImageNumber; i++)
	{
		CDib		dib;
		// load the bitmap
		strPath = aPictogramData[i].sPath;

		try {
			if (m_ImageArea.IsBmpFile(strPath) == GOOD_PIC) {
				ImgFile.Open(strPath, CFile::modeRead);
				if (dib.Read(ImgFile) == 0)
				{
					throw CString("Failed to load bitmap file:" + strPath);
				}

				ImgFile.Close();

				// borrow our dib header to create our thumbnail bitmap
				nWidth = dib.m_pBMI->bmiHeader.biWidth;
				nHeight = dib.m_pBMI->bmiHeader.biHeight;
				dib.m_pBMI->bmiHeader.biWidth = iW;
				dib.m_pBMI->bmiHeader.biHeight = iH;

				sDimension.Format("%d x %d", nHeight, nWidth);
				aPictogramData[i].sDimension = sDimension;

				// create thumbnail bitmap section
				hBitmap = ::CreateDIBSection(NULL,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						NULL,
						NULL,
						0);

				// restore dib header
				dib.m_pBMI->bmiHeader.biWidth = nWidth;
				dib.m_pBMI->bmiHeader.biHeight = nHeight;

				// select thumbnail bitmap into screen dc
				hMemDC = ::CreateCompatibleDC(NULL);
				hOldObj = ::SelectObject(hMemDC, hBitmap);

				// grayscale image, need palette
				if(dib.m_pPalette != NULL)
				{
					hPal = ::SelectPalette(hMemDC, (HPALETTE)dib.m_pPalette->GetSafeHandle(), FALSE);
					::RealizePalette(hMemDC);
				}

				// set stretch mode
				::SetStretchBltMode(hMemDC, COLORONCOLOR);

				// populate the thumbnail bitmap bits
				::StretchDIBits(hMemDC, 0, 0,
						iW, iH,
						0, 0,
						dib.m_pBMI->bmiHeader.biWidth,
						dib.m_pBMI->bmiHeader.biHeight,
						dib.m_pBits,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						SRCCOPY);

				// restore DC object
				::SelectObject(hMemDC, hOldObj);

				// restore DC palette
				if(dib.m_pPalette != NULL)
					::SelectPalette(hMemDC, (HPALETTE)hPal, FALSE);

				// clean up
				::DeleteObject(hMemDC);

				// attach the thumbnail bitmap handle to an CBitmap object
				pImage = new CBitmap();
				pImage->Attach(hBitmap);

				// add bitmap to our image list
				m_ImageListTmp->Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch (CString&  ex) {
			Log.Error("CVmsLibDlg::GetPictgmImgList()", ex);
			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageListTmp->Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CVmsLibDlg::GetPictgmImgList_STSVMS(CImageList* m_ImageListTmp, int iW, int iH)
{
	CBitmap*    pImage = NULL;
	HBITMAP     hBitmap = NULL;
	HPALETTE    hPal = NULL;
	HDC			hMemDC = NULL;
	HGDIOBJ		hOldObj = NULL;

	CFile		ImgFile;
	CDib		dib;
	CString		strPath, sDimension;
	int			nWidth, nHeight;
	int i;
	int iImageNumber;

	aSTPicSVMSData.Copy(pFrame->m_Globe.aSTPicSVMSData);

	iImageNumber = aSTPicSVMSData.GetSize();
	m_ImageListTmp->Create(iW, iH, ILC_COLOR24, 0, 1);
	// set the size of the image list
	m_ImageListTmp->SetImageCount(iImageNumber);

	// make the image list
	for(i = 0; i < iImageNumber; i++)
	{
		// load the bitmap
		strPath = aSTPicSVMSData[i].sPath;

		try {
			if (m_ImageArea.IsBmpFile(strPath) == GOOD_PIC) {
				ImgFile.Open(strPath, CFile::modeRead);
				if (dib.Read(ImgFile) == 0)
				{
					throw CString("Failed to load bitmap file:" + strPath);
				}

				ImgFile.Close();

				// borrow our dib header to create our thumbnail bitmap
				nWidth = dib.m_pBMI->bmiHeader.biWidth;
				nHeight = dib.m_pBMI->bmiHeader.biHeight;
				dib.m_pBMI->bmiHeader.biWidth = iW;
				dib.m_pBMI->bmiHeader.biHeight = iH;

				sDimension.Format("%d x %d", nHeight, nWidth);
				aSTPicSVMSData[i].sDimension = sDimension;

				// create thumbnail bitmap section
				hBitmap = ::CreateDIBSection(NULL,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						NULL,
						NULL,
						0);

				// restore dib header
				dib.m_pBMI->bmiHeader.biWidth = nWidth;
				dib.m_pBMI->bmiHeader.biHeight = nHeight;

				// select thumbnail bitmap into screen dc
				hMemDC = ::CreateCompatibleDC(NULL);
				hOldObj = ::SelectObject(hMemDC, hBitmap);

				// grayscale image, need palette
				if(dib.m_pPalette != NULL)
				{
					hPal = ::SelectPalette(hMemDC, (HPALETTE)dib.m_pPalette->GetSafeHandle(), FALSE);
					::RealizePalette(hMemDC);
				}

				// set stretch mode
				::SetStretchBltMode(hMemDC, COLORONCOLOR);

				// populate the thumbnail bitmap bits
				::StretchDIBits(hMemDC, 0, 0,
						iW, iH,
						0, 0,
						dib.m_pBMI->bmiHeader.biWidth,
						dib.m_pBMI->bmiHeader.biHeight,
						dib.m_pBits,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						SRCCOPY);

				// restore DC object
				::SelectObject(hMemDC, hOldObj);

				// restore DC palette
				if(dib.m_pPalette != NULL)
					::SelectPalette(hMemDC, (HPALETTE)hPal, FALSE);

				// clean up
				::DeleteObject(hMemDC);

				// attach the thumbnail bitmap handle to an CBitmap object
				pImage = new CBitmap();
				pImage->Attach(hBitmap);

				// add bitmap to our image list
				m_ImageListTmp->Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch(CString& ex) {
			Log.Error("CVmsLibDlg::GetPictgmImgList_STSVMS()", ex);
			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageListTmp->Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CVmsLibDlg::GetPictgmImgList_STBVMS(CImageList* m_ImageListTmp, int iW, int iH)
{
	CBitmap*    pImage = NULL;
	HBITMAP     hBitmap = NULL;
	HPALETTE    hPal = NULL;
	HDC			hMemDC = NULL;
	HGDIOBJ		hOldObj = NULL;

	CFile		ImgFile;
	CDib		dib;
	CString		strPath, sDimension ;
	int			nWidth, nHeight;
	int i;
	int iImageNumber;

	aSTPicBVMSData.Copy(pFrame->m_Globe.aSTPicBVMSData);

	iImageNumber = aSTPicBVMSData.GetSize();
	m_ImageListTmp->Create(iW, iH, ILC_COLOR24, 0, 1);
	// set the size of the image list
	m_ImageListTmp->SetImageCount(iImageNumber);

	// make the image list
	for(i = 0; i < iImageNumber; i++)
	{
		// load the bitmap
		strPath = aSTPicBVMSData[i].sPath;

		try {
			if (m_ImageArea.IsBmpFile(strPath) == GOOD_PIC) {
				ImgFile.Open(strPath, CFile::modeRead);
				if (dib.Read(ImgFile) == 0)
				{
					throw CString("Failed to load bitmap file:" + strPath);
				}

				ImgFile.Close();

				// borrow our dib header to create our thumbnail bitmap
				nWidth = dib.m_pBMI->bmiHeader.biWidth;
				nHeight = dib.m_pBMI->bmiHeader.biHeight;
				dib.m_pBMI->bmiHeader.biWidth = iW;
				dib.m_pBMI->bmiHeader.biHeight = iH;

				sDimension.Format("%d x %d", nHeight, nWidth);
				aSTPicBVMSData[i].sDimension = sDimension;

				// create thumbnail bitmap section
				hBitmap = ::CreateDIBSection(NULL,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						NULL,
						NULL,
						0);

				// restore dib header
				dib.m_pBMI->bmiHeader.biWidth = nWidth;
				dib.m_pBMI->bmiHeader.biHeight = nHeight;

				// select thumbnail bitmap into screen dc
				hMemDC = ::CreateCompatibleDC(NULL);
				hOldObj = ::SelectObject(hMemDC, hBitmap);

				// grayscale image, need palette
				if(dib.m_pPalette != NULL)
				{
					hPal = ::SelectPalette(hMemDC, (HPALETTE)dib.m_pPalette->GetSafeHandle(), FALSE);
					::RealizePalette(hMemDC);
				}

				// set stretch mode
				::SetStretchBltMode(hMemDC, COLORONCOLOR);

				// populate the thumbnail bitmap bits
				::StretchDIBits(hMemDC, 0, 0,
						iW, iH,
						0, 0,
						dib.m_pBMI->bmiHeader.biWidth,
						dib.m_pBMI->bmiHeader.biHeight,
						dib.m_pBits,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						SRCCOPY);

				// restore DC object
				::SelectObject(hMemDC, hOldObj);

				// restore DC palette
				if(dib.m_pPalette != NULL)
					::SelectPalette(hMemDC, (HPALETTE)hPal, FALSE);

				// clean up
				::DeleteObject(hMemDC);

				// attach the thumbnail bitmap handle to an CBitmap object
				pImage = new CBitmap();
				pImage->Attach(hBitmap);

				// add bitmap to our image list
				m_ImageListTmp->Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch (CString& ex)
		{
			Log.Error("CVmsLibDlg::GetPictgmImgList_STBVMS()", ex);
			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageListTmp->Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CVmsLibDlg::GetPictgmImgList_STEVMS(CImageList* m_ImageListTmp, int iW, int iH)    //WangDa added for WVT version
{
	CBitmap*    pImage = NULL;
	HBITMAP     hBitmap = NULL;
	HPALETTE    hPal = NULL;
	HDC			hMemDC = NULL;
	HGDIOBJ		hOldObj = NULL;

	CFile		ImgFile;
	CDib		dib;
	CString		strPath, sDimension ;
	int			nWidth, nHeight;
	int i;
	int iImageNumber;

	aSTPicEVMSData.Copy(pFrame->m_Globe.aSTPicEVMSData);

	iImageNumber = aSTPicEVMSData.GetSize();
	m_ImageListTmp->Create(iW, iH, ILC_COLOR24, 0, 1);
	// set the size of the image list
	m_ImageListTmp->SetImageCount(iImageNumber);

	// make the image list
	for(i = 0; i < iImageNumber; i++)
	{
		// load the bitmap
		strPath = aSTPicEVMSData[i].sPath;

		try {
			if (m_ImageArea.IsBmpFile(strPath) == GOOD_PIC) {
				ImgFile.Open(strPath, CFile::modeRead);
				if (dib.Read(ImgFile) == 0)
				{
					throw CString("Failed to load bitmap file:" + strPath);
				}

				ImgFile.Close();

				// borrow our dib header to create our thumbnail bitmap
				nWidth = dib.m_pBMI->bmiHeader.biWidth;
				nHeight = dib.m_pBMI->bmiHeader.biHeight;
				dib.m_pBMI->bmiHeader.biWidth = iW;
				dib.m_pBMI->bmiHeader.biHeight = iH;

				sDimension.Format("%d x %d", nHeight, nWidth);
				aSTPicEVMSData[i].sDimension = sDimension;

				// create thumbnail bitmap section
				hBitmap = ::CreateDIBSection(NULL,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						NULL,
						NULL,
						0);

				// restore dib header
				dib.m_pBMI->bmiHeader.biWidth = nWidth;
				dib.m_pBMI->bmiHeader.biHeight = nHeight;

				// select thumbnail bitmap into screen dc
				hMemDC = ::CreateCompatibleDC(NULL);
				hOldObj = ::SelectObject(hMemDC, hBitmap);

				// grayscale image, need palette
				if(dib.m_pPalette != NULL)
				{
					hPal = ::SelectPalette(hMemDC, (HPALETTE)dib.m_pPalette->GetSafeHandle(), FALSE);
					::RealizePalette(hMemDC);
				}

				// set stretch mode
				::SetStretchBltMode(hMemDC, COLORONCOLOR);

				// populate the thumbnail bitmap bits
				::StretchDIBits(hMemDC, 0, 0,
						iW, iH,
						0, 0,
						dib.m_pBMI->bmiHeader.biWidth,
						dib.m_pBMI->bmiHeader.biHeight,
						dib.m_pBits,
						dib.m_pBMI,
						DIB_RGB_COLORS,
						SRCCOPY);

				// restore DC object
				::SelectObject(hMemDC, hOldObj);

				// restore DC palette
				if(dib.m_pPalette != NULL)
					::SelectPalette(hMemDC, (HPALETTE)hPal, FALSE);

				// clean up
				::DeleteObject(hMemDC);

				// attach the thumbnail bitmap handle to an CBitmap object
				pImage = new CBitmap();
				pImage->Attach(hBitmap);

				// add bitmap to our image list
				m_ImageListTmp->Replace(i, pImage, NULL);

				delete pImage;
			}
			else 
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch (CString& ex)
		{
			Log.Error("CVmsLibDlg::GetPictgmImgList_STEVMS()", ex);
			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageListTmp->Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CVmsLibDlg::RecordModification()
{
	int iSize = aVmsLibUpdatedRecord.GetSize();
	for (int i = 0; i < iSize; i++) {
		if ((m_sCurrentSelVMS == aVmsLibUpdatedRecord[i].sEquipment) &&
				(lCurrentSelExpressway == aVmsLibUpdatedRecord[i].lExpressway) &&
				(lCurrentSelCategory == aVmsLibUpdatedRecord[i].lCategory))
		{
			aVmsLibUpdatedRecord[i].bModified = TRUE;
			break;
		}
	}
}

/**
 * @brief check whether new data should be read from OI
 *
 * @depend m_sCurrentSelVMS
 * @depend lCurrentSelExpressway
 * @depend lCurrentSelCategory
 * @depend aVmsLibUpdatedRecord
 *
 * @notes if there is change in current buffer for this specific equip/eway/cate combo
 * @notes, retrieving data is not allowed
 * @notes otherwise, retrieving data is always required
 *
 * @return TRUE if retrieving data from OIE is required
 * @return FALSE if not required to retrieve data from OIE
 */
BOOL CVmsLibDlg::IsNewVmsMsgLibData()
{
	int iSize = aVmsLibUpdatedRecord.GetSize();
	for (int i = 0; i < iSize; i++) {
		CString a = m_sCurrentSelVMS;
		long b = lCurrentSelExpressway;
		long c = lCurrentSelCategory;

		CString aa = aVmsLibUpdatedRecord[i].sEquipment;
		long bb = aVmsLibUpdatedRecord[i].lExpressway;
		long cc = aVmsLibUpdatedRecord[i].lCategory;
		if ((m_sCurrentSelVMS == aVmsLibUpdatedRecord[i].sEquipment) &&
				(lCurrentSelExpressway == aVmsLibUpdatedRecord[i].lExpressway) &&
				(lCurrentSelCategory == aVmsLibUpdatedRecord[i].lCategory))
			return FALSE;
	}
	return TRUE;
}

/**
 * @brief Record that the data has been updated from OIE for current selection (eway/vms/cate)
 *
 * @depend m_sCurrentSelVMS
 * @depend lCurrentSelExpressway
 * @depend lCurrentSelCategory
 * @depend aVmsLibUpdatedRecord
 * @post a new record is added to aVmsLibUpdatedRecord
 *
 * @details a new record of current selection is added to aVmsLibUpdatedRecord
 */
void CVmsLibDlg::RecordNewDataInBuffer()
{
	stUpdate.sEquipment = m_sCurrentSelVMS;
	stUpdate.lExpressway = lCurrentSelExpressway;
	stUpdate.lCategory = lCurrentSelCategory;
	stUpdate.bModified = FALSE;
	aVmsLibUpdatedRecord.Add(stUpdate);
}

void CVmsLibDlg::LoadEquipmentList(CString systemType, BOOL showAll, short eway_code)
{
	Log.TraceFormat("CVmsLibDlg::LoadEquipmentList", "start. System - [%s], EwayCode - [%d]", systemType, eway_code);
	if (systemType.IsEmpty())
	{
		m_Equip.ResetContent();
		m_TabCtl.SelectTab(0);
		return;
	}

	m_Equip.ResetContent();
	m_TabCtl.SelectTab(0);
	if (eway_code == DEFAULT_EWAY_CODE || showAll)
	{
		for (int i=1; i<iTotalVmsLib; i++)
		{
			if ((systemType.CompareNoCase(stVmsLib[i].sSystem) == 0) && !CheckDuplicatedEquipment(stVmsLib[i].sName))
			{
				m_Equip.AddString(stVmsLib[i].sName);
			}
		}
	}
	else
	{
		for (int i=1; i<iTotalVmsLib; i++)
		{
			if (systemType.CompareNoCase(stVmsLib[i].sSystem) == 0 
				&& IsInTheList_VMS(stVmsLib[i].sName) 
				&& !CheckDuplicatedEquipment(stVmsLib[i].sName))
			{
				m_Equip.AddString(stVmsLib[i].sName);
			}
		}
	}
}

bool CVmsLibDlg::CheckDuplicatedEquipment(CString eqtType)
{
	CString equptTypeStr;

	for (int i=0;i < m_Equip.GetCount();i++)
	{
		m_Equip.GetLBText(i, equptTypeStr);

		if (equptTypeStr.CompareNoCase(eqtType)==0)
		{
			return true;
		}
	}

	return false;
}

CString CVmsLibDlg::GetSystemFromEqtName(CString eqtName)
{
	for (int i = 1; i < iTotalVmsLib; ++i)
	{
		if (eqtName == stVmsLib[i].sName)
			return stVmsLib[i].sSystem;
	}
	return "";
}

void CVmsLibDlg::LoadEwayList(CString userId, CArray<CGlobeVar::ST_Eway_Config_VMS_Lib, CGlobeVar::ST_Eway_Config_VMS_Lib>* list)
{
	Log.TraceFormat("CVmsLibDlg::LoadEwayList", "start. UserId - [%s]", userId);
	int i, iSize;
	list->RemoveAll();

	// read data from OIE
	if (pFrame->m_OIVmsLibConfig.GetEway_Config_VMS_Lib(userId, list) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "Expressway list load failed ! ";
		ErrorDlg.DoModal();
	}

	// add an "ALL" type
	CGlobeVar::ST_Eway_Config_VMS_Lib stEway_Config_VMS_Lib;
	stEway_Config_VMS_Lib.sEWAY_LAB = "ALL";
	stEway_Config_VMS_Lib.lEWAY_CODE = -1;
	list->InsertAt(0, stEway_Config_VMS_Lib);

	// add into dropdown list
	m_expressway_type.ResetContent();
	iSize = list->GetSize();
	for (i = 0; i < iSize; i++) {
		m_expressway_type.AddString(list->GetAt(i).sEWAY_LAB);
	}

	CStringArray aEwayList;
	CString sEwayList;
	for (i = 0; i < list->GetSize(); i++)
	{
		aEwayList.Add(list->GetAt(i).sEWAY_LAB);
	}

	StringUtil::Join(sEwayList, '\n', aEwayList);
	Log.TraceFormat("CVmsLibDlg::LoadEwayList", "end. List:\n%s", sEwayList);
}

void CVmsLibDlg::LoadEacList(CString userId, CArray<CGlobeVar::ST_Eac_Config_VMS_Lib, CGlobeVar::ST_Eac_Config_VMS_Lib>* list)
{
	Log.TraceFormat("CVmsLibDlg::LoadEacList", "start. UserId - [%s]", userId);
	int i, iSize;
	list->RemoveAll();

	// read data from OIE
	if (pFrame->m_OIVmsLibConfig.GetEac_Config_VMS_Lib(userId, list) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "Corridor list load failed ! ";
		ErrorDlg.DoModal();
	}

	// add an "ALL" type
	if (pApp->nCurrentWorkMode == PLATFORM_MODE)
	{
		CGlobeVar::ST_Eac_Config_VMS_Lib stEac_Config_VMS_Lib;
		stEac_Config_VMS_Lib.sEAC_DESC = "ALL";
		stEac_Config_VMS_Lib.lEAC_CODE = -1;
		list->InsertAt(0, stEac_Config_VMS_Lib);
	}

	// add into dropdown list
	m_expressway_type.ResetContent();
	iSize = list->GetSize();
	for (i = 0; i < iSize; i++) {
		m_expressway_type.AddString(list->GetAt(i).sEAC_DESC);
	}

	CStringArray aEacList;
	CString sEacList;
	for (i = 0; i < list->GetSize(); i++)
	{
		aEacList.Add(list->GetAt(i).sEAC_DESC);
	}

	StringUtil::Join(sEacList, '\n', aEacList);
	Log.TraceFormat("CVmsLibDlg::LoadEacList", "end. List:\n%s", sEacList);
}

void CVmsLibDlg::LoadPgsList(CString userId, CArray<CGlobeVar::ST_Pgs_Area_Config_VMS_Lib, CGlobeVar::ST_Pgs_Area_Config_VMS_Lib>* list)
{
	Log.TraceFormat("CVmsLibDlg::LoadPgsList", "start. UserId - [%s]", userId);
	int i, iSize;
	list->RemoveAll();

	// read data from OIE
	if (pFrame->m_OIVmsLibConfig.GetPgs_Config_VMS_Lib(userId, list) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg = "PGS area list load failed ! ";
		ErrorDlg.DoModal();
	}

	// add an "ALL" type
	if (pApp->nCurrentWorkMode == PLATFORM_MODE)
	{
		CGlobeVar::ST_Pgs_Area_Config_VMS_Lib stPgs_Config_VMS_Lib;
		stPgs_Config_VMS_Lib.sPGS_AREA_NAME = "ALL";
		stPgs_Config_VMS_Lib.lPGS_AREA_CODE = -1;
		list->InsertAt(0, stPgs_Config_VMS_Lib);
	}

	// add into dropdown list
	m_expressway_type.ResetContent();
	iSize = list->GetSize();
	for (i = 0; i < iSize; i++) {
		m_expressway_type.AddString(list->GetAt(i).sPGS_AREA_NAME);
	}

	CStringArray aPgsList;
	CString sPgsList;
	for (i = 0; i < list->GetSize(); i++)
	{
		aPgsList.Add(list->GetAt(i).sPGS_AREA_NAME);
	}

	StringUtil::Join(sPgsList, '\n', aPgsList);
	Log.TraceFormat("CVmsLibDlg::LoadPgsList", "end. List:\n%s", sPgsList);
}
void CVmsLibDlg::LoadCateList(CString vmsType, BOOL showAll, CArray<CGlobeVar::ST_VMSMsgCateStruct, CGlobeVar::ST_VMSMsgCateStruct>* list)
{
	Log.TraceFormat("CVmsLibDlg::LoadCateList", "start. Type - [%s], ShowAll - [%s]", vmsType, StringUtil::toString(showAll));
	if (vmsType.IsEmpty())
	{
		list->RemoveAll();
		m_category_type.ResetContent();
		return;
	}

	// read data from OIE
	list->RemoveAll();
	if (pFrame->m_OIVmsLibConfig.GetConfig_VmsMsgCate(list) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg   = "Category list load failed ! ";
		ErrorDlg.DoModal();
	}

	int i;
	int iSize = list->GetSize();
	m_category_type.ResetContent();
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			for (i = 0; i < iSize; i++)
			{
				if(IsInTheList_Cate(vmsType, list->GetAt(i).lCATEGORY_LABEL)
					|| showAll)
				{
					m_category_type.AddString(list->GetAt(i).sCATEGORY_NAME);
				}
			}
			break;

		case FALLBACK_MODE:
			for (i = 0; i < iSize; i++)
			{
				m_category_type.AddString(list->GetAt(i).sCATEGORY_NAME);
			}
			break;
	}
}

void CVmsLibDlg::GetTemplateIdList(CString equipType, CStringArray& aList)
{
	vms::getTemplateIdList(equipType, aList);
}

void CVmsLibDlg::LoadTemplateList(CString equipType, std::vector<CString> list)
{
	Log.TraceFormat("CVmsLibDlg::LoadTemplateList", "start. Type - [%s], list count - [%d]", equipType, list.size());
	if (equipType.IsEmpty())
	{
		Log.Trace("CVmsLibDlg::LoadTemplateList", "start. EquipmentType empty");
		m_template_type.ResetContent();
		return;
	}

	m_template_type.ResetContent();
	CStringArray aList;
	if(list.empty() || list.size() <= 0){
		vms::getTemplateList(equipType, aList);
	}
	else{
		vms::getTemplateList(equipType, list, aList);
	}

	int a = aList.GetSize();

	Log.TraceFormat("CVmsLibDlg::LoadTemplateList(CString equipType)", "Equipment type - [%s], Template count - [%d]", equipType, aList.GetSize());

	for (int i = 0; i < aList.GetSize(); ++i)
	{
		m_template_type.AddString(aList.GetAt(i));
	}

	m_template_type.SetCurSel(0);
}

/**
 * @brief Load eway/vms/category based on eway code from lCurrentSelExpressway
 *
 * @depend lCurrentExpressway
 *
 * @post aTabelEwayVMSCate stores the data retrieved from OIE
 */
void CVmsLibDlg::LoadEwayVMSCateList(CString systemType, short eway_code, CArray<CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct>* list)
{
	Log.TraceFormat("CVmsLibDlg::LoadEwayVMSCateList", "System - [%s], EwayCode - [%d]", systemType, eway_code);
	if (systemType.IsEmpty() || eway_code == DEFAULT_EWAY_CODE)
	{
		list->RemoveAll();
		return;
	}

	CArray <CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct> cateList;
	cateList.RemoveAll();
	if (pFrame->m_OIVmsLibConfig.GetConfig_EwayVmsCate(eway_code, &cateList) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Library Configuration";
		ErrorDlg.m_sMsg   = "Eway VMS Category list load failed ! ";
		ErrorDlg.DoModal();
	}
	else
	{
		std::vector<CString> vmsTypeList;
		for (int i = 0; i < cateList.GetSize(); i++)
		{
			if (!StringUtil::Contains(vmsTypeList, cateList[i].sVMS_TYPE))
			{
				vmsTypeList.push_back(cateList[i].sVMS_TYPE);
			}
		}
		
		CString msg;
		StringUtil::Join(msg, "\n", vmsTypeList);
		Log.TraceFormat("CVmsLibDlg::LoadEwayVMSCateList", "%d\n%s", vmsTypeList.size(), msg);
	}

	FilterVmsCateList(systemType, cateList);
	list->Copy(cateList);
}

void CVmsLibDlg::FilterVmsCateList(CString systemType, CArray <CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct>& list)
{
	CArray <CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct> temp;
	temp.RemoveAll();
	int iSize = list.GetSize();
	for (int i = 0; i < iSize; i++) {
		CString vms = list[i].sVMS_TYPE;

		if (systemType.CompareNoCase("PGS") == 0) {
			if((vms.CompareNoCase("VMS1") == 0) 
					|| (vms.CompareNoCase("VMS2") == 0)){
				temp.Add(list[i]);
				continue;
			}
		}

		if (systemType.CompareNoCase("EMAS Arterial") == 0) {
			if((vms.CompareNoCase("RVMS") == 0) 
					|| (vms.CompareNoCase("CVMS") == 0)){
				temp.Add(list[i]);
				continue;
			}
		}

		if (systemType.CompareNoCase("EMAS") == 0) {
			if((vms.CompareNoCase("RVMS") != 0) 
					&& (vms.CompareNoCase("CVMS") != 0)
					&& (vms.CompareNoCase("VMS1") != 0)
					&& (vms.CompareNoCase("VMS2") != 0))
			{
				temp.Add(list[i]);
				continue;
			}
		}

		if (systemType.CompareNoCase("") == 0) {
			temp.Add(list[i]);
		}
	}
	list.RemoveAll();
	list.FreeExtra();
	list.Copy(temp);
}

BOOL CVmsLibDlg::IsInTheList_VMS(CString VMS)
{
	Log.Trace("CVmsLibDlg::IsInTheList_VMS",VMS);
	BOOL ret = false;
	int iSize = aTabelEwayVMSCate.GetSize();

	for (int i = 0; i < iSize; i++) {
		Log.TraceFormat("CVmsLibDlg::IsInTheList_VMS", "%ld|%s", aTabelEwayVMSCate[i].lEWAY_CODE, aTabelEwayVMSCate[i].sVMS_TYPE);
		if(VMS.CompareNoCase(aTabelEwayVMSCate[i].sVMS_TYPE) == 0) {
			ret = TRUE;
			break;
		}
	}

	return ret;
}

BOOL CVmsLibDlg::IsInTheList_Cate(CString VMS, long lCate)
{
	if (VMS.IsEmpty())
	{
		return FALSE;
	}

	BOOL ret =false;
	int i, iSize;
	iSize = aTabelEwayVMSCate.GetSize();

	for (i = 0; i < iSize; i++) {
		if(VMS.CompareNoCase(aTabelEwayVMSCate[i].sVMS_TYPE) == 0 && lCate == aTabelEwayVMSCate[i].lCATEGORY_LABEL)
		{
			ret = TRUE;
			break;
		}
	}
	return ret;
}

void CVmsLibDlg::OnClose()
{
	OnCancel();
}

void CVmsLibDlg::OnItemchangedList(NMHDR* pNMHDR, LRESULT* pResult)
{
	if (bKeyMove == TRUE) {
		bKeyMove = FALSE;
		OnClickList(pNMHDR, pResult);
	}
	*pResult = 0;
}

void CVmsLibDlg::OnKeydownList(NMHDR* pNMHDR, LRESULT* pResult)
{
	LV_KEYDOWN* pLVKeyDow = (LV_KEYDOWN*)pNMHDR;

	if (pLVKeyDow->wVKey == VK_UP || pLVKeyDow->wVKey == VK_DOWN) {
		bKeyMove = TRUE;
	}

	*pResult = 0;
}

void CVmsLibDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}

int CVmsLibDlg::GetPctgmLoc(unsigned short rCode)
{
	int iResult = 0;
	int i, iSize = aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aPictogramData[i].rID) {
			iResult = i;
			break;
		}
	}
	return iResult;
}

int CVmsLibDlg::GetPctgmLocEa(unsigned short rCode)
{
	int iResult = -1;
	int i, iSize = aPictogramEaData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aPictogramEaData[i].rID) {
			iResult = i;
			break;
		}
	}
	return iResult;
}

int CVmsLibDlg::GetPctgmLocEmas(unsigned short rCode)
{
	int iResult = -1;
	int i, iSize = aPictogramEmasData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aPictogramEmasData[i].rID) {
			iResult = i;
			break;
		}
	}
	return iResult;
}

int CVmsLibDlg::GetPctgmLoc_STSVMS(unsigned short rCode)
{
	int iResult = 0;
	int i, iSize = aSTPicSVMSData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aSTPicSVMSData[i].rID) {
			iResult = i;
			break;
		}
	}
	return iResult;
}

int CVmsLibDlg::GetPctgmLoc_STBVMS(unsigned short rCode)
{
	int iResult = 0;
	int i, iSize = aSTPicBVMSData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aSTPicBVMSData[i].rID) {
			iResult = i;
			break;
		}
	}
	return iResult;
}

int CVmsLibDlg::GetPctgmLoc_STEVMS(unsigned short rCode)      //WangDa added for WVT version
{
	int iResult = 0;
	int i, iSize = aSTPicEVMSData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == aSTPicEVMSData[i].rID) {
			iResult = i;
			break;
		}
	}
	return iResult;
}

BOOL CVmsLibDlg::OnHelpInfo(HELPINFO* pHelpInfo)
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND
			hwnd=
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH,
					HH_DISPLAY_TOPIC,
					NULL);

		hwnd =
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/VMS library/Configuration.htm",
					HH_DISPLAY_TOPIC,
					NULL) ;
	}

	return(TRUE);
}

void CVmsLibDlg::OnTimer(UINT nIDEvent)
{
	SetCapture();
	BeginWaitCursor();

	if (m_progress.GetPos() == TIME_OUT_INTERVAL/1000)
	{
		ReleaseCapture();
		EndWaitCursor();

		if (m_pWorkerThread != NULL) {
			WORD rt = WaitForSingleObject(m_pWorkerThread->m_hThread, 1000);
			iThreadRetVal = 99;
		}

		KillTimer(0);

		m_Log.InsertIPLog(_T("CVmsLibDlg::OnOK"), _T("VMS messages update worker thread time out "));
	}
	else
	{
		m_progress.OffsetPos(1);
	}

	CDialog::OnTimer(nIDEvent);
}

void CVmsLibDlg::PeekMessageLoop()
{
	MSG msg;
	while (PeekMessage(&msg, NULL, NULL, NULL, PM_REMOVE)) {
		TranslateMessage(&msg);
		DispatchMessage(&msg);
	}
}

void CVmsLibDlg::WaitForThreadToTerminate(HANDLE hThread)
{
	m_pWorkerThread->m_bAutoDelete = FALSE;
	::ResumeThread(hThread);
	DWORD dwRet;
	do {
		dwRet = ::MsgWaitForMultipleObjects(1, &hThread, FALSE,
				INFINITE, QS_ALLINPUT);

		if (dwRet != WAIT_OBJECT_0) {
			PeekMessageLoop();
		}
	} while ((dwRet != WAIT_OBJECT_0) && (dwRet != WAIT_FAILED) & (iThreadRetVal !=99));
	delete m_pWorkerThread;
	m_pWorkerThread = NULL;

	if (dwRet == WAIT_OBJECT_0)
		m_Log.InsertIPLog(_T("CVmsLibDlg::WaitForThreadToTerminate()"), _T("Thread terminated normally"));

	if (dwRet == WAIT_FAILED)
		m_Log.InsertIPLog(_T("CVmsLibDlg::WaitForThreadToTerminate()"), _T("Thread failed. Error code = ") + StringUtil::toString((long)::GetLastError()));
}

void CVmsLibDlg::OnSearch()
{
	RefreshList();
}

void CVmsLibDlg::OnCheckAll()
{
	if (m_bShowAll) {
		m_bShowAll = FALSE;
	}
	else {
		m_bShowAll = TRUE;
	}

	OnSelchangeExpresswayType();
}

BOOL CVmsLibDlg::IsKeywordMatch(CString msg)
{
	CString sTemp = msg;
	m_SearchString.TrimLeft();
	m_SearchString.TrimRight();
	if(!m_SearchString.IsEmpty()) {
		sTemp.MakeUpper();
		if (-1 == sTemp.Find((LPCTSTR)m_SearchString))  //not found
			return FALSE;
	}
	return TRUE; //found or search string is empty
}

/**
 * @brief Check if selected equipment is RVMS or CVMS
 * @brief If not, disable template combo box
 * @depend m_sCurrentSelVMS
 * @post template combo box is shown/hidden based on m_sCurrentSelVMS
 */
void CVmsLibDlg::SetEnableTemplateCombo()
{
	Log.TraceFormat("CVmsLibDlg::SetEnableTemplateCombo()", "VMS selection - [%s]", m_sCurrentSelVMS);

	bool bTempSupport = false;
	for(int i = 0; i < aListTempSupport.GetSize(); i++){
		if((m_sCurrentSelVMS == aListTempSupport[i].sName) &&
			((m_sCurrentSelLocation== aListTempSupport[i].sLocation) || (aListTempSupport[i].sLocation == ""))){
			bTempSupport = true;
			break;
		}
	}

	if (bTempSupport) {
		LoadTemplateList(m_sCurrentSelVMS, validTemplateIdList);
		m_template_type.ShowWindow(TRUE);
		m_templateLbl.ShowWindow(TRUE);
	}
	else {
		m_template_type.ShowWindow(FALSE);
		m_templateLbl.ShowWindow(FALSE);
	}
}

void CVmsLibDlg::OnSelchangeSystemType()
{
	m_sCurrentSelSystem = GetSelectedName(m_system_type);
	ReloadComboBoxes(m_sCurrentSelSystem);
	RefreshList();
}

void CVmsLibDlg::OnUpdatedCate() 
{
	for (int i = 0; i < aVmsLibUpdatedRecord.GetSize(); ++i)
	{
		if (aVmsLibUpdatedRecord[i].bModified == TRUE) {
			CString msg, category;
			int lTmpSelExpressway = aVmsLibUpdatedRecord[i].lExpressway;
			int lTmpSelCategory = aVmsLibUpdatedRecord[i].lCategory;
			CString sEquipment = aVmsLibUpdatedRecord[i].sEquipment;
			CString sCurrentSelCategory;

			int iSize = aTabelCATG_CODE_LAB.GetSize();
			for (int j=1; j<iSize; j++) {
				if (lTmpSelCategory == aTabelCATG_CODE_LAB[j].lCATEGORY_LABEL)
					sCurrentSelCategory = aTabelCATG_CODE_LAB[j].sCATEGORY_NAME;
			}

			msg.Format("Equipment = %s;\nLocation code = %d;\nCategory = %s",
					sEquipment, lTmpSelExpressway, sCurrentSelCategory);

			AfxMessageBox(msg);
		}
	}
}
