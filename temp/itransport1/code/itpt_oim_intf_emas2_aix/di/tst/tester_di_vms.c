/*********************************************************************
 * STERIA * Project TRAFFIC EXPERT
 **********************************************************************
 * MODULE  : TESTER_DI_VMS
 * FICHIER : TESTER_DI_VMS.C
 **********************************************************************
 * DESCRIPTION :
 *
 * This file contains a tester program with functions that test the
 * various DI interfaces.
 *
 * DI interfaces tested are:
 *	- SetVMS
 *	- GetVMSLibrary
 *	- InsertVMSCategory
 *	- UpdateVMSCategory
 *	- DeleteVMSCategory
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
#include <stdlib.h>
#include <string.h>
#include <sqlca.h>
#include <sqlda.h>

/* FUNCTION DECLARATIONS: TESTERS ***********************************/
void TestSetVMS();
void TestGetVMS();
void TestInsertVMSCategory();
void TestUpdateVMSCategory();
void TestDeleteVMSCategory();

void PrintVMS(const char * va_type, void * pl_vms);
void PrintFullGraphicVMS(T_VMS_FG * p);
void PrintTID(T_TID * p);
void PrintTMD(T_TMD * p);
void PrintTED(T_TED * p);
void PrintTTD(T_TTD * p);

void ReadVMS(char * va_type, int eway, int category, int mode, void ** pa_vms);
void ReadFullGraphicVMS(char * va_type, int eway, int category, int mode, T_VMS_FG ** pa_vms);
void ReadTID(char * va_type, T_TID ** pl_vms);
void ReadTMD(char * va_type, T_TMD ** pl_vms);
void ReadTED(char * va_type, T_TED ** pl_vms);
void ReadTTD(char * va_type, T_TTD ** pl_vms);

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
        printf("---------------------[ tester_di_vms ]--------------------\n");
        printf(" Possible choices:\n\n");

        printf(" 1.    test SetVMS\n");
        printf(" 2.    test GetVMSLibrary\n");
        printf(" 3.    test InsertVMSCategory\n");
        printf(" 4.    test UpdateVMSCategory\n");
        printf(" 5.    test DeleteVMSCategory\n");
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
                TestSetVMS();
                break;
            case 2:
                TestGetVMS();
                break;
            case 3:
                TestInsertVMSCategory();
                break;
            case 4:
                TestUpdateVMSCategory();
                break;
            case 5:
                TestDeleteVMSCategory();
                break;
            default:
                printf("Invalid choice...\n");
                break;
        }
        printf("----------------------------------------------------------\n");
    }
    printf("tester_di_vms: ended\n");
}

