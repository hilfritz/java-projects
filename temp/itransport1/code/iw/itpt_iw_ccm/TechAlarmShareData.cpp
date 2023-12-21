// TechAlarmShareData.cpp: implementation of the CTechAlarmShareData class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TechAlarmShareData.h"
#include "MainFrm.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CTechAlarmShareData::CTechAlarmShareData():nDuration(0)
{
	Initialize();
}

// copy constructor
CTechAlarmShareData::CTechAlarmShareData(const CTechAlarmShareData &share_data)
{
	bSourceAll = share_data.bSourceAll;
	bSourceEmas= share_data.bSourceEmas;
	bSourceEA= share_data.bSourceEA;
	bSourceItpt= share_data.bSourceItpt;
	bSourceGlide= share_data.bSourceGlide;
	bSourceJeye= share_data.bSourceJeye;
	bSourcePublic= share_data.bSourcePublic;
	bSourceTP= share_data.bSourceTP;
	bSourceST= share_data.bSourceST;
	bSourceERS= share_data.bSourceERS;/* ver ERS */

	bZone1= share_data.bZone1;
	bZone2= share_data.bZone2;
	bZone3= share_data.bZone3;
	bZone4= share_data.bZone4;
	bZone5= share_data.bZone5;
	bZone6= share_data.bZone6;
	bZoneAll= share_data.bZoneAll;
	bZoneTunnel= share_data.bZoneTunnel;
	bZoneCtlRoom = share_data.bZoneCtlRoom;

	bZoneFCT = share_data.bZoneFCT;
	bZoneWVT = share_data.bZoneWVT;
	bZoneSGT = share_data.bZoneSGT;

	bEAC50 = share_data.bEAC50;
	bEAC51 = share_data.bEAC51;
	bEAC52 = share_data.bEAC52;
	bEAC53 = share_data.bEAC53;
	bEAC54 = share_data.bEAC54;
	bEAC55 = share_data.bEAC55;
	bEAC56 = share_data.bEAC56;
	bEAC57 = share_data.bEAC57;
	bEAC58 = share_data.bEAC58;
	bEAC59 = share_data.bEAC59;

	bEACAll= share_data.bEACAll;

	nDuration= share_data.nDuration;
	start_time = share_data.start_time;
	end_time = share_data.end_time;
	aAllEquipType.Copy(share_data.aAllEquipType);
}

CTechAlarmShareData::~CTechAlarmShareData()
{
	aAllEquipType.RemoveAll();
}

