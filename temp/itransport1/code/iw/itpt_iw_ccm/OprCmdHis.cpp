// OprCmdHis.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "OprCmdHis.h"
#include "MainFrm.h"
#include <PROCESS.H>

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define CMD_LOG_PRINT_LENGTH 70

const long TIME_RANGE_THRESHOLD = 30*24*3600; // 30 days limit

/////////////////////////////////////////////////////////////////////////////
// COprCmdHis

IMPLEMENT_DYNCREATE(COprCmdHis, CResizableFormView)

COprCmdHis::COprCmdHis()
	: CResizableFormView(COprCmdHis::IDD)
{
	//{{AFX_DATA_INIT(COprCmdHis)
	m_MiscCheck = FALSE;
	m_ManualCtrlCheck = FALSE;
	m_HandleIRCheck = FALSE;
	m_ConfigurationPPCheck = FALSE;
	m_ActivatePPCheck = FALSE;
	m_UserID = _T("");
	m_ActivateIPCheck = FALSE;
	//}}AFX_DATA_INIT

	vPageRecord.clear();
}

COprCmdHis::~COprCmdHis()
{
}

void COprCmdHis::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(COprCmdHis)
	DDX_Control(pDX, IDC_SEARCH_COUNT, m_cCount);
	DDX_Control(pDX, IDC_BTN_ET, m_BtnEt);
	DDX_Control(pDX, IDC_BTN_ST, m_BtnSt);
	DDX_Control(pDX, IDC_CMD_LOG_START_TIME, m_IrStartTime);
	DDX_Control(pDX, IDC_CMD_LOG_END_TIME, m_IrEndTime);
	DDX_Control(pDX, IDC_CMDLOG_LIST, m_CmdLogList);
	DDX_Check(pDX, IDC_MISC_CHECK, m_MiscCheck);
	DDX_Check(pDX, IDC_MANUALCTRL_CHECK, m_ManualCtrlCheck);
	DDX_Check(pDX, IDC_HANDLEIR_CHECK, m_HandleIRCheck);
	DDX_Check(pDX, IDC_CONFIGPP_CHECK, m_ConfigurationPPCheck);
	DDX_Check(pDX, IDC_ACTIVATEPP_CHECK, m_ActivatePPCheck);
	DDX_Text(pDX, IDC_USERID_EDIT, m_UserID);
	DDX_Check(pDX, IDC_ACTIVATEIP_CHECK, m_ActivateIPCheck);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(COprCmdHis, CResizableFormView)
	//{{AFX_MSG_MAP(COprCmdHis)
	ON_BN_CLICKED(IDC_CMDLOGRESET_BUTTON, OnCmdLogResetButton)
	ON_BN_CLICKED(IDC_CMDLOGRETRIEVE_BUTTON, OnCmdLogRetrieveButton)
	ON_BN_CLICKED(IDC_CMD_LOG_START_TIME, OnCmdLogStartTime)
	ON_BN_CLICKED(IDC_CMD_LOG_END_TIME, OnCmdLogEndTime)
	ON_BN_CLICKED(IDC_BTN_ST, OnBtnSt)
	ON_BN_CLICKED(IDC_BTN_ET, OnBtnEt)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_CLOSE, OnClose)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	ON_BN_CLICKED(IDC_EXTRACT_FILE, OnExtractFile)
	ON_BN_CLICKED(IDC_PRINTPREVIEW, OnOpeCMDPrintPreview)
	ON_BN_CLICKED(IDC_PRINT, OnOpeCMDPrint)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// COprCmdHis diagnostics

#ifdef _DEBUG
void COprCmdHis::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void COprCmdHis::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// COprCmdHis message handlers
int COprCmdHis::OnCreate(LPCREATESTRUCT lpCreateStruct) 
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	// TODO: Add your specialized creation code here
	pParentFrame = (CMDIChildWnd *)GetParentFrame();	
	
	return 0;
}


void COprCmdHis::OnDestroy() 
{
	CResizableFormView::OnDestroy();
	
	// TODO: Add your message handler code here
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pOprCmdHis = NULL;	
}


