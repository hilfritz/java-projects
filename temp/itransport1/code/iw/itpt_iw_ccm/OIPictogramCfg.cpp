// OIPictogramCfg.cpp: implementation of the COIPictogramCfg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "IWErrorLog.h"
#include "OIPictogramCfg.h"


#include "MainFrm.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COIPictogramCfg::COIPictogramCfg()
{

}

COIPictogramCfg::~COIPictogramCfg()
{

}

BOOL COIPictogramCfg::GetConfig_PicCode(LPVOID pDataList) 
{
    
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	 CMainFrame *pFrame = (CMainFrame *) pApp->m_pMainWnd;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	::itransport::PicCodeStructSeq_var seqvar;

	if (pCorbaClient->GetConfig_PicCode(seqvar) == TRUE) {

		CGlobeVar::ST_PICTOGRAM stTmp;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> *)pDataList;

		for (int i = 0; i < seqvar->length(); i++) {		
			stTmp.rID = (*seqvar)[i].CODE_ID ;
			stTmp.sDescription = (*seqvar)[i].DESCRIPTION;
			stTmp.sFileName = (*seqvar)[i].PIC_FILE_NAME;
			stTmp.sPath	= CGlobeVar::CCM_PATH + "EMASicons\\" + stTmp.sFileName;
			aTmpList->Add(stTmp);
			
			int iLen = (*seqvar)[i].BITMAP.length();
			for (int k = 0; k < iLen; k++) {
				pbuf[k] = (*seqvar)[i].BITMAP[k];
			}
			if (iLen > 0) WriteBmpFile(stTmp.sPath, iLen);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIPictogramCfg::Add_PicCode(CString userid, LPVOID pData) 
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	::itransport::PicCodeStruct_var var = new ::itransport::PicCodeStruct();
	CGlobeVar::ST_PICTOGRAM *stTmp;
	stTmp = (CGlobeVar::ST_PICTOGRAM *)pData;
	int iLen = ReadBmpFile(stTmp->sPath);
	int i;

	(*var).CODE_ID = stTmp->rID;
	(*var).DESCRIPTION = stTmp->sDescription;
	(*var).PIC_FILE_NAME = stTmp->sFileName;
	(*var).BITMAP.length(iLen);
	for (i = 0; i < iLen; i++) {
		(*var).BITMAP[i] = pbuf[i];
	}

	if (pCorbaClient->Add_PicCode(userid, var) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIPictogramCfg::Modify_PicCode(CString userid, LPVOID pData) 
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	::itransport::PicCodeStruct_var var = new ::itransport::PicCodeStruct();
	CGlobeVar::ST_PICTOGRAM *stTmp;
	stTmp = (CGlobeVar::ST_PICTOGRAM *)pData;
	int iLen = ReadBmpFile(stTmp->sPath);
	int i;
	
	(*var).CODE_ID = stTmp->rID;
	(*var).DESCRIPTION = stTmp->sDescription;
	(*var).PIC_FILE_NAME = stTmp->sFileName;
	(*var).BITMAP.length(iLen);
	for (i = 0; i < iLen; i++) {
		(*var).BITMAP[i] = pbuf[i];
	}

	if (pCorbaClient->Modify_PicCode(userid, var) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIPictogramCfg::Delete_PicCode(CString userid, short code_id) 
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	if (pCorbaClient->Delete_PicCode(userid, code_id) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

int COIPictogramCfg::ReadBmpFile(CString sPath)
{
	int iRet = 0;
	CFile m_File; 
	
	if (m_File.Open(sPath, CFile::modeRead) == TRUE) {
		try {
			iRet = m_File.Read(pbuf, 4096);  
		}
		catch (CException* e) {
			TCHAR szCause[255];
			e->GetErrorMessage(szCause, 255);
			CString sOutput = "Pictogram Exception: ";
			sOutput += szCause;
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = sOutput;
			ErrorDlg.DoModal();
			e->Delete(); 
		}
		m_File.Close();
	}

	return iRet;
}

int COIPictogramCfg::WriteBmpFile(CString sPath, int iLen)
{
	int iRet = 0;
	CFile m_File; 
	
	if (m_File.Open(sPath, CFile::modeCreate | CFile::modeWrite) == TRUE) {
		try {
			m_File.Write(pbuf, iLen);  
			iRet = 1;
		}
		catch (CException* e) {
			TCHAR szCause[255];
			e->GetErrorMessage(szCause, 255);
			CString sOutput = "Pictogram Exception: ";
			sOutput += szCause;
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = sOutput;
			ErrorDlg.DoModal();
			e->Delete(); 
		}
		m_File.Close();
	}

	return iRet;
}

BOOL COIPictogramCfg::Evn_PIC_CODE_ADD(itransport::PicCodeStruct _pic_code_struct)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CGlobeVar::ST_PICTOGRAM stPICTOGRAM;
	int i, iLen;

	stPICTOGRAM.rID = _pic_code_struct.CODE_ID;
	stPICTOGRAM.sDescription = _pic_code_struct.DESCRIPTION;
	stPICTOGRAM.sFileName = _pic_code_struct.PIC_FILE_NAME;
	stPICTOGRAM.sPath = CGlobeVar::CCM_PATH + "EMASicons\\" + stPICTOGRAM.sFileName;
	iLen = _pic_code_struct.BITMAP.length();
	for (i = 0; i < iLen; i++) {
		pbuf[i] = _pic_code_struct.BITMAP[i];
	}
	if (iLen > 0) WriteBmpFile(stPICTOGRAM.sPath, iLen);

	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Add_Pictogram(stPICTOGRAM);

	return TRUE;
}


BOOL COIPictogramCfg::Evn_PIC_CODE_MODIFY(itransport::PicCodeStruct _pic_code_struct)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CGlobeVar::ST_PICTOGRAM stPICTOGRAM;
	int i, iLen;

	stPICTOGRAM.rID = _pic_code_struct.CODE_ID;
	stPICTOGRAM.sDescription = _pic_code_struct.DESCRIPTION;
	stPICTOGRAM.sFileName = _pic_code_struct.PIC_FILE_NAME;
	stPICTOGRAM.sPath = CGlobeVar::CCM_PATH + "EMASicons\\" + stPICTOGRAM.sFileName;
	iLen = _pic_code_struct.BITMAP.length();
	for (i = 0; i < iLen; i++) {
		pbuf[i] = _pic_code_struct.BITMAP[i];
	}
	if (iLen > 0) WriteBmpFile(stPICTOGRAM.sPath, iLen);
	
	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Modify_Pictogram(stPICTOGRAM);

	return TRUE;
}

BOOL COIPictogramCfg::Evn_PIC_CODE_DELETE(short _id)
{
	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Delete_Pictogram(_id);

	return TRUE;
}

BOOL COIPictogramCfg::GetConfig_ITSPicCode(CString its_id, CString pic_type, LPVOID pDataList) 
{
	CIWErrorLog Log;
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) pApp->m_pMainWnd;

	::itransport::ITSPicCodeStructSeq_var seqvar;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient->GetConfig_ITSPicCode(its_id, pic_type, seqvar) == TRUE)
	{
		CGlobeVar::ST_PICTOGRAM stTmp;
		CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> *)pDataList;
		//std::vector<CString> aPictoList;

		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.rID = (*seqvar)[i].CODE_ID ;
			stTmp.sDescription = (*seqvar)[i].DESCRIPTION;
			stTmp.sFileName = (*seqvar)[i].PIC_FILE_NAME;
			stTmp.sPath	= CGlobeVar::CCM_PATH + its_id + "icons\\"  + pic_type + "\\" + stTmp.sFileName;
			stTmp.rSlotStatus  = (*seqvar)[i].SLOT_STATUS ;
			aTmpList->Add(stTmp);
			//aPictoList.push_back(stTmp.sFileName);
		}

		//CString sPictoList;
		//StringUtil::Join(sPictoList, '\n', aPictoList);
		//Log.Trace("COIPictogramCfg::GetConfig_ITSPicCode", "ITS - [%s], Type - [%s], Picto count - [%d], List:\n%s", its_id, pic_type, seqvar->length(), sPictoList);
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIPictogramCfg::GetConfig_IRSpeedPicCode(LPVOID pDataList)
{
	CIWErrorLog Log;
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) pApp->m_pMainWnd;
	
	::itransport::IRSpeedPicCodeListSeq_var seqvar;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient->GetConfig_IRSpeedPicCode(seqvar) == TRUE)
	{
		CGlobeVar::IR_PICTOGRAM stTmp;
		CArray <CGlobeVar::IR_PICTOGRAM, CGlobeVar::IR_PICTOGRAM> *aTmpList;
		aTmpList = (CArray <CGlobeVar::IR_PICTOGRAM, CGlobeVar::IR_PICTOGRAM> *)pDataList;
		//std::vector<CString> aPictoList;
		
		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.sID = (*seqvar)[i].colourCode ;
			stTmp.sDescription = (*seqvar)[i].desc;
			stTmp.sFileName = (*seqvar)[i].picFile;
			stTmp.sPath	= CGlobeVar::CCM_PATH + "IRicons\\" + stTmp.sFileName;
			stTmp.rSlotStatus  = 0;
			aTmpList->Add(stTmp);
		}
		
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIPictogramCfg::GetConfig_IRSpeedBand(LPVOID pDataList)
{
	CIWErrorLog Log;
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) pApp->m_pMainWnd;
	
	::itransport::IRSpeedBandListSeq_var seqvar;
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient->GetConfig_IRSpeedBand(seqvar) == TRUE)
	{
		CGlobeVar::IR_SPEEDBAND stTmp;
		CArray <CGlobeVar::IR_SPEEDBAND, CGlobeVar::IR_SPEEDBAND> *aTmpList;
		aTmpList = (CArray <CGlobeVar::IR_SPEEDBAND, CGlobeVar::IR_SPEEDBAND> *)pDataList;
		//std::vector<CString> aPictoList;
		
		for (int i = 0; i < seqvar->length(); i++) {
			stTmp.colourCode= (*seqvar)[i].colourCode ;
			stTmp.lowerSpeed = (*seqvar)[i].lowerSpeed;
			stTmp.upperSpeed = (*seqvar)[i].upperSpeed;
			stTmp.colorType = (*seqvar)[i].colorType;
			aTmpList->Add(stTmp);
		}
		
		return TRUE;
	}
	else {
		return FALSE;
	}


}

