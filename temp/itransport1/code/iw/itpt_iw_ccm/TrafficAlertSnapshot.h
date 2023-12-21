// TrafficAlertSnapshot.h: interface for the TrafficAlertSnapshot class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TRAFFICALERTSNAPSHOT_H__DFB93D2B_9C67_477B_BD66_C23E6DC8C14A__INCLUDED_)
#define AFX_TRAFFICALERTSNAPSHOT_H__DFB93D2B_9C67_477B_BD66_C23E6DC8C14A__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#define WM_SNAPSHOT_CLOSED WM_USER+1001

#include "commondialog.h"
class CTrafficAlertView;
class TrafficAlertSnapshot : public CDialog
{
	public:
		TrafficAlertSnapshot(CWnd* pParent = NULL);
		virtual ~TrafficAlertSnapshot();

		static bool SaveSnapShot(::itransport::byteSeq _snapshotFile);
		enum { IDD = IDD_DLG_TRAFFIC_ALERT_SNAPSHOT };
	private:
		static bool WriteToFile(CString path, char *buffer, int len);

		int iCounter;
		bool bReadyToDraw;
		CString m_loadingStatus;
		UINT m_nTimer;
		Image* m_pImage;
		CTrafficAlertView* m_pParent;

		CCommonDialog1	m_saveFileDlg;
		CButton m_saveBtn;
		CButton m_closeBtn;
		CStatic m_imageBox;
	protected:
		void ShowSnapshot();

		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
		//{{AFX_MSG(TrafficAlertSnapshot)
		virtual void PostNcDestroy();
		virtual BOOL OnInitDialog();
		afx_msg virtual void OnClose();
		afx_msg void OnPaint();
		afx_msg void OnTimer(UINT nIDEvent);
		afx_msg void OnSave();
		//}}AFX_MSG
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_TRAFFICALERTSNAPSHOT_H__DFB93D2B_9C67_477B_BD66_C23E6DC8C14A__INCLUDED_)
