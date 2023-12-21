// VmsDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "VmsDefaultDlg.h"
#include "MainFrm.h"
#include "VmsUtil.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CVmsDefaultDlg dialog

CVmsDefaultDlg::CVmsDefaultDlg(CWnd* pParent /*=NULL*/)
: CControllableDialog(CVmsDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CVmsDefaultDlg)
	// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT

	iCurEquipType = -1;	//no selection
	lCurrentSelExpressway = 255; //no selection
	lCurrentSelExpresswayName = "";
	iCurSystem = 0; //EMAS
	m_Equip_Type = "";

 	ST_VMS_DEFAULT vmsDefaultItem;
// 	vmsDefaultItem.sName = _T("TID");
// 	vmsDefaultItem.iDlgID = IDD_DLG_TID_DEFAULT;
// 	vmsDefaultItem.pWnd = &m_TIDDefaultDlg;
// 	vmsDefaultItem.sSystem = _T("EMAS");
// 	vmsDefaultItem.sLocation = _T("");
// 	stVmsDefault.Add(vmsDefaultItem);
// 
// 	vmsDefaultItem.sName = _T("TMD");
// 	vmsDefaultItem.iDlgID = IDD_DLG_TMD_DEFAULT;
// 	vmsDefaultItem.pWnd = &m_TMDDefaultDlg;
// 	vmsDefaultItem.sSystem = _T("EMAS");
// 	vmsDefaultItem.sLocation = _T("");
// 	stVmsDefault.Add(vmsDefaultItem);
// 
// 	vmsDefaultItem.sName = _T("TED");
// 	vmsDefaultItem.iDlgID = IDD_DLG_TED_DEFAULT;
// 	vmsDefaultItem.pWnd = &m_TEDDefaultDlg;
// 	vmsDefaultItem.sSystem = _T("EMAS");
// 	vmsDefaultItem.sLocation = _T("");
// 	stVmsDefault.Add(vmsDefaultItem);
// 
// 	vmsDefaultItem.sName = _T("TTD");
// 	vmsDefaultItem.iDlgID = IDD_DLG_TTD_DEFAULT;
// 	vmsDefaultItem.pWnd = &m_TTDDefaultDlg;
// 	vmsDefaultItem.sSystem = _T("EMAS");
// 	vmsDefaultItem.sLocation = _T("");
// 	stVmsDefault.Add(vmsDefaultItem);

// 	vmsLibItem.sName = _T("TSD");
// 	vmsLibItem.iDlgID = IDD_DLG_TSD_DEFAULT;
// 	vmsLibItem.pWnd = &m_TSDDefaultDlg;
// 	vmsLibItem.sSystem = _T("EMAS");
// 	stVmsDefault.Add(vmsLibItem);

	vmsDefaultItem.sName = _T("ST_AVMS");                  //WangDa added for WVT version
	vmsDefaultItem.iDlgID = IDD_DLG_ST_SVMS_DEFAULT;
	vmsDefaultItem.pWnd = &m_STSVMSDefaultDlg;
	vmsDefaultItem.sSystem = _T("EMAS");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("ST_AVMS");
	vmsDefaultItem.iDlgID = IDD_DLG_ST_COLOR_VMS_DEFAULT;
	vmsDefaultItem.pWnd = &m_STColorAVMSDefaultDlg;
	vmsDefaultItem.sSystem = _T("EMAS");
	vmsDefaultItem.sLocation = _T("SGT");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("ST_TMD");                   //WangDa added for WVT version
	vmsDefaultItem.iDlgID = IDD_DLG_ST_BVMS_DEFAULT;
	vmsDefaultItem.pWnd = &m_STBVMSDefaultDlg;
	vmsDefaultItem.sSystem = _T("EMAS");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("ST_EVMS");				//WangDa
	vmsDefaultItem.iDlgID = IDD_DLG_ST_EVMS_DEFAULT;
	vmsDefaultItem.pWnd = &m_STEVMSDefaultDlg;
	vmsDefaultItem.sSystem = _T("EMAS");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("ST_EVMS");
	vmsDefaultItem.iDlgID = IDD_DLG_ST_COLOR_VMS_DEFAULT;
	vmsDefaultItem.pWnd = &m_STColorEVMSDefaultDlg;
	vmsDefaultItem.sSystem = _T("EMAS");
	vmsDefaultItem.sLocation = _T("SGT");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("TIP");
	vmsDefaultItem.iDlgID = IDD_DLG_TIP_DEFAULT;
	vmsDefaultItem.pWnd = &m_TIPDefaultDlg;
	vmsDefaultItem.sSystem = _T("EMAS");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("TEP");
	vmsDefaultItem.iDlgID = IDD_DLG_TEP_DEFAULT;
	vmsDefaultItem.pWnd = &m_TEPDefaultDlg;
	vmsDefaultItem.sSystem = _T("EMAS");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("TTP");
	vmsDefaultItem.iDlgID = IDD_DLG_TTP_DEFAULT;
	vmsDefaultItem.pWnd = &m_TTPDefaultDlg;
	vmsDefaultItem.sSystem = _T("EMAS");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("RVMS");
	vmsDefaultItem.iDlgID = IDD_DLG_RVMS_DEFAULT;
	vmsDefaultItem.pWnd = &m_RVMSDefaultDlg;
	vmsDefaultItem.sSystem = _T("EA");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("CVMS");
	vmsDefaultItem.iDlgID = IDD_DLG_CVMS_DEFAULT;
	vmsDefaultItem.pWnd = &m_CVMSDefaultDlg;
	vmsDefaultItem.sSystem = _T("EA");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("VMS1");
	vmsDefaultItem.iDlgID = IDD_DLG_VMS1_DEFAULT;
	vmsDefaultItem.pWnd = &m_VMS1DefaultDlg;
	vmsDefaultItem.sSystem = _T("PGS");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);

	vmsDefaultItem.sName = _T("VMS2");
	vmsDefaultItem.iDlgID = IDD_DLG_VMS2_DEFAULT;
	vmsDefaultItem.pWnd = &m_VMS2DefaultDlg;
	vmsDefaultItem.sSystem = _T("PGS");
	vmsDefaultItem.sLocation = _T("");
	stVmsDefault.Add(vmsDefaultItem);
}

