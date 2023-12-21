#if !defined(AFX_IRLABELCFG_H__C642B521_7519_4E7A_9BA1_2A05391CE151__INCLUDED_)
#define AFX_IRLABELCFG_H__C642B521_7519_4E7A_9BA1_2A05391CE151__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// IRLabelCfg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CIRLabelCfg dialog
#define		IR_TIMEOUT_INTERVAL		60000
#include "ReportUnSort.h"
class CIWApp;
class CIRLabelCfg : public CControllableDialog
{
// Construction
public:
	CIRLabelCfg(CWnd* pParent = NULL);   // standard constructor

	CIWApp *pApp;
	CMainFrame *pFrame;
	int	validateCase(int);
	void case1ShowWindow();
	void case2ShowWindow();
	void case3HideWindow();
	void displayIRLabel(int);
	void dispViewVehCateStruct();
	void dispViewWeatherDetailStruct();
	void dispViewWeatherEventStruct();
	void dispViewOpinionStruct();
	void dispVisibilityStruct();
	void dispViewBreakdnTypeStruct();
	void dispViewTrafficStateStruct();
	void dispViewObstacleTypeStruct();
	void dispViewRwTypeStruct();
	void dispViewPartnerTypeStruct();
	void dispViewDangerTypeStruct();
	void dispViewTowingTypeStruct();
	void dispViewRoadStateStruct();
	void dispViewSourceStruct();
	void dispViewAccType();
	void refreshView();
	void exchangeUpList(int);
	void exchangeDownList(int);

	int		m_iFormStatus;
	int		cSelection;
	bool	m_bDialogStatus;
	bool	m_bAddInProgress;
	bool	m_bEditInProgress;
	bool	m_iThreadRetVal;
	CString	szEdit;
	CCorbaIwClient	*m_pCorbaClient;
	enum itransport::IR_Label m_irLabel;
	
	// new addition. to be removed
/*	struct IrAccidentStruct 
	{
		short ACC_TYPE_ID;
		CString ACC_TYPE_DESC;
		short DISP_SEQ;
	};
	
	struct  IrEntranceStruct
	{
		CString ENTRANCE_CODE;
		CString ENTRANCE_NAME;
		CString EWAY_LAB;
		short DIR;
		short DISP_SEQ;
	};
	
	struct  IrExitStruct 
	{
		CString EXIT_CODE;
		CString EXIT_NAME;
		CString EWAY_LAB;
		short DIR;
		short DISP_SEQ;
	};
	
	struct  IrSourceStruct
	{
		short SOURCE_ID;
		CString SOURCE_DESC;
		short DISP_SEQ;
	};
	
	struct  IrRoadStateStruct 
	{
		short ROAD_STATE_ID;
		CString ROAD_STATE_DESC;
		short DISP_SEQ;
	};
	
	struct  IrTowingTypeStruct 
	{
		
		short TOWING_TYPE_ID;
        CString TOWING_TYPE_DESC;
		short DISP_SEQ;
	};
	
	struct  IrDangerTypeStruct
	{
		short DANGER_TYPE_ID;
		CString DANGER_TYPE_DESC;
		short DISP_SEQ;
	};
	
	struct  IrPartnerTypeStruct 
	{
		short PARTNER_TYPE_ID;
		CString PARTNER_TYPE_DESC;
		short DISP_SEQ;
	};
	
	struct  IrRdwkTypeStruct 
	{
		short RDWK_TYPE_ID;
		CString RDWK_TYPE_DESC;
		short DISP_SEQ;
	};
	
	struct  IrObstacleTypeStruct 
	{
		short OBSTACLE_TYPE_ID;
		CString OBSTACLE_TYPE_DESC;
		short DISP_SEQ;
	};
	    
	struct  IrTrafficStateStruct 
	{
		short TRAFFIC_STATE_ID;
		CString TRAFFIC_STATE_DESC;
		short DISP_SEQ;
	};

	struct  IrBrkdnTypeStruct 
	{
		short BREAKDOWN_TYPE_ID;
		CString BREAKDOWN_TYPE_DESC;
		short DISP_SEQ;
	};
	   
	struct  IrVisibilityStruct 
	{
		short VISIBILITY_ID;
		CString VISIBILITY_DESC;
		short DISP_SEQ;
	};
	   
	struct  IrOpinionStruct 
	{
		short OPINION_ID;
		CString OPINION_DESC;
		short DISP_SEQ;
	};
	   
	struct  IrWeatherEventStruct 
	{
		short WEATHER_EVENT_ID;
		CString WEATHER_EVENT_DESC;
		short DISP_SEQ;
	};
	   
	struct  IrWeatherDetailStruct
	{
		short WEATHER_DETAIL_ID;
		short WEATHER_EVENT_ID;
		CString WEATHER_DETAIL_DESC;
		short DISP_SEQ;
	};
	   
	struct  IrVehCateStruct 
	{
		short VEH_CATE_ID;
		CString VEH_CATE_DESC;
		short TOW_FLAG;
		short DISP_SEQ;
	};
*/	   
	// Label Buffer 
//	CArray<IrEntranceStruct, IrEntranceStruct> m_IrEntBuffer;
//	CArray<IrExitStruct, IrExitStruct> m_IrExitBuffer;
	