void CTechAlarmShareData::InitArray()
{
	CGlobeVar::ST_AllEquipmentType tmpAlarm;

	aAllEquipType.RemoveAll();

	//temp - video new start
	tmpAlarm.sName   = "Expressway Surveillance Camera";
	tmpAlarm.sAbbrev = "psc";                            // "sur";
	tmpAlarm.sCat    = "Video";
	tmpAlarm.sSrc    = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
    tmpAlarm.sName ="Expressway Surveillance Web Camera" ;
	tmpAlarm.sAbbrev = "wec";
	tmpAlarm.sCat = "Video";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName ="Traffic Detector" ;
	tmpAlarm.sAbbrev = "dtt";
	tmpAlarm.sCat = "Video";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	//temp - video new end

// 	tmpAlarm.sName   = "Expressway Surveillance Camera";
// 	tmpAlarm.sAbbrev = "ptz";                            // "sur";
// 	tmpAlarm.sCat    = "Video";
// 	tmpAlarm.sSrc    = "EMAS";
// 	tmpAlarm.nStatus = 1;
// 	aAllEquipType.Add(tmpAlarm);
// 
//     tmpAlarm.sName ="Expressway Surveillance Web Camera" ;
// 	tmpAlarm.sAbbrev = "web";
// 	tmpAlarm.sCat = "Video";
// 	tmpAlarm.sSrc = "EMAS";
// 	tmpAlarm.nStatus = 1;
// 	aAllEquipType.Add(tmpAlarm);
// 
// 	tmpAlarm.sName ="Expressway Detection Camera" ;
// 	tmpAlarm.sAbbrev = "det";
// 	tmpAlarm.sCat = "Video";
// 	tmpAlarm.sSrc = "EMAS";
// 	tmpAlarm.nStatus = 1;
// 	aAllEquipType.Add(tmpAlarm);
// 
// 	tmpAlarm.sName ="Video Count Station" ;
// 	tmpAlarm.sAbbrev = "wcs";
// 	tmpAlarm.sCat = "Video";
// 	tmpAlarm.sSrc = "EMAS";
// 	tmpAlarm.nStatus = 1;
// 	aAllEquipType.Add(tmpAlarm);
// 
// 	tmpAlarm.sName ="Video Monitor" ;
// 	tmpAlarm.sAbbrev = "mon";
// 	tmpAlarm.sCat = "Video";
// 	tmpAlarm.sSrc = "EMAS";
// 	tmpAlarm.nStatus = 1;
// 	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TID" ;
	tmpAlarm.sAbbrev = "vms";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TTD" ;
	tmpAlarm.sAbbrev = "ttd";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TED" ;
	tmpAlarm.sAbbrev = "ted";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TMD" ;
	tmpAlarm.sAbbrev = "tmd";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TSD" ;
	tmpAlarm.sAbbrev = "asi";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TIP" ;
	tmpAlarm.sAbbrev = "tip";
	tmpAlarm.sCat = "VMS (Full Graphic)";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TEP" ;
	tmpAlarm.sAbbrev = "tep";
	tmpAlarm.sCat = "VMS (Full Graphic)";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TTP" ;
	tmpAlarm.sAbbrev = "ttp";
	tmpAlarm.sCat = "VMS (Full Graphic)";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TSP" ;
	tmpAlarm.sAbbrev = "tsp";
	tmpAlarm.sCat = "VMS (Full Graphic)";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TIC" ;
	tmpAlarm.sAbbrev = "tic";
	tmpAlarm.sCat = "VMS (Full Graphic)";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LUS" ;
	tmpAlarm.sAbbrev = "lus";
	tmpAlarm.sCat = "LUS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Jet Fan" ;
	tmpAlarm.sAbbrev = "jfa";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Ventilation";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Tunnel Section" ;
	tmpAlarm.sAbbrev = "tsf";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Ventilation";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Anemometer" ;
	tmpAlarm.sAbbrev = "ane";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Ventilation";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Carbon Monoxide Meter (Int)" ;
	tmpAlarm.sAbbrev = "cot";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Ventilation";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Carbon Monoxide Meter (Ext)" ;
	tmpAlarm.sAbbrev = "coe";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Ventilation";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Visibility Meter" ;
	tmpAlarm.sAbbrev = "vis";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Ventilation";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Fan Panel Power" ;
	tmpAlarm.sAbbrev = "fpp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Ventilation";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Fan Panel Emergency" ;
	tmpAlarm.sAbbrev = "fpe";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Ventilation";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Split Air Con" ;
	tmpAlarm.sAbbrev = "air";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Air-Conditioning";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Room Temperature" ;
	tmpAlarm.sAbbrev = "rtp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Air-Conditioning";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Photometer and Boost Lighting" ;
	tmpAlarm.sAbbrev = "pho";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Lightings";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Boost Lighting Switching Unit" ;
	tmpAlarm.sAbbrev = "bsw";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Lightings";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Boost Lighting Group of a Switching Unit" ;
	tmpAlarm.sAbbrev = "blg";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Lightings";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Lighting Panel" ;
	tmpAlarm.sAbbrev = "lpa";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Lightings";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Line Lighting Control for North tunnel" ;
	tmpAlarm.sAbbrev = "lln";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Lightings";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Line Lighting Control for South tunnel" ;
	tmpAlarm.sAbbrev = "lls";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Lightings";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Line Lighting Switching" ;
	tmpAlarm.sAbbrev = "lsw";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Lightings";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Tunnel Main Pump" ;
	tmpAlarm.sAbbrev = "tmp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Drainage";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Tunnel Main Sump" ;
	tmpAlarm.sAbbrev = "tms";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Drainage";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="De-watering Pump" ;
	tmpAlarm.sAbbrev = "dwp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Drainage";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="De-watering Sump" ;
	tmpAlarm.sAbbrev = "dws";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Drainage";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Cleaning Pump" ;
	tmpAlarm.sAbbrev = "clp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Drainage";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Cleaning Sump" ;
	tmpAlarm.sAbbrev = "cls";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Drainage";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Pedestrian Door" ;
	tmpAlarm.sAbbrev = "pdo";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Doors and Staircases";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Vehicle Door" ;
	tmpAlarm.sAbbrev = "vdo";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Doors and Staircases";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Breaching Inlet Door" ;
	tmpAlarm.sAbbrev = "bre";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Doors and Staircases";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Emergency Staircase" ;
	tmpAlarm.sAbbrev = "sta";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Doors and Staircases";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Pressurization Fan" ;
	tmpAlarm.sAbbrev = "pfa";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Doors and Staircases";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="ES Normal Fan" ;
	tmpAlarm.sAbbrev = "nfa";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Doors and Staircases";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="HV Public Utility Incoming Feeder Voltage" ;
	tmpAlarm.sAbbrev = "hiv";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="HV Public Utility Incoming Feeder Current" ;
	tmpAlarm.sAbbrev = "hic";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="HV Public Utility Incoming Feeder Power and Breaker" ;
	tmpAlarm.sAbbrev = "hip";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="High Voltage Bus Coupler" ;
	tmpAlarm.sAbbrev = "hvb";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="High Voltage Outgoing Feeder" ;
	tmpAlarm.sAbbrev = "hvo";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="High Voltage Incoming Feeder from other building" ;
	tmpAlarm.sAbbrev = "hio";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="High Voltage Transformer Feeder" ;
	tmpAlarm.sAbbrev = "hvf";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="High Voltage Transformer Monitoring" ;
	tmpAlarm.sAbbrev = "hvm";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="High Voltage DC Power Device" ;
	tmpAlarm.sAbbrev = "hvp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV MDB Incoming Feeder" ;
	tmpAlarm.sAbbrev = "lmi";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV MDB Outgoing Feeder" ;
	tmpAlarm.sAbbrev = "lmo";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV MDB Under voltage relay" ;
	tmpAlarm.sAbbrev = "uvr";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV DC Power Device" ;
	tmpAlarm.sAbbrev = "dcp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Diesel Generator" ;
	tmpAlarm.sAbbrev = "gen";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Automatic Transfer Switch" ;
	tmpAlarm.sAbbrev = "ats";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Manual Transfer Switch" ;
	tmpAlarm.sAbbrev = "mts";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Manual Transfer Switch with Trip Indication" ;
	tmpAlarm.sAbbrev = "mtt";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Auto Transfer Switch with Trip Indication" ;
	tmpAlarm.sAbbrev = "att";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Intermediate Loop Feeder Cubicle with Earth Switch" ;
	tmpAlarm.sAbbrev = "hbc";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Intermediate Loop Feeder Cubicle" ;
	tmpAlarm.sAbbrev = "hbd";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Emergency Panel Outgoing Feeder" ;
	tmpAlarm.sAbbrev = "epo";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV UPS" ;
	tmpAlarm.sAbbrev = "ups";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV UPS Normal Circuit Breaker" ;
	tmpAlarm.sAbbrev = "unb";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV UPS Maintenance Circuit Breaker" ;
	tmpAlarm.sAbbrev = "umb";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV UPS Under Voltage Relay" ;
	tmpAlarm.sAbbrev = "upv";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Annunciator panel" ;
	tmpAlarm.sAbbrev = "ann";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Emergency panel under-voltage relay" ;
	tmpAlarm.sAbbrev = "epu";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LV Bus Coupler" ;
	tmpAlarm.sAbbrev = "bcp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

// 	tmpAlarm.sName ="Video Matrix" ;
// 	tmpAlarm.sAbbrev = "mat";
// 	tmpAlarm.sCat = "Video";
// 	tmpAlarm.sSrc = "EMAS";
// 	tmpAlarm.nStatus = 1;
// 	aAllEquipType.Add(tmpAlarm);
// 
// 	tmpAlarm.sName ="Video Track" ;
// 	tmpAlarm.sAbbrev = "vtr";
// 	tmpAlarm.sCat = "Video";
// 	tmpAlarm.sSrc = "EMAS";
// 	tmpAlarm.nStatus = 1;
// 	aAllEquipType.Add(tmpAlarm);

	/*
	tmpAlarm.sName ="Traffic Detector" ;
	tmpAlarm.sAbbrev = "dtt";
	tmpAlarm.sCat = "Video";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	*/

	// FELS Equipment
	tmpAlarm.sName ="FELS Connection" ;
	tmpAlarm.sAbbrev = "fls";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Central FELS" ;
	tmpAlarm.sAbbrev = "ces";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Message FELS" ;
	tmpAlarm.sAbbrev = "mes";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Database Server" ;
	tmpAlarm.sAbbrev = "dbs";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Central Message Hub" ;
	tmpAlarm.sAbbrev = "cmh";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="DCSS Interface" ;
	tmpAlarm.sAbbrev = "dci";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="SCSS Interface" ;
	tmpAlarm.sAbbrev = "sci";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TICSS Interface" ;
	tmpAlarm.sAbbrev = "tci";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="WCSS Interface" ;
	tmpAlarm.sAbbrev = "wci";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EMAS CCS Interface" ;
	tmpAlarm.sAbbrev = "eci";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EMAS UPS" ;
	tmpAlarm.sAbbrev = "up2";
	tmpAlarm.sCat = "FELS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	// SCSS & WCSS Equipment
	tmpAlarm.sName ="System Manager" ;
	tmpAlarm.sAbbrev = "sym";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Network Storage Manager" ;
	tmpAlarm.sAbbrev = "nsm";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Remote Access Station" ;
	tmpAlarm.sAbbrev = "ras";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Video Matrix Interface" ;
	tmpAlarm.sAbbrev = "udi";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Video Decoder" ;
	tmpAlarm.sAbbrev = "deu";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="PTZ Surveillance Camera" ;
	tmpAlarm.sAbbrev = "psc";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Thrulink-SC" ;
	tmpAlarm.sAbbrev = "tsc";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Thrulink-HC" ;
	tmpAlarm.sAbbrev = "thc";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Projection and Video Management System" ;
	tmpAlarm.sAbbrev = "pvm";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Image Server" ;
	tmpAlarm.sAbbrev = "ims";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Onsite Web Cams" ;
	tmpAlarm.sAbbrev = "wec";
	tmpAlarm.sCat = "SCSS & WCSS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	// CTE Tunnels FO
	tmpAlarm.sName ="FO Ring Router" ;
	tmpAlarm.sAbbrev = "frr";
	tmpAlarm.sCat = "CTE Tunnels FO";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="FO Ring UPS" ;
	tmpAlarm.sAbbrev = "fou";
	tmpAlarm.sCat = "CTE Tunnels FO";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EMAS machine" ;
	tmpAlarm.sAbbrev = "mac";
	tmpAlarm.sCat = "EMAS machine";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EMAS Firewall" ;
	tmpAlarm.sAbbrev = "efw";
	tmpAlarm.sCat = "EMAS Firewall";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TTD Threshold" ;
	tmpAlarm.sAbbrev = "TTDThresohl";
	tmpAlarm.sCat = "TTD Threshold";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EMAS UPS" ;
	tmpAlarm.sAbbrev = "up1";
	tmpAlarm.sCat = "EMAS UPS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

//-----------------TT172-------------------------		WangDa added for TT172 
	tmpAlarm.sName = "Intermediate Loop Feeder Cubicle";
	tmpAlarm.sAbbrev = "ilf";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power"; 
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "HV Busbar Protection";
	tmpAlarm.sAbbrev = "hbb";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power"; 
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Common Alarm in 22kV Switchgear";
	tmpAlarm.sAbbrev = "cas";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "LV Emergency Panel Incoming Feeder";
	tmpAlarm.sAbbrev = "epi";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Fire Cabinet in Tunnel";
	tmpAlarm.sAbbrev = "fct";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Doors and Staircases"; 
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "SOS Phone";
	tmpAlarm.sAbbrev = "sos";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Communication System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "ES Phone";
	tmpAlarm.sAbbrev = "esp";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Communication System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "PMCS ETS";
	tmpAlarm.sAbbrev = "pet";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Communication System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "PMCS ETS Workstation";
	tmpAlarm.sAbbrev = "pew";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Communication System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "PMCS AVRPFS";
	tmpAlarm.sAbbrev = "pav";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Communication System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "PMCS Layer 3 Switch Class";
	tmpAlarm.sAbbrev = "lsc";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Communication System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "PMCS NMS";
	tmpAlarm.sAbbrev = "pnw";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Communication System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "CS Uninterruptible Power Supply (UPS)";
	tmpAlarm.sAbbrev = "cup";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "Communication System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "RIO in Tunnel";
	tmpAlarm.sAbbrev = "tio";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "PLC";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "RIO in Building";
	tmpAlarm.sAbbrev = "bio";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "PLC";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "RIO with Melsecnet/H Slave Module and Modbus Module";
	tmpAlarm.sAbbrev = "nio";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "PLC";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "PIC Cluster";
	tmpAlarm.sAbbrev = "pcc";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "PLC";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Main Fire Alarm Panel";
	tmpAlarm.sAbbrev = "map";
	tmpAlarm.sCat = "Fire Protection System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Sub Alarm Panel";
	tmpAlarm.sAbbrev = "sap";
	tmpAlarm.sCat = "Fire Protection System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
    tmpAlarm.sName ="Fire" ;
	tmpAlarm.sAbbrev = "fir";
	tmpAlarm.sCat = "Fire Protection System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "NMS Layer 3 Switch";
	tmpAlarm.sAbbrev = "la3";
	tmpAlarm.sCat = "Network Monitoring System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "NMS Layer 2 Switch";
	tmpAlarm.sAbbrev = "la2";
	tmpAlarm.sCat = "Network Monitoring System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "NMS ETS";
	tmpAlarm.sAbbrev = "nes";
	tmpAlarm.sCat = "Network Monitoring System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "NMS Workstation";
	tmpAlarm.sAbbrev = "nws";
	tmpAlarm.sCat = "Network Monitoring System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "NMS ETS Workstation";
	tmpAlarm.sAbbrev = "new";
	tmpAlarm.sCat = "Network Monitoring System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "NMS AVRPFS";
	tmpAlarm.sAbbrev = "nav";
	tmpAlarm.sCat = "Network Monitoring System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "NMS Alarms";
	tmpAlarm.sAbbrev = "nma";
	tmpAlarm.sCat = "Network Monitoring System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Niche Network";
	tmpAlarm.sAbbrev = "nmn";
	tmpAlarm.sCat = "Network Monitoring System";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LUS Controller" ;
	tmpAlarm.sAbbrev = "ltc";
	tmpAlarm.sCat = "LUS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="LUS Link" ;
	tmpAlarm.sAbbrev = "llk";
	tmpAlarm.sCat = "LUS";
	tmpAlarm.sSrc = "EMAS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
//-----------------WVT----------------------------     WangDa added for WVT version
	tmpAlarm.sName ="CALL IN(WVT)" ;
	tmpAlarm.sAbbrev = "cif";
	tmpAlarm.sCat = "PUBLIC";
	tmpAlarm.sSrc = "PUBLIC";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Tunnel Jet Fan Group" ;
	tmpAlarm.sAbbrev = "JFNG" ;
	tmpAlarm.sCat = "Jet Fan";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Tunnel Jet Fan";
	tmpAlarm.sAbbrev = "JFN";
	tmpAlarm.sCat = "Jet Fan";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "LSC";
	tmpAlarm.sAbbrev = "LSC";
	tmpAlarm.sCat = "Jet Fan";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Valve";
	tmpAlarm.sAbbrev = "DSV";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Air Monitoring System";
	tmpAlarm.sAbbrev = "AMS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Air";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Air Condition System";
	tmpAlarm.sAbbrev = "ACM";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Air";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Aircon Control Panel";
	tmpAlarm.sAbbrev = "ACP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Air";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Fresh Air Fan";
	tmpAlarm.sAbbrev = "FAF";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Ventillation Fan";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Mechanical Fan";
	tmpAlarm.sAbbrev = "MVF";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Ventillation Fan";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Tunnel Lighting System";
	tmpAlarm.sAbbrev = "TLC"; 
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Lighting";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus =1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Circuit Breaker";
	tmpAlarm.sAbbrev = "CB";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Emergency Switchboard";
	tmpAlarm.sAbbrev = "EMSB";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Main Switch Board";
	tmpAlarm.sAbbrev = "MSB";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Generator";
	tmpAlarm.sAbbrev = "GEN";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Generator";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Mobile Generator";
	tmpAlarm.sAbbrev = "MGEN";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Generator";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Sub-Board";
	tmpAlarm.sAbbrev = "SBD";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "UPS";
	tmpAlarm.sAbbrev = "UPS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Hydrant Flow Switch";
	tmpAlarm.sAbbrev = "HFS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Fire";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Hydrant Gate Valve";
	tmpAlarm.sAbbrev = "HGV";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Fire";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Local Control Panel";
	tmpAlarm.sAbbrev = "DLCP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Master Control Panel";
	tmpAlarm.sAbbrev = "DMCP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Pump Control Panel";
	tmpAlarm.sAbbrev = "DPCP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Fallback Control Panel";
	tmpAlarm.sAbbrev = "FCPP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Jockey Pump";
	tmpAlarm.sAbbrev = "JOP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Automatic Voice Recording & Playback Facilities System";
	tmpAlarm.sAbbrev = "AVRS";
	tmpAlarm.sCat = "Automatic Voice Recording & Playback Facilities System";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "CBN Switch";
	tmpAlarm.sAbbrev = "CIS";
	tmpAlarm.sCat = "CBN Switch";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Emergency Telephone";
	tmpAlarm.sAbbrev = "ETS";
	tmpAlarm.sCat = "Phone";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "FM Rebroadcast and Break-In Radio System";
	tmpAlarm.sAbbrev = "FMR";
	tmpAlarm.sCat = "FM Rebroadcast and Break-In Radio System";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Media Gateway";
	tmpAlarm.sAbbrev = "MGW";
	tmpAlarm.sCat = "Media Gateway";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Multiplexer";
	tmpAlarm.sAbbrev = "MPX";
	tmpAlarm.sCat = "Multiplexer";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "O&M Radio Repeater";
	tmpAlarm.sAbbrev = "OMR";
	tmpAlarm.sCat = "O&M Radio Repeater";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Radio Rebroadcast and Break-in";
	tmpAlarm.sAbbrev = "RBIW";
	tmpAlarm.sCat = "RBIW";
	tmpAlarm.sSrc = "WVT";	
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Radio Rebroadcast and Break-in Server";
	tmpAlarm.sAbbrev = "RBBS";
	tmpAlarm.sCat = "RBBS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Tetrapol Repeater";
	tmpAlarm.sAbbrev = "TRP";
	tmpAlarm.sCat = "Tetrapol Repeater";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Pan-Tilt Zoom Camera";
	tmpAlarm.sAbbrev = "PTZ";
	tmpAlarm.sCat = "Video";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Intrusion Alarm System Controller";
	tmpAlarm.sAbbrev = "IASC";
	tmpAlarm.sCat = "Intrusion Detection System";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);


	tmpAlarm.sName = "Traffic Sign";
	tmpAlarm.sAbbrev = "TS";
	tmpAlarm.sCat = "Traffic Sign";
	tmpAlarm.sSubCat = "Entrance Ramp Barrier & Traffic Signal";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "DRPU";
	tmpAlarm.sAbbrev = "DRPU";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "PLC/DRPU";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Programmable Logic Circuit";
	tmpAlarm.sAbbrev = "PLC";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Pump";
	tmpAlarm.sAbbrev = "DEP";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Remote I/O";
	tmpAlarm.sAbbrev = "RIO";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "RIO";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Pre-recorder System";
	tmpAlarm.sAbbrev = "PRS";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Automatic Incident Detection Server";
	tmpAlarm.sAbbrev ="AIDS";
	tmpAlarm.sCat = "TCMS";
	tmpAlarm.sSubCat = "AIDS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "WVT_AVMS";
	tmpAlarm.sAbbrev = "AVMS";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "WVT_EVMS";
	tmpAlarm.sAbbrev = "EVMS";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Lane Use Sign";
	tmpAlarm.sAbbrev = "LUS";
	tmpAlarm.sCat = "LUS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Video Backbone";
	tmpAlarm.sAbbrev = "VBB";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Video";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Front End Logic Server";
	tmpAlarm.sAbbrev = "FELS";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSubCat = "FELS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Rack";
	tmpAlarm.sAbbrev = "RCK";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSubCat = "RCK";
	tmpAlarm.sSrc = "WVT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Entrance Ramp Barrier";
	tmpAlarm.sAbbrev = "ERBG";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSrc = "WVT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Waste Water Drainage Control Panel";
	tmpAlarm.sAbbrev = "WWCP";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSrc = "WVT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Drainage Sump Pit";
	tmpAlarm.sAbbrev = "DTSP";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSrc = "WVT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Drainage Pump Control Panel";
	tmpAlarm.sAbbrev = "DTCP";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSrc = "WVT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "ETS Tester Workstation";
	tmpAlarm.sAbbrev = "ETST";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSrc = "WVT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Detection Camera" ;
	tmpAlarm.sAbbrev = "DET";
	tmpAlarm.sCat = "Camera";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName ="Tunnel Lighting System" ;
	tmpAlarm.sAbbrev = "TLSW";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSrc = "WVT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	//-----------------SGT----------------------------     Zhenbiao added for SGT version
	tmpAlarm.sName ="CALL IN(SGT)" ;
	tmpAlarm.sAbbrev = "cif";
	tmpAlarm.sCat = "PUBLIC";
	tmpAlarm.sSrc = "PUBLIC";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Tunnel Jet Fan";
	tmpAlarm.sAbbrev = "JFN";
	tmpAlarm.sCat = "Jet Fan";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Air Monitoring System";
	tmpAlarm.sAbbrev = "AMS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Air";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Air Condition System";
	tmpAlarm.sAbbrev = "ACM";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Air";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Aircon Control Panel";
	tmpAlarm.sAbbrev = "ACP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Air";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Fresh Air Fan";
	tmpAlarm.sAbbrev = "FAF";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Ventillation Fan";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Mechanical Fan";
	tmpAlarm.sAbbrev = "MVF";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Ventillation Fan";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Tunnel Lighting System";
	tmpAlarm.sAbbrev = "TLS"; 
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Lighting";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus =1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "LED Lights";
	tmpAlarm.sAbbrev = "LED"; 
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Lighting";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus =1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Circuit Breaker";
	tmpAlarm.sAbbrev = "CB";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Fuel Pump" ;
	tmpAlarm.sAbbrev = "FOP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Pump";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Generator" ;
	tmpAlarm.sAbbrev = "GEN";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Generator";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "M-Gen Panel for Main Switch Board";
	tmpAlarm.sAbbrev = "MGP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Main Switch Board";
	tmpAlarm.sAbbrev = "MSB";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Sub-Board";
	tmpAlarm.sAbbrev = "SBD";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "UPS";
	tmpAlarm.sAbbrev = "UPS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Clean Gas Panel";
	tmpAlarm.sAbbrev = "CGP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Fallback Control Panel";
	tmpAlarm.sAbbrev = "FCPP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Flammable Gas Detector Control Panel";
	tmpAlarm.sAbbrev = "FGDP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Fire Main Alarm Panel";
	tmpAlarm.sAbbrev = "FMAP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Hydrant Flow Switch";
	tmpAlarm.sAbbrev = "HFS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Fire";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Hydrant Gate Valve";
	tmpAlarm.sAbbrev = "HGV";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Fire";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Local Control Panel";
	tmpAlarm.sAbbrev = "DLCP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Deluge Master Control Panel";
	tmpAlarm.sAbbrev = "DMCP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Deluge Pump Control Panel";
	tmpAlarm.sAbbrev = "DPCP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Solenoid Valve";
	tmpAlarm.sAbbrev = "DSV";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Deluge Test Valve";
	tmpAlarm.sAbbrev = "DTV";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Jockey Pump";
	tmpAlarm.sAbbrev = "JOP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "CBN Switch";
	tmpAlarm.sAbbrev = "CIS";
	tmpAlarm.sCat = "CBN Switch";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Emergency Telephone";
	tmpAlarm.sAbbrev = "ETS";
	tmpAlarm.sCat = "Phone";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "ETS Tester Workstation";
	tmpAlarm.sAbbrev = "ETST";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSrc = "SGT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "FM Rebroadcast and Break-In Radio System";
	tmpAlarm.sAbbrev = "FMR";
	tmpAlarm.sCat = "FM Rebroadcast and Break-In Radio System";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "In-Tunnel Broadcast Monitoring System";
	tmpAlarm.sAbbrev = "IBMS";
	tmpAlarm.sCat = "In-Tunnel Broadcast Monitoring System";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Integrated Voice Recording System";
	tmpAlarm.sAbbrev = "IVR";
	tmpAlarm.sCat = "Integrated Voice Recording System";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Media Gateway";
	tmpAlarm.sAbbrev = "MGW";
	tmpAlarm.sCat = "Media Gateway";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "O&M Radio Repeater";
	tmpAlarm.sAbbrev = "OMR";
	tmpAlarm.sCat = "O&M Radio Repeater";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "PMCS Niche Switch";
	tmpAlarm.sAbbrev = "PNS";
	tmpAlarm.sCat = "PMCS Niche Switch";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Radio Rebroadcast and Break-in Server";
	tmpAlarm.sAbbrev = "RBBI";
	tmpAlarm.sCat = "RBBI";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Rack";
	tmpAlarm.sAbbrev = "RCK";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSubCat = "RCK";
	tmpAlarm.sSrc = "SGT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Router";
	tmpAlarm.sAbbrev = "RTR";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSubCat = "RTR";
	tmpAlarm.sSrc = "SGT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "SCDF Radio Sub System at FB control Room";
	tmpAlarm.sAbbrev = "SCDF";
	tmpAlarm.sCat = "SCDF";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "TCMS Niche Switch";
	tmpAlarm.sAbbrev = "TNS";
	tmpAlarm.sCat = "TCMS Niche Switch";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Intrusion Alarm System Camera";
	tmpAlarm.sAbbrev = "IASC";
	tmpAlarm.sCat = "Intrusion Detection System";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "IAS Server";
	tmpAlarm.sAbbrev = "IASS";
	tmpAlarm.sCat = "Intrusion Detection System";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "IAS CCTV Camera";
	tmpAlarm.sAbbrev = "IPTZ";
	tmpAlarm.sCat = "Intrusion Detection System";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Entrance Ramp Barrier Group";
	tmpAlarm.sAbbrev = "ERBG";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSrc = "SGT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Traffic Signal";
	tmpAlarm.sAbbrev = "TS";
	tmpAlarm.sCat = "Traffic Signal";
	tmpAlarm.sSubCat = "Entrance Ramp Barrier & Traffic Signal";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Light Box Sign";
	tmpAlarm.sAbbrev = "LBS";
	tmpAlarm.sCat = "Light Box Sign";
	tmpAlarm.sSubCat = "Entrance Ramp Barrier & Traffic Signal";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "DRPU";
	tmpAlarm.sAbbrev = "DRPU";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "PLC/DRPU";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Remote I/O";
	tmpAlarm.sAbbrev = "RIO";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSubCat = "RIO";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Automatic Incident Detection Server";
	tmpAlarm.sAbbrev ="AIDS";
	tmpAlarm.sCat = "TCMS";
	tmpAlarm.sSubCat = "AIDS";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Detection Camera" ;
	tmpAlarm.sAbbrev = "DET";
	tmpAlarm.sCat = "Camera";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "SGT_AVMS";
	tmpAlarm.sAbbrev = "AVMS";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "SGT_EVMS";
	tmpAlarm.sAbbrev = "EVMS";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Lane Use Sign";
	tmpAlarm.sAbbrev = "LUS";
	tmpAlarm.sCat = "LUS";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Pan-Tilt Zoom Camera";
	tmpAlarm.sAbbrev = "PTZ";
	tmpAlarm.sCat = "Video";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Domain Controller Server";
	tmpAlarm.sAbbrev = "DCS";
	tmpAlarm.sCat = "DCS";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Front End Logic Server";
	tmpAlarm.sAbbrev = "FELS";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSubCat = "FELS";
	tmpAlarm.sSrc = "SGT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