CControllableDialog* CVmsDefaultDlg::GetDefaultDlg(CString eqt, CString loc)
{
	Log.TraceFormat("CVmsDefaultDlg::GetDefaultDlg","loc-%s", loc);

	for (int i = 0; i < stVmsDefault.GetSize(); ++i)
	{
		if ((eqt == stVmsDefault[i].sName) && (loc.CompareNoCase(stVmsDefault[i].sLocation)==0))
			return stVmsDefault[i].pWnd;
	}

	return NULL;
}

void CVmsDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVmsDefaultDlg)
	DDX_Control(pDX, IDC_SYSTEM_TYPE, m_system_type);
	DDX_Control(pDX, IDC_EQUIPMENT, m_Equip);
	DDX_Control(pDX, IDC_TAB, m_TabCtl);
	DDX_Control(pDX, IDC_LIST, m_List);
	DDX_Control(pDX, IDC_EXPRESSWAY_TYPE, m_expressway_type);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CVmsDefaultDlg, CDialog)
	//{{AFX_MSG_MAP(CVmsDefaultDlg)
	ON_CBN_SELCHANGE(IDC_EQUIPMENT, OnSelchangeEquipment)
	ON_CBN_SELCHANGE(IDC_EXPRESSWAY_TYPE, OnSelchangeExpresswayType)
	ON_NOTIFY(NM_CLICK, IDC_LIST, OnClickList)
	ON_WM_CLOSE()
	ON_WM_SYSCOMMAND()
	ON_WM_HELPINFO()
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_LIST, OnItemchangedList)
	ON_NOTIFY(LVN_KEYDOWN, IDC_LIST, OnKeydownList)
ON_CBN_SELCHANGE(IDC_SYSTEM_TYPE, OnSelchangeSystemType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CVmsDefaultDlg message handlers

BOOL CVmsDefaultDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();	//*YL*

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL, (FRAME_DEFAULT_X-rc.right+rc.left)/2, (FRAME_DEFAULT_Y-rc.bottom+rc.top)/2, rc.right-rc.left,rc.bottom-rc.top, SWP_SHOWWINDOW);

	GetPictgmImgList();

	GetPictgmImgList_STSVMS();
	GetPictgmImgList_STBVMS();
	GetPictgmImgList_STEVMS();			//WangDa added for WVT version
	InitSystemList();
	InitLocationList();
	InitList();
	InitTab();

	aVmsDefaultData.RemoveAll();	//clear updating record

	GetDlgItem(IDOK)->EnableWindow(FALSE);

	bKeyMove = FALSE;	//*YL*

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CVmsDefaultDlg::InitSystemList()
{
	m_system_type.ResetContent();
	m_system_type.AddString("EMAS");
	m_system_type.AddString("EMAS Arterial");
	m_system_type.AddString("PGS");
	m_system_type.SetCurSel(0);
	OnSelchangeSystemType();
}