void COprCmdHis::OnInitialUpdate() 
{
	 /////////////////////////////////////////////////////
	AddResizedControl(IDC_CMDLOG_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_TIME, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_GROUP_ID, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_GROUP_TYPE, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_STATIC_FROM, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_STATIC_TO, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_CMD_LOG_START_TIME, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_CMD_LOG_END_TIME, TOP_LEFT, TOP_LEFT);

    //AddResizedControl(IDC_BTN_ST, TOP_LEFT, TOP_LEFT);
    //AddResizedControl(IDC_BTN_ET, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_USERID_EDIT, TOP_LEFT, TOP_LEFT);
	
    AddResizedControl(IDC_CMDLOGRETRIEVE_BUTTON, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_CMDLOGRESET_BUTTON, TOP_LEFT, TOP_LEFT);
  
    AddResizedControl(IDC_MANUALCTRL_CHECK, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_MISC_CHECK, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_HANDLEIR_CHECK, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_ACTIVATEIP_CHECK, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_CONFIGPP_CHECK, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_ACTIVATEPP_CHECK, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SEARCH_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);
	
	AddResizedControl(IDC_FILTER, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_VIEW_GIS, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_CLOSE, BOTTOM_RIGHT, BOTTOM_RIGHT);
    AddResizedControl(IDC_EXTRACT_FILE, BOTTOM_RIGHT, BOTTOM_RIGHT);

	AddResizedControl(IDC_PRINTPREVIEW, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_PRINT, BOTTOM_RIGHT, BOTTOM_RIGHT);


	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();
	

  
    ResizeParentToFit(); 
	AnchorControls();

  
   /////////////////////////////////////////////////////////////////////////



	// TODO: Add your specialized code here and/or call the base class
	if (!m_BtnSt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_BtnEt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	lStart_Time_In_Secs = 0;
	lEnd_Time_In_Secs = 0;


	RECT rc;
//	rc.top = 10;
//	rc.bottom = 850;
//	rc.left = 150;
//	rc.right = 990;  	// *1.53226
	
	rc.top=0;
	rc.bottom=665; 
	rc.left=0;
	rc.right=1090;  	// *1.53226

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Operator Command History List");

	// Define heading for command log list
	m_CmdLogList.SetGridLines(TRUE);
	m_CmdLogList.SetHeadings(_T("Date/Time, 150; Command Type, 150; IW ID, 80; Profile ID, 80; User ID, 80; Description, 300 "));

	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pOprCmdHis = pParentFrame;



    CFunctionControl funcCtrl;
    bool bExtract(false);
	bExtract =  funcCtrl.IsFunctionValid("EXTRACT_CMD_LOG");
   
	if (!bExtract)
		GetDlgItem(IDC_EXTRACT_FILE)->EnableWindow(false);
       
		
	Reset();	
}


void COprCmdHis::Reset()
{
	m_UserID = _T("");
	m_MiscCheck = FALSE;
	m_ManualCtrlCheck = FALSE;
	m_HandleIRCheck = FALSE;
	m_ConfigurationPPCheck = FALSE;
	m_ActivateIPCheck = FALSE;
	m_ActivatePPCheck = FALSE;

	// Reset to current date and time
	lStart_Time_In_Secs = 0;
	lEnd_Time_In_Secs = 0;

	m_IrEndTime.SetWindowText(_T(""));
	m_IrStartTime.SetWindowText(_T(""));

	UpdateData(FALSE);

	// Clear content of the list
	m_CmdLogList.SetRedraw(FALSE);
	m_CmdLogList.DeleteAllItems();
	m_CmdLogList.SetRedraw(TRUE);

}


void COprCmdHis::OnCmdLogResetButton() 
{
	// TODO: Add your control notification handler code here
	Reset();

	CString str;
	int nCount = m_CmdLogList.GetItemCount();
	str.Format("Records: %ld", nCount);
	m_cCount.SetWindowText(str);
	UpdateData(FALSE);

}

/******************************************************************************************/
/* OnCmdLogRetrieveButton																  */
/*----------------------------------------------------------------------------------------*/ 
/* Retrieve command log according to filtering parameters								  */
/******************************************************************************************/
void COprCmdHis::OnCmdLogRetrieveButton() 
{

	// Get the selected date range
//	STime = new CTime(m_StartDate.GetYear(), m_StartDate.GetMonth(), m_StartDate.GetDay(), 
//					  m_StartTime.GetHour(), m_StartTime.GetMinute(), 0);
	STime = new CTime(lStart_Time_In_Secs);

	ETime = new CTime(lEnd_Time_In_Secs);
//	ETime = new CTime(m_EndDate.GetYear(), m_EndDate.GetMonth(), m_EndDate.GetDay(), 
//					  m_EndTime.GetHour(), m_EndTime.GetMinute(), 0);


	long lTimeFrame = ETime->GetTime() - STime->GetTime();
	
	if (lTimeFrame > TIME_RANGE_THRESHOLD) {	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Operator Command Log History";
		ErrorDlg.m_sMsg = "Date range selected exceed 30 days, searching cannot proceed, please select the date again! ";
		ErrorDlg.DoModal();		
		return;
	}

	if (lTimeFrame < 0)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Operator Command Log History";
		ErrorDlg.m_sMsg = "End Time shall be greater than Start Time! ";
		ErrorDlg.DoModal();		
		return;

	}

	//_beginthread(GetCmdLogThread, 0,this);
	CWinThread* pWinThread  = AfxBeginThread(GetCmdLogThread, this);

}