//------------EA --------------------------------------
	tmpAlarm.sName ="RVMS" ;
	tmpAlarm.sAbbrev = "RVMS";
	tmpAlarm.sCat = "EAVMS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="CVMS" ;
	tmpAlarm.sAbbrev = "CVMS";
	tmpAlarm.sCat = "EAVMS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="AVMS FELS";
	tmpAlarm.sAbbrev = "AFELS";
	tmpAlarm.sCat = "AFELS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="AStorage";
	tmpAlarm.sAbbrev = "ASTORE";
	tmpAlarm.sCat = "ASTORE";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="AFELS Application Software";
	tmpAlarm.sAbbrev = "AFELAPP";
	tmpAlarm.sCat = "AFELAPP";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Traffic FELS";
	tmpAlarm.sAbbrev = "TFELS";
	tmpAlarm.sCat = "TFELS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TFELS Application Software";
	tmpAlarm.sAbbrev = "TFELAPP";
	tmpAlarm.sCat = "TFELAPP";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Detection camera";
	tmpAlarm.sAbbrev = "DCAM";
	tmpAlarm.sCat = "DCAM";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Traffic Detector";
	tmpAlarm.sAbbrev = "DET";
	tmpAlarm.sCat = "DET";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	/*
	tmpAlarm.sName ="Surveillance Camera";
	tmpAlarm.sAbbrev = "SURV";
	tmpAlarm.sCat = "SURV";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	*/

	tmpAlarm.sName ="Central Application Partition Server";
	tmpAlarm.sAbbrev = "CAPS";
	tmpAlarm.sCat = "CAPS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Central Database Partition Server";
	tmpAlarm.sAbbrev = "CDBS";
	tmpAlarm.sCat = "CDBS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Central Data Storage";
	tmpAlarm.sAbbrev = "CDS";
	tmpAlarm.sCat = "CDS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Backup Server";
	tmpAlarm.sAbbrev = "BKS";
	tmpAlarm.sCat = "BKS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="SIMS Server";
	tmpAlarm.sAbbrev = "SIMS";
	tmpAlarm.sCat = "SIMS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Virtual Tape Library";
	tmpAlarm.sAbbrev = "VTL";
	tmpAlarm.sCat = "VTL";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Tape Library";
	tmpAlarm.sAbbrev = "TLB";
	tmpAlarm.sCat = "TLB";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Fiber Channel Switch";
	tmpAlarm.sAbbrev = "FCSW";
	tmpAlarm.sCat = "FCSW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Administrator Workstation";
	tmpAlarm.sAbbrev = "AW";
	tmpAlarm.sCat = "AW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Network Printer";
	tmpAlarm.sAbbrev = "PRT";
	tmpAlarm.sCat = "PRT";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Core switches";
	tmpAlarm.sAbbrev = "CSW";
	tmpAlarm.sCat = "CSW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Firewalls";
	tmpAlarm.sAbbrev = "FW";
	tmpAlarm.sCat = "FW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Front-end Switches";
	tmpAlarm.sAbbrev = "FESW";
	tmpAlarm.sCat = "FESW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Interface Switches";
	tmpAlarm.sAbbrev = "IFSW";
	tmpAlarm.sCat = "IFSW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Lease Line Router";
	tmpAlarm.sAbbrev = "LEASERW";
	tmpAlarm.sCat = "LEASERW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EA-itransport Interface Link";
	tmpAlarm.sAbbrev = "ITPTLK";
	tmpAlarm.sCat = "ITPTLK";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="itransport Interface Module";
	tmpAlarm.sAbbrev = "ITPTINF";
	tmpAlarm.sCat = "ITPTINF";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EA-PGS Interface Link";
	tmpAlarm.sAbbrev = "PGSLK";
	tmpAlarm.sCat = "PGSLK";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EA-RCS Interface Link";
	tmpAlarm.sAbbrev = "RCSLK";
	tmpAlarm.sCat = "RCSLK";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Data exchange hub";
	tmpAlarm.sAbbrev = "DXH";
	tmpAlarm.sCat = "DXH";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Fault Monitoring Module";
	tmpAlarm.sAbbrev = "FMM";
	tmpAlarm.sCat = "FMM";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="AW Application Software";
	tmpAlarm.sAbbrev = "AWAPP";
	tmpAlarm.sCat = "AWAPP";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="DSSS Interface Module";
	tmpAlarm.sAbbrev = "DSSSINF";
	tmpAlarm.sCat = "DSSSINF";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="TICSS Interface Module";
	tmpAlarm.sAbbrev = "TICSINF";
	tmpAlarm.sCat = "TICSINF";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="PGS Interface Module";
	tmpAlarm.sAbbrev = "PGSINF";
	tmpAlarm.sCat = "PGSINF";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Database Management Software";
	tmpAlarm.sAbbrev = "DBMS";
	tmpAlarm.sCat = "DBMS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Backup Software";
	tmpAlarm.sAbbrev = "BKUPSW";
	tmpAlarm.sCat = "BKUPSW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Network Monitoring Software";
	tmpAlarm.sAbbrev = "NMSSW";
	tmpAlarm.sCat = "NMSSW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Computer Room Air Conditioning Unit";
	tmpAlarm.sAbbrev = "CRAC";
	tmpAlarm.sCat = "CRAC";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

