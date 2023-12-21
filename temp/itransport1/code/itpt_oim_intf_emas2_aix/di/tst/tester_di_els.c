/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : TESTER_DI_ELS
* FICHIER : TESTER_DI_ELS.C
**********************************************************************
* DESCRIPTION :
*
* This file contains a tester program with functions that test the
* various DI interfaces.
*
* DI interfaces tested are:
*	- InsertNewELS
*	- DeleteELS
*	- GetPastAndCurrentELS
*	- GetELS
*	- UpdateELS
*
**********************************************************************
* HISTORIQUE                                   
* VERSION DATE     AUTEUR MODIF   DESCRIPTION
* 1.0     09-01-03 TOH            Creation
* 1.1     29-10-04 GLB            ADC14 related work
*********************************************************************/

/* LOCAL HEADERS ****************************************************/
#include "xedi.h"
#include "tester_di.h"

/* SYSTEM HEADERS ***************************************************/
#include <stdio.h>

/* FUNCTION DECLARATIONS: TESTERS ***********************************/
void TestInsertELS();
void TestDeleteELS();
void TestGetPastELS();
void TestGetELS();
void TestUpdateELS();

void PrintELS(T_ELS * p);
void PrintPartner(T_ELS_Partners * p);
void PrintVehInfo(T_ELS_VehInfo * p);
void PrintDetail(int va_type, void * p);
void PrintAccident(T_ELS_Accident * p);
void PrintRoadwork(T_ELS_Roadwork * p);
void PrintVehicleBreakdown(T_ELS_VehicleBreakdown * p);
void PrintUnattendedVehicle(T_ELS_UnattendedVehicle * p);
void PrintWeather(T_ELS_Weather * p);
void PrintObstacle(T_ELS_Obstacle * p);
void PrintSlowTraffic(T_ELS_SlowTraffic * p);
void PrintRoadblock(T_ELS_Roadblock * p);
void PrintMisc(T_ELS_Misc * p);
void PrintDiversion(T_ELS_Diversion * p);

void ReadELS(T_ELS ** pa_els);
void ReadPartner(T_ELS_Partners ** pa_partner);
void ReadVehInfo(T_ELS_VehInfo ** pa_vehinfo);
void ReadDetail(int va_type, void ** pa_detail);
void ReadAccident(T_ELS_Accident ** pa_detail);
void ReadRoadwork(T_ELS_Roadwork ** pa_detail);
void ReadVehicleBreakdown(T_ELS_VehicleBreakdown ** pa_detail);
void ReadUnattendedVehicle(T_ELS_UnattendedVehicle ** pa_detail);
void ReadWeather(T_ELS_Weather ** pa_detail);
void ReadObstacle(T_ELS_Obstacle ** pa_detail);
void ReadSlowTraffic(T_ELS_SlowTraffic ** pa_detail);
void ReadRoadblock(T_ELS_Roadblock ** pa_detail);
void ReadMisc(T_ELS_Misc ** pa_detail);
void ReadDiversion(T_ELS_Diversion ** pa_detail);

/* PROGRAM MAIN LOOP ************************************************/
void main ( int argc, char ** argv )
{
    int			vl_exit=0, vl_choix=0;
    unsigned int	vl_level=0;

    if (argc > 1)
    {
	vl_level = atoi(argv[1]);
	SetTrace(vl_level);
    }

    while (!vl_exit)
    {
	printf("\n");
	printf("---------------------[ tester_di_els ]--------------------\n");
	printf(" Possible choices:\n\n");

	printf(" 1.    test InsertNewELS\n");
	printf(" 2.    test DeleteELS\n");
	printf(" 3.    test GetPastAndCurrentELS\n");
	printf(" 4.    test GetELS\n");
	printf(" 5.    test UpdateELS\n");
	printf(" 0.    Exit\n");
	printf("\n Your choice is : ");

	scanf("%d", &vl_choix);
        getchar();
        printf(" %d \n", vl_choix);

	printf("----------------------------------------------------------\n");
	switch (vl_choix)
	{
	case 0: 
		vl_exit = 1;
		break;
	case 1:
		TestInsertELS();
		break;
	case 2:
		TestDeleteELS();
		break;
	case 3:
		TestGetPastELS();
		break;
	case 4:
		TestGetELS();
		break;
	case 5:
		TestUpdateELS();
		break;
	default: 
		printf("Invalid choice...\n");
		break;
	}
	printf("----------------------------------------------------------\n");
    }
    printf("tester_di_els: ended\n");
}

