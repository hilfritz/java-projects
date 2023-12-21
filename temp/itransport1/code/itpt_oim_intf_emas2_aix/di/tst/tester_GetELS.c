#include "xedi.h"
#include "tester_di.h"
#include "tester_di_mt.h"
#include <stdio.h>
#ifndef WIN32
#include <thread.h>
#else
#include <process.h>
#endif


void TestMtGetELS( void * arg )
{

    int	    vl_ret;
    T_ELS* pl_els=NULL;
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

    int	    vl_tid = (int) arg;

    printf( "%4d: GetELS: in\n", vl_tid );

    printf( "%4d: Get ELS\n", vl_tid );

    vl_ret = GetELS(206,&pl_els);

//    if (pl_els)
//		pl_detail=pl_els->Detail;

    printf( "%4d: RETURN CODE: %d\n", vl_tid, vl_ret);

    printf( "%4d: GetELS: out\n", vl_tid );

#ifdef WIN32
//   _endthread();
//    ExitThread(0);
#endif
}