/*-----------WangDa added for EA Phase 2----------------------*/
	tmpAlarm.sName ="iSCSI Switch";
	tmpAlarm.sAbbrev = "ISCSI";
	tmpAlarm.sCat = "ISCSI";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Phase 2 Domain Controller";
	tmpAlarm.sAbbrev = "DMC";
	tmpAlarm.sCat = "DMC";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

/*-----------WangDa added for RCS-EA Link---------------------*/
	tmpAlarm.sName ="RCS Interface";
	tmpAlarm.sAbbrev = "REIF";
	tmpAlarm.sCat = "RCS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "EA";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

/*------------WangDa added for Version 12.1.3------------------*/
	tmpAlarm.sName ="Enhance Base Transceiver System";
	tmpAlarm.sAbbrev = "EBTS";
	tmpAlarm.sCat = "EBTS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "RCS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EBTS Environmental Alarm System";
	tmpAlarm.sAbbrev = "EAS";
	tmpAlarm.sCat = "EAS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "RCS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EBTS Tetra Site Controller";
	tmpAlarm.sAbbrev = "TETRCTR";
	tmpAlarm.sCat = "TETRCTR";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "RCS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="EBTS Base Radio";
	tmpAlarm.sAbbrev = "BR";
	tmpAlarm.sCat = "BR";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "RCS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