void CVmsDefaultDlg::InitLocationList()
{
	if (m_expressway_type.GetCount() > 0) {
		m_expressway_type.SetCurSel(0);
		OnSelchangeExpresswayType();
	}
}

void CVmsDefaultDlg::LoadEwayList()
{
	// init CArray : aTableEWAY_CODE_LAB[]
	int i, iSize;

	// read data from OIE
	aTableEWAY_CODE_LAB.RemoveAll();
	if (pFrame->m_OIVmsLibConfig.GetConfig_Eway(&aTableEWAY_CODE_LAB) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Default Message Configuration";
		ErrorDlg.m_sMsg = "Expressway list load failed ! ";
		ErrorDlg.DoModal();
	}

	// add into dropdown list
	m_expressway_type.ResetContent();
	iSize = aTableEWAY_CODE_LAB.GetSize();
	for (i = 0; i < iSize; i++) {
		m_expressway_type.AddString(aTableEWAY_CODE_LAB[i].sEWAY_LAB);
	}
}

void CVmsDefaultDlg::LoadCorridorList()
{
	int i, iSize;
	aTableEAC_ID_DESC.RemoveAll();

	// read data from OIE
	if (pFrame->m_OIVmsLibConfig.GetEac_Config_VMS_Lib(pFrame->m_Globe.sCurrentUserID, &aTableEAC_ID_DESC) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Default Message Configuration";
		ErrorDlg.m_sMsg = "Corridor list load failed ! ";
		ErrorDlg.DoModal();
	}
	m_expressway_type.ResetContent();
	iSize = aTableEAC_ID_DESC.GetSize();
	for (i = 0; i < iSize; i++) {
		m_expressway_type.AddString(aTableEAC_ID_DESC[i].sEAC_DESC);
	}
}

void CVmsDefaultDlg::LoadCMSList()
{
	int i, iSize;
	aTablePGS_AREA_DESC.RemoveAll();
		
	// read data from OIE
	if (pFrame->m_OIVmsLibConfig.GetPgs_Config_VMS_Lib(pFrame->m_Globe.sCurrentUserID, &aTablePGS_AREA_DESC) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "VMS Default Message Configuration";
		ErrorDlg.m_sMsg = "PGS area list load failed ! ";
		ErrorDlg.DoModal();
	}
	m_expressway_type.ResetContent();
	iSize = aTablePGS_AREA_DESC.GetSize();
	for (i = 0; i < iSize; i++) {
		m_expressway_type.AddString(aTablePGS_AREA_DESC[i].sPGS_AREA_NAME);
	}
}

bool CVmsDefaultDlg::CheckDuplicatedEquipment(CString eqtType)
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

void CVmsDefaultDlg::LoadEquipList()
{
	CString sSystem;
	int nIndex = m_system_type.GetCurSel();
	switch (nIndex)
	{
		case 0: //EMAS
			sSystem = "EMAS";
			break;
		case 1: //EA
			sSystem = "EA";
			break;
		case 2: //PGS
			sSystem = "PGS";
			break;
		default:
			sSystem = "";
	}

	m_Equip.ResetContent();
	for (int i = 0; i < stVmsDefault.GetSize(); i++)
	{
		if ((stVmsDefault[i].sSystem == sSystem) && (!CheckDuplicatedEquipment(stVmsDefault[i].sName)))
			m_Equip.AddString(stVmsDefault[i].sName);
	}
}

void CVmsDefaultDlg::InitList()
{
	CReportCtrl *pList = &m_List;

	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("Index, 0; Equipment ID, 100; Message, 425"));
	pList->HideHeaderColumn("Index", TRUE);
}