void COprCmdHis::OnCmdLogStartTime() 
{
	CTime myTime = lStart_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();	
	if (nResponse == IDOK) 
	{
		//display new date 
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lStart_Time_In_Secs = myTime.GetTime(); // time in second
	}		// TODO: Add your control notification handler code here
	
}

void COprCmdHis::OnCmdLogEndTime() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = lEnd_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;
	
	int nResponse = setTimeDlg.DoModal();	
	if (nResponse == IDOK) {
		//display new date 
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_IrEndTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lEnd_Time_In_Secs = myTime.GetTime(); // time in second
	}		
}

void COprCmdHis::OnBtnSt() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_IrStartTime.SetWindowText(strDate);
	//store date
	lStart_Time_In_Secs = myTime.GetTime(); // time in second		
}

void COprCmdHis::OnBtnEt() 
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_IrEndTime.SetWindowText(strDate);
	//store date
	lEnd_Time_In_Secs = myTime.GetTime(); // time in second		
}


void COprCmdHis::OnClose() 
{
	pParentFrame = (CMDIChildWnd *)GetParentFrame();	
	pParentFrame->PostMessage(WM_CLOSE,0,0);	
}


void COprCmdHis::OnFilePrintReport() 
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	//CResizableFormView::OnFilePrintPreview();
	CResizableFormView::OnFilePrint();	
}


BOOL COprCmdHis::OnPreparePrinting(CPrintInfo* pInfo) 
{
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	m_PrntReport.SetColumnFont(100);
	m_PrntReport.SetDataFont(80);
	m_PrntReport.SetHeaderFont(100);
	m_PrntReport.SetFooterFont(100);

	return CResizableFormView::DoPreparePrinting(pInfo);
}