//------------PGS ---------------------------------------
	tmpAlarm.sName ="VMS1" ;
	tmpAlarm.sAbbrev = "VMS1";
	tmpAlarm.sCat = "PGSVMS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "PGS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="VMS2" ;
	tmpAlarm.sAbbrev = "VMS2";
	tmpAlarm.sCat = "PGSVMS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "PGS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Carpark Management System";
	tmpAlarm.sAbbrev = "CMS";
	tmpAlarm.sCat = "PGSCMS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "PGS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Lots data collector";
	tmpAlarm.sAbbrev = "LDC";
	tmpAlarm.sCat = "PGSLDC";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "PGS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Central Computer System";
	tmpAlarm.sAbbrev = "CCS";
	tmpAlarm.sCat = "CCS";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "PGS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="CCS Software" ;
	tmpAlarm.sAbbrev = "CCSSW";
	tmpAlarm.sCat = "CCSSW";
	tmpAlarm.sSrc = "EA";
	tmpAlarm.sSubSrc = "PGS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
//------------GLIDE -------------------------------------
	tmpAlarm.sName ="Junction Controller" ;
	tmpAlarm.sAbbrev = "juc";
	tmpAlarm.sCat = "JUNCTION";
	tmpAlarm.sSrc = "GLIDE";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Green Man Plus" ;
	tmpAlarm.sAbbrev = "gmp";
	tmpAlarm.sCat = "JUNCTION";
	tmpAlarm.sSrc = "GLIDE";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

