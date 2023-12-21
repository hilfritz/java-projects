#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif

#define NUM_ELS 206


void TestMtUpdateELS( void * arg )
{

    int	    vl_ret, vl_i;
	T_ELS* pl_ELS=NULL;
	T_ELS_Accident* pl_detail=NULL;
	//T_ELS_Roadwork* pl_detail=NULL;
	//T_ELS_UnattendedVehicle* pl_detail=NULL;
	//T_ELS_VehicleBreakdown* pl_detail=NULL;
	//T_ELS_Weather* pl_detail=NULL;
	//T_ELS_Obstacle*	pl_detail=NULL;
	//T_ELS_Roadblock* pl_detail=NULL;
	//T_ELS_SlowTraffic*	pl_detail=NULL;
	//T_ELS_Misc* pl_detail=NULL;
	//T_ELS_Diversion*	pl_detail=NULL;

	T_ELS_Partners* pl_partner=NULL;
	T_ELS_VehInfo* pl_vehicle=NULL;

    int	    vl_tid = (int) arg;

    printf( "%4d: TestUpdateELS: in\n", vl_tid );

    for ( vl_i = 0; vl_i < 3; vl_i++ )
    {
		pl_ELS=(T_ELS*)malloc(sizeof(T_ELS));

		pl_ELS->ELSID= NUM_ELS + vl_i;
		pl_ELS->Detector=0;
		strcpy(pl_ELS->OtherDetector,"");
		pl_ELS->Direction=1;
		strcpy(pl_ELS->StartDT,"10/03/2004 12:00");
		strcpy(pl_ELS->EndDT,"");
		pl_ELS->UpstreamRP=1.1;
		pl_ELS->DownstreamRP=1.2;
		pl_ELS->KBUpstreamRP=888.888;
		pl_ELS->KBDownstreamRP=999.999;
		sprintf(pl_ELS->Comments,"Test Update ELS %d",NUM_ELS + vl_i);
		pl_ELS->SHD1=0;
		pl_ELS->L1D1=1;
		pl_ELS->L2D1=1;
		pl_ELS->L3D1=1;
		pl_ELS->L4D1=1;
		pl_ELS->L5D1=1;
        pl_ELS->L6D1 = 1;
        pl_ELS->L7D1 = 1;
        pl_ELS->SHD2 = 0;
		pl_ELS->L1D2=1;
		pl_ELS->L2D2=1;
		pl_ELS->L3D2=1;
		pl_ELS->L4D2=1;
        pl_ELS->L5D2 = 1;
        pl_ELS->L6D2 = 1;
        pl_ELS->L7D2 = 1;
		pl_ELS->EventQualif=1;
		pl_ELS->ExCode=0;
		pl_ELS->CauseELS=0;
		pl_ELS->LocType=0;
		strcpy(pl_ELS->LocEquip,"");
		strcpy(pl_ELS->LocCode,"");
		pl_ELS->Simulated=0;
		strcpy(pl_ELS->ImageCaptured,"");
		strcpy(pl_ELS->PTZ,"");
		pl_ELS->Zone_ID = 99;
		pl_ELS->IR_ID = 99999999;
		pl_ELS->St_Pt_X = 6666.666;
		pl_ELS->End_Pt_X = 7777.777;
		pl_ELS->St_Pt_Y = 8888.888;
		pl_ELS->End_Pt_Y = 9999.999;

		pl_ELS->Next=NULL;

		/* BEGIN partner */
		pl_partner=(T_ELS_Partners*)malloc(sizeof(T_ELS_Partners));
		pl_ELS->Partners=pl_partner;
		pl_partner->ELSID= NUM_ELS + vl_i;
		pl_partner->Type=0;
		strcpy(pl_partner->Vehicle,"Update");
		strcpy(pl_partner->Name,"Name");
		strcpy(pl_partner->NotifyDT,"10/03/2004 12:00");
		strcpy(pl_partner->ArriveDT,"10/03/2004 12:00");
		strcpy(pl_partner->DepartDT,"10/03/2004 12:00");
		pl_partner->Next=NULL;
		/* END partner */

		/* BEGIN Vehicle Info */
		pl_vehicle=(T_ELS_VehInfo*)malloc(sizeof(T_ELS_VehInfo));
		pl_ELS->Vehicles=pl_vehicle;
		pl_vehicle->ELSID= NUM_ELS + vl_i;
		strcpy(pl_vehicle->VehNotify,"10/03/2004 12:00");
		strcpy(pl_vehicle->VehArrive,"10/03/2004 12:00");
		strcpy(pl_vehicle->VehDepart,"10/03/2004 12:00");
		strcpy(pl_vehicle->VehOffname," Update Officer Name");
		strcpy(pl_vehicle->VehIdTowed,"Towed Id");
		strcpy(pl_vehicle->VehIdTowing,"Towing Id");
		pl_vehicle->VehCatTowed=0;
		pl_vehicle->VehCatTowing=0;
		strcpy(pl_vehicle->VehTowingCom,"Towing Comment");
		strcpy(pl_vehicle->VehEmasTCReport,"TC Report");
		strcpy(pl_vehicle->VehCPBLLOT,"CPBLOT");
		pl_vehicle->VehTowingType=0;
		pl_vehicle->Next=NULL;
		/* END Vehicle Info */

		/* BEGIN Accident detail */
		pl_ELS->EventType=0;
		pl_detail=(T_ELS_Accident*)malloc(sizeof(T_ELS_Accident));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		pl_detail->RoadState=0;
		pl_detail->AccType=0;
		strcpy(pl_detail->AccTypeOther,"");
		pl_detail->NumKilled=0;
		pl_detail->NumSeriousInjury=0;
		pl_detail->NumSlightInjury=0;
		strcpy(pl_detail->DamageGov,"Update");
		pl_detail->AccDangerType=0;
		strcpy(pl_detail->AccDangerOther,"");
		strcpy(pl_detail->DTRemShd,"");
		/* END Accident detail */

		/* BEGIN Roadworks detail 
		pl_ELS->EventType=1;
		pl_detail=(T_ELS_Roadwork*)malloc(sizeof(T_ELS_Roadwork));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		strcpy(pl_detail->Permit,"Permit Update");
		strcpy(pl_detail->Contractor,"Contractor");
		strcpy(pl_detail->Supervisor,"Supervisor");
		strcpy(pl_detail->Handphone,"Handphone");
		pl_detail->RoadworkType=0;
		strcpy(pl_detail->MaintComment,"MaintComment");
		strcpy(pl_detail->RepairComment,"RepairComment");
		strcpy(pl_detail->TypeOther,"TypeOther");
		 END Roadworks detail */

		/* BEGIN Unattended vehicle detail
		pl_ELS->EventType=14;
		pl_detail=(T_ELS_UnattendedVehicle*)malloc(sizeof(T_ELS_UnattendedVehicle));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		strcpy(pl_detail->Valuables,"Valuables Update");
		pl_detail->Clearance=0;
		strcpy(pl_detail->TPID,"TPID");
		pl_detail->DangerType=0;
		strcpy(pl_detail->DangerTypeOther,"DangerTypeOther");
		strcpy(pl_detail->Others,"Others");
		strcpy(pl_detail->DamGov,"DamGov");
		strcpy(pl_detail->DTRemShd,"10/03/2004 12:00");
		 END Unattended vehicle detail */

		/* BEGIN vehicle breakdown detail 
		pl_ELS->EventType=3;
		pl_detail=(T_ELS_VehicleBreakdown*)malloc(sizeof(T_ELS_VehicleBreakdown));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		pl_detail->BreakType=0;
		strcpy(pl_detail->BreakTypeOther,"BreakTypeOther Update");
		pl_detail->DangerType=0;
		strcpy(pl_detail->DangerTypeOther,"DangerTypeOther");
		strcpy(pl_detail->DamageVeh,"DamageVeh");
		strcpy(pl_detail->DTRemShd,"10/03/2004 12:00");
		 END vehicle breakdown detail */

		/* BEGIN weather detail 
		pl_ELS->EventType=4;
		pl_detail=(T_ELS_Weather*)malloc(sizeof(T_ELS_Weather));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		pl_detail->Condition=1;
		pl_detail->Event=1;
		pl_detail->Opinion=1;
		pl_detail->Visibility=1;
		 END weather detail */

		/* BEGIN obstacle detail 
		pl_ELS->EventType=5;
		pl_detail=(T_ELS_Obstacle*)malloc(sizeof(T_ELS_Obstacle));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		pl_detail->ObjectType=0;
		strcpy(pl_detail->RemovalDT,"10/03/2004 12:00");
		strcpy(pl_detail->Other,"Other Update");
		 END obstacle detail */

		/* BEGIN road block detail 
		pl_ELS->EventType=7;
		pl_detail=(T_ELS_Roadblock*)malloc(sizeof(T_ELS_Roadblock));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		 END road block detail */

		/* BEGIN slow traffic detail 
		pl_ELS->EventType=8;
		pl_detail=(T_ELS_SlowTraffic*)malloc(sizeof(T_ELS_SlowTraffic));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		pl_detail->TrafficState=1;
		pl_detail->CongestionLength=2000;
		 END slow traffic detail */

		/* BEGIN misc detail 
		pl_ELS->EventType=9;
		pl_detail=(T_ELS_Misc*)malloc(sizeof(T_ELS_Misc));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		 END misc detail */

		/* BEGIN diversion detail 
		pl_ELS->EventType=11;
		pl_detail=(T_ELS_Diversion*)malloc(sizeof(T_ELS_Diversion));
		pl_ELS->Detail=pl_detail;
		pl_detail->ELSID= NUM_ELS + vl_i;
		 END diversion detail */

		printf( "%4d: Updating ELS...\n", vl_tid );

		vl_ret = UpdateELS(pl_ELS);

		printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

		/* free memory */
		free(pl_ELS);
		free(pl_detail);
		free(pl_vehicle);
		free(pl_partner);
    }

    printf( "%4d: TestUpdateELS: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}


