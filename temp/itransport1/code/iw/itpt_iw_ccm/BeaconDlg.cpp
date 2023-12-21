// BeaconDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "BeaconDlg.h"
#include "MainFrm.h"
//#include "TechAlarmView.h"
#include "TrafficAlertView.h"
#include "ReadingView.h"
#include "IWErrorLog.h"
#include <string>

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#ifndef ENABLE_LOG
#define ENABLE_LOG
#endif

/////////////////////////////////////////////////////////////////////////////
// CBeaconDlg dialog


CBeaconDlg::CBeaconDlg(CWnd* pParent /*=NULL*/)
	: CBDialog(CBeaconDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CBeaconDlg)
	//}}AFX_DATA_INIT

	m_bAlarm = m_bAlert = m_bFire = m_bFlood = false;
	i= 0;

	altCount = 0;
	m_bFireAlarmPlay =false;
}

CBeaconDlg::~CBeaconDlg()
{
	KillTimer(1);

    VERIFY(this->amdUninitialize());
	VERIFY(this->amdVolumeUninitialize());

}

void CBeaconDlg::DoDataExchange(CDataExchange* pDX)
{
	CBDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CBeaconDlg)
	DDX_Control(pDX, IDC_FLOOD, m_Flood);
	DDX_Control(pDX, IDC_BACKGROUND, m_Background);  
	DDX_Control(pDX, IDC_ALARM, m_Alarm);
	DDX_Control(pDX, IDC_ALERT, m_Alert);
	DDX_Control(pDX, IDC_FIRE, m_Fire);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CBeaconDlg, CBDialog)
	//{{AFX_MSG_MAP(CBeaconDlg)
	ON_WM_TIMER()
	ON_WM_LBUTTONDOWN()
	//}}AFX_MSG_MAP
	ON_COMMAND(ID_HELP_FINDER, OnIWHelp)
	ON_COMMAND(ID_HELP, OnIWHelp)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CBeaconDlg message handlers

