// TechAlarmShareData.h: interface for the CTechAlarmShareData class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TECHALARMSHAREDATA_H__417F3681_0588_481A_BDF6_8BD64E4D819D__INCLUDED_)
#define AFX_TECHALARMSHAREDATA_H__417F3681_0588_481A_BDF6_8BD64E4D819D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CTechAlarmShareData  
{
public:
	void Initialize();
	CTechAlarmShareData();
	CTechAlarmShareData(const CTechAlarmShareData &share_data);
	virtual ~CTechAlarmShareData();
	void InitArray();

	BOOL	bSourceAll;
	BOOL	bSourceEmas;
	BOOL	bSourceEA;
	BOOL	bSourceItpt;
	BOOL	bSourceGlide;
	BOOL	bSourceJeye;
	BOOL	bSourcePublic;
	BOOL	bSourceTP;

    
	BOOL	bSourceST;
	BOOL	bSourceERS;/* ver ERS */


	BOOL	bZone1;
	BOOL	bZone2;
	BOOL	bZone3;
	BOOL	bZone4;
	BOOL	bZone5;
	BOOL	bZone6;
	BOOL	bZoneAll;
	BOOL	bZoneTunnel;
	BOOL    bZoneCtlRoom;
	BOOL    bZoneFCT;
	BOOL	bZoneWVT;
	BOOL	bZoneSGT;
	long	nDuration;

	BOOL	bEAC50;
	BOOL	bEAC51;
	BOOL	bEAC52;
	BOOL	bEAC53;
	BOOL	bEAC54;
	BOOL	bEAC55;
	BOOL	bEAC56;
	BOOL	bEAC57;
	BOOL	bEAC58;
	BOOL	bEAC59;
	BOOL	bEACAll;
	
	long    start_time;
	long    end_time;
	CArray <CGlobeVar::ST_AllEquipmentType, CGlobeVar::ST_AllEquipmentType> aAllEquipType;

	const CTechAlarmShareData & operator =(const CTechAlarmShareData & share_data)
	{
		bSourceAll    = share_data.bSourceAll;
		bSourceEmas   = share_data.bSourceEmas;
		bSourceEA     = share_data.bSourceEA;
		bSourceItpt     = share_data.bSourceItpt;
		bSourceGlide  = share_data.bSourceGlide;
		bSourceJeye   = share_data.bSourceJeye;
		bSourcePublic = share_data.bSourcePublic;
		bSourceTP     = share_data.bSourceTP;

		bSourceST= share_data.bSourceST;
		bSourceERS= share_data.bSourceERS; /* ver ERS */

		bZone1 = share_data.bZone1;
		bZone2 = share_data.bZone2;
		bZone3 = share_data.bZone3;
		bZone4 = share_data.bZone4;
		bZone5 = share_data.bZone5;
		bZone6 = share_data.bZone6;
		bZoneAll     = share_data.bZoneAll;
		bZoneTunnel  = share_data.bZoneTunnel;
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
		bEACAll = share_data.bEACAll;

		nDuration  = share_data.nDuration;
		start_time = share_data.start_time;
		end_time   = share_data.end_time;
		aAllEquipType.Copy(share_data.aAllEquipType);
		return *this;
	}
private:
	void InitCheckBox();
	void CheckZoneFilter(int zoneID);

};

#endif // !defined(AFX_TECHALARMSHAREDATA_H__417F3681_0588_481A_BDF6_8BD64E4D819D__INCLUDED_)