	CArray<CIRHandling::IrSourceStruct, CIRHandling::IrSourceStruct> m_IrSourceBuffer;
	CArray<CIRHandling::IrAccidentStruct, CIRHandling::IrAccidentStruct> m_IrAccTypeBuffer;
	CArray<CIRHandling::IrRoadStateStruct, CIRHandling::IrRoadStateStruct> m_IrRoadStateBuffer;
	
	CArray<CIRHandling::IrTowingTypeStruct, CIRHandling::IrTowingTypeStruct> m_IrTowingTypeBuffer;
	CArray<CIRHandling::IrDangerTypeStruct, CIRHandling::IrDangerTypeStruct> m_IrDangerTypeBuffer;
	CArray<CIRHandling::IrPartnerTypeStruct, CIRHandling::IrPartnerTypeStruct> m_IrPartnerTypeBuffer;

	CArray<CIRHandling::IrRdwkTypeStruct, CIRHandling::IrRdwkTypeStruct> m_IrRdwkTypeBuffer;
	CArray<CIRHandling::IrObstacleTypeStruct, CIRHandling::IrObstacleTypeStruct> m_IrObstacleTypeBuffer;
	CArray<CIRHandling::IrTrafficStateStruct, CIRHandling::IrTrafficStateStruct> m_IrTrafficStateBuffer;
	
	CArray<CIRHandling::IrBrkdnTypeStruct, CIRHandling::IrBrkdnTypeStruct> m_IrBrkdnTypeBuffer;
	CArray<CIRHandling::IrVisibilityStruct, CIRHandling::IrVisibilityStruct> m_IrVisibilityBuffer;
	CArray<CIRHandling::IrOpinionStruct, CIRHandling::IrOpinionStruct> m_IrOpinionBuffer;

	CArray<CIRHandling::IrWeatherEventStruct, CIRHandling::IrWeatherEventStruct> m_IrWeatherEventBuffer;
	CArray<CIRHandling::IrWeatherDetailStruct, CIRHandling::IrWeatherDetailStruct> m_IrWeatherDetailBuffer;
	CArray<CIRHandling::IrVehCateStruct, CIRHandling::IrVehCateStruct> m_IrVehCatBuffer;


	int GetEventDetailNumber(int iEventID);		//*YL*
	int GetEventID();							//*YL*
	
// Dialog Data
	//{{AFX_DATA(CIRLabelCfg)
	enum { IDD = IDD_DLG_IR_LABEL_CFG };
	CComboBox	m_LabelID_List;
	CBitmapButton	m_IR_DownBtn;
	CBitmapButton	m_IR_UpBtn;
	CStatic	m_Label_DescName;
	CStatic	m_Label_DispSeq;
	CStatic	m_Label_EventIDTF;
	CStatic	m_Label_ID;
	CEdit	m_IR_DescName;
	CEdit	m_IR_DispSeq;
	CEdit	m_IR_DetailTF;
	CEdit	m_IR_ID;
	CButton	m_IR_ApplyBtn;
	CStatic	m_test;
	CReportUnSort	m_IRLblDisplay;
	CComboBox	m_IRLblFields;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CIRLabelCfg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation

protected:

	// Generated message map functions
	//{{AFX_MSG(CIRLabelCfg)
	virtual BOOL OnInitDialog();
	afx_msg void OnSelchangeLblList();
	afx_msg void OnBtnApply();
	afx_msg void OnAddIRLabel();
	afx_msg void OnEditIRLabel();
	afx_msg void OnDelLabelBtn();
	afx_msg void OnClickLabelDisplay(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnClickUpBtn();
	afx_msg void OnClickDownBtn();
	afx_msg void OnItemchangedLabelDisplay(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnSelchangeIrcfgLabelidDropdwn();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_IRLABELCFG_H__C642B521_7519_4E7A_9BA1_2A05391CE151__INCLUDED_)