BOOL CBeaconDlg::OnInitDialog() 
{
	CBDialog::OnInitDialog();




        m_tooltip.Create(this);
		m_tooltip.Activate(TRUE);
        m_tooltip.SetMaxTipWidth(SHRT_MAX); 
		// TODO: Use one of the following forms to add controls:
     

        m_bFireLocation[0] = false;
        m_bFireLocation[1] = false;
        m_bFireLocation[2] = false;
		m_bFireLocation[3] = false;			//WangDa added for WVT version
        m_bFireLocation[4] = false;
		m_bFireLocation[5] = false;			//Zhenbiao added for SGT version
        m_bFireLocation[6] = false;

	CString sBackground;
	sBackground.Format(CGlobeVar::CCM_PATH + "clouds.bmp");//,sIWPath);
	SetWindowPos(&this->wndTopMost,0,0,0,0,SWP_NOMOVE|SWP_NOSIZE);	

	oBitmapAlertOn.LoadBitmap(IDB_BITMAP_ALERT_ON);
	oBitmapAlertOff.LoadBitmap(IDB_BITMAP_ALERT_OFF);

	

	oBitmapAlarmOn.LoadBitmap(IDB_BITMAP_ALARM_ON);
	oBitmapAlarmOff.LoadBitmap(IDB_BITMAP_ALARM_OFF);

	oBitmapFireOn.LoadBitmap(IDB_BITMAP_FIRE_ON);
	oBitmapFireOff.LoadBitmap(IDB_BITMAP_FIRE_OFF);
		
	oBitmapFloodOn.LoadBitmap(IDB_BITMAP_FLOOD_ON);
	oBitmapFloodOff.LoadBitmap(IDB_BITMAP_FLOOD_OFF);

	SetBitmapStyle(StyleTile);

	RECT rect;
	GetWindowRect(&rect);
	m_Background.SetWindowPos(NULL,0,0,rect.right,rect.bottom,SWP_SHOWWINDOW);
	m_Background.SetWindowText(sBackground);
//	SetBitmap(IDB_BM_BACKGROUND);

	SetTimer(1,700,NULL);

	// TODO: Add extra initialization here
	
   /*
    HMODULE hModule = GetModuleHandle("user32.dll");
    FUNC1 SetLayeredWindowAttributes;
    SetLayeredWindowAttributes =  (FUNC1) GetProcAddress (hModule, _T( "SetLayeredWindowAttributes" ) );
    SetWindowLong(GetSafeHwnd(), GWL_EXSTYLE, GetWindowLong(GetSafeHwnd(), GWL_EXSTYLE) | 0x80000L);
    // 70% alpha
    SetLayeredWindowAttributes(GetSafeHwnd(), 0, (255 * 70) / 100, 0x2);
   */

   
		// TODO: Add extra initialization here
		if (this->amdInitialize())
	{
	

		// get the Control ID and the names
		if (this->amdGetMasterMuteControl())
		{


			// get the initial value of the Master Mute control
			LONG lVal = 0;
			if (this->amdGetMasterMuteValue(lVal))
			{
				// lVal may be zero or nonzero.
				// m_bMute needs to be 0 or 1 in order for DDX_Check to work.
				m_bMute = (lVal != 0);
			}
			else
			{
				ASSERT(FALSE);
			}
		}


//		VERIFY(this->UpdateData(FALSE));
	}
	else
	{
		ASSERT(FALSE);
	}
	

   //// Volume
	if (this->amdVolumeInitialize())
	{
		

		// get the Control ID and the names
		if (this->amdGetMasterVolumeControl())
		{


			// get the initial value of the Master Volume control
			DWORD dwVal = 0;
			if (this->amdGetMasterVolumeValue(dwVal))
			{
		
			}
			else
			{
				ASSERT(FALSE);
			}
		}

//		VERIFY(this->UpdateData(FALSE));
	}
	else
	{
		ASSERT(FALSE);
	}



	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CBeaconDlg::OnTimer(UINT nIDEvent) 
{
	// TODO: Add your message handler code here and/or call default
	//int altCount, almCount, frCount;
	altCount=(i++)%3;

	if (m_bAlert == true)
	{
		
		if(altCount==0)
			m_Alert.SetBitmap(oBitmapAlertOff.operator HBITMAP());
		else if ((altCount ==1) )
		{
			m_Alert.SetBitmap(oBitmapAlertOn.operator HBITMAP());
		}
	}

	else
	{
		m_Alert.SetBitmap(oBitmapAlertOff.operator HBITMAP());
	}


	if (m_bAlarm == true)
	{
	//	almCount=(j++)%3;

	//	if(almCount==0)
		if(altCount==0)
			m_Alarm.SetBitmap(oBitmapAlarmOff.operator HBITMAP());

		else if (altCount == 1)//if (almCount== 1)
			m_Alarm.SetBitmap(oBitmapAlarmOn.operator HBITMAP());

	}

	else
	{
		m_Alarm.SetBitmap(oBitmapAlarmOff.operator HBITMAP());
	}

	if (m_bFire == true)
	{
		//frCount=(k++)%3;
		CIWErrorLog Logs;
		
		CString test;
		test.Format("%d", altCount);
		Logs.Trace(_T("test timer alarm"), test);
	//	if(frCount==0)
		if(altCount==0)
			m_Fire.SetBitmap(oBitmapFireOff.operator HBITMAP());

		else if (altCount == 1)// if (frCount == 1)
			m_Fire.SetBitmap(oBitmapFireOn.operator HBITMAP());

	
		CString sMsg ="";
		if(m_bFireLocation[0]) {
			sMsg = "Fire in CTE Tunnel \n";
				
			if(!m_bFireAlarmPlay) {
			    m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay =true;
          }

		}
	
		if(m_bFireLocation[1]) {
			sMsg = sMsg + "Fire in FCT Tunnel\n";
            	
			if(!m_bFireAlarmPlay) {
			    m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay =true;
            }
		}
		
		if(m_bFireLocation[2]) {
			sMsg = sMsg + "Fire in FCT Facility Building";
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay = true;
			}

		}

		if(m_bFireLocation[3]) {						//WangDa added for WVT version
			sMsg = sMsg + "Fire in WVT Tunnel\n";
			
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay =true;
	        }
		}
		
		if(m_bFireLocation[4]) {
			sMsg = sMsg + "Fire in WVT Facility Building";
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay = true;
			}	
		}

		if(m_bFireLocation[5]) {						//Zhenbiao added for SGT version
			sMsg = sMsg + "Fire in SGT Tunnel\n";
	
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay =true;
            }
		}
		
		if(m_bFireLocation[6]) {
			sMsg = sMsg + "Fire in SGT Facility Building";
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay = true;
			}	
		}

		m_tooltip.AddTool(GetDlgItem(IDC_FIRE), sMsg);
	}
	else
	{
		CIWErrorLog Log;
		Log.Trace("fire ack alarm", "testtt");
		m_Fire.SetBitmap(oBitmapFireOff.operator HBITMAP());
		m_tooltip.AddTool(GetDlgItem(IDC_FIRE), "");

		BOOL bRtn = sndPlaySound(NULL, SND_MEMORY | SND_ASYNC| SND_LOOP);
		m_bMute = true;
//     VERIFY(this->amdSetMasterMuteValue(m_bMute));
		m_bFireAlarmPlay =false;
	}
	
	if (m_bFlood == true)
	{
		if(altCount==0){
			m_Flood.SetBitmap(oBitmapFloodOff.operator HBITMAP());
		}
		else if ((altCount ==1) )
		{
			m_Flood.SetBitmap(oBitmapFloodOn.operator HBITMAP());
		}
	}
	else
	{
		m_Flood.SetBitmap(oBitmapFloodOff.operator HBITMAP());
	}

	CDialog::OnTimer(nIDEvent);
}