/* FUNCTION IMPLEMENTATIONS *****************************************/
void TestSetVMS() {
    int vl_ret;
    int ExpresswayCode, Category, Mode;
    char VMSType[4];
    void *pl_vms = NULL;

    XGETSTR(VMSType, 3);
    XGETINT(ExpresswayCode);
    XGETINT(Category);
    XGETINT(Mode);

    ReadVMS(VMSType, ExpresswayCode, Category, Mode, &pl_vms);

    printf("Setting VMS...\n");

    vl_ret = SetVMS(VMSType, ExpresswayCode, Category, Mode, pl_vms);

    FreeVMS(VMSType, pl_vms);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestGetVMS() {
    int vl_ret;
    int ExpresswayCode, Category;
    char VMSType[4];
    void *pl_vms = NULL;

    XGETSTR(VMSType, 3);
    XGETINT(ExpresswayCode);
    XGETINT(Category);

    printf("Retrieving VMS library (type=%s,ex=%d,cat=%d)...\n",
            VMSType, ExpresswayCode, Category);

    vl_ret = GetVMSLibrary(VMSType, ExpresswayCode, Category, &pl_vms);

    printf("\nRESULTS:\n");
    PrintVMS(VMSType, pl_vms);
    FreeVMS(VMSType, pl_vms);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestInsertVMSCategory() {
    int vl_ret;
    int Category;
    char Label[65];

    XGETINT(Category);
    XGETSTR(Label, 64);

    printf("Creating VMS library category (%d)...\n", Category);

    vl_ret = InsertVMSCategory(Category, Label);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestUpdateVMSCategory() {
    int vl_ret;
    int Category;
    char Label[65];

    XGETINT(Category);
    XGETSTR(Label, 64);

    printf("Updating VMS library category (%d)...\n", Category);

    vl_ret = UpdateVMSCategory(Category, Label);

    printf("RETURN CODE: %d\n", vl_ret);
}

void TestDeleteVMSCategory() {
    int vl_ret;
    int Category;

    XGETINT(Category);

    printf("Deleting VMS library category (%d)...\n", Category);

    vl_ret = DeleteVMSCategory(Category);

    printf("RETURN CODE: %d\n", vl_ret);
}

void PrintVMS(const char * va_type, void * pl_vms) {
    if (!strncmp("TID", va_type, 3))
        PrintTID((T_TID*) pl_vms);
    else if (!strncmp("TMD", va_type, 3))
        PrintTMD((T_TMD*) pl_vms);
    else if (!strncmp("TED", va_type, 3))
        PrintTED((T_TED*) pl_vms);
    else if (!strncmp("TTD", va_type, 3))
        PrintTTD((T_TTD*) pl_vms);
    else if (!strncmp("TIP", va_type, 3) ||
            !strncmp("TTP", va_type, 3) ||
            !strncmp("TSP", va_type, 3) ||
            !strncmp("TIC", va_type, 3) ||
            !strncmp("TEP", va_type, 3))
        PrintFullGraphicVMS((T_VMS_FG*) pl_vms);
    else
        printf("Unknown type!!!");
}

void PrintFullGraphicVMS(T_VMS_FG * p) {
    while (p) {
        XPRNSTR(p->VMSType);
        XPRNINT(p->ExCode);
        XPRNINT(p->CategoryID);
        XPRNINT(p->OperationMode);
        XPRNINT(p->Inhibition);
        XPRNINT(p->TemplateID);
        XPRNINT(p->Flashing);
        XPRNINT(p->DisplayMode);
        XPRNINT(p->ToggleMode);
        XPRNSTR(p->Line1);
        XPRNSTR(p->Line2);
        XPRNSTR(p->Line3);
        XPRNSTR(p->Line4);
        XPRNSTR(p->Line5);
        XPRNSTR(p->Line6);
        XPRNSTR(p->Line1Color);
        XPRNSTR(p->Line2Color);
        XPRNSTR(p->Line3Color);
        XPRNSTR(p->Line4Color);
        XPRNSTR(p->Line5Color);
        XPRNSTR(p->Line6Color);
        XPRNINT(p->PictoCode1);
        XPRNINT(p->PictoCode2);
        XPRNINT(p->PictoCode3);
        XPRNINT(p->PictoCode4);
        XPRNINT(p->PictoCode5);

        printf("\n");
        p = p->Next;
    }
}

void PrintTID(T_TID * p) {
    while (p) {
        XPRNSTR(p->VMSType);
        XPRNINT(p->Inhibition);
        XPRNSTR(p->Line1);
        XPRNSTR(p->Line2);
        XPRNSTR(p->Line1A);
        XPRNSTR(p->Line2A);
        XPRNINT(p->GraphicCode);
        XPRNINT(p->Flashing);

        printf("\n");
        p = p->Next;
    }
}

void PrintTMD(T_TMD * p) {
    while (p) {
        XPRNSTR(p->VMSType);
        XPRNINT(p->Inhibition);
        XPRNSTR(p->Line1);
        XPRNSTR(p->Line2);
        XPRNSTR(p->Line1A);
        XPRNSTR(p->Line2A);
        XPRNINT(p->GraphicCode);
        XPRNINT(p->Flashing);

        printf("\n");
        p = p->Next;
    }
}

void PrintTED(T_TED * p) {
    while (p) {
        XPRNSTR(p->VMSType);
        XPRNINT(p->Inhibition);
        XPRNSTR(p->Line1);
        XPRNSTR(p->Line2);
        XPRNSTR(p->Line3);
        XPRNSTR(p->Line1A);
        XPRNSTR(p->Line2A);
        XPRNSTR(p->Line3A);

        printf("\n");
        p = p->Next;
    }
}

void PrintTTD(T_TTD * p) {
    while (p) {
        XPRNSTR(p->VMSType);
        XPRNINT(p->Inhibition);
        XPRNSTR(p->Line1);
        XPRNSTR(p->Line1A);
        XPRNSTR(p->Line1B);

        printf("\n");
        p = p->Next;
    }
}

void ReadVMS(char * va_type, int eway, int category, int mode, void ** pa_vms) {
    if (!strncmp("TID", va_type, 3))
        ReadTID(va_type, (T_TID**) pa_vms);
    else if (!strncmp("TMD", va_type, 3))
        ReadTMD(va_type, (T_TMD**) pa_vms);
    else if (!strncmp("TED", va_type, 3))
        ReadTED(va_type, (T_TED**) pa_vms);
    else if (!strncmp("TTD", va_type, 3))
        ReadTTD(va_type, (T_TTD**) pa_vms);
    else if (!strncmp("TIP", va_type, 3) ||
            !strncmp("TTP", va_type, 3) ||
            !strncmp("TSP", va_type, 3) ||
            !strncmp("TIC", va_type, 3) ||
            !strncmp("TEP", va_type, 3))
        ReadFullGraphicVMS(va_type, eway, category, mode, (T_VMS_FG**) pa_vms);
    else
        printf("Unknown type!!!");
}

void ReadFullGraphicVMS(char * va_type, int eway, int category, int mode, T_VMS_FG ** pa_vms) {
    int inhibation, template, flashing, displayMode, toggleMode;
    char line1[30], line2[30], line3[30], line4[30], line5[30], line6[30];
    char color1[30], color2[30], color3[30], color4[30], color5[30], color6[30];
    int picto1, picto2, picto3, picto4, picto5;
    int vl_choice;
    T_VMS_FG *pl_p = NULL;

    while (1) {
        printf(" Add a vms record (Y/N)? ");
        vl_choice = getchar();

        if ((vl_choice == 'N') || (vl_choice == 'n')) break;

        XGETINT(inhibation);
        XGETINT(template);
        XGETINT(flashing);
        XGETINT(displayMode);
        XGETINT(toggleMode);
        XGETSTR(line1, 29);
        XGETSTR(line2, 29);
        XGETSTR(line3, 29);
        XGETSTR(line4, 29);
        XGETSTR(line5, 29);
        XGETSTR(line6, 29);
        XGETSTR(color1, 29);
        XGETSTR(color2, 29);
        XGETSTR(color3, 29);
        XGETSTR(color4, 29);
        XGETSTR(color5, 29);
        XGETSTR(color6, 29);
        XGETINT(picto1);
        XGETINT(picto2);
        XGETINT(picto3);
        XGETINT(picto4);
        XGETINT(picto5);

        pl_p = (T_VMS_FG*) malloc(sizeof (T_VMS_FG));
        if (!pl_p)
            printf("cannot allocate memory!\n");
        else {
            strcpy(pl_p->VMSType, va_type);
            pl_p->ExCode = eway;
            pl_p->CategoryID = category;
            pl_p->OperationMode = mode;
            pl_p->Inhibition = inhibation;
            pl_p->TemplateID = template;
            pl_p->Flashing = flashing;
            pl_p->DisplayMode = displayMode;
            pl_p->ToggleMode = toggleMode;
            strcpy(pl_p->Line1, line1);
            strcpy(pl_p->Line2, line2);
            strcpy(pl_p->Line3, line3);
            strcpy(pl_p->Line4, line4);
            strcpy(pl_p->Line5, line5);
            strcpy(pl_p->Line6, line6);
            strcpy(pl_p->Line1Color, color1);
            strcpy(pl_p->Line2Color, color2);
            strcpy(pl_p->Line3Color, color3);
            strcpy(pl_p->Line4Color, color4);
            strcpy(pl_p->Line5Color, color5);
            strcpy(pl_p->Line6Color, color6);
            pl_p->PictoCode1 = picto1;
            pl_p->PictoCode2 = picto2;
            pl_p->PictoCode3 = picto3;
            pl_p->PictoCode4 = picto4;
            pl_p->PictoCode5 = picto5;

            pl_p->Next = *pa_vms;
            *pa_vms = pl_p;
        }
    }
}

void ReadTID(char * va_type, T_TID ** pa_vms) {
    int State, GraphicCode, Flashing, vl_choix;
    char Line1[19], Line2[19], Line1A[19], Line2A[19];
    T_TID *pl_p = NULL;

    while (1) {
        printf(" Add a vms record (Y/N)? ");
        vl_choix = getchar();

        if ((vl_choix == 'N') || (vl_choix == 'n')) break;

        XGETINT(State);
        XGETSTR(Line1, 18);
        XGETSTR(Line2, 18);
        XGETSTR(Line1A, 18);
        XGETSTR(Line2A, 18);
        XGETINT(GraphicCode);
        XGETINT(Flashing);

        pl_p = (T_TID*) malloc(sizeof (T_TID));
        if (!pl_p)
            printf("cannot allocate memory!\n");
        else {
            strcpy(pl_p->VMSType, va_type);
            pl_p->Inhibition = State;
            strcpy(pl_p->Line1, Line1);
            strcpy(pl_p->Line2, Line2);
            strcpy(pl_p->Line1A, Line1A);
            strcpy(pl_p->Line2A, Line2A);
            pl_p->GraphicCode = GraphicCode;
            pl_p->Flashing = Flashing;

            pl_p->Next = *pa_vms;
            *pa_vms = pl_p;
        }
    }
}

void ReadTMD(char * va_type, T_TMD ** pa_vms) {
    int State, GraphicCode, Flashing, vl_choix;
    char Line1[19], Line2[19], Line1A[19], Line2A[19];
    T_TMD *pl_p = NULL;

    while (1) {
        printf(" Add a vms record (Y/N)? ");
        vl_choix = getchar();

        if ((vl_choix == 'N') || (vl_choix == 'n')) break;

        XGETINT(State);
        XGETSTR(Line1, 18);
        XGETSTR(Line2, 18);
        XGETSTR(Line1A, 18);
        XGETSTR(Line2A, 18);
        XGETINT(GraphicCode);
        XGETINT(Flashing);

        pl_p = (T_TMD*) malloc(sizeof (T_TMD));
        if (!pl_p)
            printf("cannot allocate memory!\n");
        else {
            strcpy(pl_p->VMSType, va_type);
            pl_p->Inhibition = State;
            strcpy(pl_p->Line1, Line1);
            strcpy(pl_p->Line2, Line2);
            strcpy(pl_p->Line1A, Line1A);
            strcpy(pl_p->Line2A, Line2A);
            pl_p->GraphicCode = GraphicCode;
            pl_p->Flashing = Flashing;

            pl_p->Next = *pa_vms;
            *pa_vms = pl_p;
        }
    }
}

void ReadTED(char * va_type, T_TED ** pa_vms) {
    int State, vl_choix;
    char Line1[7], Line2[7], Line3[7], Line1A[7], Line2A[7], Line3A[7];
    T_TED *pl_p = NULL;

    while (1) {
        printf(" Add a vms record (Y/N)? ");
        vl_choix = getchar();

        if ((vl_choix == 'N') || (vl_choix == 'n')) break;

        XGETINT(State);
        XGETSTR(Line1, 6);
        XGETSTR(Line2, 6);
        XGETSTR(Line3, 6);
        XGETSTR(Line1A, 6);
        XGETSTR(Line2A, 6);
        XGETSTR(Line3A, 6);

        pl_p = (T_TED*) malloc(sizeof (T_TED));
        if (!pl_p)
            printf("cannot allocate memory!\n");
        else {
            strcpy(pl_p->VMSType, va_type);
            pl_p->Inhibition = State;
            strcpy(pl_p->Line1, Line1);
            strcpy(pl_p->Line2, Line2);
            strcpy(pl_p->Line3, Line3);
            strcpy(pl_p->Line1A, Line1A);
            strcpy(pl_p->Line2A, Line2A);
            strcpy(pl_p->Line3A, Line3A);

            pl_p->Next = *pa_vms;
            *pa_vms = pl_p;
        }
    }
}

void ReadTTD(char * va_type, T_TTD ** pa_vms) {
    int vl_choix, State;
    char Line1[16], Line1A[16], Line1B[16];
    T_TTD *pl_p = NULL;

    while (1) {
        printf(" Add a vms record (Y/N)? ");
        vl_choix = getchar();

        if ((vl_choix == 'N') || (vl_choix == 'n')) break;

        XGETINT(State);
        XGETSTR(Line1, 15);
        XGETSTR(Line1A, 15);
        XGETSTR(Line1B, 15);

        pl_p = (T_TTD*) malloc(sizeof (T_TTD));
        if (!pl_p)
            printf("cannot allocate memory!\n");
        else {
            strcpy(pl_p->VMSType, va_type);
            pl_p->Inhibition = State;
            strcpy(pl_p->Line1, Line1);
            strcpy(pl_p->Line1A, Line1A);
            strcpy(pl_p->Line1B, Line1B);

            pl_p->Next = *pa_vms;
            *pa_vms = pl_p;
        }
    }
}

