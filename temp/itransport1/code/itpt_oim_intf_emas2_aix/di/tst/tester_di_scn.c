/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : TESTER_DI_SCN
* FICHIER : TESTER_DI_SCN.C
**********************************************************************
* DESCRIPTION :
*
* This file contains a tester program with functions that test the
* various DI interfaces.
*
* DI interfaces tested are:
*	- InsertScenario
*	- UpdateScenario
*	- DeleteScenario
*	- GetScenario
*	- SetScheduledScn
*	- GetScheduledScenario
*	- DeleteScheduledScn
*
**********************************************************************
* HISTORIQUE                                   
* VERSION DATE     AUTEUR MODIF   DESCRIPTION
* 1.0     09-01-03 TOH            Creation
*********************************************************************/

/* LOCAL HEADERS ****************************************************/
#include "xedi.h"
#include "tester_di.h"

/* SYSTEM HEADERS ***************************************************/
#include <stdio.h>

/* FUNCTION DECLARATIONS: TESTERS ***********************************/
void TestInsertScenario();
void TestUpdateScenario();
void TestDeleteScenario();
void TestGetScenario();
void TestSetScheduledScn();
void TestGetScheduledScn();
void TestDeleteScheduledScn();

void PrintScenario(T_SCN * p);
void PrintCmds(T_CMD * p);
void PrintSchedule(T_SCN_PROG * p);

void ReadSchedule(T_SCN_PROG ** pa_prog);
void ReadCmds(int va_scnid, T_CMD ** pl_cmd);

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
	printf("---------------------[ tester_di_mea ]--------------------\n");
	printf(" Possible choices:\n\n");

	printf(" 1.    test InsertScenario\n");
	printf(" 2.    test UpdateScenario\n");
	printf(" 3.    test DeleteScenario\n");
	printf(" 4.    test GetScenario\n");
	printf(" 5.    test SetScheduledScn\n");
	printf(" 6.    test GetScheduledScenario\n");
	printf(" 7.    test DeleteScheduledScn\n");
	printf(" 0.    Exit\n");
	printf("\n Your choice is : ");

	scanf("%d", &vl_choix);
	getchar();
	printf("----------------------------------------------------------\n");
	switch (vl_choix)
	{
	case 0: 
		vl_exit = 1;
		break;
	case 1:
		TestInsertScenario();
		break;
	case 2:
		TestUpdateScenario();
		break;
	case 3:
		TestDeleteScenario();
		break;
	case 4:
		TestGetScenario();
		break;
	case 5:
		TestSetScheduledScn();
		break;
	case 6:
		TestGetScheduledScn();
		break;
	case 7:
		TestDeleteScheduledScn();
		break;
	default: 
		printf("Invalid choice...\n");
		break;
	}
	printf("----------------------------------------------------------\n");
    }
    printf("tester_di_scn: ended\n");
}