void CBeaconDlg::OnLButtonDown(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	PostMessage( WM_NCLBUTTONDOWN, HTCAPTION, MAKELPARAM( point.x, point.y));

	CDialog::OnLButtonDown(nFlags, point);
}


void CBeaconDlg::OnCancel() 
{
	// TODO: Add extra cleanup here
	 
	return;
}

void CBeaconDlg::OnOK() 
{
	// TODO: Add extra cleanup here
	return;

}

void CBeaconDlg::SetFireBeacon(CString test) 
{
	CIWErrorLog Logs;
	if (m_bFire == true)
	{	
		m_Fire.SetBitmap(oBitmapFireOn.operator HBITMAP());
		CString sMsg ="";
		if(m_bFireLocation[0]) {
			sMsg = "Fire in CTE Tunnel \n";
				
			if(!m_bFireAlarmPlay) {
			    m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay =true;
            }

		}
	
		if(m_bFireLocation[1]) {
			sMsg = sMsg + "Fire in FCT Tunnel\n";
            	
			if(!m_bFireAlarmPlay) {
			    m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay =true;
            }
		}
		
		if(m_bFireLocation[2]) {
			sMsg = sMsg + "Fire in FCT Facility Building";
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay = true;
			}

		}

		if(m_bFireLocation[3]) {						//WangDa added for WVT version
			sMsg = sMsg + "Fire in WVT Tunnel\n";
			
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay =true;
            }
		}
		
		if(m_bFireLocation[4]) {
			sMsg = sMsg + "Fire in WVT Facility Building";
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay = true;
			}	
		}

		if(m_bFireLocation[5]) {						//Zhenbiao added for SGT version
			sMsg = sMsg + "Fire in SGT Tunnel\n";
			
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay =true;
            }
		}
		
		if(m_bFireLocation[6]) {
			sMsg = sMsg + "Fire in SGT Facility Building";
			if(!m_bFireAlarmPlay) {
				m_bMute = false;
				VERIFY(this->amdSetMasterMuteValue(m_bMute));
				PlayResource("FireAlarm");
				m_bFireAlarmPlay = true;
			}	
		}
		Logs.Trace(_T("test true fire alarm"), sMsg);
		m_tooltip.AddTool(GetDlgItem(IDC_FIRE), sMsg);
	}
	else
	{
		Logs.Trace(_T("test false fire alarm"), test);
		m_Fire.SetBitmap(oBitmapFireOff.operator HBITMAP());
		m_tooltip.AddTool(GetDlgItem(IDC_FIRE), "");

		BOOL bRtn = sndPlaySound(NULL, SND_MEMORY | SND_ASYNC| SND_LOOP);
		m_bMute = true;
//     VERIFY(this->amdSetMasterMuteValue(m_bMute));
		m_bFireAlarmPlay =false;
	}
}


