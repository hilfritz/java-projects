/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : TESTER_DI_MEA
 * FICHIER : TESTER_DI_MEA.C
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains a tester program with functions that test the
 * various DI interfaces.
 *
 * DI interfaces tested are:
 *	- GetPastTrafficMeasures
 *	- GetPastPMCSMeasures
 *	- GetPastTrafficAlerts
 *	- GetPastTechnicalAlarms
 *	- GetCurrentAlerts
 *	- GetCurrentAlarms
 *	- GetPastStatusChanges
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
void TestTrafficMeasures();
void TestLaneTrafficMeasures();
void TestPMCS();
void TestPastAlerts();
void TestPastAlarms();
void TestCurrentAlerts();
void TestCurrentAlarms();
void TestStatusChanges();

void PrintTrafficMeasures(T_TrafficMeasures * p);
void PrintLaneTrafficMeasures(T_LaneTrafficMeasures * p);
void PrintPMCS(T_PMCS * p);
void PrintPastAlerts(T_PastAlerts * p);
void PrintPastAlarms(T_PastAlarms * p);
void PrintCurrentAlerts(T_CurrentAlerts * p);
void PrintCurrentAlarms(T_CurrentAlarms * p);
void PrintStatusChanges(T_StatusChanges * p);

/* PROGRAM MAIN LOOP ************************************************/
void main(int argc, char ** argv) {
    int vl_exit = 0, vl_choix = 0;
    unsigned int vl_level = 0;

    if (argc > 1) {
        vl_level = atoi(argv[1]);
        SetTrace(vl_level);
    }

    while (!vl_exit) {
        printf("\n");
        printf("---------------------[ tester_di_mea ]--------------------\n");
        printf(" Possible choices:\n\n");

        printf(" 1.    test GetPastTrafficMeasures\n");
        printf(" 2.    test GetPastPMCSMeasures\n");
        printf(" 3.    test GetPastTrafficAlerts\n");
        printf(" 4.    test GetPastTechnicalAlarms\n");
        printf(" 5.    test GetCurrentAlerts\n");
        printf(" 6.    test GetCurrentAlarms\n");
        printf(" 7.    test GetPastStatusChanges\n");
        printf(" 8.    test Get1MinPastLaneTrafficMeasures\n");
        printf(" 9.    test Get5MinPastLaneTrafficMeasures\n");
        printf(" 0.    Exit\n");
        printf("\n Your choice is : ");

        scanf("%d", &vl_choix);
        getchar();
        printf("----------------------------------------------------------\n");
        switch (vl_choix) {
            case 0:
                vl_exit = 1;
                break;
            case 1:
                TestTrafficMeasures();
                break;
            case 2:
                TestPMCS();
                break;
            case 3:
                TestPastAlerts();
                break;
            case 4:
                TestPastAlarms();
                break;
            case 5:
                TestCurrentAlerts();
                break;
            case 6:
                TestCurrentAlarms();
                break;
            case 7:
                TestStatusChanges();
                break;
            case 8:
                TestLaneTrafficMeasures(1);
                break;
            case 9:
                TestLaneTrafficMeasures(5);
                break;
            default:
                printf("Invalid choice...\n");
                break;
        }
        printf("----------------------------------------------------------\n");
    }
    printf("tester_di_mea: ended\n");
}