void CVmsDefaultDlg::InitTab()
{
	CPoint point;
	RECT rc, rc2;

	m_TabCtl.GetWindowRect(&rc);
	this->GetWindowRect(&rc2);
	point.x = rc.left - rc2.left;
	point.y = rc.top - rc2.top;
	m_TabCtl.SetTopLeftCorner(point);

	for (int i = 0; i < stVmsDefault.GetSize(); i++)
	{
		stVmsDefault[i].pWnd->Create(stVmsDefault[i].iDlgID, this);
		m_TabCtl.AddTab(stVmsDefault[i].pWnd, stVmsDefault[i].sName+stVmsDefault[i].sLocation, i);
	}

	if (m_TabCtl.GetItemCount() > 0) m_TabCtl.SelectTab(0);
}

void CVmsDefaultDlg::OnSelchangeEquipment()
{
	CString sEquip;
	CString sLoc = GetExpresswayName(lCurrentSelExpressway);

	if (sLoc.CompareNoCase("SGT") != 0)
	{
		sLoc = "";
	}

	iCurEquipType = m_Equip.GetCurSel();

	if (iCurEquipType >= 0) {
		m_Equip.GetLBText(iCurEquipType, sEquip);
		m_Equip_Type = sEquip;
		m_TabCtl.SelectTabByName(sEquip + sLoc);
		for (int i = 0; i < stVmsDefault.GetSize(); i++)
		{
			if (stVmsDefault[i].sName == sEquip)
				iCurEquipType = i;
		}
	}

	RefreshList();
}

void CVmsDefaultDlg::OnSelchangeExpresswayType()
{
	iCurEquipType = -1;	//no selection
	if (m_system_type.GetCurSel() == 0) //EMAS
	{
		int i = m_expressway_type.GetCurSel();
		int iSize = aTableEWAY_CODE_LAB.GetSize();

		lCurrentSelExpressway = 255;
		lCurrentSelExpresswayName = "";

		if ((i >= 0) && (i < iSize))
		{
			lCurrentSelExpressway = aTableEWAY_CODE_LAB[i].EWAY_CODE;
			lCurrentSelExpresswayName = aTableEWAY_CODE_LAB[i].sEWAY_NAME;
		}

		RefreshList();
	}

	if (m_system_type.GetCurSel() == 1) //EA
	{
		int i = m_expressway_type.GetCurSel();
		int iSize = aTableEAC_ID_DESC.GetSize();

		lCurrentSelExpressway = 255;

		if ((i >= 0) && (i < iSize))
		{
			lCurrentSelExpressway = aTableEAC_ID_DESC[i].lEAC_CODE;
		}

		RefreshList();
	}

	if (m_system_type.GetCurSel() == 2) //PGS
	{
		int i = m_expressway_type.GetCurSel();
		int iSize = aTablePGS_AREA_DESC.GetSize();

		lCurrentSelExpressway = 255;

		if ((i >= 0) && (i < iSize))
		{
			lCurrentSelExpressway = aTablePGS_AREA_DESC[i].lPGS_AREA_CODE;
		}

		RefreshList();
	}

	LoadEquipList();
}

CString CVmsDefaultDlg::GetExpresswayName(long lSelExpressway)
{
	CString sResult = "";
	int iSize = aTableEWAY_CODE_LAB.GetSize();
	for (int i = 0; i < iSize; i++) {
		stEWayConfigStruct = aTableEWAY_CODE_LAB[i];
		short EWAY_CODE = stEWayConfigStruct.EWAY_CODE;
		CString sEWAY_LAB = stEWayConfigStruct.sEWAY_LAB;
		if ((long)EWAY_CODE == lSelExpressway) {
			sResult = sEWAY_LAB;
			break;
		}
	}
	return sResult;
}

CString CVmsDefaultDlg::GetCorridorName(long lSelExpressway)
{
	CString sResult = "";
	int iSize = aTableEAC_ID_DESC.GetSize();
	for (int i = 0; i < iSize; i++) {
		CGlobeVar::ST_Eac_Config_VMS_Lib stCorridor;
		stCorridor = aTableEAC_ID_DESC[i];
		short EAC_CODE = stCorridor.lEAC_CODE;
		CString EAC_DESC = stCorridor.sEAC_DESC;
		if ((long)EAC_CODE == lSelExpressway) {
			sResult = EAC_DESC;
			break;
		}
	}
	return sResult;
}