//--------- public call in ----------------------------

	tmpAlarm.sName ="CALL IN(EMAS)" ;
	tmpAlarm.sAbbrev = "cie";
	tmpAlarm.sCat = "PUBLIC";
	tmpAlarm.sSrc = "PUBLIC";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="CALL IN(EA)" ;
	tmpAlarm.sAbbrev = "cia";
	tmpAlarm.sCat = "PUBLIC";
	tmpAlarm.sSrc = "PUBLIC";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="CALL IN(ITPT)" ;
	tmpAlarm.sAbbrev = "cii";
	tmpAlarm.sCat = "PUBLIC";
	tmpAlarm.sSrc = "PUBLIC";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="CALL IN(GLIDE)" ;
	tmpAlarm.sAbbrev = "cig";
	tmpAlarm.sCat = "PUBLIC";
	tmpAlarm.sSrc = "PUBLIC";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Junction Eyes" ;
	tmpAlarm.sAbbrev = "JEYE";
    tmpAlarm.sCat = "JEYE";
	tmpAlarm.sSrc = "JEYE";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="CALL IN(JEYE)" ;
	tmpAlarm.sAbbrev = "cij";
	tmpAlarm.sCat = "PUBLIC";
	tmpAlarm.sSrc = "PUBLIC";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);


	//tmpAlarm.sName ="FCT Equipments" ;
	//tmpAlarm.sAbbrev = "FCT";
    //tmpAlarm.sCat = "FCT";
	//tmpAlarm.sSrc = "FCT";
	//tmpAlarm.nStatus = 1;
	//aAllEquipType.Add(tmpAlarm);

   //////////////////  Tunnel for Call in list  ///////////////////
	tmpAlarm.sName ="FCT_AVMS" ;
	tmpAlarm.sAbbrev = "AVMS";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="FCT_TMD" ;
	tmpAlarm.sAbbrev = "TMD";
	tmpAlarm.sCat = "VMS";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

 	tmpAlarm.sName ="Detection Camera" ;
	tmpAlarm.sAbbrev = "DET";
	tmpAlarm.sCat = "Camera";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Emergency Telephone System" ;
	tmpAlarm.sAbbrev = "ETS";
	tmpAlarm.sCat = "Phone";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Jet Fan" ;
	tmpAlarm.sAbbrev = "JFN";
	tmpAlarm.sCat = "Jet Fan";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Lane Usage Sign" ;
	tmpAlarm.sAbbrev = "LUS";
	tmpAlarm.sCat = "LUS";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Door" ;
	tmpAlarm.sAbbrev = "DOR";
	tmpAlarm.sCat = "Door";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

    tmpAlarm.sName ="Tunnel Lighting System" ;
	tmpAlarm.sAbbrev = "TLS";
	tmpAlarm.sCat = "Lighting";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Radio Rebroadcast and Break-in" ;
	tmpAlarm.sAbbrev = "RBBI";
	tmpAlarm.sCat = "RBBI";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

    ///////////////// Plant ////////////////////
	tmpAlarm.sName ="Air Condition System" ;
	tmpAlarm.sAbbrev = "ACM";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Air";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Air Monitor System" ;
	tmpAlarm.sAbbrev = "AMS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Air";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

    tmpAlarm.sName ="Circuit Breaker" ;
	tmpAlarm.sAbbrev = "CB";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="UPS" ;
	tmpAlarm.sAbbrev = "UPS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Fuel Pump" ;
	tmpAlarm.sAbbrev = "FOP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Pump";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

    tmpAlarm.sName ="Fire Protection System" ;
	tmpAlarm.sAbbrev = "FPS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Fire";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Generator" ;
	tmpAlarm.sAbbrev = "GEN";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Generator";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Intrusion Alarm System" ;
	tmpAlarm.sAbbrev = "IAS";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Intrusion Alarm";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Ventilation Fan" ;
	tmpAlarm.sAbbrev = "MVF";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Ventilation Fan";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

    tmpAlarm.sName ="Multiplexer" ;
	tmpAlarm.sAbbrev = "MPX";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Mutiplexer";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

    tmpAlarm.sName ="PBX System" ;
	tmpAlarm.sAbbrev = "PABX";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "PBX System";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="Tetrapol Repeater" ;
	tmpAlarm.sAbbrev = "TRP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Tetrapol Repeater";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Automatic Incident Detection Server";
	tmpAlarm.sAbbrev ="AIDS";
	tmpAlarm.sCat = "TCMS";
	tmpAlarm.sSubCat = "AIDS";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "CBN Switch";
	tmpAlarm.sAbbrev = "CIS";
	tmpAlarm.sCat = "CBN Switch";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Fallback Control Panel";
	tmpAlarm.sAbbrev = "FCP";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Deluge";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Main Switch Board";
	tmpAlarm.sAbbrev = "MSB";
	tmpAlarm.sCat = "Plant";
	tmpAlarm.sSubCat = "Power";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Programmable Logic Circuit";
	tmpAlarm.sAbbrev = "PLC";
	tmpAlarm.sCat = "PMCS";
	tmpAlarm.sSrc = "FCT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
	
	tmpAlarm.sName = "Rack";
	tmpAlarm.sAbbrev = "RCK";
	tmpAlarm.sCat = "ITPMS";
	tmpAlarm.sSubCat = "RCK";
	tmpAlarm.sSrc = "FCT"; 
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName ="CALL IN(FCT)" ;
	tmpAlarm.sAbbrev = "cif";
	tmpAlarm.sCat = "PUBLIC";
	tmpAlarm.sSrc = "PUBLIC";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

  /* ver ERS */
	tmpAlarm.sName ="ERS Equipments" ;
	tmpAlarm.sAbbrev = "ERS";
    tmpAlarm.sCat = "ERS";
	tmpAlarm.sSrc = "ERS";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "CCM IW";
	tmpAlarm.sAbbrev = "itc";
	tmpAlarm.sCat = "CCM IW";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Wall Map";
	tmpAlarm.sAbbrev = "itw";
	tmpAlarm.sCat = "Wall Map";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "TEM";
	tmpAlarm.sAbbrev = "itt";
	tmpAlarm.sCat = "TEM";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Dissem";
	tmpAlarm.sAbbrev = "itm";
	tmpAlarm.sCat = "Dissem";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "SMS";
	tmpAlarm.sAbbrev = "its";
	tmpAlarm.sCat = "SMS";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "FAX";
	tmpAlarm.sAbbrev = "itx";
	tmpAlarm.sCat = "FAX";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "External Interface";
	tmpAlarm.sAbbrev = "ite";
	tmpAlarm.sCat = "External Interface";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Application Module";
	tmpAlarm.sAbbrev = "ita";
	tmpAlarm.sCat = "Application Module";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Database";
	tmpAlarm.sAbbrev = "itd";
	tmpAlarm.sCat = "Database";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Backup and Archival System";
	tmpAlarm.sAbbrev = "itb";
	tmpAlarm.sCat = "Backup and Archival System";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Firewall";
	tmpAlarm.sAbbrev = "itf";
	tmpAlarm.sCat = "Firewall";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);

	tmpAlarm.sName = "Fault Reporting";
	tmpAlarm.sAbbrev = "itr";
	tmpAlarm.sCat = "Fault Reporting";
	tmpAlarm.sSrc = "ITPT";
	tmpAlarm.nStatus = 1;
	aAllEquipType.Add(tmpAlarm);
}