void COprCmdHis::OnPrint(CDC* pDC, CPrintInfo* pInfo) 
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	//header
	m_PrntReport.PrintPageHeader(pDC, pInfo);
	// footer
	m_PrntReport.PrintPageFooter(pDC, pInfo);


	//column
	if (m_PrntReport.bSetListColumn == FALSE) {
		CPrntReport::ST_COLUMN stColumn;
		CArray <CPrntReport::ST_COLUMN, CPrntReport::ST_COLUMN> aColumnList;

		stColumn.sColumn = "";
		stColumn.iTab = 5;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Date/Time";
		stColumn.iTab = 200;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Type";
		stColumn.iTab = 200;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "IW ID";
		stColumn.iTab = 80;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Profile ID";
		stColumn.iTab = 150;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "User ID";
		stColumn.iTab = 150;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Description";
		stColumn.iTab = 900;
		aColumnList.Add(stColumn);

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}

	//data
	if (m_PrntReport.bSetListColumn == TRUE)
	{
		m_PrntReport.PrintListColumn(pDC, pInfo);
		
		CReportCtrl *pList = &m_CmdLogList;
		int iStart, iEnd;

		if (pInfo->m_nCurPage == 1)
		{
			iStart = 0;
		} else {
			iStart = vPageRecord[pInfo->m_nCurPage-2] + 1;
		}

		iEnd = vPageRecord[pInfo->m_nCurPage-1];

		CIWErrorLog log;
		CString testStr;
		testStr.Format("%d", iStart);
		log.Message("COprCmdHis::OnPrint-start",testStr);

		testStr.Format("%d", iEnd);
		log.Message("COprCmdHis::OnPrint-end",testStr);

		std::vector<CString> ret;
		CArray <CString, CString> aLine;
		CString str;
		int k = 0;
		for (int i=iStart;i<=iEnd;i++)
		{
			aLine.RemoveAll();
			
			ret = WrapHistCMDLog(pList->GetItemText(i, 5), CMD_LOG_PRINT_LENGTH);
			int size = ret.size();

			std::vector<CString>::iterator it;
			int j = 0;
			for(it = ret.begin(); it != ret.end(); ++ it)
			{
				aLine.RemoveAll();
				
				if (j == 0)
				{
					aLine.Add(_T(""));
					str = pList->GetItemText(i, 0);
					aLine.Add(str);
					str = pList->GetItemText(i, 1);
					aLine.Add(str);
					str = pList->GetItemText(i, 2);
					aLine.Add(str);
					str = pList->GetItemText(i, 3);
					aLine.Add(str);
					str = pList->GetItemText(i, 4);
					aLine.Add(str);
					
				} else {
					aLine.Add(_T(""));
					aLine.Add(_T(""));
					aLine.Add(_T(""));
					aLine.Add(_T(""));
					aLine.Add(_T(""));
					aLine.Add(_T(""));
				}
				
				if ((*it).CompareNoCase("") != 0)
				{				
					aLine.Add(*it);
					m_PrntReport.PrintListData(pDC, pInfo, k % m_PrntReport.iLineInPage, &aLine);
					k++;
					j++;
				}

			}
		}
	}
	else {
		//err msg
		CString str = "Wrong Data !";
		m_PrntReport.PrintErrMsg(pDC, pInfo, str);
	}	

	CResizableFormView::OnPrint(pDC, pInfo);
}

int COprCmdHis::GetLineNum()
{
	int result = 0;
	int i;

	CReportCtrl *pList = &m_CmdLogList;
	std::vector<CString> tmpStr;

	for (i=0;i<pList->GetItemCount();i++)
	{
		tmpStr = WrapHistCMDLog(pList->GetItemText(i, 5), CMD_LOG_PRINT_LENGTH);
		result += tmpStr.size();
	}


	return result;
}

void COprCmdHis::GetLineNumInPage() 
{
	CReportCtrl *pList = &m_CmdLogList;

	vPageRecord.clear();
	std::vector<CString> ret;
	int totalNum = 0;

	for (int i=0;i<pList->GetItemCount();i++)
	{
		ret = WrapHistCMDLog(pList->GetItemText(i, 5), CMD_LOG_PRINT_LENGTH);

		if ((totalNum+ret.size()) <= m_PrntReport.iLineInPage)
		{
			totalNum += ret.size();
		} else {
			vPageRecord.push_back(i-1);
			totalNum = ret.size();
		}
		
	}

	vPageRecord.push_back(i-1);
}