CString CVmsDefaultDlg::GetPgsAreaName(long lSelExpressway)
{
	CString sResult = "";
	int iSize = aTablePGS_AREA_DESC.GetSize();
	for (int i = 0; i < iSize; i++) {
		CGlobeVar::ST_Pgs_Area_Config_VMS_Lib stArea;
		stArea = aTablePGS_AREA_DESC[i];
		short AREA_CODE = stArea.lPGS_AREA_CODE;
		CString AREA_NAME = stArea.sPGS_AREA_NAME;
		if ((long)AREA_CODE == lSelExpressway) {
			sResult = AREA_NAME;
			break;
		}
	}
	return sResult;
}

void CVmsDefaultDlg::GetPictgmImgList()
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

	aPictogramData.Copy(pFrame->m_Globe.aPictogramData);

	iImageNumber = aPictogramData.GetSize();

	m_ImageList.Create(PIC_IN_LIST_WIDTH, PIC_IN_LIST_HEIGHT, ILC_COLOR24, 0, 1);

	// set the size of the image list
	m_ImageList.SetImageCount(iImageNumber);

	// make the image list
	for(i = 0; i < iImageNumber; i++)
	{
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
				dib.m_pBMI->bmiHeader.biWidth = PIC_IN_LIST_WIDTH;
				dib.m_pBMI->bmiHeader.biHeight = PIC_IN_LIST_HEIGHT;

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
						PIC_IN_LIST_WIDTH, PIC_IN_LIST_HEIGHT,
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
				m_ImageList.Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch(CString& ex) {
			Log.Error("CVmsDefaultDlg::GetPictgmImgList()", ex);

			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageList.Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

static CString ConvertToEaUserFriendlyFormat(CString msg)
{
	CStringArray list;
	StringUtil::Split(msg, vms::getTokenDelimiter(), list);
	if (list.GetSize() == 9)
	{
		CString res = list.GetAt(8);
		res.TrimLeft();
		res.TrimRight();
		return res;
	}
	else
		return msg;
}

static CString ConvertToPgsUserFriendlyFormat(CString msg)
{
	CStringArray list;
	StringUtil::Split(msg, vms::getTokenDelimiter(), list);
	if (list.GetSize() == 13)
	{
		CString res = list.GetAt(12);
		res.TrimLeft();
		res.TrimRight();
		return res;
	}
	else
		return msg;
}

void CVmsDefaultDlg::RefreshList()
{
	int a, b, i, iSize;
	CReportCtrl *pList = &m_List;

	//EquipNoSelection();	//clear current status

	pList->DeleteAllItems();	//clear list

	if ((iCurEquipType != -1) && (lCurrentSelExpressway != 255)) {

		//get equipment name
		CString strVMSEq = stVmsDefault[iCurEquipType].sName;

		// refresh the list according to EquipmentID & sExpresswayType
		if (IsNewVmsDefaultData() == TRUE) {
			aStrList_EqtID.RemoveAll();
			aStrList_Msg.RemoveAll();
			// read data from OIE via corba
			if (pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg_By_Eway(strVMSEq, lCurrentSelExpressway, &aStrList_EqtID, &aStrList_Msg) == FALSE)
			{
				CString sEWay;
				if (iCurSystem == 0) //EMAS
					sEWay = GetExpresswayName(lCurrentSelExpressway);
				else if (iCurSystem == 1) //EA
					sEWay = GetCorridorName(lCurrentSelExpressway);
				else if (iCurSystem == 2) //PGS
					sEWay = GetPgsAreaName(lCurrentSelExpressway);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "VMS Default Message Configuration";
				ErrorDlg.m_sMsg = "VMS default messages under <" + strVMSEq + "> <" + sEWay + "> load failed ! ";
				ErrorDlg.DoModal();
			}
			else {
				a = aStrList_EqtID.GetSize();
				b = aStrList_Msg.GetSize();
				iSize = a;
				if (a > b) iSize = b;	//get the smaller one
				for (i = 0; i < iSize; i++) {
					//put into local buffer
					stData.iSystem = iCurSystem;
					stData.iEquipmentType = iCurEquipType;
					stData.lExpressway = lCurrentSelExpressway;
					stData.sEqtID = aStrList_EqtID[i];
					stData.sMsg = aStrList_Msg[i];
					stData.bModified = FALSE;
					aVmsDefaultData.Add(stData);
				}
			}
		}

		// refresh list
		iSize = aVmsDefaultData.GetSize();
		for (i = 0; i < iSize; i++) {
			CString sIdx, sEqtID, sMsg;
			if ((aVmsDefaultData[i].iEquipmentType == iCurEquipType) 
					&& (aVmsDefaultData[i].lExpressway == lCurrentSelExpressway)
					&& (aVmsDefaultData[i].iSystem == iCurSystem)) {
				sIdx.Format("%d", i);
				sEqtID = aVmsDefaultData[i].sEqtID;
				sMsg = aVmsDefaultData[i].sMsg;
				if (m_system_type.GetCurSel() == 1) //EA
					sMsg = ConvertToEaUserFriendlyFormat(sMsg);
				if (m_system_type.GetCurSel() == 2) //PGS
					sMsg = ConvertToPgsUserFriendlyFormat(sMsg);
				pList->InsertItem(0, sIdx, sEqtID, sMsg);
			}
		}
	}
}

// check whether new data should be read from OI
BOOL CVmsDefaultDlg::IsNewVmsDefaultData() //record new coming data
{
	int iSize = aVmsDefaultData.GetSize();
	for (int i = 0; i < iSize; i++) {
		if ((iCurEquipType == aVmsDefaultData[i].iEquipmentType) &&
				(lCurrentSelExpressway == aVmsDefaultData[i].lExpressway))
			return FALSE;
	}
	return TRUE;
}

void CVmsDefaultDlg::OnCancel()
{
	int i, iSize = aVmsDefaultData.GetSize();
	int iAnswer = IDNO;

	for (i = 0; i < iSize; i++) {
		if (aVmsDefaultData[i].bModified == TRUE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "VMS Default Message Configuration";
			ErrorDlg.m_sMsg = "Data has been changed, do you want to save them before close the window ?";
			ErrorDlg.nType = 2;
			iAnswer = ErrorDlg.DoModal();
			break;
		}
	}

	if (iAnswer == IDYES) OnOK();
	else CDialog::OnCancel();
}

void CVmsDefaultDlg::OnOK()
{
	if (iCurEquipType < 0)
	{
		return;
	}

	int i, iSize = aVmsDefaultData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aVmsDefaultData[i].bModified == TRUE) {
			//write data to OIE via corba

			if (pApp->m_OIVmsDefaultCfg.Modify_VMSDefMsg(
						pFrame->m_Globe.sCurrentUserID,
						aVmsDefaultData[i].sEqtID,
						aVmsDefaultData[i].sMsg) == FALSE)
			{
				CString strVMSEq = stVmsDefault[iCurEquipType].sName;
				CString sEWay = GetExpresswayName(lCurrentSelExpressway);
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "VMS Default Message Configuration";
				ErrorDlg.m_sMsg = "VMS default messages for <" + strVMSEq + "> <" + sEWay + "> <ID: " + aVmsDefaultData[i].sEqtID + "> update failed ! ";
				ErrorDlg.DoModal();
			}
		}
	}

	CDialog::OnOK();
}