/* FUNCTION IMPLEMENTATIONS *****************************************/
void TestTrafficMeasures() {
    int vl_ret;
    char StartDateTime[L_Date_LEN];
    char EndDateTime[L_Date_LEN];
    T_TrafficMeasures *pl_traf = NULL;

    XGETDT(StartDateTime);
    XGETDT(EndDateTime);

    printf("Retrieving traffic measures between (%s, %s)...\n",
            StartDateTime,
            EndDateTime);

    vl_ret = GetPastTrafficMeasures(StartDateTime, EndDateTime, &pl_traf);

    printf("\nRESULTS:\n");

    PrintTrafficMeasures(pl_traf);

    FreeTrafficMeasures(pl_traf);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestLaneTrafficMeasures(int type) {
    int vl_ret;
    char StartDateTime[L_Date_LEN];
    char EndDateTime[L_Date_LEN];
    T_LaneTrafficMeasures *pl_traf = NULL;

    XGETDT(StartDateTime);
    XGETDT(EndDateTime);

    printf("Retrieving %d min lane traffic measures between (%s, %s)...\n",
            type,
            StartDateTime,
            EndDateTime);

    if (type == 1) {
        vl_ret = Get1MinPastLaneTrafficMeasures(StartDateTime, EndDateTime, &pl_traf);
    } else if (type == 5) {
        vl_ret = Get5MinPastLaneTrafficMeasures(StartDateTime, EndDateTime, &pl_traf);
    } else {
        printf("Not support %d min lane traffic measure currently.\n");
    }

    printf("\nRESULTS:\n");

    PrintLaneTrafficMeasures(pl_traf);

    FreeLaneTrafficMeasures(pl_traf);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestPMCS() {
    int vl_ret;
    char StartDateTime[L_Date_LEN];
    char EndDateTime[L_Date_LEN];
    T_PMCS *pl_pmcs = NULL;

    XGETDT(StartDateTime);
    XGETDT(EndDateTime);

    printf("Retrieving PMCS measures between (%s, %s)...\n",
            StartDateTime,
            EndDateTime);

    vl_ret = GetPastPMCSMeasures(StartDateTime, EndDateTime, &pl_pmcs);

    printf("\nRESULTS:\n");

    PrintPMCS(pl_pmcs);

    FreePMCS(pl_pmcs);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestPastAlerts() {
    int vl_ret;
    char StartDateTime[L_Date_LEN];
    char EndDateTime[L_Date_LEN];
    T_PastAlerts *pl_alerts = NULL;

    XGETDT(StartDateTime);
    XGETDT(EndDateTime);

    printf("Retrieving past alerts between (%s, %s)...\n",
            StartDateTime,
            EndDateTime);

    vl_ret = GetPastTrafficAlerts(StartDateTime, EndDateTime, &pl_alerts);

    printf("\nRESULTS:\n");

    PrintPastAlerts(pl_alerts);

    FreePastAlerts(pl_alerts);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestPastAlarms() {
    int vl_ret;
    char StartDateTime[L_Date_LEN];
    char EndDateTime[L_Date_LEN];
    T_PastAlarms *pl_alarms = NULL;

    XGETDT(StartDateTime);
    XGETDT(EndDateTime);

    printf("Retrieving past alarms between (%s, %s)...\n",
            StartDateTime,
            EndDateTime);

    vl_ret = GetPastTechnicalAlarms(StartDateTime, EndDateTime, &pl_alarms);

    printf("\nRESULTS:\n");

    PrintPastAlarms(pl_alarms);

    FreePastAlarms(pl_alarms);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestCurrentAlerts() {
    int vl_ret;
    T_CurrentAlerts *pl_alerts = NULL;

    printf("Retrieving current alerts...\n");

    vl_ret = GetCurrentAlerts(&pl_alerts);

    printf("\nRESULTS:\n");

    PrintCurrentAlerts(pl_alerts);

    FreeCurrentAlerts(pl_alerts);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestCurrentAlarms() {
    int vl_ret;
    T_CurrentAlarms *pl_alarms = NULL;

    printf("Retrieving current alarms...\n");

    vl_ret = GetCurrentAlarms(&pl_alarms);

    printf("\nRESULTS:\n");

    PrintCurrentAlarms(pl_alarms);

    FreeCurrentAlarms(pl_alarms);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestStatusChanges() {
    int vl_ret;
    char StartDateTime[L_Date_LEN];
    char EndDateTime[L_Date_LEN];
    T_StatusChanges *pl_status = NULL;

    XGETDT(StartDateTime);
    XGETDT(EndDateTime);

    printf("Retrieving status changes between (%s, %s)...\n",
            StartDateTime,
            EndDateTime);

    vl_ret = GetPastStatusChanges(StartDateTime, EndDateTime, &pl_status);

    printf("\nRESULTS:\n");

    PrintStatusChanges(pl_status);

    FreeStatusChanges(pl_status);

    printf("RETURN CODE: %d\n", vl_ret);
}

void PrintTrafficMeasures(T_TrafficMeasures * p) {
    while (p) {
        XPRNSTR(p->Instance);
        XPRNSTR(p->MeasureDT);
        XPRNINT(p->Flow);
        XPRNINT(p->Rate);
        XPRNINT(p->Speed);
        XPRNINT(p->Head);
        XPRNINT(p->Delay);
        XPRNINT(p->Length);
        XPRNINT(p->Flow1);
        XPRNINT(p->Flow2);
        XPRNINT(p->Flow3);
        XPRNINT(p->Flow4);
        XPRNINT(p->Flow5);

        printf("\n");
        p = p->Next;
    }
}

void PrintLaneTrafficMeasures(T_LaneTrafficMeasures * p) {
    while (p) {
        XPRNSTR(p->Instance);
        XPRNSTR(p->MeasureDT);
        XPRNINT(p->LaneID);
        XPRNINT(p->Flow);
        XPRNINT(p->Rate);
        XPRNINT(p->Speed);
        XPRNINT(p->Head);
        XPRNINT(p->Delay);
        XPRNINT(p->Length);
        XPRNINT(p->Flow1);
        XPRNINT(p->Flow2);
        XPRNINT(p->Flow3);
        XPRNINT(p->Flow4);
        XPRNINT(p->Flow5);

        printf("\n");
        p = p->Next;
    }
}

void PrintPMCS(T_PMCS * p) {
    while (p) {
        XPRNSTR(p->Instance);
        XPRNSTR(p->PMCSDT);
        XPRNINT(p->PMCSType);
        XPRNFLT(p->PMCSValue);

        printf("\n");
        p = p->Next;
    }
}

void PrintPastAlerts(T_PastAlerts * p) {
    while (p) {
        XPRNSTR(p->Instance);
        XPRNSTR(p->Attribute);
        XPRNSTR(p->TriggerDT);
        XPRNSTR(p->AckDT);
        XPRNSTR(p->Description);
        XPRNINT(p->ELSID);

        printf("\n");
        p = p->Next;
    }
}

void PrintPastAlarms(T_PastAlarms * p) {
    while (p) {
        XPRNSTR(p->Instance);
        XPRNSTR(p->Attribute);
        XPRNSTR(p->TriggerDT);
        XPRNSTR(p->AckDT);
        XPRNSTR(p->DisappearDT);
        XPRNSTR(p->Description);

        printf("\n");
        p = p->Next;
    }
}

void PrintCurrentAlerts(T_CurrentAlerts * p) {
    while (p) {
        XPRNSTR(p->Instance);
        XPRNSTR(p->Attribute);
        XPRNSTR(p->AlertDT);
        XPRNSTR(p->Description);
        XPRNINT(p->Priority);

        printf("\n");
        p = p->Next;
    }
}

void PrintCurrentAlarms(T_CurrentAlarms * p) {
    while (p) {
        XPRNSTR(p->Instance);
        XPRNSTR(p->Attribute);
        XPRNSTR(p->TriggerDT);
        XPRNSTR(p->AckDT);
        XPRNSTR(p->DisappearDT);
        XPRNSTR(p->Description);
        XPRNINT(p->Priority);

        printf("\n");
        p = p->Next;
    }
}

void PrintStatusChanges(T_StatusChanges * p) {
    while (p) {
        XPRNSTR(p->Instance);
        XPRNSTR(p->Attribute);
        XPRNSTR(p->ChangeDT);
        XPRNSTR(p->Description);

        printf("\n");
        p = p->Next;
    }
}