std::vector<CString> COprCmdHis::WrapHistCMDLog(CString input, int length)
{
	std::vector<CString> result;
	CString addStr = "";
	CString msgContent = "";
	int i =0;
	int totalLength = 0;
	CString currStr;
	CString currAppendStr="";
	CStringArray addArray, contentArray;

	int nPos = input.Find("|CONTENT");
	if (nPos > -1) {
		// short message content handling
		// split into recipient and message content
		addStr = input.Left(nPos);
		msgContent = input.Right(input.GetLength()-nPos-9);

		StringUtil::Split(addStr, ',', addArray);

		for (i=0;i<addArray.GetSize();i++)
		{
			currStr = addArray.GetAt(i);
			
			if (totalLength > 0)
			{
				currAppendStr += ",";
			}
			
			totalLength += currStr.GetLength();
			
			if (totalLength > length)
			{
				totalLength = currStr.GetLength();
				
				result.push_back(currAppendStr);
				currAppendStr = currStr;
				
			} else {
				currAppendStr += currStr;
			}
		}
		if (currAppendStr.CompareNoCase("") != 0)
		{
			result.push_back(currAppendStr);
		}
		
	} else {
		// for handling normal cmd log
		StringUtil::Split(input, ' ', addArray);
		currAppendStr = "";
		totalLength = 0;
		
		for (i=0;i<addArray.GetSize();i++)
		{
			currStr = addArray.GetAt(i);
			
			if (totalLength > 0)
			{
				currAppendStr += " ";
			}
			
			totalLength += currStr.GetLength();
			
			if (totalLength > length)
			{
				totalLength = currStr.GetLength();
				
				result.push_back(currAppendStr);
				currAppendStr = currStr;
				
			} else {
				currAppendStr += currStr;
			}
		}
		
		if (currAppendStr.CompareNoCase("") != 0)
		{
			result.push_back(currAppendStr);
		}
	}


	if (msgContent.CompareNoCase("") != 0)
	{	
		StringUtil::Split(msgContent, ' ', contentArray);
	
		currAppendStr = "";
		totalLength = 0;
		for (i=0;i<contentArray.GetSize();i++)
		{
			currStr = contentArray.GetAt(i);
			
			if (totalLength > 0)
			{
				currAppendStr += " ";
			}
			
			totalLength += currStr.GetLength();
			
			if (totalLength > length)
			{
				totalLength = currStr.GetLength();
				
				result.push_back(currAppendStr);
				currAppendStr = currStr;
				
			} else {
				currAppendStr += currStr;
			}
		}
		if (currAppendStr.CompareNoCase("") != 0)
		{
			result.push_back(currAppendStr);
		}
	}

	return result;
}

void COprCmdHis::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo) 
{
	CReportCtrl *pList = &m_CmdLogList;
	//int iTotalDataLine = pList->GetItemCount();
	int iTotalDataLine = GetLineNum();

	CIWErrorLog log;

	std::vector<int>::iterator it;
	CString teStr;;
	for(it = vPageRecord.begin(); it != vPageRecord.end(); ++ it)
	{
		teStr.Format("%d", *it);
		log.Message("COprCmdHis::OnBeginPrinting", teStr);
	}

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	// Get line in page for every page
	GetLineNumInPage();

	//header
	CString sSt, sEt, sCt, sHeader, sSpc = "                    ";
	
	m_IrStartTime.GetWindowText(sSt);
	m_IrEndTime.GetWindowText(sEt);
	m_cCount.GetWindowText(sCt);

	pParentFrame->GetWindowText(sHeader);
	sHeader += sSpc + "Data Range From <";
	sHeader += sSt + "> To <" + sEt + ">";
	sHeader += sSpc + sCt;

	m_PrntReport.sHeader = sHeader;
		
	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}


void COprCmdHis::OnHelp() 
{
	HWND hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/History/Operator command/Search Historical Operator Commands.htm",		
				HH_DISPLAY_TOPIC,
				NULL) ;		
}

void COprCmdHis::OnHelpFinder() 
{

	OnHelp();
}