void CVmsDefaultDlg::EquipSingleSelection(CString sMsg, CString equipID)
{
	Log.TraceFormat("CVmsDefaultDlg::EquipSingleSelection", "ID-%s, Msg-%s", equipID, sMsg);
	if (iCurEquipType >= 0)
	{
		CString strVMSEq = stVmsDefault[iCurEquipType].sName;
		CString strVMSLoc = "";

		if(GetExpresswayName(lCurrentSelExpressway).CompareNoCase("SGT")==0)
		{
			strVMSLoc = "SGT";
		}

		CControllableDialog* dlg = NULL;
		dlg = GetDefaultDlg(strVMSEq, strVMSLoc);
		if (dlg != NULL)
		{
// 			if ((equipID.Find("AVMS_02") != -1) || (equipID.Find("EVMS_02") != -1))
// 			{
// 				CString result =  sMsg+"&"+equipID;
// 				dlg->DoAction("EquipSingleSelection", result);
// 			}
// 			else
			dlg->DoAction("EquipSingleSelection", sMsg);
		}
	}
}

void CVmsDefaultDlg::EquipMultiSelections()
{
	if (iCurEquipType >= 0)
	{
		CString strVMSEq = stVmsDefault[iCurEquipType].sName;
		CString strVMSLoc = "";
		
		if(GetExpresswayName(lCurrentSelExpressway).CompareNoCase("SGT")==0)
		{
			strVMSLoc = "SGT";
		}

		CControllableDialog* dlg = NULL;
		dlg = GetDefaultDlg(strVMSEq, strVMSLoc);
		if (dlg != NULL)
		{
			dlg->DoAction("EquipMultipleSelection", "");
		}
	}
}