/* FUNCTION IMPLEMENTATIONS *****************************************/
void TestInsertELS()
{
    int				vl_ret;
    T_ELS			*pl_els=NULL;

    ReadELS(&pl_els);
   
    printf("Inserting new ELS...\n");

    vl_ret = InsertNewELS(pl_els);

    FreeELS(pl_els);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestDeleteELS()
{
    int				vl_ret;
    int				ELSID;

    XGETINT(ELSID);

    printf("Deleting ELS (%d)...\n", ELSID);

    vl_ret = DeleteELS(ELSID);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestGetPastELS()
{
    int				vl_ret;
    char			StartDateTime[L_Date_LEN];
    char			EndDateTime[L_Date_LEN];
    T_ELS			*pl_els=NULL;

    XGETDT(StartDateTime);
    XGETDT(EndDateTime);

    printf("Retrieving els between (%s,%s)...\n", 
		    StartDateTime, 
		    EndDateTime);

    vl_ret = GetPastAndCurrentELS(StartDateTime, EndDateTime, &pl_els);

    printf("\nRESULTS:\n");

    PrintELS(pl_els);

    FreeELS(pl_els);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestGetELS()
{
    int				vl_ret, ELSID;
    T_ELS			*pl_els=NULL;

    XGETINT(ELSID);

    printf("Retrieving els (id=%d)...\n", ELSID);

    vl_ret = GetELS(ELSID, &pl_els);

    printf("\nRESULTS:\n");

    PrintELS(pl_els);
    FreeELS(pl_els);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestUpdateELS()
{
    int				vl_ret;
    T_ELS			*pl_els=NULL;

    ReadELS(&pl_els);
   
    printf("Updating ELS (%d)...\n", pl_els->ELSID);

    vl_ret = UpdateELS(pl_els);

    FreeELS(pl_els);

    printf("RETURN CODE: %d\n", vl_ret);
}

void PrintELS(T_ELS * p)
{
    while (p)
    {
	XPRNINT(p->ELSID);
	XPRNINT(p->Detector);
	XPRNSTR(p->OtherDetector);
	XPRNINT(p->Direction);
	XPRNSTR(p->StartDT);
	XPRNSTR(p->EndDT);
	XPRNFLT(p->UpstreamRP);
	XPRNFLT(p->DownstreamRP);
	XPRNFLT(p->KBUpstreamRP);
	XPRNFLT(p->KBDownstreamRP);
	XPRNSTR(p->Comments);
	XPRNINT(p->SHD1);
	XPRNINT(p->L1D1);
	XPRNINT(p->L2D1);
	XPRNINT(p->L3D1);
	XPRNINT(p->L4D1);
	XPRNINT(p->L5D1);
        XPRNINT(p->L6D1);
        XPRNINT(p->L7D1);
        XPRNINT(p->SHD2);
	XPRNINT(p->L1D2);
	XPRNINT(p->L2D2);
	XPRNINT(p->L3D2);
	XPRNINT(p->L4D2);
	XPRNINT(p->L5D2);
        XPRNINT(p->L6D2);
        XPRNINT(p->L7D2);
        XPRNINT(p->EventType);
	XPRNINT(p->EventQualif);
	XPRNINT(p->ExCode);
	XPRNINT(p->CauseELS);
	XPRNINT(p->LocType);
	XPRNSTR(p->LocEquip);
	XPRNSTR(p->LocCode);
	XPRNINT(p->Simulated);
	XPRNSTR(p->ImageCaptured);
	XPRNSTR(p->PTZ);
	XPRNINT(p->Zone_ID);
	XPRNINT(p->IR_ID);
	XPRNFLT(p->St_Pt_X);
	XPRNFLT(p->End_Pt_X);
	XPRNFLT(p->St_Pt_Y);
	XPRNFLT(p->End_Pt_Y);

	printf("\n");

	PrintPartner(p->Partners);
	PrintDetail(p->EventType, p->Detail);
	PrintVehInfo(p->Vehicles);

	p = p->Next;
    }
}

void PrintPartner(T_ELS_Partners * p)
{
    while (p)
    {
	printf("\t"); XPRNINT(p->ELSID);
	printf("\t"); XPRNINT(p->Type);
	printf("\t"); XPRNSTR(p->Vehicle);
	printf("\t"); XPRNSTR(p->Name);
	printf("\t"); XPRNSTR(p->NotifyDT);
	printf("\t"); XPRNSTR(p->ArriveDT);
	printf("\t"); XPRNSTR(p->DepartDT);

	printf("\n");

	p = p->Next;
    }
}

void PrintVehInfo(T_ELS_VehInfo * p)
{
    while (p)
    {
	printf("\t"); XPRNINT(p->ELSID);
	printf("\t"); XPRNSTR(p->VehNotify);
	printf("\t"); XPRNSTR(p->VehArrive);
	printf("\t"); XPRNSTR(p->VehDepart);
	printf("\t"); XPRNSTR(p->VehOffname);
	printf("\t"); XPRNSTR(p->VehIdTowed);
	printf("\t"); XPRNSTR(p->VehIdTowing);
	printf("\t"); XPRNINT(p->VehCatTowed);
	printf("\t"); XPRNINT(p->VehCatTowing);
	printf("\t"); XPRNSTR(p->VehTowingCom);
	printf("\t"); XPRNSTR(p->VehEmasTCReport);
	printf("\t"); XPRNSTR(p->VehCPBLLOT);
	printf("\t"); XPRNINT(p->VehTowingType);

	printf("\n");

	p = p->Next;
    }
}

void PrintDetail(int va_type, void * p)
{
    if (p)
    {
	switch (va_type)
	{
	    case XDCDI_ACCIDENT:	/* Accident */
		PrintAccident((T_ELS_Accident*) p);
		break;
	    case XDCDI_CHANTIER:	/* Roadwork */
		PrintRoadwork((T_ELS_Roadwork*) p);
		break;
	    case XDCDI_PANNE:		/* Vehicle breakdown */
		PrintVehicleBreakdown((T_ELS_VehicleBreakdown*) p);
		break;
	    case XDCDI_UNATTENDED:	/* Unattended Vehicle */
		PrintUnattendedVehicle((T_ELS_UnattendedVehicle*) p);
		break;
	    case XDCDI_METEO:		/* Weather */
		PrintWeather((T_ELS_Weather*) p);
		break;
	    case XDCDI_OBJET:		/* Obstacle */
		PrintObstacle((T_ELS_Obstacle*) p);
		break;
	    case XDCDI_BOUCHON:		/* Slow Traffic */
		PrintSlowTraffic((T_ELS_SlowTraffic*) p);
		break;
	    case XDCDI_COUPURE:		/* Roadblock */
		PrintRoadblock((T_ELS_Roadblock*) p);
		break;
	    case XDCDI_DIVERS:		/* Miscellaneous */
		PrintMisc((T_ELS_Misc*) p);
		break;
	    case XDCDI_DIVERSION:	/* Diversion */
		PrintDiversion((T_ELS_Diversion*) p);
		break;
	    case XDCDI_ANIMAL:		/* Stray Animal */
	    case XDCDI_CONVOY:		/* Convoy*/
	    case XDCDI_MANIF:		/* Demonstration */
	    case XDCDI_DEVIATION:	/* Deviation */
	    case XDCDI_GENERIQUE:	/* Undefined */
	    	break;
	}
        printf("\n");
    }
}

void PrintAccident(T_ELS_Accident * p)
{
    if (p)
    {
	printf("\t"); XPRNINT(p->ELSID);
	printf("\t"); XPRNINT(p->RoadState);
	printf("\t"); XPRNINT(p->AccType);
	printf("\t"); XPRNSTR(p->AccTypeOther);
	printf("\t"); XPRNINT(p->NumKilled);
	printf("\t"); XPRNINT(p->NumSeriousInjury);
	printf("\t"); XPRNINT(p->NumSlightInjury);
	printf("\t"); XPRNSTR(p->DamageGov);
	printf("\t"); XPRNINT(p->AccDangerType);
	printf("\t"); XPRNSTR(p->AccDangerOther);
	printf("\t"); XPRNSTR(p->DTRemShd);
    }
}

void PrintRoadwork(T_ELS_Roadwork * p)
{
    if (p)
    {
	printf("\t"); XPRNINT(p->ELSID);
	printf("\t"); XPRNSTR(p->Permit);
	printf("\t"); XPRNSTR(p->Contractor);
	printf("\t"); XPRNSTR(p->Supervisor);
	printf("\t"); XPRNSTR(p->Handphone);
	printf("\t"); XPRNINT(p->RoadworkType);
	printf("\t"); XPRNSTR(p->MaintComment);
	printf("\t"); XPRNSTR(p->RepairComment);
	printf("\t"); XPRNSTR(p->TypeOther);
    }
}

void PrintVehicleBreakdown(T_ELS_VehicleBreakdown * p)
{
    if (p)
    {
	printf("\t"); XPRNINT(p->ELSID);
	printf("\t"); XPRNINT(p->BreakType);
	printf("\t"); XPRNSTR(p->BreakTypeOther);
	printf("\t"); XPRNINT(p->DangerType);
	printf("\t"); XPRNSTR(p->DangerTypeOther);
	printf("\t"); XPRNSTR(p->DamageVeh);
	printf("\t"); XPRNSTR(p->DTRemShd);
    }
}

void PrintUnattendedVehicle(T_ELS_UnattendedVehicle * p)
{
    if (p)
    {
	printf("\t"); XPRNINT(p->ELSID);
	printf("\t"); XPRNSTR(p->Valuables);
	printf("\t"); XPRNINT(p->Clearance);
	printf("\t"); XPRNSTR(p->TPID);
	printf("\t"); XPRNINT(p->DangerType);
	printf("\t"); XPRNSTR(p->DangerTypeOther);
	printf("\t"); XPRNSTR(p->Others);
	printf("\t"); XPRNSTR(p->DamGov);
	printf("\t"); XPRNSTR(p->DTRemShd);
    }
}

void PrintWeather(T_ELS_Weather * p)
{
    if (p)
    {
	printf("\t"); XPRNINT(p->Condition);
	printf("\t"); XPRNINT(p->Event);	
	printf("\t"); XPRNINT(p->Opinion);
	printf("\t"); XPRNINT(p->Visibility);
    }
}

void PrintObstacle(T_ELS_Obstacle * p)
{
    if (p)
    {
	printf("\t"); XPRNINT(p->ObjectType);
	printf("\t"); XPRNSTR(p->RemovalDT);
	printf("\t"); XPRNSTR(p->Other);
    }
}

void PrintSlowTraffic(T_ELS_SlowTraffic * p)
{
    if (p)
    {
	printf("\t"); XPRNINT(p->TrafficState);
	printf("\t"); XPRNINT(p->CongestionLength);
    }
}

void PrintRoadblock(T_ELS_Roadblock * p)
{
    if (p)
    {
    }
}

void PrintMisc(T_ELS_Misc * p)
{
    if (p)
    {
    }
}

void PrintDiversion(T_ELS_Diversion * p)
{
    if (p)
    {
    }
}

void ReadELS(T_ELS ** pa_els)
{
    T_ELS		*pl_p=NULL;

    pl_p = (T_ELS*) malloc( sizeof(T_ELS) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);
	XGETINT(pl_p->Detector);
	XGETSTR(pl_p->OtherDetector, 32);
	XGETINT(pl_p->Direction);
        XGETSTR(pl_p->StartDT, 17);
        XGETSTR(pl_p->EndDT, 17);
        XGETFLT(pl_p->UpstreamRP);
        XGETFLT(pl_p->DownstreamRP);
        XGETFLT(pl_p->KBUpstreamRP);
        XGETFLT(pl_p->KBDownstreamRP);
	XGETSTR(pl_p->Comments, 2000);
	XGETINT(pl_p->SHD1);
	XGETINT(pl_p->L1D1);
	XGETINT(pl_p->L2D1);
	XGETINT(pl_p->L3D1);
	XGETINT(pl_p->L4D1);
        XGETINT(pl_p->L5D1);
        XGETINT(pl_p->L6D1);
        XGETINT(pl_p->L7D1);
	XGETINT(pl_p->SHD2);
	XGETINT(pl_p->L1D2);
	XGETINT(pl_p->L2D2);
	XGETINT(pl_p->L3D2);
	XGETINT(pl_p->L4D2);
	XGETINT(pl_p->L5D2);
        XGETINT(pl_p->L6D2);
        XGETINT(pl_p->L7D2);
        XGETINT(pl_p->EventType);
	XGETINT(pl_p->EventQualif);
	XGETINT(pl_p->ExCode);
	XGETINT(pl_p->CauseELS);
	XGETINT(pl_p->LocType);
	XGETSTR(pl_p->LocEquip, 15);
	XGETSTR(pl_p->LocCode, 15);
	XGETINT(pl_p->Simulated);
	XGETSTR(pl_p->ImageCaptured, 20);
	XGETSTR(pl_p->PTZ, 15);
	XGETINT(pl_p->Zone_ID);
	XGETINT(pl_p->IR_ID);
        XGETFLT(pl_p->St_Pt_X);
        XGETFLT(pl_p->End_Pt_X);
        XGETFLT(pl_p->St_Pt_Y);
        XGETFLT(pl_p->End_Pt_Y);

	pl_p->Partners = NULL;
	pl_p->Detail = NULL;
	pl_p->Vehicles = NULL;

	ReadPartner(&(pl_p->Partners));
	ReadDetail(pl_p->EventType, &(pl_p->Detail));
	ReadVehInfo(&(pl_p->Vehicles));

        *pa_els = pl_p;
    }
/*    PrintELS(*pa_els); */
}

void ReadPartner(T_ELS_Partners ** pa_partner)
{
    int			vl_choix;
    T_ELS_Partners	*pl_p=NULL;

    while (1) 
    {

	printf(" Do you want to add a partners record (Y/N) ? ");
	vl_choix = getchar();
	getchar();

        printf(" %c \n", vl_choix);

        if ((vl_choix != 'Y') && (vl_choix != 'y')) break;

	pl_p = (T_ELS_Partners*) malloc( sizeof(T_ELS_Partners) );

	if (pl_p == NULL)
	{
	    printf("cannot allocate memory.\n");
	    return;
	}
	else
	{
	    XGETINT(pl_p->ELSID);
	    XGETINT(pl_p->Type);
	    XGETSTR(pl_p->Vehicle, 10);
	    XGETSTR(pl_p->Name, 50);
	    XGETSTR(pl_p->NotifyDT, 17);
	    XGETSTR(pl_p->ArriveDT, 17);
	    XGETSTR(pl_p->DepartDT, 17);

	    pl_p->Next = *pa_partner;

	    *pa_partner = pl_p;
	}
    }
}

void ReadVehInfo(T_ELS_VehInfo ** pa_vehicle)
{
    int			vl_choix;
    T_ELS_VehInfo	*pl_p=NULL;

    while (1) 
    {
        printf(" Do you want to add a vehicle record (Y/N) ? ");
        vl_choix = getchar();
        getchar();

        printf(" %c \n", vl_choix);

        if ((vl_choix != 'Y') && (vl_choix != 'y')) break;

        pl_p = (T_ELS_VehInfo*) malloc( sizeof(T_ELS_VehInfo) );

        if (pl_p == NULL)
        {
	    printf("cannot allocate memory.\n");
	    return;
        }
        else
        {
	    XGETINT(pl_p->ELSID);
	    XGETSTR(pl_p->VehNotify, 17);
	    XGETSTR(pl_p->VehArrive, 17);
	    XGETSTR(pl_p->VehDepart, 17);
	    XGETSTR(pl_p->VehOffname, 50);
	    XGETSTR(pl_p->VehIdTowed, 10);
	    XGETSTR(pl_p->VehIdTowing, 10);
	    XGETINT(pl_p->VehCatTowed);
	    XGETINT(pl_p->VehCatTowing);
	    XGETSTR(pl_p->VehTowingCom, 30);
	    XGETSTR(pl_p->VehEmasTCReport, 10);
	    XGETSTR(pl_p->VehCPBLLOT, 100);
	    XGETINT(pl_p->VehTowingType);

	    pl_p->Next = *pa_vehicle;

            *pa_vehicle = pl_p;
	}

    }
}

void ReadDetail(int va_type, void ** pa_detail)
{
    int			vl_choix;

    printf(" Do you want to add a detail record (Y/N) ? ");
    vl_choix = getchar();
    getchar();

    printf(" %c \n", vl_choix);

    if ((vl_choix == 'Y') || (vl_choix == 'N'))
    {
	switch (va_type)
	{
	    case XDCDI_ACCIDENT:	/* Accident */
		ReadAccident((T_ELS_Accident**) pa_detail);
		break;
	    case XDCDI_CHANTIER:	/* Roadwork */
		ReadRoadwork((T_ELS_Roadwork**) pa_detail);
		break;
	    case XDCDI_PANNE:		/* Vehicle breakdown */
		ReadVehicleBreakdown((T_ELS_VehicleBreakdown**) pa_detail);
		break;
	    case XDCDI_UNATTENDED:	/* Unattended Vehicle */
		ReadUnattendedVehicle((T_ELS_UnattendedVehicle**) pa_detail);
		break;
	    case XDCDI_METEO:		/* Weather */
		ReadWeather((T_ELS_Weather**) pa_detail);
		break;
	    case XDCDI_OBJET:		/* Obstacle */
		ReadObstacle((T_ELS_Obstacle**) pa_detail);
		break;
	    case XDCDI_BOUCHON:		/* Slow Traffic */
		ReadSlowTraffic((T_ELS_SlowTraffic**) pa_detail);
		break;
	    case XDCDI_COUPURE:		/* Roadblock */
		ReadRoadblock((T_ELS_Roadblock**) pa_detail);
		break;
	    case XDCDI_DIVERS:		/* Miscellaneous */
		ReadMisc((T_ELS_Misc**) pa_detail);
		break;
	    case XDCDI_DIVERSION:	/* Diversion */
		ReadDiversion((T_ELS_Diversion**) pa_detail);
		break;
	    case XDCDI_ANIMAL:		/* Stray Animal */
	    case XDCDI_CONVOY:		/* Convoy*/
	    case XDCDI_MANIF:		/* Demonstration */
	    case XDCDI_DEVIATION:	/* Deviation */
	    case XDCDI_GENERIQUE:	/* Undefined */
	    	break;
	}
	
    }
}

void ReadAccident(T_ELS_Accident ** pa_detail)
{
    T_ELS_Accident	*pl_p=NULL;

    pl_p = (T_ELS_Accident*) malloc( sizeof(T_ELS_Accident) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);
	XGETINT(pl_p->RoadState);
	XGETINT(pl_p->AccType);
	XGETSTR(pl_p->AccTypeOther, 20);
	XGETINT(pl_p->NumKilled);
	XGETINT(pl_p->NumSeriousInjury);
	XGETINT(pl_p->NumSlightInjury);
	XGETSTR(pl_p->DamageGov, 50);
	XGETINT(pl_p->AccDangerType);
	XGETSTR(pl_p->AccDangerOther, 50);
	XGETSTR(pl_p->DTRemShd, 17);

	*pa_detail = pl_p;
    }
}

void ReadRoadwork(T_ELS_Roadwork ** pa_detail)
{
    T_ELS_Roadwork	*pl_p=NULL;

    pl_p = (T_ELS_Roadwork*) 
	    malloc( sizeof(T_ELS_Roadwork) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);
	XGETSTR(pl_p->Permit, 20);
	XGETSTR(pl_p->Contractor, 50);
	XGETSTR(pl_p->Supervisor, 50);
	XGETSTR(pl_p->Handphone, 10);
	XGETINT(pl_p->RoadworkType);
	XGETSTR(pl_p->MaintComment, 50);
	XGETSTR(pl_p->RepairComment, 50);
	XGETSTR(pl_p->TypeOther, 50);

	*pa_detail = pl_p;
    }
}

void ReadVehicleBreakdown(T_ELS_VehicleBreakdown ** pa_detail)
{
    T_ELS_VehicleBreakdown	*pl_p=NULL;

    pl_p = (T_ELS_VehicleBreakdown*) 
	    malloc( sizeof(T_ELS_VehicleBreakdown) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);
	XGETINT(pl_p->BreakType);
	XGETSTR(pl_p->BreakTypeOther, 50);
	XGETINT(pl_p->DangerType);
	XGETSTR(pl_p->DangerTypeOther, 50);
	XGETSTR(pl_p->DamageVeh, 50);
	XGETSTR(pl_p->DTRemShd, 17);

	*pa_detail = pl_p;
    }
}

