/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : XEDI 
* File : XEDIELS.H
**********************************************************************
* DESCRIPTION :
*
* This file contains definitions for some of the internal functions.
*
* Function declared here are:
*	- InsertELS
*	- InsertPartner
*	- InsertVehInfo
*	- InsertDetail
*	- InsertAccident
*	- InsertRoadwork
*	- InsertVehicleBreakdown
*	- InsertUnattendedVehicle
*	- InsertWeather
*	- InsertObstacle
*	- InsertSlowTraffic
*	- InsertRoadblock
*	- InsertMisc
*	- InsertDiversion
*	- DelELS
*	- DeleteDetail
*	- DeletePartner
*	- DeleteVehInfo
*	- GetPartner
*	- GetVehInfo
*	- GetDetail
*	- GetAccident
*	- GetRoadwork
*	- GetVehicleBreakdown
*	- GetUnattendedVehicle
*	- GetWeather
*	- GetObstacle
*	- GetSlowTraffic
*	- GetRoadblock
*	- GetMisc
*	- GetDiversion
*
* +++ ADDED: 09-05-03, TOH+++
*	- UpdateDiversion
*	- UpdateMisc
*	- UpdateRoadblock
*	- UpdateSlowTraffic
*	- UpdateObstacle
*	- UpdateWeather
*	- UpdateUnattendedVehicle
*	- UpdateVehicleBreakdown
*	- UpdateRoadwork
*	- UpdateAccident
*	- UpdateDetail
*	- UpdateVehInfo
*	- UpdatePartner
*	- XUpdateELS
*
**********************************************************************
* HISTORY                                   
* VERSION DATE     AUTHOR MODIF   DESCRIPTION
* 1.0     20-01-03 TOH            Creation
* 1.0.1	  07-03-03 TOH		  Modified ELS related functions
* 				  to match PT109 requirement.
* 1.0.2	  15-03-04 TOH		  Add oarcle contrext
*********************************************************************/

#ifndef xediels
#define xediels

/* LOCAL HEADERS ****************************************************/
#include "xdydi_ax.h"			/* Data struct definition */