void CVmsDefaultDlg::EquipNoSelection()
{
	if (iCurEquipType >= 0)
	{
		CString strVMSEq = stVmsDefault[iCurEquipType].sName;
		CString strVMSLoc = "";
		
		if(GetExpresswayName(lCurrentSelExpressway).CompareNoCase("SGT")==0)
		{
			strVMSLoc = "SGT";
		}

		CControllableDialog* dlg = NULL;
		dlg = GetDefaultDlg(strVMSEq, strVMSLoc);
		if (dlg != NULL)
		{
			dlg->DoAction("EquipNoSelection", "");
		}
	}
}

void CVmsDefaultDlg::OnClickList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList = &m_List;

	if (pList->GetSelectedItemCount() > 0) {
		if (pList->GetSelectedItemCount() == 1) {
			iSelListIdx = pList->GetSelectionMark();
			iSelListIdx = atoi(pList->GetItemText(iSelListIdx, 0));
			Log.TraceFormat("CVmsDefaultDlg::OnClickList","equipmentID-%s", aVmsDefaultData[iSelListIdx].sEqtID);
			EquipSingleSelection(aVmsDefaultData[iSelListIdx].sMsg, aVmsDefaultData[iSelListIdx].sEqtID);
		}
		else {
			EquipMultiSelections();
		}
	}
	else {
		EquipNoSelection();
	}

	*pResult = 0;
}

void CVmsDefaultDlg::DoAction(CString sType, CString sCommand)
{
	if(sType.Compare("Edit") == 0) {
		CReportCtrl *pList = &m_List;
		int iSize = pList->GetSelectedItemCount();
		if (iSize > 0) {

			GetDlgItem(IDOK)->EnableWindow(TRUE);

			if (iSize == 1) {
				iSelListIdx = pList->GetSelectionMark();
				iSelListIdx = atoi(pList->GetItemText(iSelListIdx, 0));
				aVmsDefaultData[iSelListIdx].sMsg = sCommand;
				aVmsDefaultData[iSelListIdx].bModified = TRUE;
			}
			else {
				POSITION pos = pList->GetFirstSelectedItemPosition();
				while (pos) {
					iSelListIdx = pList->GetNextSelectedItem(pos);
					iSelListIdx = atoi(pList->GetItemText(iSelListIdx, 0));
					aVmsDefaultData[iSelListIdx].sMsg = sCommand;
					aVmsDefaultData[iSelListIdx].bModified = TRUE;
				}
			}
		}
		RefreshList();
	}

	if(sType.Compare("Lock") == 0) {
		m_Equip.EnableWindow(FALSE);
		m_expressway_type.EnableWindow(FALSE);
		m_system_type.EnableWindow(FALSE);
		m_List.EnableWindow(FALSE);
	}

	if(sType.Compare("Unlock") == 0) {
		m_Equip.EnableWindow(TRUE);
		m_expressway_type.EnableWindow(TRUE);
		m_system_type.EnableWindow(TRUE);
		m_List.EnableWindow(TRUE);
		RefreshList();
	}
}

void CVmsDefaultDlg::OnClose()
{
	OnCancel();
}

void CVmsDefaultDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}

BOOL CVmsDefaultDlg::OnHelpInfo(HELPINFO* pHelpInfo)
{
	if (pHelpInfo->iContextType == HELPINFO_WINDOW) {
		HWND hwnd =
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH,
					HH_DISPLAY_TOPIC,
					NULL);
		hwnd =
			HtmlHelp(::GetDesktopWindow(),
					CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Configuration/VMS default library/VMS default library.htm",
					HH_DISPLAY_TOPIC,
					NULL) ;
	}

	return(TRUE);
}

void CVmsDefaultDlg::OnItemchangedList(NMHDR* pNMHDR, LRESULT* pResult)
{
	if (bKeyMove == TRUE) {
		bKeyMove = FALSE;
		OnClickList(pNMHDR, pResult);
	}
	*pResult = 0;
}