void CTechAlarmShareData::CheckZoneFilter(int zoneID)
{
	switch (zoneID)
	{
	case 0:
		bZoneTunnel = TRUE;
		break;
	case 1:
		bZone1 = TRUE;
		break;
	case 2:
		bZone2 = TRUE;
		break;
	case 3:
		bZone3 = TRUE;
		break;
	case 4:
		bZone4 = TRUE;
		break;
	case 5:
		bZone5 = TRUE;
		break;
	case 6:
		bZone6 = TRUE;
		break;
	case 7:
		bZoneFCT = TRUE;
		break;
	case 8:
		bZoneWVT = TRUE;
		break;
	case 9:
		bZoneSGT = TRUE;
		break;
	case 10:
		bEAC50 = TRUE;
		break;
	case 11:
		bEAC51 = TRUE;
		break;
	case 12:
		bEAC52 = TRUE;
		break;
	case 13:
		bEAC53 = TRUE;
		break;	
	case 14:
		bEAC54 = TRUE;
		break;	
	case 15:
		bEAC55 = TRUE;
		break;	
	case 16:
		bEAC56 = TRUE;
		break;	
	case 17:
		bEAC57 = TRUE;
		break;	
	case 18:
		bEAC58 = TRUE;
		break;
	case 19:
		bEAC59 = TRUE;
		break;
	default:
		break;
	}
}

