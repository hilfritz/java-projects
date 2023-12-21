//////////////////////////////////////////////////////////////////////
/*
 * Title: GlobeVar.cpp:
 * Description: implementation of the CGlobeVar class.
 * Copyright: Copyright (c) 2005
 * Company: ST Electronics(Info-Comm)
 * @author
 * @version
 */
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "IW.h"
#include "GlobeVar.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#define		MaxPathLen		500
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

const CString CGlobeVar::CCM_PATH = "C:\\tt0103\\CCM\\";
const CString CGlobeVar::CCM_HELP_FILE_PATH = "C:\\tt0103\\CCM\\IW.chm";

CGlobeVar::CGlobeVar()
{
	bAddPrePlan = FALSE;
	VMS_Brightness[0]="Automatic";
	VMS_Brightness[1]="forced to day";
	VMS_Brightness[2]="forced to night";

	VMS_FlashMode[0] = "Text and Pic no flashing";
	VMS_FlashMode[1] = "Text flashing";
	VMS_FlashMode[2] = "Pic flashing";
	VMS_FlashMode[3] = "Both flashing";

	char buf[MAX_PATH];
	DWORD dRes = GetModuleFileName(NULL, buf, MAX_PATH);         // size of buffer

	CString pAppName = buf;
	int nDirPos = pAppName.ReverseFind('\\');
	strAppPath = pAppName.Left(nDirPos);

	OPE_STATE[0] = "no connection with the equipment";
	OPE_STATE[1] = "autotest equipment detects a severe error";
	OPE_STATE[2] = "operational";
	OPE_STATE[3] = "local control";
	OPE_STATE[4] = "operational";
	OPE_STATE[5] = "unknown";

	bTASnapshotReceived = false;
}

CGlobeVar::~CGlobeVar()
{
}

/*************************************************************************
 *
 * IsDigit()
 *
 * Parameters:
 *
 * cpnst char* sEqtID  - char pointer of Equipment id
 *
 *
 *
 * Return Value:
 *
 * BOOL                - TRUE if DIB was drawn, FALSE otherwise
 *
 * Description:
 *  This function will indentify whether the Equipment ID is a digit number or not.
 *
 ************************************************************************/
bool CGlobeVar::IsDigit(const char * sEqtID)
{
    int nSize = strlen(sEqtID);

	for (int i=0; i<nSize; i++)
	{
		if (!isdigit(sEqtID[i]))
			 return false;
	}
	return true;
}

/*************************************************************************
 *
 * RetrieveCategory()
 *
 * Parameters:
 *
 * CString strEquipID  -  Equipment id
 *
 *
 *
 * Return Value:
 *
 * CGlobeVar::ST_CLASSIFY        - Equipment classify structure.
 *
 * Description:
 *  This function will classify a equipment base on its ID
 *  GLIDE; CAM; VMS; LUS; PMCS
 *
 ************************************************************************/