void ReadUnattendedVehicle(T_ELS_UnattendedVehicle ** pa_detail)
{
    T_ELS_UnattendedVehicle	*pl_p=NULL;

    pl_p = (T_ELS_UnattendedVehicle*) 
	    	malloc( sizeof(T_ELS_UnattendedVehicle) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);
	XGETSTR(pl_p->Valuables, 50);
	XGETINT(pl_p->Clearance);
	XGETSTR(pl_p->TPID, 50);
	XGETINT(pl_p->DangerType);
	XGETSTR(pl_p->DangerTypeOther, 50);
	XGETSTR(pl_p->Others, 50);
	XGETSTR(pl_p->DamGov, 50);
	XGETSTR(pl_p->DTRemShd, 17);

	*pa_detail = pl_p;
    }
}

void ReadWeather(T_ELS_Weather ** pa_detail)
{
    T_ELS_Weather	*pl_p=NULL;

    pl_p = (T_ELS_Weather*) malloc( sizeof(T_ELS_Weather) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);
	XGETINT(pl_p->Condition);
	XGETINT(pl_p->Event);
	XGETINT(pl_p->Opinion);
	XGETINT(pl_p->Visibility);

	*pa_detail = pl_p;
    }
}

void ReadObstacle(T_ELS_Obstacle ** pa_detail)
{
    T_ELS_Obstacle	*pl_p=NULL;

    pl_p = (T_ELS_Obstacle*) malloc( sizeof(T_ELS_Obstacle) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);
	XGETINT(pl_p->ObjectType);
	XGETSTR(pl_p->RemovalDT, 17);
	XGETSTR(pl_p->Other, 50+1);

	*pa_detail = pl_p;
    }
}

