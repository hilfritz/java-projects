// UMHSeleGLIDESiteID.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UMHSeleGLIDESiteID.h"
#include "UMHandling.h"
#include "GlideHandling.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CUMHSeleGLIDESiteID dialog


CUMHSeleGLIDESiteID::CUMHSeleGLIDESiteID(CWnd* pParent /*=NULL*/)
	: CDialog(CUMHSeleGLIDESiteID::IDD, pParent)
{
	//{{AFX_DATA_INIT(CUMHSeleGLIDESiteID)
	//}}AFX_DATA_INIT

	pApp = (CIWApp*) AfxGetApp();
}


void CUMHSeleGLIDESiteID::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CUMHSeleGLIDESiteID)
	DDX_Control(pDX, IDC_COMBO_FAILURE_CLASS, m_cmbFailureClass);
	DDX_Control(pDX, IDC_COMBO_SITE_ID, m_cmbSiteID);
	DDX_Control(pDX, IDC_COMBO_CONTROL_BOX, m_cmbControlBox);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CUMHSeleGLIDESiteID, CDialog)
	//{{AFX_MSG_MAP(CUMHSeleGLIDESiteID)
	ON_CBN_KILLFOCUS(IDC_COMBO_CONTROL_BOX, OnKillfocusComboControlBox)
	ON_CBN_KILLFOCUS(IDC_COMBO_SITE_ID, OnKillfocusComboSiteId)
	ON_CBN_KILLFOCUS(IDC_COMBO_FAILURE_CLASS, OnKillfocusComboFailureClass)
	
//	ON_CBN_SELENDCANCEL(IDC_COMBO_CONTROL_BOX, OnSelendcancelComboControlBox)
	ON_CBN_SELCHANGE(IDC_COMBO_FAILURE_CLASS, OnSelchangeComboFailureClass)
	ON_CBN_SELCHANGE(IDC_COMBO_SITE_ID, OnSelchangeComboSiteId)
	ON_CBN_SELCHANGE(IDC_COMBO_CONTROL_BOX, OnSelchangeComboControlBox)


	//}}AFX_MSG_MAP

	ON_MESSAGE(WM_CHECK_OK_BTN, CheckOKButton)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CUMHSeleGLIDESiteID message handlers

void CUMHSeleGLIDESiteID::OnOK() 
{
	// TODO: Add extra validation here
	CDialog::OnOK();
}

void CUMHSeleGLIDESiteID::OnCancel() 
{
	// TODO: Add extra cleanup here
	
	CDialog::OnCancel();
}

BOOL CUMHSeleGLIDESiteID::OnInitDialog() 
{
	CDialog::OnInitDialog();

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);
	
	// TODO: Add extra initialization here

	LoadControlBox();
	LoadSiteID();
	LoadFailureClass();


	GetDlgItem(IDOK)->EnableWindow(FALSE);
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}





void CUMHSeleGLIDESiteID::OnKillfocusComboControlBox() 
{
	// TODO: Add your control notification handler code here
	m_cmbControlBox.GetWindowText(sControlBoxID);


	PostMessage(WM_CHECK_OK_BTN, NULL, NULL);
	
}

void CUMHSeleGLIDESiteID::OnKillfocusComboSiteId() 
{
	// TODO: Add your control notification handler code here
	m_cmbSiteID.GetWindowText(sSite_ID);


	m_cmbControlBox.SetWindowText(pApp->pGlideHandling->GetControlBoxNo(sSite_ID));


	PostMessage(WM_CHECK_OK_BTN, NULL, NULL);
}


// load the failure class for the glide site
void CUMHSeleGLIDESiteID::LoadFailureClass()
{
   CString sTemp, sSource;
   POSITION pos = pApp->pUMHandling->failure_class_map.GetStartPosition();
   CString   sKey;
   itransport::UMH_FailureClass_var _val = new itransport::UMH_FailureClass;
   
   m_cmbFailureClass.ResetContent();

   while (pos != NULL)
   {
      pApp->pUMHandling->failure_class_map.GetNextAssoc( pos, sKey, _val);
	  sTemp = _val->FailureClass;
	  sSource = _val->source_id;
	 if( (sSource.CompareNoCase(_T("GLIDE"))== 0)
		 ||
		 (sSource.CompareNoCase(_T("TLS"))== 0)
		 )
		m_cmbFailureClass.AddString(sTemp);
   }

}

void CUMHSeleGLIDESiteID::OnKillfocusComboFailureClass() 
{
	m_cmbSiteID.GetWindowText(sSite_ID);
	m_cmbFailureClass.GetWindowText(sFailureClass);

	PostMessage(WM_CHECK_OK_BTN, NULL, NULL);	
}


