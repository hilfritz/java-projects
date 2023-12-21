// OIPictogramCfg.h: interface for the COIPictogramCfg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OIPICTOGRAMCFG_H__BDB4E1C8_C243_4D70_9FE1_1B9B083B1B2D__INCLUDED_)
#define AFX_OIPICTOGRAMCFG_H__BDB4E1C8_C243_4D70_9FE1_1B9B083B1B2D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "CorbaIwClient.h"
#include "GlobeVar.h"

class CIWApp;
class CMainFrame;
class COIPictogramCfg  
{
public:
	COIPictogramCfg();
	virtual ~COIPictogramCfg();

	CCorbaIwClient *pCorbaClient;

	char pbuf[4096];
	int ReadBmpFile(CString sPath);
	int WriteBmpFile(CString sPath, int iLen);

	BOOL GetConfig_PicCode(LPVOID pDataList);
	BOOL Add_PicCode(CString sCurrentUserID, LPVOID pData);
	BOOL Modify_PicCode(CString sCurrentUserID, LPVOID pData);
	BOOL Delete_PicCode(CString sCurrentUserID, short code_id);

	BOOL Evn_PIC_CODE_ADD(itransport::PicCodeStruct _pic_code_struct);
	BOOL Evn_PIC_CODE_MODIFY(itransport::PicCodeStruct _pic_code_struct);
	BOOL Evn_PIC_CODE_DELETE(short _id);
	
///////////// version 6.26 ///////////////////////////
    BOOL GetConfig_ITSPicCode(CString its_id, CString pic_type, LPVOID pDataList);
	BOOL GetConfig_IRSpeedPicCode(LPVOID pDataList);
	BOOL GetConfig_IRSpeedBand(LPVOID pDataList);
	BOOL Add_ITSPicCode(CString sCurrentUserID, CString its_id, CString pic_type, LPVOID pData);
	BOOL Modify_ITSPicCode(CString sCurrentUserID, CString its_id, CString pic_type,  LPVOID pData);
	BOOL Delete_ITSPicCode(CString sCurrentUserID, CString its_id, CString pic_type,  LPVOID pData);

	BOOL Evn_ITSPIC_CODE_ADD(itransport::ITSPicCodeStruct _pic_code_struct);
	BOOL Evn_ITSPIC_CODE_MODIFY(itransport::ITSPicCodeStruct _pic_code_struct);
	BOOL Evn_ITSPIC_CODE_DELETE(itransport::ITSPicCodeStruct _pic_code_struct);

///////////// version 6.26 ///////////////////////////
	CString GetPictogramFilePath(int Id, CString eqtType);
private:
	//CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM> aPictogramData;

};

#endif // !defined(AFX_OIPICTOGRAMCFG_H__BDB4E1C8_C243_4D70_9FE1_1B9B083B1B2D__INCLUDED_)