void ReadSlowTraffic(T_ELS_SlowTraffic ** pa_detail)
{
    T_ELS_SlowTraffic	*pl_p=NULL;

    pl_p = (T_ELS_SlowTraffic*) malloc( sizeof(T_ELS_SlowTraffic) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);
	XGETINT(pl_p->TrafficState);
	XGETINT(pl_p->CongestionLength);

	*pa_detail = pl_p;
    }
}

void ReadRoadblock(T_ELS_Roadblock ** pa_detail)
{
    T_ELS_Roadblock	*pl_p=NULL;

    pl_p = (T_ELS_Roadblock*) malloc( sizeof(T_ELS_Roadblock) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);

	*pa_detail = pl_p;
    }
}

void ReadMisc(T_ELS_Misc ** pa_detail)
{
    T_ELS_Misc	*pl_p=NULL;

    pl_p = (T_ELS_Misc*) malloc( sizeof(T_ELS_Misc) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);

	*pa_detail = pl_p;
    }
}	

void ReadDiversion(T_ELS_Diversion ** pa_detail)
{
    T_ELS_Diversion	*pl_p=NULL;

    pl_p = (T_ELS_Diversion*) malloc( sizeof(T_ELS_Diversion) );

    if (pl_p == NULL)
    {
	printf("cannot allocate memory.\n");
	return;
    }
    else
    {
	XGETINT(pl_p->ELSID);

	*pa_detail = pl_p;
    }
}

