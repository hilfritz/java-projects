// OIVmsLibConfig.cpp: implementation of the COIVmsLibConfig class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "OIVmsLibConfig.h"
#include "VmsLibDlg.h"		//*YL*
#include "MainFrm.h"
#include "VmsUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static CIWErrorLog Log;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COIVmsLibConfig::COIVmsLibConfig()
{
}

COIVmsLibConfig::~COIVmsLibConfig()
{
}

BOOL COIVmsLibConfig::GetEway_Config_VMS_Lib(CString sCurrentUserID, LPVOID pDataList)
{
	::itransport::Eway_Config_VMS_Lib_Seq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetEway_Config_VMS_Lib(sCurrentUserID, seqvar) == TRUE) {
		CGlobeVar::ST_Eway_Config_VMS_Lib stTmp;
		CArray <CGlobeVar::ST_Eway_Config_VMS_Lib, CGlobeVar::ST_Eway_Config_VMS_Lib> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_Eway_Config_VMS_Lib, CGlobeVar::ST_Eway_Config_VMS_Lib> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.lEWAY_CODE = (*seqvar)[i].eway_code;
			stTmp.sEWAY_LAB = (*seqvar)[i].eway_lab;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIVmsLibConfig::GetEac_Config_VMS_Lib(CString sCurrentUserID, LPVOID pDataList)
{
	::itransport::Eac_Config_VMS_Lib_Seq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetEac_Config_VMS_Lib(sCurrentUserID, seqvar) == TRUE) {
		CGlobeVar::ST_Eac_Config_VMS_Lib stTmp;
		CArray <CGlobeVar::ST_Eac_Config_VMS_Lib, CGlobeVar::ST_Eac_Config_VMS_Lib> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_Eac_Config_VMS_Lib, CGlobeVar::ST_Eac_Config_VMS_Lib> *)pDataList;

		aTmpList->RemoveAll();
		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.lEAC_CODE = (*seqvar)[i].eac_code;
			stTmp.sEAC_DESC = (*seqvar)[i].eac_desc;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIVmsLibConfig::GetPgs_Config_VMS_Lib(CString sCurrentUserID, LPVOID pDataList)
{
	::itransport::Pgs_Config_VMS_Lib_Seq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetPgs_Config_VMS_Lib(sCurrentUserID, seqvar) == TRUE) {
		CGlobeVar::ST_Pgs_Area_Config_VMS_Lib stTmp;
		CArray <CGlobeVar::ST_Pgs_Area_Config_VMS_Lib, CGlobeVar::ST_Pgs_Area_Config_VMS_Lib> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_Pgs_Area_Config_VMS_Lib, CGlobeVar::ST_Pgs_Area_Config_VMS_Lib> *)pDataList;

		aTmpList->RemoveAll();
		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.lPGS_AREA_CODE = (*seqvar)[i].pgs_area_id;
			stTmp.sPGS_AREA_NAME = (*seqvar)[i].pgs_area_name;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIVmsLibConfig::GetConfig_Eway(LPVOID pDataList)
{
	::itransport::EWayConfigStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_Eway(seqvar) == TRUE) {
		CGlobeVar::ST_EWayConfigStruct stTmp;
		CArray <CGlobeVar::ST_EWayConfigStruct, CGlobeVar::ST_EWayConfigStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_EWayConfigStruct, CGlobeVar::ST_EWayConfigStruct> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.EWAY_CODE = (*seqvar)[i].EWAY_CODE ;
			stTmp.sEWAY_LAB = (*seqvar)[i].EWAY_LAB;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIVmsLibConfig::GetConfig_VmsMsgCate(LPVOID pDataList)
{
	::itransport::VMSMsgCateStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_VmsMsgCate(seqvar) == TRUE) {
		CGlobeVar::ST_VMSMsgCateStruct stTmp;
		CArray <CGlobeVar::ST_VMSMsgCateStruct, CGlobeVar::ST_VMSMsgCateStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_VMSMsgCateStruct, CGlobeVar::ST_VMSMsgCateStruct> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.lCATEGORY_LABEL = (*seqvar)[i].CATEGORY_LABEL ;
			stTmp.sCATEGORY_NAME = (*seqvar)[i].CATEGORY_NAME;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIVmsLibConfig::GetConfig_EwayVmsCate(short eway_code, LPVOID pDataList)
{
	::itransport::VMSLibGeneralStructSeq_var seqvar;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_EwayVmsCate(eway_code, seqvar) == TRUE) {
		CGlobeVar::ST_VMSLibGeneralStruct stTmp;
		CArray <CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_VMSLibGeneralStruct, CGlobeVar::ST_VMSLibGeneralStruct> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.lEWAY_CODE = (*seqvar)[i].EWAY_CODE;
			stTmp.sVMS_TYPE = (*seqvar)[i].VMS_TYPE;
			stTmp.lCATEGORY_LABEL = (*seqvar)[i].CATEGORY_LABEL ;

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

UINT COIVmsLibConfig::Get_TIPLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tTip;
		
		short eac_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;
		
		::itransport::T_TIP_Seq_var seqvar;
		
		if (pThis->pCorbaClient->Get_TIPLibrary(eac_code, cate, seqvar) == TRUE)
		{
			CGlobeVar::ST_T_TIP stTmp;
			
			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tTip) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lEacCode = (*seqvar)[i].eway_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.rFlashing = (*seqvar)[i].Flashing;
					stTmp.DisplayMode = (*seqvar)[i].DisplayMode;
					stTmp.ToggleMode = (*seqvar)[i].ToggleMode;
					stTmp.lTemplateId = (*seqvar)[i].templateId;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine3 = (*seqvar)[i].Line3;
					stTmp.sLine4 = (*seqvar)[i].Line4;
					stTmp.sLine5 = (*seqvar)[i].Line5;
					stTmp.sLine6 = (*seqvar)[i].Line6;
					stTmp.sLineColor1 = (*seqvar)[i].LineColor1;
					stTmp.sLineColor2 = (*seqvar)[i].LineColor2;
					stTmp.sLineColor3 = (*seqvar)[i].LineColor3;
					stTmp.sLineColor4 = (*seqvar)[i].LineColor4;
					stTmp.sLineColor5 = (*seqvar)[i].LineColor5;
					stTmp.sLineColor6 = (*seqvar)[i].LineColor6;
					stTmp.rPicCode1 = (*seqvar)[i].PicCode1;
					stTmp.rPicCode2 = (*seqvar)[i].PicCode2;
					stTmp.rPicCode3 = (*seqvar)[i].PicCode3;
					stTmp.rPicCode4 = (*seqvar)[i].PicCode4;
					stTmp.rPicCode5 = (*seqvar)[i].PicCode5;
					
					pThis->aListTIP.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_TEPLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tTep;
		
		short eac_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;
		
		::itransport::T_TEP_Seq_var seqvar;
		
		if (pThis->pCorbaClient->Get_TEPLibrary(eac_code, cate, seqvar) == TRUE)
		{
			CGlobeVar::ST_T_TEP stTmp;
			
			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tTep) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lEacCode = (*seqvar)[i].eway_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.rFlashing = (*seqvar)[i].Flashing;
					stTmp.DisplayMode = (*seqvar)[i].DisplayMode;
					stTmp.ToggleMode = (*seqvar)[i].ToggleMode;
					stTmp.lTemplateId = (*seqvar)[i].templateId;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine3 = (*seqvar)[i].Line3;
					stTmp.sLine4 = (*seqvar)[i].Line4;
					stTmp.sLine5 = (*seqvar)[i].Line5;
					stTmp.sLine6 = (*seqvar)[i].Line6;
					stTmp.sLineColor1 = (*seqvar)[i].LineColor1;
					stTmp.sLineColor2 = (*seqvar)[i].LineColor2;
					stTmp.sLineColor3 = (*seqvar)[i].LineColor3;
					stTmp.sLineColor4 = (*seqvar)[i].LineColor4;
					stTmp.sLineColor5 = (*seqvar)[i].LineColor5;
					stTmp.sLineColor6 = (*seqvar)[i].LineColor6;
					stTmp.rPicCode1 = (*seqvar)[i].PicCode1;
					stTmp.rPicCode2 = (*seqvar)[i].PicCode2;
					stTmp.rPicCode3 = (*seqvar)[i].PicCode3;
					stTmp.rPicCode4 = (*seqvar)[i].PicCode4;
					stTmp.rPicCode5 = (*seqvar)[i].PicCode5;
					
					pThis->aListTEP.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_STColoredAVMSLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		char delimiter = '|';
		CStringArray fieldTokens;
		
		CTime tTimeStamp = pThis->tSvms;
		
		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;
		
		::itransport::T_ST_VMS_Seq_var seqvar;
		
		if (pThis->pCorbaClient->Get_AVMSLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_COLORVMS stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tSvms) {
					stTmp.lCategoryLabel = (*seqvar)[i].Category_Label;
					stTmp.lExpwayCode = (*seqvar)[i].Expway_Code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					stTmp.lSeq_No = i + 1;
					stTmp.sPage_Flag = (*seqvar)[i].Page_Flag;
					stTmp.sPage_Msg = (*seqvar)[i].Page_Msg;
					stTmp.sFlash_Mode = (*seqvar)[i].Flash_Mode;

					pThis->aListSGTAVMS.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
	
	return 0;
}

UINT COIVmsLibConfig::Get_STColoredEVMSLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		char delimiter = '|';
		CStringArray fieldTokens;
		
		CTime tTimeStamp = pThis->tSvms;
		
		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;
		
		::itransport::T_ST_VMS_Seq_var seqvar;
		
		if (pThis->pCorbaClient->Get_EVMSLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_COLORVMS stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tSvms) {
					stTmp.lCategoryLabel = (*seqvar)[i].Category_Label;
					stTmp.lExpwayCode = (*seqvar)[i].Expway_Code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					stTmp.lSeq_No = i + 1;
					stTmp.sPage_Flag = (*seqvar)[i].Page_Flag;
					stTmp.sPage_Msg = (*seqvar)[i].Page_Msg;
					stTmp.sFlash_Mode = (*seqvar)[i].Flash_Mode;

					pThis->aListSGTEVMS.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
	
	return 0;
}

UINT COIVmsLibConfig::Get_TTPLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTtp;

		short eac_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_TTP_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_TTPLibrary(eac_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_TTP stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tTtp) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lEacCode = (*seqvar)[i].eway_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.rFlashing = (*seqvar)[i].Flashing;
					stTmp.DisplayMode = (*seqvar)[i].DisplayMode;
					stTmp.ToggleMode = (*seqvar)[i].ToggleMode;
					stTmp.lTemplateId = (*seqvar)[i].templateId;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine3 = (*seqvar)[i].Line3;
					stTmp.sLine4 = (*seqvar)[i].Line4;
					stTmp.sLine5 = (*seqvar)[i].Line5;
					stTmp.sLine6 = (*seqvar)[i].Line6;
					stTmp.sLineColor1 = (*seqvar)[i].LineColor1;
					stTmp.sLineColor2 = (*seqvar)[i].LineColor2;
					stTmp.sLineColor3 = (*seqvar)[i].LineColor3;
					stTmp.sLineColor4 = (*seqvar)[i].LineColor4;
					stTmp.sLineColor5 = (*seqvar)[i].LineColor5;
					stTmp.sLineColor6 = (*seqvar)[i].LineColor6;
					stTmp.rPicCode1 = (*seqvar)[i].PicCode1;
					stTmp.rPicCode2 = (*seqvar)[i].PicCode2;
					stTmp.rPicCode3 = (*seqvar)[i].PicCode3;
					stTmp.rPicCode4 = (*seqvar)[i].PicCode4;
					stTmp.rPicCode5 = (*seqvar)[i].PicCode5;

					pThis->aListTTP.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

/**
 * @brief Get RVMS library and insert into CVmsLibDlg's aListRVMS
 *
 * @depend CVmsLibDlg pointer, cast from pParam
 * @depend CVmsLibDlg->lCurrentSelExpressway
 * @depend CVmsLibDlg->lCurrentSelCategory
 *
 * @param pParam
 * @post CVmsLibDlb::aListRVMS stores the list of RVMS
 *
 * @return
 */
UINT COIVmsLibConfig::Get_RVMSLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tRvms;

		short eac_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_RVMS_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_RVMSLibrary(eac_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_RVMS stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tRvms) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lEacCode = (*seqvar)[i].eac_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.rFlashing = (*seqvar)[i].Flashing;
					stTmp.DisplayMode = (*seqvar)[i].DisplayMode;
					stTmp.ToggleMode = (*seqvar)[i].ToggleMode;
					stTmp.lTemplateId = (*seqvar)[i].templateId;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine3 = (*seqvar)[i].Line3;
					stTmp.sLine4 = (*seqvar)[i].Line4;
					stTmp.sLine5 = (*seqvar)[i].Line5;
					stTmp.sLine6 = (*seqvar)[i].Line6;
					stTmp.sLineColor1 = (*seqvar)[i].LineColor1;
					stTmp.sLineColor2 = (*seqvar)[i].LineColor2;
					stTmp.sLineColor3 = (*seqvar)[i].LineColor3;
					stTmp.sLineColor4 = (*seqvar)[i].LineColor4;
					stTmp.sLineColor5 = (*seqvar)[i].LineColor5;
					stTmp.sLineColor6 = (*seqvar)[i].LineColor6;
					stTmp.rPicCode1 = (*seqvar)[i].PicCode1;
					stTmp.rPicCode2 = (*seqvar)[i].PicCode2;
					stTmp.rPicCode3 = (*seqvar)[i].PicCode3;
					stTmp.rPicCode4 = (*seqvar)[i].PicCode4;
					stTmp.rPicCode5 = (*seqvar)[i].PicCode5;

					pThis->aListRVMS.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_CVMSLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tCvms;

		short eac_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_CVMS_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_CVMSLibrary(eac_code, cate, seqvar) == TRUE)
		{
			CGlobeVar::ST_T_CVMS stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tCvms) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lEacCode = (*seqvar)[i].eac_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.rFlashing = (*seqvar)[i].Flashing;
					stTmp.DisplayMode = (*seqvar)[i].DisplayMode;
					stTmp.ToggleMode = (*seqvar)[i].ToggleMode;
					stTmp.lTemplateId = (*seqvar)[i].templateId;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine3 = (*seqvar)[i].Line3;
					stTmp.sLine4 = (*seqvar)[i].Line4;
					stTmp.sLine5 = (*seqvar)[i].Line5;
					stTmp.sLine6 = (*seqvar)[i].Line6;
					stTmp.sLineColor1 = (*seqvar)[i].LineColor1;
					stTmp.sLineColor2 = (*seqvar)[i].LineColor2;
					stTmp.sLineColor3 = (*seqvar)[i].LineColor3;
					stTmp.sLineColor4 = (*seqvar)[i].LineColor4;
					stTmp.sLineColor5 = (*seqvar)[i].LineColor5;
					stTmp.sLineColor6 = (*seqvar)[i].LineColor6;
					stTmp.rPicCode1 = (*seqvar)[i].PicCode1;
					stTmp.rPicCode2 = (*seqvar)[i].PicCode2;
					stTmp.rPicCode3 = (*seqvar)[i].PicCode3;
					stTmp.rPicCode4 = (*seqvar)[i].PicCode4;
					stTmp.rPicCode5 = (*seqvar)[i].PicCode5;

					pThis->aListCVMS.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_VMS1Library(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tVms1;

		short area_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_VMS1_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_VMS1Library(area_code, cate, seqvar) == TRUE)
		{
			CGlobeVar::ST_T_VMS1 stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tVms1) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lAreaCode = (*seqvar)[i].area_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					stTmp.lTemplateId = vms::getVms1TemplateId();
					stTmp.lSeq_No = i + 1;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine3 = (*seqvar)[i].Line3;
					stTmp.sLine4 = (*seqvar)[i].Line4;
					stTmp.sLine5 = (*seqvar)[i].Line5;
					stTmp.sLine6 = (*seqvar)[i].Line6;

					pThis->aListVMS1.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			AfxMessageBox("Failed to get vms1");
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_VMS2Library(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tVms2;

		short area_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_VMS2_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_VMS2Library(area_code, cate, seqvar) == TRUE)
		{
			CGlobeVar::ST_T_VMS2 stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tVms2) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lAreaCode = (*seqvar)[i].area_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					stTmp.lTemplateId = vms::getVms2TemplateId();
					stTmp.lSeq_No = i + 1;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine3 = (*seqvar)[i].Line3;

					pThis->aListVMS2.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_TIDLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTid;

		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_TID_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_TIDLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_TID stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tTid) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lExpwayCode = (*seqvar)[i].expway_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.rFlashing = (*seqvar)[i].Flashing;
					stTmp.rGraphicCode = (*seqvar)[i].GraphicCode;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine1a = (*seqvar)[i].Line1A;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine2a = (*seqvar)[i].Line2A;

					stTmp.sLine1.TrimRight();
					stTmp.sLine1a.TrimRight();
					stTmp.sLine2.TrimRight();
					stTmp.sLine2a.TrimRight();

					pThis->aListTID.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_TMDLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTmd;

		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_TMD_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_TMDLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_TMD stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tTmd) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lExpwayCode = (*seqvar)[i].expway_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.rFlashing = (*seqvar)[i].Flashing;
					stTmp.rGraphicCode = (*seqvar)[i].GraphicCode;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine1a = (*seqvar)[i].Line1A;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine2a = (*seqvar)[i].Line2A;

					stTmp.sLine1.TrimRight();
					stTmp.sLine1a.TrimRight();
					stTmp.sLine2.TrimRight();
					stTmp.sLine2a.TrimRight();

					pThis->aListTMD.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_TEDLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTed;

		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_TED_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_TEDLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_TED stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tTed) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lExpwayCode = (*seqvar)[i].expway_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine1a = (*seqvar)[i].Line1A;
					stTmp.sLine2 = (*seqvar)[i].Line2;
					stTmp.sLine2a = (*seqvar)[i].Line2A;
					stTmp.sLine3 = (*seqvar)[i].Line3;
					stTmp.sLine3a = (*seqvar)[i].Line3A;

					stTmp.sLine1.TrimRight();
					stTmp.sLine1a.TrimRight();
					stTmp.sLine2.TrimRight();
					stTmp.sLine2a.TrimRight();
					stTmp.sLine3.TrimRight();
					stTmp.sLine3a.TrimRight();

					pThis->aListTED.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_TTDLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTtd;

		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_TTD_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_TTDLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_TTD stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tTtd) {
					stTmp.lCategoryLabel = (*seqvar)[i].category_label;
					stTmp.lExpwayCode = (*seqvar)[i].expway_code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					//stTmp.lSeq_No = (*seqvar)[i].seq_No;
					stTmp.lSeq_No = i + 1;
					stTmp.sLine1 = (*seqvar)[i].Line1;
					stTmp.sLine1a = (*seqvar)[i].Line1A;
					stTmp.sLine1b = (*seqvar)[i].Line1B;

					stTmp.sLine1.TrimRight();
					stTmp.sLine1a.TrimRight();
					stTmp.sLine1b.TrimRight();

					pThis->aListTTD.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}