/****************************************0
  Worker Thread to get Data from OIE
  01/07/2006
  Yang xiaoo

*******************************************/
UINT COprCmdHis::GetCmdLogThread(LPVOID pParam)
{
	CString cmdType="";
	BOOL	bCorbaResult;
	CString temp="";
	CString str; 
	CString extractTemp;
    CIWErrorLog log;
	long	TimeInSec=0;
	
	/*------------------------------------------*/
	/* CORBA variables							*/
	/*------------------------------------------*/
	CCorbaIwClient *pCorbaClient;
	::itransport::HistCmdLogForViewingSeq_var ComdLogList;
	
	COprCmdHis *pThis = (COprCmdHis *) pParam;
	// TODO: Add your control notification handler code here
	pThis->UpdateData(true);
	
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	
	
	
	// Get Corba object
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	// Get the selected command type
	if(pThis->m_ManualCtrlCheck	  == TRUE)	cmdType+="MANUAL_CTRL,";
	if(pThis->m_MiscCheck			  == TRUE)	cmdType+="MISC,";
	if(pThis->m_HandleIRCheck		  == TRUE)	cmdType+="HANDLE_IR,";
	
	if(pThis->m_ConfigurationPPCheck == TRUE)	cmdType+="CONFIG_PP,";
	if(pThis->m_ActivateIPCheck      == TRUE)	cmdType+="ACTIVATE_IP,";
	if(pThis->m_ActivatePPCheck	  == TRUE)	cmdType+="ACTIVATE_PP,RELEASE_PP,"; // 10/10/2005 add  action type :"RELEASE_PP"
	
	// If no command type is selected
	if(cmdType=="")
	{
		AfxMessageBox("Please select one of the command types");
		return 0 ;
	}
	
	// Remove the last comma from the string
	cmdType = cmdType.Left(cmdType.GetLength()-1);
	
	try{
		
		pThis->GetDlgItem(IDC_CMDLOGRETRIEVE_BUTTON)->EnableWindow(FALSE);
		
		str.Format("Searching in progress, please wait...");
	
		pThis->m_cCount.SetWindowText(str);
		
		
		pThis->m_CmdLogList.SetRedraw(FALSE);
		// CORBA call to OIE
		bCorbaResult = pCorbaClient->View_Cmd_Log(pThis->STime->GetTime(), pThis->ETime->GetTime(), pThis->m_UserID,
			cmdType, ComdLogList.out());
		
		
		// Error in CORBA call
		if(bCorbaResult==FALSE)
		{
			log.InsertLog(_T("GetCmdLogThread"),_T(""), _T("Corba function error"));
			return 0;
		}

		if (pFrame->m_pOprCmdHis == NULL )
			return 0;
		// Clear content of the list before insert
		pThis->m_CmdLogList.DeleteAllItems();
		
		
		pThis->logArray.RemoveAll();
		
		
		
		extractTemp = "DATE TIME \t ACTION TYPE \t IW ID \t USER PROFILE \t USER ID \t ACTION DESCRIPTION";
        pThis->logArray.Add(extractTemp);


		// Insert retrieved information into the list
		for (::CORBA::ULong i = 0; i < ComdLogList->length(); i++) 
		{
			// Format the time to required format
			TimeInSec = ComdLogList[i].DATE_TIME/1000;
			pThis->TTime	  = new CTime(TimeInSec);
			temp	  = pThis->TTime->Format("%d/%m/%Y %H:%M:%S");  // 10/10/2005
			
			if (pFrame->m_pOprCmdHis == NULL )
			{
				delete pThis->TTime;
				return 0;
			}
			
			
			pThis->m_CmdLogList.InsertItem(0, temp, (CString)ComdLogList[i].ACTION_TYPE, 
				(CString)ComdLogList[i].IW_ID, (CString)ComdLogList[i].USER_PROF, 
				(CString)ComdLogList[i].USER_ID, (CString)ComdLogList[i].DESCRIPTION);
			

            extractTemp = temp + "\t" + (CString)ComdLogList[i].ACTION_TYPE + "\t" + (CString)ComdLogList[i].IW_ID + "\t" + (CString)ComdLogList[i].USER_PROF + "\t" + (CString)ComdLogList[i].USER_ID + "\t" + (CString)ComdLogList[i].DESCRIPTION;
            pThis->logArray.Add(extractTemp);

			// Reset variable
			delete pThis->TTime;
			TimeInSec = 0;
			temp = "";
		}
		

		if (pFrame->m_pOprCmdHis != NULL)
		{
		
			pThis->m_CmdLogList.SetRedraw(TRUE);
			CString str;
			int nCount = pThis->m_CmdLogList.GetItemCount();
			str.Format("Records: %ld", nCount);
			pThis->m_cCount.SetWindowText(str);
			pThis->UpdateData(FALSE);
			pThis->GetDlgItem(IDC_CMDLOGRETRIEVE_BUTTON)->EnableWindow(TRUE);
		}
		
		//_endthread();
		
	}
	catch(...){	
		log.InsertExceptionError(_T("GetCmdLogThread"), _T(""));
		//_endthread();
	}
 
	return 1;

}