void CBeaconDlg::OnIWHelp()
{
	// TODO: Add your command handler code here
	HWND hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::/beacon.htm",		
				HH_DISPLAY_TOPIC,
				NULL) ;


}


BOOL CBeaconDlg::PreTranslateMessage(MSG* pMsg)
{
	// The following block was added by the ToolTips component.

	{
		// Let the ToolTip process this message.
		m_tooltip.RelayEvent(pMsg);
	}


	return CDialog::PreTranslateMessage(pMsg);	// This was added by the ToolTips component.

}





bool CBeaconDlg::PlayResource(LPTSTR lpName)
  {
   BOOL bRtn;
    LPSTR lpRes;
    HANDLE hRes;
    HRSRC hResInfo;
    HINSTANCE Nl=AfxGetInstanceHandle();

    /* Find the WAVE resource. */
    hResInfo= FindResource(Nl,lpName,"WAVE");
    if(hResInfo == NULL)
       return FALSE;
    /* Load the WAVE resource. */

    hRes = LoadResource(Nl,hResInfo);
    if (hRes == NULL)
      return FALSE;

    /* Lock the WAVE resource and play it. */
    lpRes=(LPSTR)LockResource(hRes);
    if(lpRes==NULL)
      return FALSE;

    //bRtn = sndPlaySound(lpRes, SND_MEMORY | SND_SYNC);

	bRtn = sndPlaySound(lpRes, SND_MEMORY | SND_ASYNC| SND_LOOP);


    if(bRtn == NULL)
      return FALSE;

    /* Free the WAVE resource and return success or failure. */
    FreeResource(hRes);
    return TRUE;

  }
  


BOOL CBeaconDlg::amdInitialize()
{
	ASSERT(m_hMixer == NULL);

	// get the number of mixer devices present in the system
	m_nNumMixers = ::mixerGetNumDevs();

	m_hMixer = NULL;
	::ZeroMemory(&m_mxcaps, sizeof(MIXERCAPS));

	m_strDstLineName.Empty();
	m_strMuteControlName.Empty();
	m_dwMuteControlID = 0;

	// open the first mixer
	// A "mapper" for audio mixer devices does not currently exist.
	if (m_nNumMixers != 0)
	{
		if (::mixerOpen(&m_hMixer,
						0,
						reinterpret_cast<DWORD>(this->GetSafeHwnd()),
						NULL,
						MIXER_OBJECTF_MIXER | CALLBACK_WINDOW)
			!= MMSYSERR_NOERROR)
		{
			return FALSE;
		}

		if (::mixerGetDevCaps(reinterpret_cast<UINT>(m_hMixer),
							  &m_mxcaps, sizeof(MIXERCAPS))
			!= MMSYSERR_NOERROR)
		{
			return FALSE;
		}
	}

	return TRUE;
}

BOOL CBeaconDlg::amdUninitialize()
{
	BOOL bSucc = TRUE;

	if (m_hMixer != NULL)
	{
		bSucc = (::mixerClose(m_hMixer) == MMSYSERR_NOERROR);
		m_hMixer = NULL;
	}

	return bSucc;
}

BOOL CBeaconDlg::amdGetMasterMuteControl()
{
	if (m_hMixer == NULL)
	{
		return FALSE;
	}

	// get dwLineID
	MIXERLINE mxl;
	mxl.cbStruct = sizeof(MIXERLINE);
	mxl.dwComponentType = MIXERLINE_COMPONENTTYPE_DST_SPEAKERS;
	if (::mixerGetLineInfo(reinterpret_cast<HMIXEROBJ>(m_hMixer),
						   &mxl,
						   MIXER_OBJECTF_HMIXER |
						   MIXER_GETLINEINFOF_COMPONENTTYPE)
		!= MMSYSERR_NOERROR)
	{
		return FALSE;
	}

	// get dwControlID
	MIXERCONTROL mxc;
	MIXERLINECONTROLS mxlc;
	mxlc.cbStruct = sizeof(MIXERLINECONTROLS);
	mxlc.dwLineID = mxl.dwLineID;
	mxlc.dwControlType = MIXERCONTROL_CONTROLTYPE_MUTE;
	mxlc.cControls = 1;
	mxlc.cbmxctrl = sizeof(MIXERCONTROL);
	mxlc.pamxctrl = &mxc;
	if (::mixerGetLineControls(reinterpret_cast<HMIXEROBJ>(m_hMixer),
							   &mxlc,
							   MIXER_OBJECTF_HMIXER |
							   MIXER_GETLINECONTROLSF_ONEBYTYPE)
		!= MMSYSERR_NOERROR)
	{
		return FALSE;
	}

	// store dwControlID
	m_strDstLineName = mxl.szName;
	m_strMuteControlName = mxc.szName;
	m_dwMuteControlID = mxc.dwControlID;

	return TRUE;
}