BOOL COIPictogramCfg::Add_ITSPicCode(CString userid, CString its_id, CString pic_type, LPVOID pData) 
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	::itransport::ITSPicCodeStruct_var var = new ::itransport::ITSPicCodeStruct();
	CGlobeVar::ST_PICTOGRAM *stTmp;
	stTmp = (CGlobeVar::ST_PICTOGRAM *)pData;
	int iLen = ReadBmpFile(stTmp->sPath);
	int i;

	(*var).CODE_ID = stTmp->rID;
	(*var).DESCRIPTION = stTmp->sDescription;
	(*var).PIC_FILE_NAME = stTmp->sFileName;

	(*var).ITS_ID  = its_id;
    (*var).PIC_TYPE  = pic_type;

	(*var).BITMAP.length(iLen);
	for (i = 0; i < iLen; i++) {
		(*var).BITMAP[i] = pbuf[i];
	}

	if (pCorbaClient->Add_ITSPicCode(userid, var) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIPictogramCfg::Modify_ITSPicCode(CString userid, CString its_id,CString pic_type,  LPVOID pData) 
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	::itransport::ITSPicCodeStruct_var var = new ::itransport::ITSPicCodeStruct();
	CGlobeVar::ST_PICTOGRAM *stTmp;
	stTmp = (CGlobeVar::ST_PICTOGRAM *)pData;
	int iLen = ReadBmpFile(stTmp->sPath);
	int i;
	
	(*var).CODE_ID = stTmp->rID;
	(*var).DESCRIPTION = stTmp->sDescription;
	(*var).PIC_FILE_NAME = stTmp->sFileName;
    
	(*var).ITS_ID  = its_id;
    (*var).PIC_TYPE  = pic_type;

	(*var).BITMAP.length(iLen);
	for (i = 0; i < iLen; i++) {
		(*var).BITMAP[i] = pbuf[i];
	}

	if (pCorbaClient->Modify_ITSPicCode(userid, var) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIPictogramCfg::Delete_ITSPicCode(CString userid, CString its_id, CString pic_type, LPVOID pData) 
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	::itransport::ITSPicCodeStruct_var var = new ::itransport::ITSPicCodeStruct();
	CGlobeVar::ST_PICTOGRAM *stTmp;
	stTmp = (CGlobeVar::ST_PICTOGRAM *)pData;
	int iLen = ReadBmpFile(stTmp->sPath);
	int i;

	(*var).CODE_ID = stTmp->rID;
	(*var).DESCRIPTION = stTmp->sDescription;
	(*var).PIC_FILE_NAME = stTmp->sFileName;
   
	(*var).ITS_ID  = its_id;
    (*var).PIC_TYPE  = pic_type;

	(*var).BITMAP.length(iLen);
	for (i = 0; i < iLen; i++) {
		(*var).BITMAP[i] = pbuf[i];
	}


	if (pCorbaClient->Delete_ITSPicCode(userid, var) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}

BOOL COIPictogramCfg::Evn_ITSPIC_CODE_ADD(itransport::ITSPicCodeStruct _pic_code_struct)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CGlobeVar::ST_PICTOGRAM stPICTOGRAM;

	int i, iLen;

	stPICTOGRAM.rID = _pic_code_struct.CODE_ID;
	stPICTOGRAM.sDescription = _pic_code_struct.DESCRIPTION;
	stPICTOGRAM.sFileName = _pic_code_struct.PIC_FILE_NAME;
	stPICTOGRAM.sPath = CGlobeVar::CCM_PATH + _pic_code_struct.ITS_ID + "icons\\" + _pic_code_struct.PIC_TYPE + "\\" + stPICTOGRAM.sFileName;
	stPICTOGRAM.rSlotStatus = _pic_code_struct.SLOT_STATUS;
	iLen = _pic_code_struct.BITMAP.length();
	for (i = 0; i < iLen; i++) {
		pbuf[i] = _pic_code_struct.BITMAP[i];
	}
	if (iLen > 0) WriteBmpFile(stPICTOGRAM.sPath, iLen);

	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Add_Pictogram(stPICTOGRAM);

	return TRUE;
}

BOOL COIPictogramCfg::Evn_ITSPIC_CODE_MODIFY(itransport::ITSPicCodeStruct _pic_code_struct)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CGlobeVar::ST_PICTOGRAM stPICTOGRAM;
	int i, iLen;

	stPICTOGRAM.rID = _pic_code_struct.CODE_ID;
	stPICTOGRAM.sDescription = _pic_code_struct.DESCRIPTION;
	stPICTOGRAM.sFileName = _pic_code_struct.PIC_FILE_NAME;
	stPICTOGRAM.sPath = CGlobeVar::CCM_PATH + _pic_code_struct.ITS_ID + "icons\\" + _pic_code_struct.PIC_TYPE + "\\" + stPICTOGRAM.sFileName;
	stPICTOGRAM.rSlotStatus = _pic_code_struct.SLOT_STATUS;
	iLen = _pic_code_struct.BITMAP.length();
	for (i = 0; i < iLen; i++) {
		pbuf[i] = _pic_code_struct.BITMAP[i];
	}
	if (iLen > 0) WriteBmpFile(stPICTOGRAM.sPath, iLen);
	
	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Modify_Pictogram(stPICTOGRAM);

	return TRUE;
}