void CTechAlarmShareData::InitCheckBox()
{
	CFunctionControl func_ctl;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);

	bSourceAll = TRUE;
	bSourceEmas = FALSE;
	bSourceEA = FALSE;
	bSourceGlide = FALSE;
	bSourceJeye = FALSE;
	bSourcePublic = FALSE;
	bSourceTP = FALSE;
	bSourceST = FALSE;
	bSourceERS = FALSE;/* ver ERS */

	bZone1 = FALSE;
	bZone2 = FALSE;
	bZone3 = FALSE;
	bZone4 = FALSE;
	bZone5 = FALSE;
	bZone6 = FALSE;
	bZoneTunnel = FALSE;
	bZoneCtlRoom = FALSE;
	bZoneFCT = FALSE;
	bZoneWVT = FALSE;
	bZoneSGT = FALSE;

	bEAC50 = FALSE;
	bEAC51 = FALSE;
	bEAC52 = FALSE;
	bEAC53 = FALSE;
	bEAC54 = FALSE;
	bEAC55 = FALSE;
	bEAC56 = FALSE;
	bEAC57 = FALSE;
	bEAC58 = FALSE;
	bEAC59 = FALSE;

	// for zone-based user
	// initiate only selected zones for filtering
	if (func_ctl.IsZoneBased() == TRUE)
	{
		bZoneAll = FALSE;
		bEACAll = FALSE;
		int iZoneID;

		for (int i = 0; i < pFrame->m_Globe.stInitZone.iTotalItems; i++) 
		{
			iZoneID = atoi(pFrame->m_Globe.stInitZone.sZoneID[i]);
			CheckZoneFilter(ZoneManager::PreProcessZone(iZoneID));
		}
	}
	else
	{
		bZoneAll = TRUE;
		bEACAll = TRUE;
	}
}

void CTechAlarmShareData::Initialize()
{
	InitCheckBox();
	InitArray();

	start_time = 0;
	end_time = 0;
}