BOOL CBeaconDlg::amdGetMasterMuteValue(LONG &lVal) const
{
	if (m_hMixer == NULL)
	{
		return FALSE;
	}

	MIXERCONTROLDETAILS_BOOLEAN mxcdMute;
	MIXERCONTROLDETAILS mxcd;
	mxcd.cbStruct = sizeof(MIXERCONTROLDETAILS);
	mxcd.dwControlID = m_dwMuteControlID;
	mxcd.cChannels = 1;
	mxcd.cMultipleItems = 0;
	mxcd.cbDetails = sizeof(MIXERCONTROLDETAILS_BOOLEAN);
	mxcd.paDetails = &mxcdMute;
	if (::mixerGetControlDetails(reinterpret_cast<HMIXEROBJ>(m_hMixer),
								 &mxcd,
								 MIXER_OBJECTF_HMIXER |
								 MIXER_GETCONTROLDETAILSF_VALUE)
		!= MMSYSERR_NOERROR)
	{
		return FALSE;
	}
	
	lVal = mxcdMute.fValue;

	return TRUE;
}

BOOL CBeaconDlg::amdSetMasterMuteValue(LONG lVal) const
{
	if (m_hMixer == NULL)
	{
		return FALSE;
	}

	MIXERCONTROLDETAILS_BOOLEAN mxcdMute = { lVal };
	MIXERCONTROLDETAILS mxcd;
	mxcd.cbStruct = sizeof(MIXERCONTROLDETAILS);
	mxcd.dwControlID = m_dwMuteControlID;
	mxcd.cChannels = 1;
	mxcd.cMultipleItems = 0;
	mxcd.cbDetails = sizeof(MIXERCONTROLDETAILS_BOOLEAN);
	mxcd.paDetails = &mxcdMute;
	if (::mixerSetControlDetails(reinterpret_cast<HMIXEROBJ>(m_hMixer),
								 &mxcd,
								 MIXER_OBJECTF_HMIXER |
								 MIXER_SETCONTROLDETAILSF_VALUE)
		!= MMSYSERR_NOERROR)
	{
		return FALSE;
	}
	
	return TRUE;
}





BOOL CBeaconDlg::amdVolumeInitialize()
{
	ASSERT(m_hMixer == NULL);

	// get the number of mixer devices present in the system
	m_nNumMixers = ::mixerGetNumDevs();

	m_hMixer = NULL;
	::ZeroMemory(&m_mxcaps, sizeof(MIXERCAPS));

	m_strDstLineName.Empty();
	m_strVolumeControlName.Empty();
	m_dwMinimum = 0;
	m_dwMaximum = 0;
	m_dwVolumeControlID = 0;

	// open the first mixer
	// A "mapper" for audio mixer devices does not currently exist.
	if (m_nNumMixers != 0)
	{
		if (::mixerOpen(&m_hMixer,
						0,
						reinterpret_cast<DWORD>(this->GetSafeHwnd()),
						NULL,
						MIXER_OBJECTF_MIXER | CALLBACK_WINDOW)
			!= MMSYSERR_NOERROR)
		{
			return FALSE;
		}

		if (::mixerGetDevCaps(reinterpret_cast<UINT>(m_hMixer),
							  &m_mxcaps, sizeof(MIXERCAPS))
			!= MMSYSERR_NOERROR)
		{
			return FALSE;
		}
	}

	return TRUE;
}

BOOL CBeaconDlg::amdVolumeUninitialize()
{
	BOOL bSucc = TRUE;

	if (m_hMixer != NULL)
	{
		bSucc = (::mixerClose(m_hMixer) == MMSYSERR_NOERROR);
		m_hMixer = NULL;
	}

	return bSucc;
}