BOOL COIPictogramCfg::Evn_ITSPIC_CODE_DELETE(itransport::ITSPicCodeStruct _pic_code_struct)
{
	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Delete_Pictogram(_pic_code_struct.CODE_ID);

	return TRUE;
}

CString COIPictogramCfg::GetPictogramFilePath(int Id, CString eqtType)
{
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>* pPictogramData;
	CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;
	int i = 0;

	if (eqtType.CompareNoCase(_T("sgt_svms")) == 0)
	{
		// Try to get from SGT pictogram list
		pPictogramData = pFrame->m_Globe.RetrievePictogramData("ST", "SVMS");
		if (pPictogramData != NULL)
		{
			aPictogramData.RemoveAll();
			aPictogramData.FreeExtra();
			aPictogramData.Copy(*pPictogramData);
		}
		for (i = 0; i < aPictogramData.GetSize(); ++i) {
			if (Id == aPictogramData[i].rID)
			{
				return aPictogramData[i].sPath;	
			}
		}
	}

	if (eqtType.CompareNoCase(_T("sgt_evms")) == 0)
	{
		// Try to get from SGT pictogram list
		pPictogramData = pFrame->m_Globe.RetrievePictogramData("ST", "EVMS");
		if (pPictogramData != NULL)
		{
			aPictogramData.RemoveAll();
			aPictogramData.FreeExtra();
			aPictogramData.Copy(*pPictogramData);
		}
		for (i = 0; i < aPictogramData.GetSize(); ++i) {
			if (Id == aPictogramData[i].rID)
			{
				return aPictogramData[i].sPath;	
			}
		}
	}

	// Try to get from EMAS pictogram list
	pPictogramData = pFrame->m_Globe.RetrievePictogramData("EMAS", "VMS");
	if (pPictogramData != NULL)
	{
		aPictogramData.RemoveAll();
		aPictogramData.FreeExtra();
		aPictogramData.Copy(*pPictogramData);
	}
	for (i = 0; i < aPictogramData.GetSize(); ++i) {
		if (Id == aPictogramData[i].rID)
		{
			return aPictogramData[i].sPath;	
		}
	}

	// Try to get from EMAS full graphic pictogram list
	pPictogramData = pFrame->m_Globe.RetrievePictogramData("EMAS", "FGVMS");
	if (pPictogramData != NULL)
	{
		aPictogramData.RemoveAll();
		aPictogramData.FreeExtra();
		aPictogramData.Copy(*pPictogramData);
	}
	for (i = 0; i < aPictogramData.GetSize(); ++i) {
		if (Id == aPictogramData[i].rID)
		{
			return aPictogramData[i].sPath;	
		}
	}

	// Try to get from EA pictogram list
	pPictogramData = pFrame->m_Globe.RetrievePictogramData("EA", "VMS");
	if (pPictogramData != NULL)
	{
		aPictogramData.RemoveAll();
		aPictogramData.FreeExtra();
		aPictogramData.Copy(*pPictogramData);
	}
	for (i = 0; i < aPictogramData.GetSize(); ++i) {
		if (Id == aPictogramData[i].rID)
		{
			return aPictogramData[i].sPath;	
		}
	}

	return "";
}