CGlobeVar::ST_CLASSIFY CGlobeVar::RetrieveCategory(CString strEquipID)
{
	CString strTemp;

	strTemp = strEquipID; /* in case multiple modify*/
	strTemp.MakeUpper();

	if (IsDigit(strTemp) == true)
	{
		stClassify.strCategory = "GLIDE";
		stClassify.strClassID = "JUN";
		return stClassify;
	}

	if (strTemp.Compare("EARVMS") == 0)
	{
		stClassify.strCategory = "EAVMS";
		stClassify.strClassID = "RVMS";
		return stClassify;
	}

	if (strTemp.Compare("EACVMS") == 0)
	{
		stClassify.strCategory = "EAVMS";
		stClassify.strClassID = "CVMS";
		return stClassify;
	}

	if (strTemp.Compare("PGSVMS1") == 0)
	{
		stClassify.strCategory = "EAVMS";
		stClassify.strClassID = "VMS1";
		return stClassify;
	}

	if (strTemp.Compare("PGSVMS2") == 0)
	{
		stClassify.strCategory = "EAVMS";
		stClassify.strClassID = "VMS2";
		return stClassify;
	}

	if (strTemp.Compare("EADCAM") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "EADCAM";
		return stClassify;
	}

	if (strTemp.Compare("EASURV") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "EASURV";
		return stClassify;
	}

	if (strTemp.Compare("DET") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "DET";
		return stClassify;
	}

	if (strTemp.Compare("PTZ") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "PTZ";
		return stClassify;
	}

//////////////// version 6.18 //////////////
	if (strTemp.Compare("WEB") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "PTZ";
		return stClassify;
	}
///////////////////////////////////////

	if (strTemp.Compare("JE") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "JCM";
		return stClassify;
	}

	if (strTemp.Compare("VTR") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "VTR"; // according to Zhangli's request 2003/11/24
		return stClassify;
	}
	// VMS
	//tid == VMS
	if (strTemp.Compare("VMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "VMS";
		return stClassify;
	}

	if (strTemp.Compare("TED") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TED";
		return stClassify;
	}

	if (strTemp.Compare("TMD") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TMD";
		return stClassify;
	}

	if (strTemp.Compare("ASI") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "ASI";
		return stClassify;
	}

	if (strTemp.Compare("TTD") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TTD";
		return stClassify;
	}

	if (strTemp.CompareNoCase("TIP") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TIP";
		return stClassify;
	}

	if (strTemp.CompareNoCase("TEP") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TEP";
		return stClassify;
	}

	if (strTemp.CompareNoCase("TTP") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TTP";
		return stClassify;
	}

	if (strTemp.CompareNoCase("TSP") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TSP";
		return stClassify;
	}

	if (strTemp.CompareNoCase("TIC") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TIC";
		return stClassify;
	}

	//LUS
	if (strTemp.Compare("LUS") == 0)
	{
		stClassify.strCategory = "LUS";
		stClassify.strClassID = "LUS";
		return stClassify;
	}

	if (strTemp.Compare("TRS") == 0)
	{
		stClassify.strCategory = "LUS";
		stClassify.strClassID = "TRS";
		return stClassify;
	}

	// PMCS
	if (strTemp.Compare("JFA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "JFA";
		return stClassify;
	}

	if (strTemp.Compare("TSF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "TSF";
		return stClassify;
	}

	if (strTemp.Compare("TBF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "TBF";
		return stClassify;
	}

	if (strTemp.Compare("VIS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "VIS";
		return stClassify;
	}

	if (strTemp.Compare("ANE") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "ANE";
		return stClassify;
	}

	if (strTemp.Compare("COT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "COT";
		return stClassify;
	}

	if (strTemp.Compare("COE") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "COE";
		return stClassify;
	}

	if (strTemp.Compare("AIR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "AIR";
		return stClassify;
	}

	if (strTemp.Compare("RTP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "RTP";
		return stClassify;
	}
///////////////////
	if (strTemp.Compare("PHO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "PHO";
		return stClassify;
	}

	if (strTemp.Compare("BSW") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "BSW";
		return stClassify;
	}

	if (strTemp.Compare("BLG") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "BLG";
		return stClassify;
	}

	if (strTemp.Compare("LLN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LLN";
		return stClassify;
	}

	if (strTemp.Compare("LLS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LLS";
		return stClassify;
	}

	if (strTemp.Compare("LSW") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LSW";
		return stClassify;
	}

	if (strTemp.Compare("TMP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "TMP";
		return stClassify;
	}

	if (strTemp.Compare("TMS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "TMS";
		return stClassify;
	}

	if (strTemp.Compare("DWP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "DWP";
		return stClassify;
	}

	if (strTemp.Compare("DWS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "DWS";
		return stClassify;
	}

	if (strTemp.Compare("CLP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "CLP";
		return stClassify;
	}

	if (strTemp.Compare("CLS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "CLS";
		return stClassify;
	}

	if (strTemp.Compare("VDO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "VDO";
		return stClassify;
	}

	if (strTemp.Compare("PDO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "PDO";
		return stClassify;
	}

	if (strTemp.Compare("BRE") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "BRE";
		return stClassify;
	}

	if (strTemp.Compare("STA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "STA";
		return stClassify;
	}

	if (strTemp.Compare("PFA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "PFA";
		return stClassify;
	}

	if (strTemp.Compare("NFA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "NFA";
		return stClassify;
	}

	if (strTemp.Compare("LMO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LMO";
		return stClassify;
	}

	if (strTemp.Compare("GEN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "GEN";
		return stClassify;
	}

	if (strTemp.Compare("HIP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HIP";
		return stClassify;
	}

	if (strTemp.Compare("HVB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HVB";
		return stClassify;
	}

	if (strTemp.Compare("HVO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HVO";
		return stClassify;
	}

	if (strTemp.Compare("HVF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HVF";
		return stClassify;
	}

	if (strTemp.Compare("LMI") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LMI";
		return stClassify;
	}

	if (strTemp.Compare("UVR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "UVR";
		return stClassify;
	}

	if (strTemp.Compare("HVM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HVM";
		return stClassify;
	}

	if (strTemp.Compare("ATS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "ATS";
		return stClassify;
	}

	if (strTemp.Compare("MTS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "MTS";
		return stClassify;
	}

	if (strTemp.Compare("MTT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "MTT";
		return stClassify;
	}

	if (strTemp.Compare("ATT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "ATT";
		return stClassify;
	}

	if (strTemp.Compare("HBC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HBC";
		return stClassify;
	}

	if (strTemp.Compare("HBD") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HBD";
		return stClassify;
	}

	if (strTemp.Compare("EPO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "EPO";
		return stClassify;
	}

	if (strTemp.Compare("UPS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "UPS";
		return stClassify;
	}

	if (strTemp.Compare("UNB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "UNB";
		return stClassify;
	}

	if (strTemp.Compare("UMB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "UMB";
		return stClassify;
	}

	if (strTemp.Compare("UPV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "UPV";
		return stClassify;
	}

	if (strTemp.Compare("EPU") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "EPU";
		return stClassify;
	}

	if (strTemp.Compare("BCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "BCP";
		return stClassify;
	}

	if (strTemp.Compare("DCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "DCP";
		return stClassify;
	}

	if (strTemp.Compare("HIO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HIO";
		return stClassify;
	}

	if (strTemp.Compare("HIV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HIV";
		return stClassify;
	}

	if (strTemp.Compare("HIC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HIC";
		return stClassify;
	}

	if (strTemp.Compare("FPE") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FPE";
		return stClassify;
	}

	if (strTemp.Compare("FPP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FPP";
		return stClassify;
	}

	if (strTemp.Compare("LPA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LPA";
		return stClassify;
	}

	if (strTemp.Compare("FIR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FIR";
		return stClassify;
	}

	if (strTemp.Compare("MAT") == 0)
	{
		stClassify.strCategory = "EMAS";
		stClassify.strClassID = "MAT";
		return stClassify;
	}

	if (strTemp.Compare("FLS") == 0)
	{
		stClassify.strCategory = "EMAS";
		stClassify.strClassID = "FLS";
		return stClassify;
	}

	/*ver 6.35 - new fels type dsm*/
	if (strTemp.Compare("FLSN") == 0)
	{
		stClassify.strCategory = "EMAS";
		stClassify.strClassID = "FLSN";
		return stClassify;
	}

	if (strTemp.Compare("MAC") == 0)
	{
		stClassify.strCategory = "EMAS";
		stClassify.strClassID = "MAC";
		return stClassify;
	}

	if (strTemp.Compare("UP1") == 0)
	{
		stClassify.strCategory = "EMAS";
		stClassify.strClassID = "UP1";
		return stClassify;
	}

	if (strTemp.Compare("SOS") == 0)
	{
		stClassify.strCategory = "SOS";
		stClassify.strClassID = "SOS";
		return stClassify;
	}

	if (strTemp.Compare("HVP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "HVP";
		return stClassify;
	}

	if (strTemp.Compare("ANN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "ANN";
		return stClassify;
	}

    if (strTemp.Compare("KPE_AIDC") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "AIDC";
		return stClassify;
	}

     if (strTemp.Compare("KPE_CCTC") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "CCTC";
		return stClassify;
	}

	  if (strTemp.Compare("KPE_AVMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "AVMS";
		return stClassify;
	}

      if (strTemp.Compare("KPE_EVMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "EVMS";
		return stClassify;
	}

      if (strTemp.Compare("KPE_VMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TVMS";
		return stClassify;
	}

	    if (strTemp.Compare("KPE_TLED") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TLED";
		return stClassify;
	}

       if (strTemp.Compare("KPE_VSL") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "VSL";
		return stClassify;
	}

	     if (strTemp.Compare("KPE_TID") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TID";
		return stClassify;
	}

     if (strTemp.Compare("KPE_BAR") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "BARRIER";
		return stClassify;
	}

	 if (strTemp.Compare("KPE_TFS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TFS";
		return stClassify;
	}

     if (strTemp.Compare("KPE_LUS") == 0)
	{
		stClassify.strCategory = "LUS";
		stClassify.strClassID = "KPELUS";
		return stClassify;
	}

  if (strTemp.Compare("FCTJFN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTJFN";
		return stClassify;
	}

    if (strTemp.Compare("FCTJFNG") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTJFNG";
		return stClassify;
	}

  if (strTemp.Compare("FCTAMS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTAMS";
		return stClassify;
	}

  if (strTemp.Compare("FCTTLS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTTLS";
		return stClassify;
	}

  if (strTemp.Compare("FCTETS") == 0)
	{
		stClassify.strCategory = "SOS";
		stClassify.strClassID = "FCTETS";
		return stClassify;
	}

  if (strTemp.Compare("FCTETM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTETM";
		return stClassify;
	}

   if (strTemp.Compare("FCTBEA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTBEA";
		return stClassify;
	}

  if (strTemp.Compare("FCTTMD") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "FCTTMD";
		return stClassify;
	}

  if (strTemp.Compare("FCTAVMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "FCTAVMS";
		return stClassify;
	}

   if (strTemp.Compare("FCTNLTS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "FCTNLTS";
		return stClassify;
	}

    if (strTemp.Compare("FCTNES") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "FCTNES";
		return stClassify;
	}

  if (strTemp.Compare("FCTLUS") == 0)
	{
		stClassify.strCategory = "LUS";
		stClassify.strClassID = "FCTLUS";
		return stClassify;
	}

    if (strTemp.Compare("FCTPTZ") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "FCTPTZ";
		return stClassify;
	}

	 if (strTemp.Compare("FCTDET") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "FCTDET";
		return stClassify;
	}

	 if (strTemp.Compare("FCTDOR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTDOR";
		return stClassify;
	}

	 if (strTemp.Compare("FCTNDOR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTNDOR";
		return stClassify;
	}

	 if (strTemp.Compare("FCTGEN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTGEN";
		return stClassify;
	}

	 if (strTemp.Compare("FCTGNR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTGNR";
		return stClassify;
	}

	if (strTemp.Compare("FCTFOP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTFOP";
		return stClassify;
	}

    if (strTemp.Compare("FCTFCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTFCP";
		return stClassify;
	}

   if (strTemp.Compare("FCTFOT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTFOT";
		return stClassify;
	}

    if (strTemp.Compare("FCTUPS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTUPS";
		return stClassify;
	}

	 if (strTemp.Compare("FCTMVF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTMVF";
		return stClassify;
	}

	if (strTemp.Compare("FCTFAF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTFAF";
		return stClassify;
	}

		if (strTemp.Compare("FCTFAS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTFAS";
		return stClassify;
	}
		if (strTemp.Compare("FCTFAST") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTFAST";
		return stClassify;
	}
	 if (strTemp.Compare("FCTACM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTACM";
		return stClassify;
	}

	 if (strTemp.Compare("FCTMPX") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTMPX";
		return stClassify;
	}

	 if (strTemp.Compare("FCTTRP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTTRP";
		return stClassify;
	}

      if (strTemp.Compare("FCTPLC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTPLC";
		return stClassify;
	}

	  if (strTemp.Compare("FCTMGW") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTMGW";
		return stClassify;
	}

	 if (strTemp.Compare("FCTRBBI") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTRBBI";
		return stClassify;
	}

	 if (strTemp.Compare("FCTMAP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTMAP";
		return stClassify;
	}

	 if (strTemp.Compare("FCTIAS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTIAS";
		return stClassify;
	}

	if (strTemp.Compare("FCTRCK") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTRCK";
		return stClassify;
	}

	if (strTemp.Compare("FCTPRS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTPRS";
		return stClassify;
	}

	if (strTemp.Compare("FCTMSB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTMSB";
		return stClassify;
	}

	if (strTemp.Compare("FCTEMSB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTEMSB";
		return stClassify;
	}

	if (strTemp.Compare("FCTDIPR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTDIPR";
		return stClassify;
	}

	if (strTemp.Compare("FCTCB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTCB";
		return stClassify;
	}

	if (strTemp.Compare("FCTISO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTISO";
		return stClassify;
	}

	if (strTemp.Compare("FCTSBD") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTSBD";
		return stClassify;
	}

	if (strTemp.Compare("FCTCIS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTCIS";
		return stClassify;
	}

	if (strTemp.Compare("FCTTMP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTTMP";
		return stClassify;
	}

	if (strTemp.Compare("FCTAIDS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTAIDS";
		return stClassify;
	}

	if (strTemp.Compare("FCTFELS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTFELS";
		return stClassify;
	}

	if (strTemp.Compare("FCTITPM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTITPM";
		return stClassify;
	}
	if (strTemp.Compare("FCTVRS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTVRS";
		return stClassify;
	}

	if (strTemp.Compare("FCTDEVS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTDEVS";
		return stClassify;
	}
	if (strTemp.Compare("FCTWKS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTWKS";
		return stClassify;
	}
	if (strTemp.Compare("FCTPRTS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTPRTS";
		return stClassify;
	}
	if (strTemp.Compare("FCTDVR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTDVR";
		return stClassify;
	}
	if (strTemp.Compare("FCTPRN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTPRN";
		return stClassify;
	}

	if (strTemp.Compare("FCTIBMS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTIBMS";
		return stClassify;
	}
	if (strTemp.Compare("FCTVAR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTVAR";
		return stClassify;
	}
	if (strTemp.Compare("FCTFMR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTFMR";
		return stClassify;
	}

	if (strTemp.Compare("FCTMRK") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCTMRK";
		return stClassify;
	}

	/* ver ERS */
	if (strTemp.Compare("ERS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "ERS";
		return stClassify;
	}

	if (strTemp.Compare("RVMS") == 0)
	{
		stClassify.strCategory = "EAVMS";
		stClassify.strClassID = "RVMS";
		return stClassify;
	}
	if (strTemp.Compare("CVMS") == 0)
	{
		stClassify.strCategory = "EAVMS";
		stClassify.strClassID = "CVMS";
		return stClassify;
	}
	if (strTemp.Compare("VMS1") == 0)
	{
		stClassify.strCategory = "EAVMS";
		stClassify.strClassID = "VMS1";
		return stClassify;
	}
	if (strTemp.Compare("VMS2") == 0)
	{
		stClassify.strCategory = "EAVMS";
		stClassify.strClassID = "VMS2";
		return stClassify;
	}

	/*-------Zhenbiao created for SGT--------*/
	if (strTemp.Compare("SGTEVMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "SGTEVMS";
		return stClassify;
	}

	if (strTemp.Compare("SGTAVMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "SGTAVMS";
		return stClassify;
	}

	if (strTemp.Compare("SGTTS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "SGTTS";
		return stClassify;
	}

	if (strTemp.Compare("SGTERBG") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTERBG";
		return stClassify;
	}

	if (strTemp.Compare("SGTLUS") == 0)
	{
		stClassify.strCategory = "LUS";
		stClassify.strClassID = "SGTLUS";
		return stClassify;
	}

	if (strTemp.Compare("SGTJFN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTJFN";
		return stClassify;
	}

	if (strTemp.Compare("SGTJFNG") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTJFNG";
		return stClassify;
	}

	if (strTemp.Compare("SGTLSC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTLSC";
		return stClassify;
	}

	if (strTemp.Compare("SGTTLC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTTLC";
		return stClassify;
	}

	if (strTemp.Compare("SGTBEA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTBEA";
		return stClassify;
	}

	if (strTemp.Compare("SGTSTE") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTSTE";
		return stClassify;
	}

	if (strTemp.Compare("SGTRBBI") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTRBBI";
		return stClassify;
	}

	if (strTemp.Compare("SGTACM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTACM";
		return stClassify;
	}

	if (strTemp.Compare("SGTFAF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFAF";
		return stClassify;
	}

	if (strTemp.Compare("SGTMVF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTMVF";
		return stClassify;
	}

	if (strTemp.Compare("SGTCAL") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTCAL";
		return stClassify;
	}

	if (strTemp.Compare("SGTGEN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTGEN";
		return stClassify;
	}

	if (strTemp.Compare("SGTFOP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFOP";
		return stClassify;
	}

	if (strTemp.Compare("SGTDSV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDSV";
		return stClassify;
	}

	if (strTemp.Compare("SGTDRTM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDRTM";
		return stClassify;
	}

	if (strTemp.Compare("SGTWWCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTWWCP";
		return stClassify;
	}

	if (strTemp.Compare("SGTIASC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTIASC";
		return stClassify;
	}

	if (strTemp.Compare("SGTITDR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTITDR";
		return stClassify;
	}

	if (strTemp.Compare("SGTELDR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTELDR";
		return stClassify;
	}

	if (strTemp.Compare("SGTDDR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDDR";
		return stClassify;
	}

	if (strTemp.Compare("SGTFEDR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFEDR";
		return stClassify;
	}

	if (strTemp.Compare("SGTDOR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDOR";
		return stClassify;
	}

	if (strTemp.Compare("SGTEDR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTEDR";
		return stClassify;
	}
	/*-------ZB created for SGT Not-Control Equipment--------*/
	if (strTemp.Compare("SGTLBS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTLBS";
		return stClassify;
	}
	if (strTemp.Compare("SGTLED") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTLED";
		return stClassify;
	}
	if (strTemp.Compare("SGTIBMS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTIBMS";
		return stClassify;
	}
	if (strTemp.Compare("SGTCIS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTCIS";
		return stClassify;
	}
	if (strTemp.Compare("SGTPNS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTPNS";
		return stClassify;
	}
	if (strTemp.Compare("SGTRIO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTRIO";
		return stClassify;
	}
	if (strTemp.Compare("SGTTNS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTTNS";
		return stClassify;
	}
	if (strTemp.Compare("SGTSDS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTSDS";
		return stClassify;
	}
	if (strTemp.Compare("SGTWWDP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTWWDP";
		return stClassify;
	}
	if (strTemp.Compare("SGTSWP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTSWP";
		return stClassify;
	}
	if (strTemp.Compare("SGTSWCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTSWCP";
		return stClassify;
	}
	if (strTemp.Compare("SGTIPTZ") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTIPTZ";
		return stClassify;
	}
	if (strTemp.Compare("SGTFAZ") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFAZ";
		return stClassify;
	}
	if (strTemp.Compare("SGTFMC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFMC";
		return stClassify;
	}
	if (strTemp.Compare("SGTMSB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTMSB";
		return stClassify;
	}
	if (strTemp.Compare("SGTFCPP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFCPP";
		return stClassify;
	}
	if (strTemp.Compare("SGTFST") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFST";
		return stClassify;
	}






	if (strTemp.Compare("SGTFMAP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFMAP";
		return stClassify;
	}
	if (strTemp.Compare("SGTFGDP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFGDP";
		return stClassify;
	}
	if (strTemp.Compare("SGTCGP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTCGP";
		return stClassify;
	}
	if (strTemp.Compare("SGTHFS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTHFS";
		return stClassify;
	}
	if (strTemp.Compare("SGTHGV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTHGV";
		return stClassify;
	}
	if (strTemp.Compare("SGTFSP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFSP";
		return stClassify;
	}
	if (strTemp.Compare("SGTFPCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTFPCP";
		return stClassify;
	}
	if (strTemp.Compare("SGTDPCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDPCP";
		return stClassify;
	}
	if (strTemp.Compare("SGTDEP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDEP";
		return stClassify;
	}
	if (strTemp.Compare("SGTDLT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDLT";
		return stClassify;
	}
	if (strTemp.Compare("SGTDIV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDIV";
		return stClassify;
	}
	if (strTemp.Compare("SGTJOP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTJOP";
		return stClassify;
	}
	if (strTemp.Compare("SGTDMCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDMCP";
		return stClassify;
	}
	if (strTemp.Compare("SGTDLCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDLCP";
		return stClassify;
	}
	if (strTemp.Compare("SGTDIPR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDIPR";
		return stClassify;
	}
	if (strTemp.Compare("SGTETS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTETS";
		return stClassify;
	}
	if (strTemp.Compare("SGTPTZ") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTPTZ";
		return stClassify;
	}
	if (strTemp.Compare("SGTDET") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTDET";
		return stClassify;
	}
	if (strTemp.Compare("SGTUPS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTUPS";
		return stClassify;
	}
	if (strTemp.Compare("SGTCB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTUPS";
		return stClassify;
	}
	if (strTemp.Compare("SGTSBD") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTUPS";
		return stClassify;
	}
	if (strTemp.Compare("SGTMGP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTUPS";
		return stClassify;
	}
	if (strTemp.Compare("SGTCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SGTUPS";
		return stClassify;
	}

	/*-------WangDa created for WVT--------*/
	if (strTemp.Compare("WSVJFN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVJFN";
		return stClassify;
	}

    if (strTemp.Compare("WSVJFNG") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVJFNG";
		return stClassify;
	}
	if (strTemp.Compare("WSVLSC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVLSC";
		return stClassify;
	}
	if (strTemp.Compare("WSVAMS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVAMS";
		return stClassify;
	}
	if (strTemp.Compare("WSVACM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVACM";
		return stClassify;
	}
	if (strTemp.Compare("WSVACP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVACP";
		return stClassify;
	}
	if (strTemp.Compare("WSVFAF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFAF";
		return stClassify;
	}
	if (strTemp.Compare("WSVMVF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVMVF";
		return stClassify;
	}
	if (strTemp.Compare("WSVTMP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVTMP";
		return stClassify;
	}
	if (strTemp.Compare("WSVTLS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVTLS";
		return stClassify;
	}
	if (strTemp.Compare("WSVTLC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVTLC";
		return stClassify;
	}
	if (strTemp.Compare("WSVDIPR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDIPR";
		return stClassify;
	}
	if (strTemp.Compare("WSVGEN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVGEN";
		return stClassify;
	}
	if (strTemp.Compare("WSVFOP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFOP";
		return stClassify;
	}
	if (strTemp.Compare("WSVFCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFCP";
		return stClassify;
	}
	if (strTemp.Compare("WSVFSV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFSV";
		return stClassify;
	}if (strTemp.Compare("WSVFST") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFST";
		return stClassify;
	}
	if (strTemp.Compare("WSVMGEN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVMGEN";
		return stClassify;
	}
	if (strTemp.Compare("WSVSBD") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVSBD";
		return stClassify;
	}
	if (strTemp.Compare("WSVUPS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVUPS";
		return stClassify;
	}
	if (strTemp.Compare("WSVCB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVCB";
		return stClassify;
	}
	if (strTemp.Compare("WSVCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVCP";
		return stClassify;
	}
	if (strTemp.Compare("WSVFAZ") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFAZ";
		return stClassify;
	}
	if (strTemp.Compare("WSVFMC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFMC";
		return stClassify;
	}
	if (strTemp.Compare("WSVFMAP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFMAP";
		return stClassify;
	}
	if (strTemp.Compare("WSVFSAP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFSAP";
		return stClassify;
	}
	if (strTemp.Compare("WSVFSP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFSP";
		return stClassify;
	}
	if (strTemp.Compare("WSVFGDP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFGDP";
		return stClassify;
	}
	if (strTemp.Compare("WSVHFS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVHFS";
		return stClassify;
	}
	if (strTemp.Compare("WSVHGV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVHGV";
		return stClassify;
	}
	if (strTemp.Compare("WSVBEA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVBEA";
		return stClassify;
	}
	if (strTemp.Compare("WSVCGP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVCGP";
		return stClassify;
	}
	if (strTemp.Compare("WSVDLT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDLT";
		return stClassify;
	}
	if (strTemp.Compare("WSVDEP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDEP";
		return stClassify;
	}
	if (strTemp.Compare("WSVJOP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVJOP";
		return stClassify;
	}
	if (strTemp.Compare("WSVDPCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDPCP";
		return stClassify;
	}
	if (strTemp.Compare("WSVDLCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDLCP";
		return stClassify;
	}
	if (strTemp.Compare("WSVDSV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDSV";
		return stClassify;
	}
	if (strTemp.Compare("WSVDMCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDMCP";
		return stClassify;
	}
	if (strTemp.Compare("WSVDCT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDCT";
		return stClassify;
	}
	if (strTemp.Compare("WSVFCP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFCP";
		return stClassify;
	}
	if (strTemp.Compare("WSVWWDC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVWWDC";
		return stClassify;
	}
	if (strTemp.Compare("WSVWWDP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVWWDP";
		return stClassify;
	}
	if (strTemp.Compare("WSVWWSP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVWWSP";
		return stClassify;
	}
	if (strTemp.Compare("WSVSWDC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVSWDC";
		return stClassify;
	}
	if (strTemp.Compare("WSVSWP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVSWP";
		return stClassify;
	}
	if (strTemp.Compare("WSVSWSP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVSWSP";
		return stClassify;
	}
	if (strTemp.Compare("WSVRCK") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVRCK";
		return stClassify;
	}
	if (strTemp.Compare("WSVTRP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVTRP";
		return stClassify;
	}
	if (strTemp.Compare("WSVOMR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVOMR";
		return stClassify;
	}
	if (strTemp.Compare("WSVFMR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFMR";
		return stClassify;
	}
	if (strTemp.Compare("WSVMGW") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVMGW";
		return stClassify;
	}
	if (strTemp.Compare("WSVCIS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVCIS";
		return stClassify;
	}
	if (strTemp.Compare("WSVMPX") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVMPX";
		return stClassify;
	}
	if (strTemp.Compare("WSVAVRS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVAVRS";
		return stClassify;
	}
	if (strTemp.Compare("WSVETS") == 0)
	{
		stClassify.strCategory = "SOS";
		stClassify.strClassID = "WSVETS";
		return stClassify;
	}
	if (strTemp.Compare("WSVNENC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVNENC";
		return stClassify;
	}
	if (strTemp.Compare("WSVPRS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVPRS";
		return stClassify;
	}
	if (strTemp.Compare("WSVPTZ") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "WSVPTZ";
		return stClassify;
	}
	if (strTemp.Compare("WSVVBB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVVBB";
		return stClassify;
	}
	if (strTemp.Compare("WSVIASC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVIASC";
		return stClassify;
	}
	if (strTemp.Compare("WSVIASCT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVIASCT";
		return stClassify;
	}
	if (strTemp.Compare("WSVITDR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVITDR";
		return stClassify;
	}
	if (strTemp.Compare("WSVELDR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVELDR";
		return stClassify;
	}
	if (strTemp.Compare("WSVFEDR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFEDR";
		return stClassify;
	}
	if (strTemp.Compare("WSVDOR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDOR";
		return stClassify;
	}
	if (strTemp.Compare("WSVDRTM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDRTM";
		return stClassify;
	}
	if (strTemp.Compare("WSVDRPU") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDRPU";
		return stClassify;
	}
	if (strTemp.Compare("WSVRIO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVRIO";
		return stClassify;
	}
	if (strTemp.Compare("WSVAIDS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVAIDS";
		return stClassify;
	}
	if (strTemp.Compare("WSVDET") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "WSVDET";
		return stClassify;
	}
	if (strTemp.Compare("WSVERB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVERB";
		return stClassify;
	}
	if (strTemp.Compare("WSVERBG") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVERBG";
		return stClassify;
	}
	if (strTemp.Compare("WSVEVMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "WSVEVMS";
		return stClassify;
	}
	if (strTemp.Compare("WSVAVMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "WSVAVMS";
		return stClassify;
	}
	if (strTemp.Compare("WSVTS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "WSVTS";
		return stClassify;
	}
	if (strTemp.Compare("WSVLUS") == 0)
	{
		stClassify.strCategory = "LUS";
		stClassify.strClassID = "WSVLUS";
		return stClassify;
	}
	if (strTemp.Compare("WSVWWFL") == 0)
	{
		 stClassify.strCategory = "PMCS";
		 stClassify.strClassID = "WSVWWFL";
		 return stClassify;
	}
	if (strTemp.Compare("WSVNDOR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVNDOR";
		return stClassify;
	}
   if (strTemp.Compare("WSVFOT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFOT";
		return stClassify;
	}
    if (strTemp.Compare("WSVUPS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVUPS";
		return stClassify;
	}
	if (strTemp.Compare("WSVRBIW") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVRBIW";
		return stClassify;
	}
	if (strTemp.Compare("WSVRCK") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVRCK";
		return stClassify;
	}
	if (strTemp.Compare("WSVPRS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVPRS";
		return stClassify;
	}
	if (strTemp.Compare("WSVEMSB") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVEMSB";
		return stClassify;
	}
	if (strTemp.Compare("WSVDIPR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDIPR";
		return stClassify;
	}
	if (strTemp.Compare("WSVISO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVISO";
		return stClassify;
	}
	if (strTemp.Compare("WSVFELS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFELS";
		return stClassify;
	}
	if (strTemp.Compare("WSVITPM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVITPM";
		return stClassify;
	}
	if (strTemp.Compare("WSVVRS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVVRS";
		return stClassify;
	}
	if (strTemp.Compare("WSVDEVS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDEVS";
		return stClassify;
	}
	if (strTemp.Compare("WSVWKS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVWKS";
		return stClassify;
	}
	if (strTemp.Compare("WSVPRTS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVPRTS";
		return stClassify;
	}
	if (strTemp.Compare("WSVDVR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVDVR";
		return stClassify;
	}
	if (strTemp.Compare("WSVPRN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVPRN";
		return stClassify;
	}

	if (strTemp.Compare("WSVIBMS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVIBMS";
		return stClassify;
	}
	if (strTemp.Compare("WSVVAR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVVAR";
		return stClassify;
	}
	if (strTemp.Compare("WSVFMR") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVFMR";
		return stClassify;
	}
	if (strTemp.Compare("WSVMRK") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "WSVMRK";
		return stClassify;
	}
	if (strTemp.Compare("WSVTS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "WSVTS";
		return stClassify;
	}
	/*-----------------WangDa added for TT172------------------*/
	if (strTemp.Compare("ESP") == 0)
	{
	stClassify.strCategory = "SOS";
	stClassify.strClassID = "ESP";
	return stClassify;
	}
	if (strTemp.Compare("FCT") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "FCT";
		return stClassify;
	}
	if (strTemp.Compare("TIO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "TIO";
		return stClassify;
	}
	if (strTemp.Compare("LA2") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LA2";
		return stClassify;
	}
	if (strTemp.Compare("MAPN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "MAPN";
		return stClassify;
	}
	if (strTemp.Compare("SAP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "SAP";
		return stClassify;
	}
	if (strTemp.Compare("GSM") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "GSM";
		return stClassify;
	}
	if (strTemp.Compare("PCC") == 0)
	{
		stClassify.strCategory = "EMAS";
		stClassify.strClassID = "PCC";
		return stClassify;
	}
	if (strTemp.Compare("LA3") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LA3";
		return stClassify;
	}
	if (strTemp.Compare("NAV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "NAV";
		return stClassify;
	}
	if (strTemp.Compare("NES") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "NES";
		return stClassify;
	}
	if (strTemp.Compare("NEW") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "NEW";
		return stClassify;
	}
	if (strTemp.Compare("NWS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "NWS";
		return stClassify;
	}
	if (strTemp.Compare("CUP") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "CUP";
		return stClassify;
	}
	if (strTemp.Compare("LSC") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "LSC";
		return stClassify;
	}
	if (strTemp.Compare("PAV") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "PAV";
		return stClassify;
	}
	if (strTemp.Compare("PET") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "PET";
		return stClassify;
	}
	if (strTemp.Compare("PEW") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "PEW";
		return stClassify;
	}
	if (strTemp.Compare("PNW") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "PNW";
		return stClassify;
	}
	if (strTemp.Compare("BIO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "BIO";
		return stClassify;
	}
	if (strTemp.Compare("NIO") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "NIO";
		return stClassify;
	}
	if (strTemp.Compare("CAS") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "CAS";
		return stClassify;
	}
	if (strTemp.Compare("NMN") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "NMN";
		return stClassify;
	}
	if (strTemp.Compare("NMA") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "NMA";
		return stClassify;
	}
	if (strTemp.Compare("EPI") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "EPI";
		return stClassify;
	}
	if (strTemp.Compare("ILF") == 0)
	{
		stClassify.strCategory = "PMCS";
		stClassify.strClassID = "ILF";
		return stClassify;
	}
	/*-----------------WangDa added for MCE Version------------------*/
	if (strTemp.Compare("KPE_MIDC") == 0)
	{
		stClassify.strCategory = "CAM";
		stClassify.strClassID = "MIDC";
		return stClassify;
	}
	if (strTemp.Compare("KPE_AVMM") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "AVMM";
		return stClassify;
	}
	if (strTemp.Compare("KPE_EVMM") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "EVMM";
		return stClassify;
	}
	if (strTemp.Compare("KPE_MVMS") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "MVMS";
		return stClassify;
	}
	if (strTemp.Compare("KPE_TIDM") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TIDM";
		return stClassify;
	}
	if (strTemp.Compare("KPE_VSLM") == 0 || strTemp.Compare("KPE_VSLR") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "VSLM";
		return stClassify;
	}
	if (strTemp.Compare("KPE_TCLM") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TCLM";
		return stClassify;
	}
	if (strTemp.Compare("KPE_TFSM") == 0)
	{
		stClassify.strCategory = "VMS";
		stClassify.strClassID = "TFSM";
		return stClassify;
	}
	if (strTemp.Compare("KPE_LUSA") == 0 || strTemp.Compare("KPE_LUSM") == 0)
	{
		stClassify.strCategory = "LUS";
		stClassify.strClassID = "MCELUS";
		return stClassify;
	}

	stClassify.strCategory = "NULL";
	stClassify.strClassID = "NULL";
	return stClassify;

}

CArray <CGlobeVar::ST_PICTOGRAM, CGlobeVar::ST_PICTOGRAM>* CGlobeVar::RetrievePictogramData(CString itsName, CString eqtType)
{
	if ((itsName == "EMAS") && (eqtType == "VMS"))
		return &aPictogramData;
	if ((itsName == "EMAS") && (eqtType == "FGVMS"))
		return &aPictogramFGData;
	else if ((itsName == "ST") && (eqtType == "SVMS"))
		return &aSTPicSVMSData;
	else if ((itsName == "ST") && (eqtType == "BVMS"))
		return &aSTPicBVMSData;
	else if ((itsName == "EA") && (eqtType == "VMS"))
		return &aEAPicVMSData;
	else if ((itsName == "ST") && (eqtType == "EVMS"))     //WangDa added for WVT version
		return &aSTPicEVMSData;
//	else if ((itsName == "ST") && (eqtType == "TSD"))      //WangDa TSD removed from WVT
//		return &aSTPicTSDData;
	else
		return NULL;
}

CArray <CGlobeVar::IR_PICTOGRAM, CGlobeVar::IR_PICTOGRAM>* CGlobeVar::RetrieveIRPictogramData()
{
	return &aIRSpeedPicData;
}

CArray <CGlobeVar::IR_SPEEDBAND, CGlobeVar::IR_SPEEDBAND>* CGlobeVar::RetrieveIRSpeedBandData()
{
	return &aIRSpeedBandData;
}

void CGlobeVar::CopyPictogramData(CString itsName, CString eqtType, CArray <ST_PICTOGRAM, ST_PICTOGRAM>& aPictogramData)
{
	RetrievePictogramData(itsName, eqtType)->Copy(aPictogramData);
}