BOOL CBeaconDlg::amdGetMasterVolumeControl()
{
	if (m_hMixer == NULL)
	{
		return FALSE;
	}

	// get dwLineID
	MIXERLINE mxl;
	mxl.cbStruct = sizeof(MIXERLINE);
	mxl.dwComponentType = MIXERLINE_COMPONENTTYPE_DST_SPEAKERS;
	if (::mixerGetLineInfo(reinterpret_cast<HMIXEROBJ>(m_hMixer),
						   &mxl,
						   MIXER_OBJECTF_HMIXER |
						   MIXER_GETLINEINFOF_COMPONENTTYPE)
		!= MMSYSERR_NOERROR)
	{
		return FALSE;
	}

	// get dwControlID
	MIXERCONTROL mxc;
	MIXERLINECONTROLS mxlc;
	mxlc.cbStruct = sizeof(MIXERLINECONTROLS);
	mxlc.dwLineID = mxl.dwLineID;
	mxlc.dwControlType = MIXERCONTROL_CONTROLTYPE_VOLUME;
	mxlc.cControls = 1;
	mxlc.cbmxctrl = sizeof(MIXERCONTROL);
	mxlc.pamxctrl = &mxc;
	if (::mixerGetLineControls(reinterpret_cast<HMIXEROBJ>(m_hMixer),
							   &mxlc,
							   MIXER_OBJECTF_HMIXER |
							   MIXER_GETLINECONTROLSF_ONEBYTYPE)
		!= MMSYSERR_NOERROR)
	{
		return FALSE;
	}

	// store dwControlID
	m_strDstLineName = mxl.szName;
	m_strVolumeControlName = mxc.szName;
	m_dwMinimum = mxc.Bounds.dwMinimum;
	m_dwMaximum = mxc.Bounds.dwMaximum;
	m_dwVolumeControlID = mxc.dwControlID;

	return TRUE;
}

BOOL CBeaconDlg::amdGetMasterVolumeValue(DWORD &dwVal) const
{
	if (m_hMixer == NULL)
	{
		return FALSE;
	}

	MIXERCONTROLDETAILS_UNSIGNED mxcdVolume;
	MIXERCONTROLDETAILS mxcd;
	mxcd.cbStruct = sizeof(MIXERCONTROLDETAILS);
	mxcd.dwControlID = m_dwVolumeControlID;
	mxcd.cChannels = 1;
	mxcd.cMultipleItems = 0;
	mxcd.cbDetails = sizeof(MIXERCONTROLDETAILS_UNSIGNED);
	mxcd.paDetails = &mxcdVolume;
	if (::mixerGetControlDetails(reinterpret_cast<HMIXEROBJ>(m_hMixer),
								 &mxcd,
								 MIXER_OBJECTF_HMIXER |
								 MIXER_GETCONTROLDETAILSF_VALUE)
		!= MMSYSERR_NOERROR)
	{
		return FALSE;
	}
	
	dwVal = mxcdVolume.dwValue;

	return TRUE;
}

BOOL CBeaconDlg::amdSetMasterVolumeValue(DWORD dwVal) const
{
	if (m_hMixer == NULL)
	{
		return FALSE;
	}

	MIXERCONTROLDETAILS_UNSIGNED mxcdVolume = { dwVal };
	MIXERCONTROLDETAILS mxcd;
	mxcd.cbStruct = sizeof(MIXERCONTROLDETAILS);
	mxcd.dwControlID = m_dwVolumeControlID;
	mxcd.cChannels = 1;
	mxcd.cMultipleItems = 0;
	mxcd.cbDetails = sizeof(MIXERCONTROLDETAILS_UNSIGNED);
	mxcd.paDetails = &mxcdVolume;
	if (::mixerSetControlDetails(reinterpret_cast<HMIXEROBJ>(m_hMixer),
								 &mxcd,
								 MIXER_OBJECTF_HMIXER |
								 MIXER_SETCONTROLDETAILSF_VALUE)
		!= MMSYSERR_NOERROR)
	{
		return FALSE;
	}
	
	return TRUE;
}