void CVmsDefaultDlg::OnKeydownList(NMHDR* pNMHDR, LRESULT* pResult)
{
	LV_KEYDOWN* pLVKeyDow = (LV_KEYDOWN*)pNMHDR;

	if (pLVKeyDow->wVKey == VK_UP || pLVKeyDow->wVKey == VK_DOWN) {
		bKeyMove = TRUE;
	}

	*pResult = 0;
}

void CVmsDefaultDlg::GetPictgmImgList_STSVMS()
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

	m_ImageList_STSVMS.Create(PIC_IN_LIST_WIDTH_SVMS, PIC_IN_LIST_HEIGHT_SVMS, ILC_COLOR24, 0, 1);

	// set the size of the image list
	m_ImageList_STSVMS.SetImageCount(iImageNumber);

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
				dib.m_pBMI->bmiHeader.biWidth = PIC_IN_LIST_WIDTH_SVMS;
				dib.m_pBMI->bmiHeader.biHeight = PIC_IN_LIST_HEIGHT_SVMS;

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
						PIC_IN_LIST_WIDTH_SVMS, PIC_IN_LIST_HEIGHT_SVMS,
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
				m_ImageList_STSVMS.Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch(CString& ex) {
			Log.Error("CVmsDefaultDlg::GetPictgmImgList_STEVMS()", ex);

			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageList_STSVMS.Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CVmsDefaultDlg::GetPictgmImgList_STBVMS()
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

	aSTPicBVMSData.Copy(pFrame->m_Globe.aSTPicBVMSData);

	iImageNumber = aSTPicBVMSData.GetSize();

	m_ImageList_STBVMS.Create(PIC_IN_LIST_WIDTH_BVMS, PIC_IN_LIST_HEIGHT_BVMS, ILC_COLOR24, 0, 1);

	// set the size of the image list
	m_ImageList_STBVMS.SetImageCount(iImageNumber);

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
				dib.m_pBMI->bmiHeader.biWidth = PIC_IN_LIST_WIDTH_BVMS;
				dib.m_pBMI->bmiHeader.biHeight = PIC_IN_LIST_HEIGHT_BVMS;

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
						PIC_IN_LIST_WIDTH_BVMS, PIC_IN_LIST_HEIGHT_BVMS,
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
				m_ImageList_STBVMS.Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch(CString& ex) {
			Log.Error("CVmsDefaultDlg::GetPictgmImgList_STSVMS()", ex);

			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageList_STBVMS.Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CVmsDefaultDlg::GetPictgmImgList_STEVMS()				//WangDa added for WVT version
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

	aSTPicEVMSData.Copy(pFrame->m_Globe.aSTPicEVMSData);

	iImageNumber = aSTPicEVMSData.GetSize();

	m_ImageList_STEVMS.Create(PIC_IN_LIST_WIDTH_EVMS, PIC_IN_LIST_HEIGHT_EVMS, ILC_COLOR24, 0, 1);

	// set the size of the image list
	m_ImageList_STEVMS.SetImageCount(iImageNumber);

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
				dib.m_pBMI->bmiHeader.biWidth = PIC_IN_LIST_WIDTH_EVMS;
				dib.m_pBMI->bmiHeader.biHeight = PIC_IN_LIST_HEIGHT_EVMS;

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
						PIC_IN_LIST_WIDTH_EVMS, PIC_IN_LIST_HEIGHT_EVMS,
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
				m_ImageList_STEVMS.Replace(i, pImage, NULL);

				delete pImage;
			}
			else
			{
				throw CString("Failed to load bitmap file:" + strPath);
			}
		}
		catch(CString& ex) {
			Log.Error("CVmsDefaultDlg::GetPictgmImgList_STBVMS()", ex);

			//no picture file, use default
			pImage = new CBitmap();
			pImage->LoadBitmap(IDB_BITMAP_NO_PIC);

			// add bitmap to our image list
			m_ImageList_STEVMS.Replace(i, pImage, NULL);

			delete pImage;
		}
	}
}

void CVmsDefaultDlg::OnSelchangeSystemType()
{
	int nIndex = m_system_type.GetCurSel();
	switch (nIndex)
	{
		case 0: //EMAS
			LoadEwayList();
			break;
		case 1: //EA
			LoadCorridorList();
			break;
		case 2: //PGS
			LoadCMSList();
			break;
		default:
			LoadEwayList();
	}
	iCurSystem = nIndex;
	iCurEquipType = -1;
	lCurrentSelExpressway = 255;

	InitLocationList();
	RefreshList();
}