/* FUNCTION IMPLEMENTATIONS *****************************************/
void TestInsertScenario()
{
    int				vl_ret, Fire, Activation, Inhibition;
    char			Description[65];
    T_CMD			*pl_cmd=NULL;

    XGETINT(Fire);
    XGETINT(Activation);
    XGETINT(Inhibition);
    XGETSTR(Description, 64);
   
    ReadCmds(-1, &pl_cmd);

    printf("Inserting new scenario (fire=%d,activation=%d,inhibition=%d)...\n",
		    Fire, Activation, Inhibition);

    vl_ret = InsertScenario(Fire, Activation, 
		    Inhibition, Description, pl_cmd);

    FreeCmds(pl_cmd);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestUpdateScenario()
{
    int				vl_ret; 
    int				ScenarioID, Fire, Activation, Inhibition;
    char			Description[65];
    T_CMD			*pl_cmd=NULL;

    XGETINT(ScenarioID);
    XGETINT(Fire);
    XGETINT(Activation);
    XGETINT(Inhibition);
    XGETSTR(Description, 64);
   
    ReadCmds(ScenarioID, &pl_cmd);

    printf("Updating scenario (id=%d,fire=%d,activation=%d,inhibition=%d)...\n",
		    ScenarioID, Fire, Activation, Inhibition);

    vl_ret = UpdateScenario(ScenarioID, Fire, Activation, 
		    Inhibition, Description, pl_cmd);

    FreeCmds(pl_cmd);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestDeleteScenario()
{
    int				vl_ret;
    int				ScenarioID;

    XGETINT(ScenarioID);

    printf("Deleting scenario (%d)...\n", ScenarioID);

    vl_ret = DeleteScenario(ScenarioID);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestGetScenario()
{
    int				vl_ret, Fire, Inhibition;
    T_SCN			*pl_scn=NULL;

    XGETINT(Fire);
    XGETINT(Inhibition);

    printf("Retrieving scenario (fire=%d,inhibition=%d)...\n",
		    Fire, Inhibition);

    vl_ret = GetScenario(Fire, Inhibition, &pl_scn);

    printf("\nRESULTS:\n");

    PrintScenario(pl_scn);
    FreeScenario(pl_scn);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestSetScheduledScn()
{
    int				vl_ret;
    T_SCN_PROG		*pl_prog=NULL;

    ReadSchedule(&pl_prog);

    printf("Setting schedule...\n");

    vl_ret = SetScheduledScn(pl_prog);

    FreeSchedule(pl_prog);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestGetScheduledScn()
{
    int				vl_ret;
    T_SCN_PROG		*pl_prog=NULL;

    printf("Retrieving schedules...\n");

    vl_ret = GetScheduledScenario(&pl_prog);

    printf("\nRESULTS:\n");

    PrintSchedule(pl_prog);
    FreeSchedule(pl_prog);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestDeleteScheduledScn()
{
    int				vl_ret;
    int				ScheduleID;

    XGETINT(ScheduleID);

    printf("Deleting schedule (%d)...\n", ScheduleID);

    vl_ret = DeleteScheduledScn(ScheduleID);

    printf("RETURN CODE: %d\n", vl_ret);
}

void PrintScenario(T_SCN * p)
{
    while (p)
    {
	XPRNINT(p->SCNID);
	XPRNSTR(p->Description);
	XPRNINT(p->Inhibition);
	XPRNINT(p->Fire);
	XPRNINT(p->Deactivation);

	PrintCmds(p->Cmds);

	printf("\n");
	p = p->Next;
    }
}

void PrintCmds(T_CMD * p)
{
    while (p)
    {
	printf("\t"); XPRNINT(p->SCNID);
	printf("\t"); XPRNSTR(p->Instance);
	printf("\t"); XPRNSTR(p->AttrCode);
	printf("\t"); XPRNSTR(p->AttrValue);
	printf("\t"); XPRNINT(p->Delay);
	printf("\t"); XPRNINT(p->Confirm);

	printf("\n");
	p = p->Next;
    }
}

void PrintSchedule(T_SCN_PROG * p)
{
    while (p)
    {
	XPRNINT(p->PROGID);
	XPRNINT(p->SCNID);
	XPRNSTR(p->ScheduledDT);
	XPRNINT(p->FreqType);
	XPRNINT(p->Freq);

	printf("\n");
	p = p->Next;
    }
}

void ReadSchedule(T_SCN_PROG ** pa_prog)
{
    int			vl_choix, ScheduleID, ScenarioID; 
    int			FrequencyType, Frequency;
    L_Date		ScheduleDateTime;
    T_SCN_PROG	*pl_p=NULL;

    while (1)
    {
	printf(" Add another schedule (Y/N)? ");
	vl_choix = getchar();

	if ((vl_choix == 'N') || (vl_choix == 'n')) break;

	fflush(stdin);

	XGETINT(ScheduleID);
	XGETINT(ScenarioID);
	XGETDT(ScheduleDateTime);
	XGETINT(FrequencyType);
	XGETINT(Frequency);

	pl_p = (T_SCN_PROG*) malloc(sizeof(T_SCN_PROG));
	if (!pl_p) 
	    printf("cannot allocate memory!\n");
	else
	{
	    pl_p->PROGID = ScheduleID;
	    pl_p->SCNID = ScenarioID;
	    strcpy(pl_p->ScheduledDT, ScheduleDateTime);
	    pl_p->FreqType = FrequencyType;
	    pl_p->Freq = Frequency;

	    pl_p->Next = *pa_prog;
	    *pa_prog = pl_p;
	}
    }
}


void ReadCmds(int va_scnid, T_CMD ** pa_cmd)
{
    int			vl_choix, Delay, Confirm;
    L_EQInst		EquipmentInstance;
    char		AttributeCode[4], AttributeValue[101];
    T_CMD		*pl_p=NULL;

    while (1)
    {
	printf(" Add another command(Y/N)? ");

	vl_choix = getchar();

	if ((vl_choix == 'N') || (vl_choix == 'n')) break;

	getchar();

	XGETSTR(EquipmentInstance, 20);
	XGETSTR(AttributeCode, 3);
	XGETSTR(AttributeValue, 100);
	XGETINT(Delay);
	XGETINT(Confirm);

	pl_p = (T_CMD*) malloc(sizeof(T_CMD));
	if (!pl_p) 
	    printf("cannot allocate memory!\n");
	else
	{
	    pl_p->SCNID = va_scnid;
	    strcpy(pl_p->Instance, EquipmentInstance);
	    strcpy(pl_p->AttrCode, AttributeCode);
	    strcpy(pl_p->AttrValue, AttributeValue);
	    pl_p->Delay = Delay;
	    pl_p->Confirm = Confirm;

	    pl_p->Next = *pa_cmd;
	    *pa_cmd = pl_p;
	}
    }
}