/* FUNCTIONS: INTERNAL **********************************************/

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertELS
**********************************************************************
* DESCRIPTION :
*
* Insert a new ELS record into ELS table.
*
**********************************************************************
* INPUT PARAMETER : 
* 	pa_els		- pointer to new ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertELS(int va_dbid,XEDIT_ELS * pa_els);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertPartner
**********************************************************************
* DESCRIPTION :
*
* Insert a new partner record into ELS_PARTNERS_BUF table.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use for the partner record.
* 	pa_partner	- pointer to new partner data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertPartner(int va_dbid,long va_elsid, XEDIT_ELS_Partners * pa_partner);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertVehInfo
**********************************************************************
* DESCRIPTION :
*
* Insert a new vehicle record into VEH_INFO_BUF table.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use for the vehicle record.
* 	pa_vehicle	- pointer to new vehicle data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertVehInfo(int va_dbid,long va_elsid, XEDIT_ELS_VehInfo * pa_vehicle);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertDetail
**********************************************************************
* DESCRIPTION :
*
* Depending on the va_type, call one of the InsertXXX functions to 
* insert extended ELS data into the respective BUFs.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the new record.
* 	va_type		- ELS type.
* 	pa_detail	- pointer to the extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertDetail(int va_dbid,long va_elsid, int va_type, void * pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertAccident
**********************************************************************
* DESCRIPTION :
*
* Insert a new accident data into the ACC_BUF table which extends 
* the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertAccident(int va_dbid,long va_elsid, XEDIT_ELS_Accident * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertRoadwork
**********************************************************************
* DESCRIPTION :
*
* Insert a new roadwork data into the CHA_BUF table which extends 
* the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertRoadwork(int va_dbid,long va_elsid, XEDIT_ELS_Roadwork * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertVehicleBreakdown
**********************************************************************
* DESCRIPTION :
*
* Insert a new vehicle breakdown data into the DEM_BUF table 
* which extends the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertVehicleBreakdown(int va_dbid,long va_elsid, XEDIT_ELS_VehicleBreakdown * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertUnattendedVehicle
**********************************************************************
* DESCRIPTION :
*
* Insert a new unattended vehicle data into the UNA_BUF table 
* which extends the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertUnattendedVehicle(int va_dbid,long va_elsid, XEDIT_ELS_UnattendedVehicle * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertWeather
**********************************************************************
* DESCRIPTION :
*
* Insert a new weather data into the WEA_BUF table which extends 
* the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertWeather(int va_dbid,long va_elsid, XEDIT_ELS_Weather * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertObstacle
**********************************************************************
* DESCRIPTION :
*
* Insert a new obstacle data into the OBS_BUF table which extends 
* the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertObstacle(int va_dbid,long va_elsid, XEDIT_ELS_Obstacle * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertSlowTraffic
**********************************************************************
* DESCRIPTION :
*
* Insert a new slow traffic data into the HVTRAF_BUF table which 
* extends the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertSlowTraffic(int va_dbid,long va_elsid, XEDIT_ELS_SlowTraffic * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertRoadblock
**********************************************************************
* DESCRIPTION :
*
* Insert a new roadblock data into the RD_BLOCK_BUF table which extends 
* the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertRoadblock(int va_dbid,long va_elsid, XEDIT_ELS_Roadblock * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertMisc
**********************************************************************
* DESCRIPTION :
*
* Insert a new miscellanous data into the MISC_BUF table which extends 
* the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertMisc(int va_dbid,long va_elsid, XEDIT_ELS_Misc * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : InsertDiversion
**********************************************************************
* DESCRIPTION :
*
* Insert a new diversion data into the DIV_BUF table which extends 
* the <va_elsid> ELS record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to use in the record.
* 	pa_p		- pointer to extended ELS data.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int InsertDiversion(int va_dbid,long va_elsid, XEDIT_ELS_Diversion * pa_p);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : DelELS
**********************************************************************
* DESCRIPTION :
*
* Remove a ELS record from the database.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to delete.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int DelELS(int va_dbid,long va_elsid);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : DeleteDetail
**********************************************************************
* DESCRIPTION :
*
* Depending on the ELS type, remove the corresponding ELS 
* extended data from the *_BUF table in the database.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to delete. 
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int DeleteDetail(int va_dbid,long va_elsid);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : DeletePartner
**********************************************************************
* DESCRIPTION :
*
* Remove the corresponding partner record from the database.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to delete.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int DeletePartner(int va_dbid,long va_elsid);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : DeleteVehInfo
**********************************************************************
* DESCRIPTION :
*
* Remove the corresponding Vehicle Infomation record from the database.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to delete.
*
* OUTPUT PARAMETER :
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int DeleteVehInfo(int va_dbid,long va_elsid);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetPartner
**********************************************************************
* DESCRIPTION :
*
* Retrieve the partner record for a particular ELS.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of a ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_partner	- pointer to a partner data.
*
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetPartner(int va_dbid,long va_elsid, XEDIT_ELS_Partners ** pa_partner);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetVehInfo
**********************************************************************
* DESCRIPTION :
*
* Retrieve the vehicle information record.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_vehinfo	- pointer to a vehicle info data.
*
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetVehInfo(int va_dbid,long va_elsid, XEDIT_ELS_VehInfo ** pa_vehinfo);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetDetail
**********************************************************************
* DESCRIPTION :
*
* Retrieve the corresponding ELS extended data from the respective
* *_BUF tables.  Depending on the ELS type, it calls one of the 
* GetXXX functions.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
* 	va_type		- ELS type.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
*
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetDetail(int va_dbid,long va_elsid, int va_type, void ** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetAccident
**********************************************************************
* DESCRIPTION :
*
* Retrieve the accident data from the ACC_BUF table with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetAccident(int va_dbid,long va_elsid, XEDIT_ELS_Accident** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetRoadwork
**********************************************************************
* DESCRIPTION :
*
* Retrieve the roadwork data from the CHA_BUF table with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetRoadwork(int va_dbid,long va_elsid, XEDIT_ELS_Roadwork** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetVehicleBreakdown
**********************************************************************
* DESCRIPTION :
*
* Retrieve the vehicle breakdown data from the BRK_BUF table 
* with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetVehicleBreakdown(int va_dbid,long va_elsid, XEDIT_ELS_VehicleBreakdown** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetUnattendedVehicle
**********************************************************************
* DESCRIPTION :
*
* Retrieve the unattended vehicle data from the UNA_BUF table with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetUnattendedVehicle(int va_dbid,long va_elsid, XEDIT_ELS_UnattendedVehicle** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetWeather
**********************************************************************
* DESCRIPTION :
*
* Retrieve the weather data from the WEA_BUF table with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetWeather(int va_dbid,long va_elsid, XEDIT_ELS_Weather** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetObstacle
**********************************************************************
* DESCRIPTION :
*
* Retrieve the obstacle data from the OBS_BUF table with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetObstacle(int va_dbid,long va_elsid, XEDIT_ELS_Obstacle** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetSlowTraffic
**********************************************************************
* DESCRIPTION :
*
* Retrieve the heavy traffic data from the HVTRAF_BUF table 
* with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetSlowTraffic(int va_dbid,long va_elsid, XEDIT_ELS_SlowTraffic** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetRoadblock
**********************************************************************
* DESCRIPTION :
*
* Retrieve the roadblock data from the RD_BLOCK_BUF table with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetRoadblock(int va_dbid,long va_elsid, XEDIT_ELS_Roadblock** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetMisc
**********************************************************************
* DESCRIPTION :
*
* Retrieve the miscellanous data from the MISC_BUF table with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetMisc(int va_dbid,long va_elsid, XEDIT_ELS_Misc** pa_detail);

/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* SERVICE  : GetDiversion
**********************************************************************
* DESCRIPTION :
*
* Retrieve the diversion data from the DIV_BUF table with <va_elsid>.
*
* NB: Called by GetDetail.
*
**********************************************************************
* INPUT PARAMETER : 
* 	va_elsid	- ELS_NUM of the ELS to retrieve.
*
* OUTPUT PARAMETER :
* 	pa_detail	- pointer to the ELS extended data.
* 	
* RETURN VALUE :
* 	success - 1.
* 	failure - 0 or ORACLE error code.
*
* ERROR CONDITION :
* LIMIT CONDITION :
*********************************************************************/
int GetDiversion(int va_dbid,long va_elsid, XEDIT_ELS_Diversion** pa_detail);

int UpdateDiversion(int va_dbid,long va_elsid, XEDIT_ELS_Diversion * pa_p);
int UpdateMisc(int va_dbid,long va_elsid, XEDIT_ELS_Misc * pa_p);
int UpdateRoadblock(int va_dbid,long va_elsid, XEDIT_ELS_Roadblock * pa_p);
int UpdateSlowTraffic(int va_dbid,long va_elsid, XEDIT_ELS_SlowTraffic * pa_p);
int UpdateObstacle(int va_dbid,long va_elsid, XEDIT_ELS_Obstacle * pa_p);
int UpdateWeather(int va_dbid,long va_elsid, XEDIT_ELS_Weather * pa_p);
int UpdateUnattendedVehicle(int va_dbid,long va_elsid, XEDIT_ELS_UnattendedVehicle * pa_p);
int UpdateVehicleBreakdown(int va_dbid,long va_elsid, XEDIT_ELS_VehicleBreakdown * pa_p);
int UpdateRoadwork(int va_dbid,long va_elsid, XEDIT_ELS_Roadwork * pa_p);
int UpdateAccident(int va_dbid,long va_elsid, XEDIT_ELS_Accident * pa_p);
int UpdateDetail(int va_dbid,long va_elsid, int va_type, void * pa_detail);
int UpdateVehInfo(int va_dbid,long va_elsid, XEDIT_ELS_VehInfo * pa_vehicle);
int UpdatePartner(int va_dbid,long va_elsid, XEDIT_ELS_Partners * pa_partner);
int XUpdateELS(int va_dbid,XEDIT_ELS * pa_els);

#endif /* xediels */

