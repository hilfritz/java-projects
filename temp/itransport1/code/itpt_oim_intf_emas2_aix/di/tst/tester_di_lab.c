/*********************************************************************
* STERIA * Project TRAFFIC EXPERT
**********************************************************************
* MODULE  : TESTER_DI_LAB
* FICHIER : TESTER_DI_LAB.C
**********************************************************************
* DESCRIPTION :
*
* This file contains a tester program with functions that test the
* various DI interfaces.
*
* DI interfaces tested are:
*	- CreateNewLabel
*	- DeleteLabel
*	- ModifyLabel
*	- ReadLabels
*	- ReadRecipients
*
**********************************************************************
* HISTORIQUE                                   
* VERSION DATE     AUTEUR MODIF   DESCRIPTION
* 1.0     24-04-03 TOH            Creation
*********************************************************************/

/* LOCAL HEADERS ****************************************************/
#include "xedi.h"
#include "tester_di.h"

/* SYSTEM HEADERS ***************************************************/
#include <stdio.h>

/* FUNCTION DECLARATIONS: TESTERS ***********************************/
void TestCreateNewLabel();
void TestDeleteLabel();
void TestModifyLabel();
void TestReadLabels();
void TestReadRecipients();

void PrintLabels(T_LABEL * p);
void PrintRecipients(T_RECIPIENT * p);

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

	printf(" 1.    test CreateNewLabel\n");
	printf(" 2.    test DeleteLabel\n");
	printf(" 3.    test ModifyLabel\n");
	printf(" 4.    test ReadLabels\n");
	printf(" 5.    test ReadRecipients\n");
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
		TestCreateNewLabel();
		break;
	case 2:
		TestDeleteLabel();
		break;
	case 3:
		TestModifyLabel();
		break;
	case 4:
		TestReadLabels();
		break;
	case 5:
		TestReadRecipients();
		break;
	default: 
		printf("Invalid choice...\n");
		break;
	}
	printf("----------------------------------------------------------\n");
    }
    printf("tester_di_lab: ended\n");
}

/* FUNCTION IMPLEMENTATIONS *****************************************/
void TestCreateNewLabel()
{
    int				vl_ret;
    int				LabelTypeCode, LabelID, Position;
    char			Label[65];

    XGETINT(LabelTypeCode);
    XGETINT(LabelID);
    XGETSTR(Label, 64);
    XGETINT(Position);

    printf("Creating new label (%d, %d, %s, %d)...\n", 
		    LabelTypeCode,
		    LabelID,
		    Label,
		    Position);

    vl_ret = CreateNewLabel(LabelTypeCode, LabelID, Label, Position);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestDeleteLabel()
{
    int				vl_ret;
    int				LabelTypeCode, LabelID;

    XGETINT(LabelTypeCode);
    XGETINT(LabelID);

    printf("Deleting label (%d, %d)...\n", LabelTypeCode, LabelID);

    vl_ret = DeleteLabel(LabelTypeCode, LabelID);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestModifyLabel()
{
    int				vl_ret;
    int				LabelTypeCode, LabelID, Position;
    char			Label[65];

    XGETINT(LabelTypeCode);
    XGETINT(LabelID);
    XGETSTR(Label, 64);
    XGETINT(Position);

    printf("Updating label (%d, %d, %s, %d)...\n", 
		    LabelTypeCode,
		    LabelID,
		    Label,
		    Position);

    vl_ret = ModifyLabel(LabelTypeCode, LabelID, Label, Position);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestReadLabels()
{
    int				vl_ret;
    int				LabelTypeCode;
    T_LABEL			*pl_lab=NULL;

    XGETINT(LabelTypeCode);

    printf("Retrieving labels for type(%d)...\n",
		    LabelTypeCode);

    vl_ret = ReadLabels(LabelTypeCode, &pl_lab);

    printf("\nRESULTS:\n");

    PrintLabels(pl_lab);

    FreeLabels(pl_lab);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestReadRecipients()
{
    int				vl_ret;
    T_RECIPIENT		*pl_rec=NULL;

    printf("Retrieving recipients...\n");

    vl_ret = ReadRecipients(&pl_rec);

    printf("\nRESULTS:\n");

    PrintRecipients(pl_rec);

    FreeRecipients(pl_rec);

    printf("RETURN CODE: %d\n", vl_ret);
}

void PrintLabels(T_LABEL * p)
{
    while (p)
    {
	XPRNINT(p->LabelID);
	XPRNSTR(p->Label);

	printf("\n");
	p = p->Next;
    }
}

void PrintRecipients(T_RECIPIENT * p)
{
    while (p)
    {
	XPRNINT(p->MR);
	XPRNSTR(p->Name);
	XPRNSTR(p->FName);
	XPRNSTR(p->NBFax);
	XPRNSTR(p->NBPager);
	XPRNSTR(p->NBTel1);
	XPRNSTR(p->NBTel2);
	XPRNSTR(p->NBTel3);
	XPRNSTR(p->GrpLabel);
	XPRNSTR(p->DifLabel);

	printf("\n");
	p = p->Next;
    }
}