/*UINT COIVmsLibConfig::UpdateList_TSDLibrary(LPVOID pParam)     //WangDa TSD removed for WVT version
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTsd;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_ST_VMS var;
		::itransport::T_ST_VMS_Seq_var seqvar = new ::itransport::T_ST_VMS_Seq();

		CArray <WSV::ST_T_TSD, WSV::ST_T_TSD> *aTmpList;
		aTmpList = &pThis->aListTSDs;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tTsd) {
				var.VMS_Type = itransport::ST_TSD;
				var.Category_Label = (*aTmpList)[i].lCategoryLabel;
				var.Expway_Code = (*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.Seq_No = (*aTmpList)[i].lSeq_No;
				var.Page_Flag = (*aTmpList)[i].sPage_Flag;
				var.Page_Msg = (*aTmpList)[i].sPage_Msg;
				var.Flash_Mode = (*aTmpList)[i].sFlash_Mode;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_TSDLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}
*/
UINT COIVmsLibConfig::UpdateList_TIDLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTid;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_TID var;
		::itransport::T_TID_Seq_var seqvar = new ::itransport::T_TID_Seq();

		CArray <CGlobeVar::ST_T_TID, CGlobeVar::ST_T_TID> *aTmpList;
		aTmpList = &pThis->aListTIDs;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tTid) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.expway_code = (*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Flashing = (*aTmpList)[i].rFlashing;
				var.GraphicCode = (*aTmpList)[i].rGraphicCode;
				var.Line1 =	(*aTmpList)[i].sLine1;
				var.Line1A = (*aTmpList)[i].sLine1a;
				var.Line2 =	(*aTmpList)[i].sLine2;
				var.Line2A = (*aTmpList)[i].sLine2a;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_TIDLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_TMDLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTmd;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_TMD var;
		::itransport::T_TMD_Seq_var seqvar = new ::itransport::T_TMD_Seq();

		CArray <CGlobeVar::ST_T_TMD, CGlobeVar::ST_T_TMD> *aTmpList;
		aTmpList = &pThis->aListTMDs;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tTmd) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.expway_code = (*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Flashing = (*aTmpList)[i].rFlashing;
				var.GraphicCode = (*aTmpList)[i].rGraphicCode;
				var.Line1 =	(*aTmpList)[i].sLine1;
				var.Line1A = (*aTmpList)[i].sLine1a;
				var.Line2 =	(*aTmpList)[i].sLine2;
				var.Line2A = (*aTmpList)[i].sLine2a;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_TMDLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_TEDLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTed;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_TED var;
		::itransport::T_TED_Seq_var seqvar = new ::itransport::T_TED_Seq();

		CArray <CGlobeVar::ST_T_TED, CGlobeVar::ST_T_TED> *aTmpList;
		aTmpList = &pThis->aListTEDs;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tTed) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.expway_code = (*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Line1 =	(*aTmpList)[i].sLine1;
				var.Line1A = (*aTmpList)[i].sLine1a;
				var.Line2 =	(*aTmpList)[i].sLine2;
				var.Line2A = (*aTmpList)[i].sLine2a;
				var.Line3 =	(*aTmpList)[i].sLine3;
				var.Line3A = (*aTmpList)[i].sLine3a;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_TEDLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_TTDLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tTtd;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_TTD var;
		::itransport::T_TTD_Seq_var seqvar = new ::itransport::T_TTD_Seq();

		CArray <CGlobeVar::ST_T_TTD, CGlobeVar::ST_T_TTD> *aTmpList;
		aTmpList = &pThis->aListTTDs;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tTtd) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.expway_code = (*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Line1 =	(*aTmpList)[i].sLine1;
				var.Line1A = (*aTmpList)[i].sLine1a;
				var.Line1B = (*aTmpList)[i].sLine1b;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_TTDLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_TIPLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tTip;
		
		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;
		
		::itransport::T_TIP var;
		::itransport::T_TIP_Seq_var seqvar = new ::itransport::T_TIP_Seq();
		
		CArray <CGlobeVar::ST_T_TIP, CGlobeVar::ST_T_TIP> *aTmpList;
		aTmpList = &pThis->aListTIPs;
		
		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);
		
		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tTip) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.templateId = (*aTmpList)[i].lTemplateId;
				var.eway_code = (*aTmpList)[i].lEacCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Flashing = (*aTmpList)[i].rFlashing;
				var.DisplayMode = (*aTmpList)[i].DisplayMode;
				var.ToggleMode = (*aTmpList)[i].ToggleMode;
				var.Line1 = (*aTmpList)[i].sLine1;
				var.Line2 = (*aTmpList)[i].sLine2;
				var.Line3 = (*aTmpList)[i].sLine3;
				var.Line4 = (*aTmpList)[i].sLine4;
				var.Line5 = (*aTmpList)[i].sLine5;
				var.Line6 = (*aTmpList)[i].sLine6;
				var.LineColor1 = (*aTmpList)[i].sLineColor1;
				var.LineColor2 = (*aTmpList)[i].sLineColor2;
				var.LineColor3 = (*aTmpList)[i].sLineColor3;
				var.LineColor4 = (*aTmpList)[i].sLineColor4;
				var.LineColor5 = (*aTmpList)[i].sLineColor5;
				var.LineColor6 = (*aTmpList)[i].sLineColor6;
				var.PicCode1 = (*aTmpList)[i].rPicCode1;
				var.PicCode2 = (*aTmpList)[i].rPicCode2;
				var.PicCode3 = (*aTmpList)[i].rPicCode3;
				var.PicCode4 = (*aTmpList)[i].rPicCode4;
				var.PicCode5 = (*aTmpList)[i].rPicCode5;
				
				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}
		
		if (pThis->pCorbaClient->UpdateList_TIPLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_TEPLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tTep;
		
		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;
		
		::itransport::T_TEP var;
		::itransport::T_TEP_Seq_var seqvar = new ::itransport::T_TEP_Seq();
		
		CArray <CGlobeVar::ST_T_TEP, CGlobeVar::ST_T_TEP> *aTmpList;
		aTmpList = &pThis->aListTEPs;
		
		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);
		
		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tTep) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.templateId = (*aTmpList)[i].lTemplateId;
				var.eway_code = (*aTmpList)[i].lEacCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Flashing = (*aTmpList)[i].rFlashing;
				var.DisplayMode = (*aTmpList)[i].DisplayMode;
				var.ToggleMode = (*aTmpList)[i].ToggleMode;
				var.Line1 = (*aTmpList)[i].sLine1;
				var.Line2 = (*aTmpList)[i].sLine2;
				var.Line3 = (*aTmpList)[i].sLine3;
				var.Line4 = (*aTmpList)[i].sLine4;
				var.Line5 = (*aTmpList)[i].sLine5;
				var.Line6 = (*aTmpList)[i].sLine6;
				var.LineColor1 = (*aTmpList)[i].sLineColor1;
				var.LineColor2 = (*aTmpList)[i].sLineColor2;
				var.LineColor3 = (*aTmpList)[i].sLineColor3;
				var.LineColor4 = (*aTmpList)[i].sLineColor4;
				var.LineColor5 = (*aTmpList)[i].sLineColor5;
				var.LineColor6 = (*aTmpList)[i].sLineColor6;
				var.PicCode1 = (*aTmpList)[i].rPicCode1;
				var.PicCode2 = (*aTmpList)[i].rPicCode2;
				var.PicCode3 = (*aTmpList)[i].rPicCode3;
				var.PicCode4 = (*aTmpList)[i].rPicCode4;
				var.PicCode5 = (*aTmpList)[i].rPicCode5;
				
				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}
		
		if (pThis->pCorbaClient->UpdateList_TEPLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_TTPLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tTtp;
		
		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;
		CIWErrorLog log;
		log.TraceFormat("COIVmsLibConfig::UpdateList_TTPLibrary()", "Eway_code = %d; Cate = %d", eway_code, cate);
		
		::itransport::T_TTP var;
		::itransport::T_TTP_Seq_var seqvar = new ::itransport::T_TTP_Seq();
		
		CArray <CGlobeVar::ST_T_TTP, CGlobeVar::ST_T_TTP> *aTmpList;
		aTmpList = &pThis->aListTTPs;
		
		int i, iSize = aTmpList->GetSize();
		if (iSize == 0)
			log.Warning("COIVmsLibConfig::UpdateList_TTPLibrary()", "TTP list to be updated is empty");
		seqvar->length((::CORBA::ULong)iSize);
		
		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tTtp) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.templateId = (*aTmpList)[i].lTemplateId;
				var.eway_code = (*aTmpList)[i].lEacCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Flashing = (*aTmpList)[i].rFlashing;
				var.DisplayMode = (*aTmpList)[i].DisplayMode;
				var.ToggleMode = (*aTmpList)[i].ToggleMode;
				var.Line1 = (*aTmpList)[i].sLine1;
				var.Line2 = (*aTmpList)[i].sLine2;
				var.Line3 = (*aTmpList)[i].sLine3;
				var.Line4 = (*aTmpList)[i].sLine4;
				var.Line5 = (*aTmpList)[i].sLine5;
				var.Line6 = (*aTmpList)[i].sLine6;
				var.LineColor1 = (*aTmpList)[i].sLineColor1;
				var.LineColor2 = (*aTmpList)[i].sLineColor2;
				var.LineColor3 = (*aTmpList)[i].sLineColor3;
				var.LineColor4 = (*aTmpList)[i].sLineColor4;
				var.LineColor5 = (*aTmpList)[i].sLineColor5;
				var.LineColor6 = (*aTmpList)[i].sLineColor6;
				var.PicCode1 = (*aTmpList)[i].rPicCode1;
				var.PicCode2 = (*aTmpList)[i].rPicCode2;
				var.PicCode3 = (*aTmpList)[i].rPicCode3;
				var.PicCode4 = (*aTmpList)[i].rPicCode4;
				var.PicCode5 = (*aTmpList)[i].rPicCode5;
				log.Trace("COIVmsLibConfig::UpdateList_TTPLibrary()", "seqNo = " + StringUtil::toString((*aTmpList)[i].lSeq_No)
					+ "; flashing code = " + StringUtil::toString((*aTmpList)[i].rFlashing));
				
				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}
		
		if (pThis->pCorbaClient->UpdateList_TTPLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			CIWErrorLog Log;
			Log.InsertIPLog(_T("COIVmsLibConfig::UpdateList_TTPLibrary()"), _T("return true"));
			
			pThis->iThreadRetVal = 1;
			Log.InsertIPLog(_T("COIVmsLibConfig::UpdateList_TTPLibrary()"), _T("value of iThreadRetVal = ") + StringUtil::toString(pThis->iThreadRetVal));
		}
		else {
			CIWErrorLog Log;
			Log.InsertIPLog(_T("COIVmsLibConfig::UpdateList_TTPLibrary()"), _T("return false"));
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_RVMSLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tRvms;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;
		CIWErrorLog log;
		log.TraceFormat("COIVmsLibConfig::UpdateList_RVMSLibrary()", "Eway_code = %d; Cate = %d", eway_code, cate);

		::itransport::T_RVMS var;
		::itransport::T_RVMS_Seq_var seqvar = new ::itransport::T_RVMS_Seq();

		CArray <CGlobeVar::ST_T_RVMS, CGlobeVar::ST_T_RVMS&> *aTmpList;
		aTmpList = &pThis->aListRVMSs;

		int i, iSize = aTmpList->GetSize();
		if (iSize == 0)
			log.Warning("COIVmsLibConfig::UpdateList_RVMSLibrary()", "RVMS list to be updated is empty");
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tRvms) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.templateId = (*aTmpList)[i].lTemplateId;
				var.eac_code = (*aTmpList)[i].lEacCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Flashing = (*aTmpList)[i].rFlashing;
				var.DisplayMode = (*aTmpList)[i].DisplayMode;
				var.ToggleMode = (*aTmpList)[i].ToggleMode;
				var.Line1 = (*aTmpList)[i].sLine1;
				var.Line2 = (*aTmpList)[i].sLine2;
				var.Line3 = (*aTmpList)[i].sLine3;
				var.Line4 = (*aTmpList)[i].sLine4;
				var.Line5 = (*aTmpList)[i].sLine5;
				var.Line6 = (*aTmpList)[i].sLine6;
				var.LineColor1 = (*aTmpList)[i].sLineColor1;
				var.LineColor2 = (*aTmpList)[i].sLineColor2;
				var.LineColor3 = (*aTmpList)[i].sLineColor3;
				var.LineColor4 = (*aTmpList)[i].sLineColor4;
				var.LineColor5 = (*aTmpList)[i].sLineColor5;
				var.LineColor6 = (*aTmpList)[i].sLineColor6;
				var.PicCode1 = (*aTmpList)[i].rPicCode1;
				var.PicCode2 = (*aTmpList)[i].rPicCode2;
				var.PicCode3 = (*aTmpList)[i].rPicCode3;
				var.PicCode4 = (*aTmpList)[i].rPicCode4;
				var.PicCode5 = (*aTmpList)[i].rPicCode5;
				log.Trace("COIVmsLibConfig::UpdateList_RVMSLibrary()", "seqNo = " + StringUtil::toString((*aTmpList)[i].lSeq_No)
						+ "; flashing code = " + StringUtil::toString((*aTmpList)[i].rFlashing));

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_RVMSLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			CIWErrorLog Log;
			Log.InsertIPLog(_T("COIVmsLibConfig::UpdateList_RVMSLibrary()"), _T("return true"));

			pThis->iThreadRetVal = 1;
			Log.InsertIPLog(_T("COIVmsLibConfig::UpdateList_RVMSLibrary()"), _T("value of iThreadRetVal = ") + StringUtil::toString(pThis->iThreadRetVal));
		}
		else {
			CIWErrorLog Log;
			Log.InsertIPLog(_T("COIVmsLibConfig::UpdateList_RVMSLibrary()"), _T("return false"));
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_CVMSLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tCvms;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_CVMS var;
		::itransport::T_CVMS_Seq_var seqvar = new ::itransport::T_CVMS_Seq();

		CArray <CGlobeVar::ST_T_CVMS, CGlobeVar::ST_T_CVMS&> *aTmpList;
		aTmpList = &pThis->aListCVMSs;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tCvms) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.templateId = (*aTmpList)[i].lTemplateId;
				var.eac_code = (*aTmpList)[i].lEacCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Flashing = (*aTmpList)[i].rFlashing;
				var.DisplayMode = (*aTmpList)[i].DisplayMode;
				var.ToggleMode = (*aTmpList)[i].ToggleMode;
				var.Line1 = (*aTmpList)[i].sLine1;
				var.Line2 = (*aTmpList)[i].sLine2;
				var.Line3 = (*aTmpList)[i].sLine3;
				var.Line4 = (*aTmpList)[i].sLine4;
				var.Line5 = (*aTmpList)[i].sLine5;
				var.Line6 = (*aTmpList)[i].sLine6;
				var.LineColor1 = (*aTmpList)[i].sLineColor1;
				var.LineColor2 = (*aTmpList)[i].sLineColor2;
				var.LineColor3 = (*aTmpList)[i].sLineColor3;
				var.LineColor4 = (*aTmpList)[i].sLineColor4;
				var.LineColor5 = (*aTmpList)[i].sLineColor5;
				var.LineColor6 = (*aTmpList)[i].sLineColor6;
				var.PicCode1 = (*aTmpList)[i].rPicCode1;
				var.PicCode2 = (*aTmpList)[i].rPicCode2;
				var.PicCode3 = (*aTmpList)[i].rPicCode3;
				var.PicCode4 = (*aTmpList)[i].rPicCode4;
				var.PicCode5 = (*aTmpList)[i].rPicCode5;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_CVMSLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_VMS1Library(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tVms1;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_VMS1 var;
		::itransport::T_VMS1_Seq_var seqvar = new ::itransport::T_VMS1_Seq();

		CArray <CGlobeVar::ST_T_VMS1, CGlobeVar::ST_T_VMS1&> *aTmpList;
		aTmpList = &pThis->aListVMS1s;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tVms1) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.area_code = (*aTmpList)[i].lAreaCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Line1 = (*aTmpList)[i].sLine1;
				var.Line2 = (*aTmpList)[i].sLine2;
				var.Line3 = (*aTmpList)[i].sLine3;
				var.Line4 = (*aTmpList)[i].sLine4;
				var.Line5 = (*aTmpList)[i].sLine5;
				var.Line6 = (*aTmpList)[i].sLine6;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_VMS1Library(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_VMS2Library(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tVms2;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_VMS2 var;
		::itransport::T_VMS2_Seq_var seqvar = new ::itransport::T_VMS2_Seq();

		CArray <CGlobeVar::ST_T_VMS2, CGlobeVar::ST_T_VMS2&> *aTmpList;
		aTmpList = &pThis->aListVMS2s;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tVms2) {
				var.category_label = (*aTmpList)[i].lCategoryLabel;
				var.area_code = (*aTmpList)[i].lAreaCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.seq_No = (*aTmpList)[i].lSeq_No;
				var.Line1 = (*aTmpList)[i].sLine1;
				var.Line2 = (*aTmpList)[i].sLine2;
				var.Line3 = (*aTmpList)[i].sLine3;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_VMS2Library(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

BOOL COIVmsLibConfig::Import_VMSLibrary(CString userid, LPVOID pDataList)
{
	::itransport::StringSeq_var msg_lst = new ::itransport::StringSeq();

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	CArray <CString, CString> *aTmpList;
	aTmpList = (CArray <CString, CString> *)pDataList;

	int i, iSize = aTmpList->GetSize();
	msg_lst->length((::CORBA::ULong)iSize);
	for (i = 0; i < iSize; i++) {
		(*msg_lst)[i] = (*aTmpList)[i];
	}

	if (pCorbaClient->Import_VMSLibrary(userid, msg_lst) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

UINT COIVmsLibConfig::Export_VMSLibrary(LPVOID pParam)
{
	::itransport::StringSeq_var msg_lst;
	CVmsLibImport*pThis = (CVmsLibImport*)pParam;

	Log.Trace("COIVmsLibConfig::Export_VMSLibrary(LPVOID pParam)", "Start export");
	if (pThis->pCorbaClient->Export_VMSLibrary(pThis->sUserID, msg_lst) == TRUE) {
		Log.Trace("COIVmsLibConfig::Export_VMSLibrary(LPVOID pParam)", "End export");

		CString str;
		CArray <CString, CString> *aTmpList;
		aTmpList = &(pThis->aList);

		int i, iSize = msg_lst->length();
		for (i = 0; i < iSize; i++) {
			str = (*msg_lst)[i];
			aTmpList->Add(str);
		}

		pThis->iThreadRetVal = PROCESS_COMPLETED;
		return PROCESS_COMPLETED;
	}
	else {
		pThis->iThreadRetVal = PROCESS_FAILED;
		return PROCESS_FAILED;
	}
}

BOOL COIVmsLibConfig::Add_VMSCategory(CString sCurrentUserID, CString sCategory_Name, LPVOID lCatagory_Label)
{
	long a;
	::CORBA::Long_out cate_lbl = a;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient->Add_VMSCategory(sCurrentUserID, sCategory_Name, cate_lbl) == TRUE) {
		long *lTmp;
		lTmp = (long *)lCatagory_Label;
		lTmp = &cate_lbl;
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIVmsLibConfig::Delete_VMSCategory(CString sCurrentUserID, long lCatagory_Label)
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	return pCorbaClient->Delete_VMSCategory(sCurrentUserID, lCatagory_Label);
}

BOOL COIVmsLibConfig::Rename_VMSCategory(CString sCurrentUserID, long cate_lbl, CString sCategory_Name)
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->Rename_VMSCategory(sCurrentUserID, cate_lbl, sCategory_Name) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

/*
  version 6.15 local DB VMS function is obsolete
*/
BOOL COIVmsLibConfig::Evn_UpdateVmsCate(itransport::VMSMsgCateStructSeq _cate)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
   	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CArray <CGlobeVar::ST_VMSMsgCateStruct, CGlobeVar::ST_VMSMsgCateStruct> aCateList;
	CGlobeVar::ST_VMSMsgCateStruct stCate;
	int i, iLen;

	iLen = _cate.length();
	for (i = 0; i < iLen; i++) {
		stCate.lCATEGORY_LABEL = _cate[i].CATEGORY_LABEL;
		stCate.sCATEGORY_NAME = _cate[i].CATEGORY_NAME;
		aCateList.Add(stCate);
	}

	pFrame->m_Globe.aCateList.Copy(aCateList);

	CIWApp *pIWApp = (CIWApp*)AfxGetApp();

	return TRUE;
}

UINT COIVmsLibConfig::Get_SVMSLibrary(LPVOID pParam)     //WangDa modified for WVT version
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tSvms;

		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_ST_VMS_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_AVMSLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_SVMS stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tSvms) {
					stTmp.lCategoryLabel = (*seqvar)[i].Category_Label;
					stTmp.lExpwayCode = (*seqvar)[i].Expway_Code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					stTmp.lSeq_No = i + 1;
					stTmp.sPage_Flag = (*seqvar)[i].Page_Flag;
					stTmp.sPage_Msg = (*seqvar)[i].Page_Msg;
					stTmp.sFlash_Mode = (*seqvar)[i].Flash_Mode;

					pThis->aListSVMS.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_BVMSLibrary(LPVOID pParam)     //WangDa modified for WVT version
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tBvms;

		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;

		::itransport::T_ST_VMS_Seq_var seqvar;

		if (pThis->pCorbaClient->Get_STTMDLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_BVMS stTmp;

			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tBvms) {
					stTmp.lCategoryLabel = (*seqvar)[i].Category_Label;
					stTmp.lExpwayCode = (*seqvar)[i].Expway_Code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					stTmp.lSeq_No = i + 1;
					stTmp.sPage_Flag = (*seqvar)[i].Page_Flag;
					stTmp.sPage_Msg = (*seqvar)[i].Page_Msg;
					stTmp.sFlash_Mode = (*seqvar)[i].Flash_Mode;

					pThis->aListBVMS.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::Get_EVMSLibrary(LPVOID pParam)     //WangDa created for WVT version
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tEvms;
		
		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;
		
		::itransport::T_ST_VMS_Seq_var seqvar;
		
		if (pThis->pCorbaClient->Get_EVMSLibrary(eway_code, cate, seqvar) == TRUE) {
			CGlobeVar::ST_T_EVMS stTmp;
			
			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tEvms) {
					stTmp.lCategoryLabel = (*seqvar)[i].Category_Label;
					stTmp.lExpwayCode = (*seqvar)[i].Expway_Code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					stTmp.lSeq_No = i + 1;
					stTmp.sPage_Flag = (*seqvar)[i].Page_Flag;
					stTmp.sPage_Msg = (*seqvar)[i].Page_Msg;
					stTmp.sFlash_Mode = (*seqvar)[i].Flash_Mode;
					
					pThis->aListEVMS.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

/*UINT COIVmsLibConfig::Get_TSDLibrary(LPVOID pParam)     //WangDa TSD removed for WVT version
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tTsd;
		
		short eway_code = pThis->lCurrentSelExpressway;
		long cate = pThis->lCurrentSelCategory;
		
		::itransport::T_ST_VMS_Seq_var seqvar;
		
		if (pThis->pCorbaClient->Get_TSDLibrary(eway_code, cate, seqvar) == TRUE) {
			WSV::ST_T_TSD stTmp;
			
			for (int i = 0; i < seqvar->length(); i++) {
				if (tTimeStamp == pThis->tTsd) {
					stTmp.lCategoryLabel = (*seqvar)[i].Category_Label;
					stTmp.lExpwayCode = (*seqvar)[i].Expway_Code;
					stTmp.lInhibition = (*seqvar)[i].Inhibition;
					stTmp.lSeq_No = i + 1;
					stTmp.sPage_Flag = (*seqvar)[i].Page_Flag;
					stTmp.sPage_Msg = (*seqvar)[i].Page_Msg;
					stTmp.sFlash_Mode = (*seqvar)[i].Flash_Mode;
					
					pThis->aListTSD.Add(stTmp);
				}
				else {
					return 0;
				}
			}
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}
*/
UINT COIVmsLibConfig::UpdateList_SVMSLibrary(LPVOID pParam)   //WangDa modified for WVT version
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tSvms;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;
		
		::itransport::T_ST_VMS var;
		::itransport::T_ST_VMS_Seq_var seqvar = new ::itransport::T_ST_VMS_Seq();

		CArray <CGlobeVar::ST_T_SVMS, CGlobeVar::ST_T_SVMS> *aTmpList;
		aTmpList = &pThis->aListSVMSs;
		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);
		for ( i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tSvms) {
				var.VMS_Type = itransport::ST_AVMS;
				var.Category_Label = (*aTmpList)[i].lCategoryLabel;
				var.Expway_Code =(*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.Seq_No = (*aTmpList)[i].lSeq_No;
				var.Page_Flag = (*aTmpList)[i].sPage_Flag;
				var.Page_Msg = (*aTmpList)[i].sPage_Msg;
				var.Flash_Mode = (*aTmpList)[i].sFlash_Mode;
				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_AVMSLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_SVMSColorLibrary(LPVOID pParam)
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tSvms;
		
		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;
		
		::itransport::T_ST_VMS var;
		::itransport::T_ST_VMS_Seq_var seqvar = new ::itransport::T_ST_VMS_Seq();
		
		CArray <CGlobeVar::ST_T_COLORVMS, CGlobeVar::ST_T_COLORVMS> *aTmpList;
		aTmpList = &pThis->aListSGTAVMSs;
		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);
		for ( i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tSvms) {
				var.VMS_Type = itransport::ST_AVMS;
				var.Category_Label = (*aTmpList)[i].lCategoryLabel;
				var.Expway_Code =(*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.Seq_No = (*aTmpList)[i].lSeq_No;
				var.Page_Flag = (*aTmpList)[i].sPage_Flag;
				var.Page_Msg = (*aTmpList)[i].sPage_Msg;
				var.Flash_Mode = (*aTmpList)[i].sFlash_Mode;
				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}
		
		if (pThis->pCorbaClient->UpdateList_AVMSLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_BVMSLibrary(LPVOID pParam)   //WangDa modified for WVT version
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;

		CTime tTimeStamp = pThis->tBvms;

		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;

		::itransport::T_ST_VMS var;
		::itransport::T_ST_VMS_Seq_var seqvar = new ::itransport::T_ST_VMS_Seq();

		CArray <CGlobeVar::ST_T_BVMS, CGlobeVar::ST_T_BVMS> *aTmpList;
		aTmpList = &pThis->aListBVMSs;

		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);

		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tBvms) {
				var.VMS_Type = itransport::ST_TMD;
				var.Category_Label = (*aTmpList)[i].lCategoryLabel;
				var.Expway_Code = (*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.Seq_No = (*aTmpList)[i].lSeq_No;
				var.Page_Flag = (*aTmpList)[i].sPage_Flag;
				var.Page_Msg = (*aTmpList)[i].sPage_Msg;
				var.Flash_Mode = (*aTmpList)[i].sFlash_Mode;

				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}

		if (pThis->pCorbaClient->UpdateList_STTMDLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}

		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_EVMSColorLibrary(LPVOID pParam) 
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tEvms;
		
		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;
		
		::itransport::T_ST_VMS var;
		::itransport::T_ST_VMS_Seq_var seqvar = new ::itransport::T_ST_VMS_Seq();
		
		CArray <CGlobeVar::ST_T_COLORVMS, CGlobeVar::ST_T_COLORVMS> *aTmpList;
		aTmpList = &pThis->aListSGTEVMSs;
		
		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);
		
		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tEvms) {
				var.VMS_Type = itransport::ST_EVMS;
				var.Category_Label = (*aTmpList)[i].lCategoryLabel;
				var.Expway_Code = (*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.Seq_No = (*aTmpList)[i].lSeq_No;
				var.Page_Flag = (*aTmpList)[i].sPage_Flag;
				var.Page_Msg = (*aTmpList)[i].sPage_Msg;
				var.Flash_Mode = (*aTmpList)[i].sFlash_Mode;
				
				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}
		
		if (pThis->pCorbaClient->UpdateList_EVMSLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}

UINT COIVmsLibConfig::UpdateList_EVMSLibrary(LPVOID pParam)     //WangDa created for WVT version
{
	try {
		CVmsLibDlg *pThis = (CVmsLibDlg*)pParam;
		pThis->iThreadRetVal = 2;
		
		CTime tTimeStamp = pThis->tEvms;
		
		CString userid = pThis->sUserID;
		short eway_code = pThis->lTmpSelExpressway;
		long cate = pThis->lTmpSelCategory;
		
		::itransport::T_ST_VMS var;
		::itransport::T_ST_VMS_Seq_var seqvar = new ::itransport::T_ST_VMS_Seq();
		
		CArray <CGlobeVar::ST_T_EVMS, CGlobeVar::ST_T_EVMS> *aTmpList;
		aTmpList = &pThis->aListEVMSs;
		
		int i, iSize = aTmpList->GetSize();
		seqvar->length((::CORBA::ULong)iSize);
		
		for (i = 0; i < iSize; i++) {
			if (tTimeStamp == pThis->tEvms) {
				var.VMS_Type = itransport::ST_EVMS;
				var.Category_Label = (*aTmpList)[i].lCategoryLabel;
				var.Expway_Code = (*aTmpList)[i].lExpwayCode;
				var.Inhibition = (*aTmpList)[i].lInhibition;
				var.Seq_No = (*aTmpList)[i].lSeq_No;
				var.Page_Flag = (*aTmpList)[i].sPage_Flag;
				var.Page_Msg = (*aTmpList)[i].sPage_Msg;
				var.Flash_Mode = (*aTmpList)[i].sFlash_Mode;
				
				(*seqvar)[i] = var;
			}
			else {
				return 0;
			}
		}
		
		if (pThis->pCorbaClient->UpdateList_EVMSLibrary(userid, eway_code, cate, seqvar) == TRUE) {
			pThis->iThreadRetVal = 1;
		}
		else {
			pThis->iThreadRetVal = 0;
		}
		
		return pThis->iThreadRetVal;
	}
	catch (...) {
		return 0;
	}
}