LRESULT CUMHSeleGLIDESiteID::CheckOKButton(WPARAM wParam, LPARAM lParam)
{
	if (sSite_ID.Left(2).CompareNoCase("RC") == 0)
	{
		GetDlgItem(IDOK)->EnableWindow(TRUE);
	}
	
	else
	{
		
		if (sSite_ID.GetLength() != 0
			&&
			sControlBoxID.GetLength() != 0
			&&
			sFailureClass.GetLength() != 0
			)
		{
			GetDlgItem(IDOK)->EnableWindow(TRUE);
		}
		
		else
		{
			GetDlgItem(IDOK)->EnableWindow(FALSE);
		}
		
	}
	return 1L;
}




void CUMHSeleGLIDESiteID::OnSelchangeComboFailureClass() 
{
	// TODO: Add your control notification handler code here
	m_cmbFailureClass.GetWindowText(sFailureClass);	
	PostMessage(WM_CHECK_OK_BTN, NULL, NULL);	
}



void CUMHSeleGLIDESiteID::LoadRC()
{
	CString sRC;
	
	for (int i=1; i<=17; i++)
	{
		sRC.Format("RC%d", i);
		m_cmbSiteID.AddString(sRC);
	}
}






void CUMHSeleGLIDESiteID::LoadControlBox()
{
	int nSize(-1);
	CString CtrlBox_ID;

    CtrlBox_ID=_T("");

	itransport::UMH_SignalInv_var _val = new itransport::UMH_SignalInv;

	m_cmbControlBox.ResetContent();

	nSize = pApp->pGlideHandling->CCM_GlideBuffer.GetSize();
	
	for (int i=0; i<nSize; i++)
	{
		CtrlBox_ID.Format("%d",pApp->pGlideHandling->CCM_GlideBuffer[i].CTRLBOX_ID);
		m_cmbControlBox.AddString(CtrlBox_ID);
	}

}


void CUMHSeleGLIDESiteID::LoadSiteID()
{
	CString site_id;

	site_id = _T("");
	int nSize =  pApp->pGlideHandling->CCM_GlideBuffer.GetSize();

	m_cmbSiteID.ResetContent();
	for (int i=0; i<nSize; i++)
	{
		site_id.Format("%d", pApp->pGlideHandling->CCM_GlideBuffer.ElementAt(i).SITE_ID);
		m_cmbSiteID.AddString(site_id);
		
	}

	LoadRC();
}


void CUMHSeleGLIDESiteID::OnSelchangeComboSiteId() 
{
    CString Site_ID,CtrolBox_ID;
	Site_ID = _T("");
	CtrolBox_ID = _T("");

	m_cmbSiteID.GetWindowText(sSite_ID);

	if (sSite_ID.Left(2).CompareNoCase("RC") == 0) 
	{
		m_cmbControlBox.ResetContent();
		m_cmbFailureClass.ResetContent();
		m_cmbFailureClass.AddString(_T("RC"));
		m_cmbFailureClass.SetCurSel(0);

		OnSelchangeComboFailureClass();
	}
	
	else
	{
		LoadControlBox();

		sFailureClass = _T("");
		LoadFailureClass();

		int nSize = pApp->pGlideHandling->CCM_GlideBuffer.GetSize();
		for (int i=0; i<nSize; i++)
		{   
			Site_ID.Format("%d",pApp->pGlideHandling->CCM_GlideBuffer.ElementAt(i).SITE_ID);

			if ( Site_ID == sSite_ID )
			{  
				CtrolBox_ID.Format("%d",pApp->pGlideHandling->CCM_GlideBuffer[i].CTRLBOX_ID);
				m_cmbControlBox.SelectString(0,CtrolBox_ID );
				m_cmbControlBox.GetWindowText(sControlBoxID);
				break;
			}
		}
	}
	
	UpdateData(TRUE);

	PostMessage(WM_CHECK_OK_BTN, NULL, NULL);


}

void CUMHSeleGLIDESiteID::OnSelchangeComboControlBox() 
{
	CString Site_ID,CtrolBox_ID;
	Site_ID = _T("");
	CtrolBox_ID = _T("");

	m_cmbControlBox.GetWindowText(sControlBoxID);

	int nSize = pApp->pGlideHandling->CCM_GlideBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{  
		CtrolBox_ID.Format("%d",pApp->pGlideHandling->CCM_GlideBuffer.ElementAt(i).CTRLBOX_ID);
		  
		if ( CtrolBox_ID == sControlBoxID )
		{
			Site_ID.Format("%d",pApp->pGlideHandling->CCM_GlideBuffer[i].SITE_ID);
			m_cmbSiteID.SelectString(0,Site_ID );
			m_cmbSiteID.GetWindowText(sSite_ID);
			break;
		}
	}

	PostMessage(WM_CHECK_OK_BTN, NULL, NULL);	

}