void COprCmdHis::OnExtractFile() 
{
	// TODO: Add your control notification handler code here
	
  CString str;
  IWErrorMsgDlg ErrorDlg;  

 if (logArray.GetSize() > 0 )
 {

	
     CFileDialog *pFD = new CFileDialog(FALSE,".txt",NULL,OFN_OVERWRITEPROMPT,"Text Files (*.txt)|*.txt|");

    int nModal = pFD->DoModal(); 


    if (nModal == IDOK ) 
     str = pFD->GetPathName(); 
    else
	 str = "";
     
	delete pFD;
	
		if (!str.IsEmpty() ) {
			if (ExtractToFile(str) == FALSE) {
			
				ErrorDlg.m_sTitle = "Extract log data";
				ErrorDlg.m_sMsg = "Extract data to file, write failed !";
				ErrorDlg.DoModal();
			}
		}


 }
  else
  {
		     
			 ErrorDlg.m_sTitle = "Extract log data";
			 ErrorDlg.m_sMsg = "No data to extract, please search data first !";
			 ErrorDlg.DoModal();
    }

}


/*
 Export data to text file 
 tab-delimited format 
 with a simple column title

 Yang xiaobo
 01/07/2006

*/
BOOL COprCmdHis::ExtractToFile(CString sFilePath)
{
	BOOL bRet = FALSE;
	CFile m_File; 
	
	if (m_File.Open(sFilePath, CFile::modeCreate|CFile::modeReadWrite|CFile::modeNoTruncate) == TRUE) {
		try {
			CString str;
			int i, iSize = logArray.GetSize();
			for (i = 0; i < iSize; i++) {
				str = logArray[i]    + "\r\n";
				m_File.WriteHuge(str, str.GetLength());
			}
			m_File.Flush();
			bRet = TRUE;
		}
		catch (CException* e) {
			TCHAR szCause[255];
			e->GetErrorMessage(szCause, 255);
			CString sOutput = "Command Log Export Exception: ";
			sOutput += szCause;
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Command Log Export";
			ErrorDlg.m_sMsg = sOutput;
			ErrorDlg.DoModal();
			e->Delete();
			bRet = FALSE;
		}
		m_File.Close();
	}

	return bRet;
}

void COprCmdHis::OnOpeCMDPrintPreview()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	
	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	((COprCmdHis *)currentView)->StartPrintPreview();

	vPageRecord.clear();
}

void COprCmdHis::OnOpeCMDPrint()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	
	CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
	CView *currentView = mdiChildWnd->GetActiveView();
	((COprCmdHis *)currentView)->StartPrint();
}

void COprCmdHis::StartPrintPreview()
{
	try
	{
		UpdateData(true);
		m_PrntReport.SetPrintOrientation(LANDSCAPE);

		CFormView::OnFilePrintPreview();
	}
	
	catch(...)
	{
		throw;
	}
}

void COprCmdHis::StartPrint()
{
	try
	{
		CFormView::OnFilePrint();
	}
	
	catch(...)
	{
		throw;
	}
}



