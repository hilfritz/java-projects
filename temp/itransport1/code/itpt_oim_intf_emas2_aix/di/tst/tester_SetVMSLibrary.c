#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif



void TestMtSetVMSLibrary( void * arg )
{

    int	    vl_ret;
	T_TID* pl_TID=NULL;
	T_TMD* pl_TMD=NULL;
	T_TED* pl_TED=NULL;
	T_TTD* pl_TTD=NULL;

    int	    vl_tid = (int) arg;

	pl_TID=(T_TID*)malloc(sizeof(T_TID));
	pl_TMD=(T_TMD*)malloc(sizeof(T_TMD));
	pl_TED=(T_TED*)malloc(sizeof(T_TED));
	pl_TTD=(T_TTD*)malloc(sizeof(T_TTD));

	/* TID */
	strcpy(pl_TID->VMSType,"TID");
	pl_TID->Inhibition=0;
	strcpy(pl_TID->Line1,"Line1");
	strcpy(pl_TID->Line2,"Line2");
	strcpy(pl_TID->Line1A,"Line1A");
	strcpy(pl_TID->Line2A,"Line2A");
	pl_TID->GraphicCode=0;
	pl_TID->Flashing=0;
	pl_TID->Next=NULL;

	/* TMD */
	strcpy(pl_TMD->VMSType,"TMD");
	pl_TMD->Inhibition=0;
	strcpy(pl_TMD->Line1,"Line1");
	strcpy(pl_TMD->Line2,"Line2");
	strcpy(pl_TMD->Line1A,"Line1A");
	strcpy(pl_TMD->Line2A,"Line2A");
	pl_TMD->GraphicCode=0;
	pl_TMD->Flashing=0;
	pl_TMD->Next=NULL;

	/* TED */
	strcpy(pl_TED->VMSType,"TED");
	pl_TED->Inhibition=0;
	strcpy(pl_TED->Line1,"Line1");
	strcpy(pl_TED->Line2,"Line2");
	strcpy(pl_TED->Line3,"Line3");
	strcpy(pl_TED->Line1A,"Line1A");
	strcpy(pl_TED->Line2A,"Line2A");
	strcpy(pl_TED->Line3A,"Line3A");
	pl_TED->Next=NULL;

	/* TTD */
	strcpy(pl_TTD->VMSType,"TTD");
	pl_TTD->Inhibition=0;
	strcpy(pl_TTD->Line1,"Line1");
	strcpy(pl_TTD->Line1A,"Line1A");
	strcpy(pl_TTD->Line1B,"Line1B");
	pl_TTD->Next=NULL;


    printf( "%4d: TestSetVMSLibrary: in\n", vl_tid );

    printf( "%4d: Setting TID...\n", vl_tid );

    vl_ret = SetVMS(
		"TID",
		0,
		0,
		0,
		pl_TID);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

	/* free memory */
    free(pl_TID);


    printf( "%4d: Setting TMD...\n", vl_tid );

    vl_ret = SetVMS(
		"TMD",
		0,
		99,
		0,
		pl_TMD);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

	/* free memory */
    free(pl_TMD);


    printf( "%4d: Setting TED...\n", vl_tid );

    vl_ret = SetVMS(
		"TED",
		0,
		99,
		0,
		pl_TED);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

	/* free memory */
    free(pl_TED);


    printf( "%4d: Setting TTD...\n", vl_tid );

    vl_ret = SetVMS(
		"TTD",
		0,
		99,
		0,
		pl_TTD);

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret );

	/* free memory */
    free(pl_TTD);

    printf( "%4d: TestSetVMSLibrary: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}


