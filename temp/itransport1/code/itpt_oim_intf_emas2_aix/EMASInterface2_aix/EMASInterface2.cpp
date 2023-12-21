// EMASInterface2.cpp : Defines the entry point for the console application.
//
#include <time.h>
#include <stdio.h>
#include <stdlib.h>
#include <iostream.h>
#ifndef WIN32
#include <unistd.h>
#include <pthread.h>
#endif

#include "CosNaming_c.hh"
#ifdef WIN32
#include "oi_emas2_interface_s.h"
#else
#include "oi_emas2_interface_s.hh"
#endif

extern "C" {
#include "xedi.h"
#include "xeditra.h"
}
//#include "stdafx.h"
#include "cgMutex.h"
#include "cgdata.h"

// TT187 -- Enable log file support
#ifdef WIN32

void LOG_DEBUG1(const char * text, ...) {
    va_list va_args;
    va_start(va_args, text);
    WriteTrace(TRA_DEBUG1, text, va_args);
}

void LOG_DEBUG2(const char * text, ...) {
    va_list va_args;
    va_start(va_args, text);
    WriteTrace(TRA_DEBUG2, text, va_args);
}

void LOG_DEBUG3(const char * text, ...) {
    va_list va_args;
    va_start(va_args, text);
    WriteTrace(TRA_DEBUG3, text, va_args);
}

void LOG_INFO(const char * text, ...) {
    va_list va_args;
    va_start(va_args, text);
    WriteTrace(TRA_INFO, text, va_args);
}

void LOG_WARN(const char * text, ...) {
    va_list va_args;
    va_start(va_args, text);
    WriteTrace(TRA_WARNING, text, va_args);
}

void LOG_ERROR(const char * text, ...) {
    va_list va_args;
    va_start(va_args, text);
    WriteTrace(TRA_FATAL, text, va_args);
}

#else
#define LOG_DEBUG1(...) WriteTrace(TRA_DEBUG1, __VA_ARGS__)
#define LOG_DEBUG2(...) WriteTrace(TRA_DEBUG2, __VA_ARGS__)
#define LOG_DEBUG3(...) WriteTrace(TRA_DEBUG3, __VA_ARGS__)
#define LOG_INFO(...) WriteTrace(TRA_INFO, __VA_ARGS__)
#define LOG_WARN(...) WriteTrace(TRA_WARNING, __VA_ARGS__)
#define LOG_ERROR(...) WriteTrace(TRA_FATAL, __VA_ARGS__)
#endif

const int TYPE_Accident = 0;
const int TYPE_RoadWork = 1;
//public static final int TYPE_Demonstration = 2; //removed

const int TYPE_VehicleBreakdown = 3;
const int TYPE_Weather = 4;
const int TYPE_Obstacle = 5;
//public static final int TYPE_StrayAnimal = 6; //removed
const int TYPE_RoadBlock = 7;
const int TYPE_SlowTraffic = 8;
const int TYPE_Miscellaneous = 9;

//public static final int TYPE_Undefined = 10; //removed
const int TYPE_Diversion = 11;
//public static final int TYPE_Deviation = 12; //removed
//public static final int TYPE_Convoy = 13; //removed

const int TYPE_UnattendedVehicle = 14;

CORBA::ORB_var gl_orb;
PortableServer::POA_var gl_POA;
CosNaming::NamingContext_var gl_rootContext = NULL;
bool gl_exit;
int gl_retval = 0;

class CorbaServer : public virtual POA_itransport::oim::emasintf2::corba::OI_EMAS_Interface2 {
public:
#define SUCCESS 1
#define FAIL 0
    static CGMutex mutex_date;
    static CGMutex mutex_irlabel;

    /***************************************************************
     *Change L_Date to long
     *RETURN:
     *	success:	long date. in milliseconds ( compatiable with java)
     * 	failure:	0
     ***************************************************************/
    CORBA::LongLong L_DateToLong_Alert(const L_Date ldate) {
        CGSynchronized sync(&mutex_date);
        //Format of L_Date: "DD/MM/YYYY hh:mm", length=17 (include null terminator)
        //June 09, 2004, L_Date changed To: "DD/MM/YYYY hh:mm:ss", length=20 (include null terminator)
        char DD[2 + 1];
        char MM[2 + 1];
        char YYYY[4 + 1];
        char hh[2 + 1];
        char mm[2 + 1];
        char ss[2 + 1];

        tm tm_time;
        CORBA::LongLong long_time;

        if (strlen(ldate) == 0)
            return 0;


        // set validate value into strcuture t
        long no_use = 1078389330000;
        //call localtime to set all fields of tm_time to validate value
        tm* temp = localtime(&no_use);
        memcpy(&tm_time, temp, sizeof (tm));

        //get each field first
        strncpy(DD, ldate, 2);
        DD[2] = '\0';
        strncpy(MM, ldate + 3, 2);
        MM[2] = '\0';
        strncpy(YYYY, ldate + 6, 4);
        YYYY[4] = '\0';

        strncpy(hh, ldate + 11, 2);
        hh[2] = '\0';
        strncpy(mm, ldate + 14, 2);
        mm[2] = '\0';
        strncpy(ss, ldate + 17, 2);
        ss[2] = '\0';

        //then set structure tm_time
        tm_time.tm_mday = atoi(DD);
        tm_time.tm_mon = atoi(MM) - 1; //month is 0 based
        tm_time.tm_year = atoi(YYYY) - 1900; //year is 1900 based

        tm_time.tm_hour = atoi(hh); //hour is 0 based 0-23
        tm_time.tm_min = atoi(mm); //minute 0-59
        //tm_time.tm_sec=0;//no second value in L_Date, so we set to 0
        tm_time.tm_sec = atoi(ss);

        //finally, get time as long
        long_time = mktime(&tm_time);
        if (-1 == long_time)//if any error, mktime will return -1
        {
            printf("Parameter value error in L_DateToLongTime(), ldate=%s\n", ldate);
            return 0;
        } else
            return long_time * 1000;
    }

    /*******************************************************
     *******************************************************/
    CORBA::LongLong L_DateToLong(const L_Date ldate) {
        CGSynchronized sync(&mutex_date);
        //Format of L_Date: "DD/MM/YYYY hh:mm", length=17 (include null terminator)
        //June 09, 2004, L_Date changed To: "DD/MM/YYYY hh:mm:ss", length=20 (include null terminator)
        char DD[2 + 1];
        char MM[2 + 1];
        char YYYY[4 + 1];
        char hh[2 + 1];
        char mm[2 + 1];

        tm tm_time;
        CORBA::LongLong long_time;

        if (strlen(ldate) == 0)
            return 0;


        // set validate value into strcuture t
        long no_use = 1078389330000;
        //call localtime to set all fields of tm_time to validate value
        tm* temp = localtime(&no_use);
        memcpy(&tm_time, temp, sizeof (tm));

        //get each field first
        strncpy(DD, ldate, 2);
        DD[2] = '\0';
        strncpy(MM, ldate + 3, 2);
        MM[2] = '\0';
        strncpy(YYYY, ldate + 6, 4);
        YYYY[4] = '\0';

        strncpy(hh, ldate + 11, 2);
        hh[2] = '\0';
        strncpy(mm, ldate + 14, 2);
        mm[2] = '\0';

        //then set structure tm_time
        tm_time.tm_mday = atoi(DD);
        tm_time.tm_mon = atoi(MM) - 1; //month is 0 based
        tm_time.tm_year = atoi(YYYY) - 1900; //year is 1900 based

        tm_time.tm_hour = atoi(hh); //hour is 0 based 0-23
        tm_time.tm_min = atoi(mm); //minute 0-59
        tm_time.tm_sec = 0; //no second value in L_Date, so we set to 0

        //finally, get time as long
        long_time = mktime(&tm_time);
        if (-1 == long_time)//if any error, mktime will return -1
        {
            printf("Parameter value error in L_DateToLongTime(), ldate=%s\n", ldate);
            return 0;
        } else
            return long_time * 1000;
    }

    /***************************************************************
     * Change long date to L_Date
     * Parameters:
     *	ldate: the result, if date is valid,
               or current date if the date is invalid
     *	date: long time (in milliseconds as in java)
     * Return:
        void
     ***************************************************************/
    static void fillL_Date_Alert(L_Date ldate, const ::CORBA::LongLong date) {
        CGSynchronized sync(&mutex_date);
        //L_Date is defined in header file xdydi.h
        //typedef char		L_Date[L_Date_LEN];	/* Date & time */

        if (date == 0) {
            ldate[0] = '\0';
            return;
        }

        struct tm *t;
        long ltime = date / 1000;

        // change long time into structure time (tm)
        t = localtime(&ltime);
        if (!t) {//if time error, we get a null pointer, so we use current time
            printf("Parameter value error in fillL_Date(), date=%d\n", date);
            time(&ltime);
            t = localtime(&ltime);
        }
        char buffer[L_Date_LEN];
        sprintf(buffer, "%02u/%02u/%04u %02u:%02u:%02u",
                t->tm_mday,
                t->tm_mon + 1,
                t->tm_year + 1900,
                t->tm_hour,
                t->tm_min,
                t->tm_sec);
        buffer[L_Date_LEN - 1] = '\0';

        strcpy(ldate, buffer);
    }

    static void fillL_Date(L_Date ldate, const ::CORBA::LongLong date) {
        CGSynchronized sync(&mutex_date);
        //L_Date is defined in header file xdydi.h
        //typedef char		L_Date[L_Date_LEN];	/* Date & time */

        if (date == 0) {
            ldate[0] = '\0';
            return;
        }

        struct tm *t;
        long ltime = date / 1000;

        // change long time into structure time (tm)
        t = localtime(&ltime);
        if (!t) {//if time error, we get a null pointer, so we use current time
            printf("Parameter value error in fillL_Date(), date=%d\n", date);
            time(&ltime);
            t = localtime(&ltime);
        }
        char buffer[L_Date_LEN];
        sprintf(buffer, "%02u/%02u/%04u %02u:%02u",
                t->tm_mday,
                t->tm_mon + 1,
                t->tm_year + 1900,
                t->tm_hour,
                t->tm_min);
        buffer[17] = '\0';

        strcpy(ldate, buffer);
    }

    /**********************************************************
    fill new added fields for UMH
     **********************************************************/
    void SetUMHFields(::itransport::Tech_Alarm_EMAS& alarm) {
        alarm.alarm_id = CORBA::string_dup("");
        alarm.userId = CORBA::string_dup("");
        alarm.zoneId = 0;
        //::CORBA::LongLong detectDate;
        //::CORBA::LongLong ackDate;
        //::CORBA::LongLong clearDate;
        alarm.status = CORBA::string_dup("");
        //::CORBA::String_var equipmentId;
        //::CORBA::String_var alarmCode;
        //::CORBA::String_var freeText;
        alarm.desc = CORBA::string_dup("");
        alarm.UMH_send_flag = CORBA::string_dup("");
        alarm.report_time = 0;
        alarm.work_order_priority = 0;
        alarm.reported_failure_class = CORBA::string_dup("");
        alarm.remarks = CORBA::string_dup("");
        alarm.reported_by = CORBA::string_dup("");
        alarm.caller_name = CORBA::string_dup("");
        alarm.caller_contact_no = CORBA::string_dup("");
        alarm.caller_time = 0;
        alarm.cso_name = CORBA::string_dup("");
        alarm.dup = false;
    }

    /***************************************************************
     * TT187
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_VMS_FG* header) {
        T_VMS_FG* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_TrafficMeasures* header) {
        T_TrafficMeasures* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_LaneTrafficMeasures* header) {
        T_LaneTrafficMeasures* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_PMCS* header) {
        T_PMCS* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_PastAlerts* header) {
        T_PastAlerts* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_PastAlarms* header) {
        T_PastAlarms* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_CurrentAlerts* header) {
        T_CurrentAlerts* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_CurrentAlarms* header) {
        T_CurrentAlarms* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_StatusChanges* header) {
        T_StatusChanges* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_ELS* header) {
        T_ELS* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_TID* header) {
        T_TID* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_TED* header) {
        T_TED* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_TMD* header) {
        T_TMD* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_TTD* header) {
        T_TTD* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_SCN* header) {
        T_SCN* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /***************************************************************
     * To see how many items in a linked list
     * Parameters:
     *	header: the header point to the linked list
     *
     * Return:
     *	number of the member(s) in the linked list
     ***************************************************************/
    int getCount(T_SCN_PROG* header) {
        T_SCN_PROG* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    int getCount(T_ELS_Partners* header) {
        T_ELS_Partners* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    int getCount(T_ELS_VehInfo* header) {
        T_ELS_VehInfo* next = header;
        int i = 0;
        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    /* The following functions are the implemention of EMAS Interface2*/

    /********************************************************************
     * PARAMETERS:
     * 	_beginning_date: 	- starting date/time of traffic measures data.
     * 	_Ending_date: 	- ending date/time of traffic measures data.
     *   _traffic_measure_result: 	- list of traffic measures between start
     *            date and end date
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.

     * version 6.2 seqvar[i].FlowForAllVehicles should be Flow not Flow1
     **********************************************************************/
    ::CORBA::Long OE_GetPastTrfficMeasures(
            ::CORBA::LongLong _beginning_date,
            ::CORBA::LongLong _Ending_date,
            ::itransport::EMASTrafficMeasureSeq_out _traffic_measure_result) {
        L_Date sDate;
        L_Date eDate;
        T_TrafficMeasures* header = NULL;

        fillL_Date(sDate, _beginning_date);
        fillL_Date(eDate, _Ending_date);

        //call oracle service to get data back
        printf("To call GetPastTrafficMeasures()\n");
        int ret = ::GetPastTrafficMeasures(sDate, eDate, &header);
        printf("GetPastTrafficMeasures() End\n");

        itransport::EMASTrafficMeasureSeq_var seqvar;
        seqvar = new itransport::EMASTrafficMeasureSeq;

        if (ret != SUCCESS)//failded, ret will be 0 or Oracle error code
        {
            seqvar->length(0);
            _traffic_measure_result = seqvar._retn();
            return ret;
        }

        //success, to fill returned data into seqvar

        //to get the count of measures we got from databse
        printf("To call getCount()\n");
        int count = getCount(header);
        printf("getCount() End\n");
        printf("To call seqvar->length()\n");
        seqvar->length(count);
        printf("seqvar->length() end\n");

        ::CORBA::ULong i = 0;
        T_TrafficMeasures* next = header;
        printf("To begin while()\n");
        while (next) {
            seqvar[i].LinkId = 0; //link id will be filled in OI Engine
            printf("in while(), to call L_DateToLong\n");
            seqvar[i].dateTime = L_DateToLong(next->MeasureDT); //change L_Date to long time
            printf("in while(), L_DateToLong end\n");

            printf("in while(), to call string_dup\n");
            seqvar[i].countingStation = CORBA::string_dup(next->Instance);
            printf("in while(), string_dup end\n");

            seqvar[i].FlowForAllVehicles = next->Flow;

            seqvar[i].AverageOccupancyRate = next->Rate;
            seqvar[i].AverageSpeed = next->Speed;
            seqvar[i].AverageHeadway = next->Head;
            seqvar[i].AverageDelay = next->Delay;
            seqvar[i].AverageVehicleLength = next->Length;

            seqvar[i].FlowOfClass1Vehicle = next->Flow1;
            seqvar[i].FlowOfClass2Vehicle = next->Flow2;
            seqvar[i].FlowOfClass3Vehicle = next->Flow3;
            seqvar[i].FlowOfClass4Vehicle = next->Flow4;
            seqvar[i].FlowOfClass5Vehicle = next->Flow5;
            next = next->Next;
            i++;
        }
        printf("while() end\n");

        //then we free memory from oracle service
        printf("To call FreeTrafficMeasures\n");
        FreeTrafficMeasures(header);
        printf("FreeTrafficMeasures end\n");

        //and result pass back to client
        try {
            printf("To call seqvar._retn()\n");
            _traffic_measure_result = seqvar._retn();
            printf("seqvar._retn() end\n");
        } catch (...) {
            return FAIL;
        }
        return SUCCESS;
    };

    /********************************************************************
     * PARAMETERS:
     * 	_beginning_date: 	- starting date/time of lane traffic measures data.
     * 	_Ending_date: 	- ending date/time of lane traffic measures data.
     *   _traffic_measure_result: 	- list of lane traffic measures between start
     *            date and end date
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.

     * version 1.0 TT187 update for 1 min lane traffic measure
     **********************************************************************/
    ::CORBA::Long OE_Get1MinPastLaneTrafficMeasures(
            ::CORBA::LongLong _beginning_date,
            ::CORBA::LongLong _Ending_date,
            ::itransport::EMASLaneTrafficMeasureSeq_out _traffic_measure_result) {
        L_Date sDate;
        L_Date eDate;
        T_LaneTrafficMeasures* header = NULL;

        fillL_Date(sDate, _beginning_date);
        fillL_Date(eDate, _Ending_date);

        //call oracle service to get data back
        printf("To call Get1MinPastLaneTrafficMeasures()\n");
        int ret = ::Get1MinPastLaneTrafficMeasures(sDate, eDate, &header);
        printf("Get1MinPastLaneTrafficMeasures() End\n");

        itransport::EMASLaneTrafficMeasureSeq_var seqvar;
        seqvar = new itransport::EMASLaneTrafficMeasureSeq;

        if (ret != SUCCESS)//failded, ret will be 0 or Oracle error code
        {
            seqvar->length(0);
            _traffic_measure_result = seqvar._retn();
            return ret;
        }

        //success, to fill returned data into seqvar

        //to get the count of measures we got from databse
        printf("To call getCount()\n");
        int count = getCount(header);
        printf("getCount() End\n");
        printf("To call seqvar->length()\n");
        seqvar->length(count);
        printf("seqvar->length() end\n");

        ::CORBA::ULong i = 0;
        T_LaneTrafficMeasures* next = header;
        printf("To begin while()\n");
        while (next) {
            seqvar[i].LinkId = 0; //link id will be filled in OI Engine
            printf("in while(), to call L_DateToLong\n");
            seqvar[i].dateTime = L_DateToLong(next->MeasureDT); //change L_Date to long time
            printf("in while(), L_DateToLong end\n");

            printf("in while(), to call string_dup\n");
            seqvar[i].countingStation = CORBA::string_dup(next->Instance);
            printf("in while(), string_dup end\n");

            seqvar[i].laneID = next->LaneID;
            seqvar[i].FlowForAllVehicles = next->Flow;

            seqvar[i].AverageOccupancyRate = next->Rate;
            seqvar[i].AverageSpeed = next->Speed;
            seqvar[i].AverageHeadway = next->Head;
            seqvar[i].AverageDelay = next->Delay;
            seqvar[i].AverageVehicleLength = next->Length;

            seqvar[i].FlowOfClass1Vehicle = next->Flow1;
            seqvar[i].FlowOfClass2Vehicle = next->Flow2;
            seqvar[i].FlowOfClass3Vehicle = next->Flow3;
            seqvar[i].FlowOfClass4Vehicle = next->Flow4;
            seqvar[i].FlowOfClass5Vehicle = next->Flow5;
            next = next->Next;
            i++;
        }
        printf("while() end\n");

        //then we free memory from oracle service
        printf("To call FreeLaneTrafficMeasures\n");
        FreeLaneTrafficMeasures(header);
        printf("FreeLaneTrafficMeasures end\n");

        //and result pass back to client
        try {
            printf("To call seqvar._retn()\n");
            _traffic_measure_result = seqvar._retn();
            printf("seqvar._retn() end\n");
        } catch (...) {
            return FAIL;
        }
        return SUCCESS;
    }

    /********************************************************************
     * PARAMETERS:
     * 	_beginning_date: 	- starting date/time of lane traffic measures data.
     * 	_Ending_date: 	- ending date/time of lane traffic measures data.
     *   _traffic_measure_result: 	- list of lane traffic measures between start
     *            date and end date
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.

     * version 1.0 TT187 update for 5 min lane traffic measure
     **********************************************************************/
    ::CORBA::Long OE_Get5MinPastLaneTrafficMeasures(
            ::CORBA::LongLong _beginning_date,
            ::CORBA::LongLong _Ending_date,
            ::itransport::EMASLaneTrafficMeasureSeq_out _traffic_measure_result) {
        L_Date sDate;
        L_Date eDate;
        T_LaneTrafficMeasures* header = NULL;

        fillL_Date(sDate, _beginning_date);
        fillL_Date(eDate, _Ending_date);

        //call oracle service to get data back
        printf("To call Get5MinPastLaneTrafficMeasures()\n");
        int ret = ::Get5MinPastLaneTrafficMeasures(sDate, eDate, &header);
        printf("Get5MinPastLaneTrafficMeasures() End\n");

        itransport::EMASLaneTrafficMeasureSeq_var seqvar;
        seqvar = new itransport::EMASLaneTrafficMeasureSeq;

        if (ret != SUCCESS)//failded, ret will be 0 or Oracle error code
        {
            seqvar->length(0);
            _traffic_measure_result = seqvar._retn();
            return ret;
        }

        //success, to fill returned data into seqvar

        //to get the count of measures we got from databse
        printf("To call getCount()\n");
        int count = getCount(header);
        printf("getCount() End\n");
        printf("To call seqvar->length()\n");
        seqvar->length(count);
        printf("seqvar->length() end\n");

        ::CORBA::ULong i = 0;
        T_LaneTrafficMeasures* next = header;
        printf("To begin while()\n");
        while (next) {
            seqvar[i].LinkId = 0; //link id will be filled in OI Engine
            printf("in while(), to call L_DateToLong\n");
            seqvar[i].dateTime = L_DateToLong(next->MeasureDT); //change L_Date to long time
            printf("in while(), L_DateToLong end\n");

            printf("in while(), to call string_dup\n");
            seqvar[i].countingStation = CORBA::string_dup(next->Instance);
            printf("in while(), string_dup end\n");

            seqvar[i].laneID = next->LaneID;
            seqvar[i].FlowForAllVehicles = next->Flow;

            seqvar[i].AverageOccupancyRate = next->Rate;
            seqvar[i].AverageSpeed = next->Speed;
            seqvar[i].AverageHeadway = next->Head;
            seqvar[i].AverageDelay = next->Delay;
            seqvar[i].AverageVehicleLength = next->Length;

            seqvar[i].FlowOfClass1Vehicle = next->Flow1;
            seqvar[i].FlowOfClass2Vehicle = next->Flow2;
            seqvar[i].FlowOfClass3Vehicle = next->Flow3;
            seqvar[i].FlowOfClass4Vehicle = next->Flow4;
            seqvar[i].FlowOfClass5Vehicle = next->Flow5;
            next = next->Next;
            i++;
        }
        printf("while() end\n");

        //then we free memory from oracle service
        printf("To call FreeLaneTrafficMeasures\n");
        FreeLaneTrafficMeasures(header);
        printf("FreeLaneTrafficMeasures end\n");

        //and result pass back to client
        try {
            printf("To call seqvar._retn()\n");
            _traffic_measure_result = seqvar._retn();
            printf("seqvar._retn() end\n");
        } catch (...) {
            return FAIL;
        }
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     * 	_beginning_date: 	- starting date/time of traffic measures data.
     * 	_Ending_date: 	- ending date/time of traffic measures data.
     *   _PMCS_result: 	- list of PMCS between start date and end date
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetPastPMCSMeasures(
            ::CORBA::LongLong _beginning_date,
            ::CORBA::LongLong _Ending_date,
            ::itransport::PMCSSeq_out _PMCS_result) {
        L_Date sDate;
        L_Date eDate;
        T_PMCS* header = NULL;
        //#define L_EQInst_LEN	21	/* EQ Instance len */
        //typedef char L_EQInst[L_EQInst_LEN];	/* EQ Instance */

        fillL_Date(sDate, _beginning_date);
        fillL_Date(eDate, _Ending_date);

        //to call oracle service
        int ret = GetPastPMCSMeasures(sDate, eDate, &header);

        ::itransport::PMCSSeq_var seqvar;
        seqvar = new ::itransport::PMCSSeq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _PMCS_result = seqvar._retn();
            return ret; //failed, ret is 0 or oracle error code
        }

        //success, to fill the returned data into sequence

        //see how mamny items we got from database
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_PMCS* next = header;
        while (next) {
            seqvar[i].equipmentId = CORBA::string_dup(next->Instance);
            seqvar[i].PMCSDT = L_DateToLong(next->PMCSDT);
            seqvar[i].PMCSType = next->PMCSType;
            seqvar[i].PMCSValue = next->PMCSValue;
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreePMCS(header);
        //and result pass back to client
        _PMCS_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     * 	_beginning_date: 	- starting date/time of traffic measures data.
     * 	_Ending_date: 	- ending date/time of traffic measures data.
     *   _alerts: 	- list of traffic alerts between start date and end date
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetPastTrafficAlerts(
            ::CORBA::LongLong _beginning_date,
            ::CORBA::LongLong _Ending_date,
            ::itransport::Traffic_Alert_EMAS_Seq_out _alerts) {
        L_Date sDate;
        L_Date eDate;
        T_PastAlerts* header = NULL;

        fillL_Date(sDate, _beginning_date);
        fillL_Date(eDate, _Ending_date);

        //to call oracle service
        int ret = GetPastTrafficAlerts(sDate, eDate, &header);

        ::itransport::Traffic_Alert_EMAS_Seq_var seqvar;
        seqvar = new ::itransport::Traffic_Alert_EMAS_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _alerts = seqvar._retn();
            return ret;
        }

        //success, to fill the returned data into sequence

        //see how many items we got from database
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_PastAlerts* next = header;
        while (next) {
            seqvar[i].detectDate = L_DateToLong(next->TriggerDT);
            seqvar[i].ackDate = L_DateToLong(next->AckDT);

            seqvar[i].equipmentId = CORBA::string_dup(next->Instance);
            seqvar[i].alertCode = CORBA::string_dup(next->Attribute);
            seqvar[i].alertDescription = CORBA::string_dup(next->Description);
            //next->Priority is no use for us;
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreePastAlerts(header);
        //and result pass back to client
        _alerts = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     * 	_beginning_date: 	- starting date/time of traffic measures data.
     * 	_Ending_date: 	- ending date/time of traffic measures data.
     *   _alarms: 	- list of technical alarms between start date and end date
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetPastTechnicalAlarms(
            ::CORBA::LongLong _beginning_date,
            ::CORBA::LongLong _ending_date,
            ::itransport::Tech_Alarm_EMAS_Seq_out _alarms) {
        L_Date sDate;
        L_Date eDate;
        T_PastAlarms* header = NULL;

        fillL_Date(sDate, _beginning_date);
        fillL_Date(eDate, _ending_date);

        //to call oracle service
        int ret = GetPastTechnicalAlarms(sDate, eDate, &header);

        ::itransport::Tech_Alarm_EMAS_Seq_var seqvar;
        seqvar = new ::itransport::Tech_Alarm_EMAS_Seq();

        if (ret != SUCCESS) {
            seqvar->length(0);
            _alarms = seqvar._retn();
            return ret;
        }

        //success, prepare to get the data back

        //to see how many items we got from database
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_PastAlarms* next = header;

        while (next) {
            seqvar[i].detectDate = L_DateToLong(next->TriggerDT);
            seqvar[i].ackDate = L_DateToLong(next->AckDT);
            seqvar[i].clearDate = L_DateToLong(next->DisappearDT);

            seqvar[i].equipmentId = CORBA::string_dup(next->Instance);
            seqvar[i].alarmCode = CORBA::string_dup(next->Attribute);
            seqvar[i].freeText = CORBA::string_dup(next->Description);
            SetUMHFields(seqvar[i]);
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreePastAlarms(header);
        //and result pass back to client
        _alarms = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *   _alerts: 	- list of current traffic alerts
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetCurrentAlerts(
            ::itransport::Traffic_Alert_EMAS_Seq_out _alerts) {
        T_CurrentAlerts* header = NULL;

        LOG_DEBUG1("Calling oracle service ...\n");
        //to call oracle service
        int ret = GetCurrentAlerts(&header);
        LOG_DEBUG1("Returned from calling oracle service with %d.\n", ret);

        ::itransport::Traffic_Alert_EMAS_Seq_var seqvar;
        seqvar = new ::itransport::Traffic_Alert_EMAS_Seq;

        LOG_DEBUG1("Checking returned result ...\n");
        if (ret != SUCCESS) {
            seqvar->length(0);
            _alerts = seqvar._retn();
            LOG_DEBUG1("Return nothing to OIE\n");
            return ret;
        }

        //successed, ready to retrieve data

        LOG_DEBUG1("Checking item count ...\n");
        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);
        LOG_DEBUG1("Item count is %d.\n", count);

        LOG_DEBUG1("Preparing data for OIE ...\n");
        CORBA::ULong i = 0;
        T_CurrentAlerts* next = header;
        while (next) {
            seqvar[i].detectDate = L_DateToLong_Alert(next->AlertDT);
            seqvar[i].ackDate = 0; //no ack date in next

            seqvar[i].equipmentId = CORBA::string_dup(next->Instance);
            seqvar[i].alertCode = CORBA::string_dup(next->Attribute);
            seqvar[i].alertDescription = CORBA::string_dup(next->Description);
            //next->Priority is no use for us;
            next = next->Next;
            i++;
        }
        LOG_DEBUG1("Data ready for OIE.\n");
        //then we free memory from oracle service
        LOG_DEBUG1("Freeing up alert data ...\n");
        FreeCurrentAlerts(header);
        //and result pass back to client
        _alerts = seqvar._retn();
        LOG_DEBUG1("Done getting current alert.\n");
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *   _alarms: 	- list of current technical alarms
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/

    ::CORBA::Long OE_GetCurrentAlarms(
            ::itransport::Tech_Alarm_EMAS_Seq_out _alarms) {
        T_CurrentAlarms* header = NULL;

        //to call oracle service
        int ret = GetCurrentAlarms(&header);

        ::itransport::Tech_Alarm_EMAS_Seq_var seqvar;
        seqvar = new ::itransport::Tech_Alarm_EMAS_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _alarms = seqvar._retn();
            return ret;
        }

        //success, to get data back

        //see how many items we got from database
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_CurrentAlarms* next = header;

        while (next) {
            seqvar[i].detectDate = L_DateToLong(next->TriggerDT);
            seqvar[i].ackDate = L_DateToLong(next->AckDT);
            seqvar[i].clearDate = L_DateToLong(next->DisappearDT);

            seqvar[i].equipmentId = CORBA::string_dup(next->Instance);
            seqvar[i].alarmCode = CORBA::string_dup(next->Attribute);
            seqvar[i].freeText = CORBA::string_dup(next->Description);

            SetUMHFields(seqvar[i]);
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeCurrentAlarms(header);
        //and result pass back to client
        _alarms = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     * 	_beginning_date: 	- starting date/time of traffic measures data.
     * 	_Ending_date: 	- ending date/time of traffic measures data.
     *   _status_result: 	- list of status change between start date and end date
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetPastStatusChanges(
            ::CORBA::LongLong _beginning_date,
            ::CORBA::LongLong _ending_date,
            ::itransport::SatusChangeSeq_out _status_result) {
        L_Date sDate;
        L_Date eDate;
        T_StatusChanges* header = NULL;

        fillL_Date(sDate, _beginning_date);
        fillL_Date(eDate, _ending_date);

        //to call oracle service
        int ret = GetPastStatusChanges(sDate, eDate, &header);

        ::itransport::SatusChangeSeq_var seqvar;
        seqvar = new ::itransport::SatusChangeSeq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _status_result = seqvar._retn();
            return ret;
        }

        //success

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_StatusChanges* next = header;
        while (next) {
            seqvar[i].ChangeDT = L_DateToLong(next->ChangeDT);

            seqvar[i].equipmentId = CORBA::string_dup(next->Instance);
            seqvar[i].Attr = CORBA::string_dup(next->Attribute);
            seqvar[i].Description = CORBA::string_dup(next->Description);
            next = next->Next;
            i++;
        }

        //free memory from oracle service
        FreeStatusChanges(header);
        //and result pass back to client
        _status_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * Copy EMAS els main to OI els main
     * PARAMETERS:
     *   _ELS: -the els to create
     *
     * RETURN:
     * 	success:	Return the new ELS_NUM.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    void copyELSMain(itransport::T_ELS& _ELS, const T_ELS els) {
        _ELS.ELSID = els.ELSID;
        _ELS.Detector = els.Detector;
        _ELS.OtherDetector = CORBA::string_dup(els.OtherDetector);

        _ELS.Direction = els.Direction;

        _ELS.StartDT = L_DateToLong(els.StartDT);
        _ELS.EndDT = L_DateToLong(els.EndDT);

        _ELS.UpstreamRP = els.UpstreamRP;
        _ELS.DownstreamRP = els.DownstreamRP;

        _ELS.Comment = CORBA::string_dup(els.Comments);

        _ELS.SHDir1 = els.SHD1;
        _ELS.Lane1Dir1 = els.L1D1;
        _ELS.Lane2Dir1 = els.L2D1;
        _ELS.Lane3Dir1 = els.L3D1;
        _ELS.Lane4Dir1 = els.L4D1;
        _ELS.Lane5Dir1 = els.L5D1;
        _ELS.Lane6Dir1 = els.L6D1;
        _ELS.Lane7Dir1 = els.L7D1;
        _ELS.SHDir2 = els.SHD2;
        _ELS.Lane1Dir2 = els.L1D2;
        _ELS.Lane2Dir2 = els.L2D2;
        _ELS.Lane3Dir2 = els.L3D2;
        _ELS.Lane4Dir2 = els.L4D2;
        _ELS.Lane5Dir2 = els.L5D2;
        _ELS.Lane6Dir2 = els.L6D2;
        _ELS.Lane7Dir2 = els.L7D2;

        _ELS.EventType = els.EventType;
        _ELS.EventQualif = els.EventQualif;
        _ELS.ExCode = els.ExCode;
        _ELS.CauseELS = els.CauseELS;
        _ELS.LocType = els.LocType;

        _ELS.LocEquip = CORBA::string_dup(els.LocEquip);
        _ELS.LocCode = CORBA::string_dup(els.LocCode);

        _ELS.Simulated = els.Simulated;

        _ELS.CaptureImage = CORBA::string_dup(els.ImageCaptured);
        _ELS.PTZ = CORBA::string_dup(els.PTZ);

        _ELS.Zone_ID = els.Zone_ID;
        _ELS.IR_ID = els.IR_ID;
        _ELS.St_Pt_X = els.St_Pt_X;
        _ELS.St_Pt_Y = els.St_Pt_Y;
        _ELS.End_Pt_X = els.End_Pt_X;
        _ELS.End_Pt_Y = els.End_Pt_Y;

        _ELS.KBUpstreamRP = els.KBUpstreamRP;
        _ELS.KBDownstreamRP = els.KBDownstreamRP;

    }

    /***************************************************************
     * Copy OI els main to EMAS els main
     * PARAMETERS:
     *   _ELS: -the els to create
     *
     * RETURN:
     * 	success:	Return the new ELS_NUM.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    void copyELSMain(T_ELS& els, const itransport::T_ELS& _ELS) {
        els.ELSID = _ELS.ELSID;
        els.Detector = _ELS.Detector;
        strncpy(els.OtherDetector, (const char*) _ELS.OtherDetector, 32);
        els.OtherDetector[32] = '\0';

        els.Direction = _ELS.Direction;

        fillL_Date(els.StartDT, _ELS.StartDT);
        fillL_Date(els.EndDT, _ELS.EndDT);

        els.UpstreamRP = _ELS.UpstreamRP;
        els.DownstreamRP = _ELS.DownstreamRP;

        //strncpy(els.Comments,_ELS.Comment,500);
        //els.Comments[500]='\0';
        strncpy(els.Comments, _ELS.Comment, 2000);
        els.Comments[2000] = '\0';

        els.SHD1 = _ELS.SHDir1;
        els.L1D1 = _ELS.Lane1Dir1;
        els.L2D1 = _ELS.Lane2Dir1;
        els.L3D1 = _ELS.Lane3Dir1;
        els.L4D1 = _ELS.Lane4Dir1;
        els.L5D1 = _ELS.Lane5Dir1;
        els.L6D1 = _ELS.Lane6Dir1;
        els.L7D1 = _ELS.Lane7Dir1;
        els.SHD2 = _ELS.SHDir2;
        els.L1D2 = _ELS.Lane1Dir2;
        els.L2D2 = _ELS.Lane2Dir2;
        els.L3D2 = _ELS.Lane3Dir2;
        els.L4D2 = _ELS.Lane4Dir2;
        els.L5D2 = _ELS.Lane5Dir2;
        els.L6D2 = _ELS.Lane6Dir2;
        els.L7D2 = _ELS.Lane7Dir2;

        els.EventType = _ELS.EventType;
        els.EventQualif = _ELS.EventQualif;
        els.ExCode = _ELS.ExCode;
        els.CauseELS = _ELS.CauseELS;
        els.LocType = _ELS.LocType;

        strncpy(els.LocEquip, _ELS.LocEquip, 15);
        els.LocEquip[15] = '\0';
        strncpy(els.LocCode, _ELS.LocCode, 15);
        els.LocCode[15] = '\0';

        els.Simulated = _ELS.Simulated;

        strncpy(els.ImageCaptured, _ELS.CaptureImage, 20);
        els.ImageCaptured[20] = '\0';

        strncpy(els.PTZ, _ELS.PTZ, 15);
        els.PTZ[15] = '\0';

        els.Zone_ID = _ELS.Zone_ID;
        els.IR_ID = _ELS.IR_ID;
        els.St_Pt_X = _ELS.St_Pt_X;
        els.St_Pt_Y = _ELS.St_Pt_Y;
        els.End_Pt_X = _ELS.End_Pt_X;
        els.End_Pt_Y = _ELS.End_Pt_Y;

        els.KBUpstreamRP = _ELS.KBUpstreamRP;
        els.KBDownstreamRP = _ELS.KBDownstreamRP;


    }

    void copyELSPartners(itransport::T_ELS_Partner_Seq& p, T_ELS_Partners* partners) {
        CORBA::LongLong i = 0;
        T_ELS_Partners* next = partners;

        while (next) {
            p[i].ELSID = next->ELSID;
            p[i].Type = next->Type;

            p[i].Vehicle = CORBA::string_dup(next->Vehicle);
            p[i].Name = CORBA::string_dup(next->Name);

            p[i].NotifyDT = L_DateToLong(next->NotifyDT);
            p[i].ArriveDT = L_DateToLong(next->ArriveDT);
            p[i].DepartDT = L_DateToLong(next->DepartDT);
            next = next->Next;
            i++;
        }
    }

    void copyELSPartners(T_ELS_Partners* partners,
            const itransport::T_ELS_Partner_Seq p, int count) {
        CORBA::LongLong i = 0;
        if (count < 1)
            return;

        //copy first element
        partners[i].ELSID = p[i].ELSID;
        partners[i].Type = p[i].Type;

        strncpy(partners[i].Vehicle, (const char*) p[i].Vehicle, 10);
        partners[i].Vehicle[10] = '\0';
        strncpy(partners[i].Name, (const char*) p[i].Name, 50);
        partners[i].Name[50] = '\0';

        fillL_Date(partners[i].NotifyDT, p[i].NotifyDT);
        fillL_Date(partners[i].ArriveDT, p[i].ArriveDT);
        fillL_Date(partners[i].DepartDT, p[i].DepartDT);
        partners[i].Next = NULL;

        //then copy other elements
        for (i = 1; i < count; i++) {
            partners[i].ELSID = p[i].ELSID;
            partners[i].Type = p[i].Type;

            strncpy(partners[i].Vehicle, (const char*) p[i].Vehicle, 10);
            partners[i].Vehicle[10] = '\0';
            strncpy(partners[i].Name, (const char*) p[i].Name, 50);
            partners[i].Name[50] = '\0';

            fillL_Date(partners[i].NotifyDT, p[i].NotifyDT);
            fillL_Date(partners[i].ArriveDT, p[i].ArriveDT);
            fillL_Date(partners[i].DepartDT, p[i].DepartDT);
            partners[i - 1].Next = &partners[i];
        }
        //terminate the linked list
        partners[count - 1].Next = NULL;
    }

    void copyELSVehInfo(itransport::T_ELS_VehInfo_Seq& v, T_ELS_VehInfo* vinfo) {
        CORBA::LongLong i = 0;
        T_ELS_VehInfo* next = vinfo;

        while (next) {
            v[i].ELSID = next->ELSID;
            v[i].VehNotifyDT = L_DateToLong(next->VehNotify);
            v[i].VehArriveDT = L_DateToLong(next->VehArrive);
            v[i].VehDepartureDT = L_DateToLong(next->VehDepart);

            v[i].VehOfficerName = CORBA::string_dup(next->VehOffname);
            v[i].VehIDTowed = CORBA::string_dup(next->VehIdTowed);
            v[i].VehIDTowing = CORBA::string_dup(next->VehIdTowing);

            v[i].VehCatTowed = next->VehCatTowed;
            v[i].VehCatTowing = next->VehCatTowing;

            v[i].VehTowingCom = CORBA::string_dup(next->VehTowingCom);
            v[i].VehEMASTCReport = CORBA::string_dup(next->VehEmasTCReport);
            v[i].VehCPBLLOT = CORBA::string_dup(next->VehCPBLLOT);

            v[i].VehTowingType = next->VehTowingType;
            next = next->Next;
            i++;
        }
    }

    void copyELSVehInfo(T_ELS_VehInfo* vinfo,
            const itransport::T_ELS_VehInfo_Seq v, int count) {
        CORBA::LongLong i = 0;
        if (count < 1)
            return;
        //copy first element
        vinfo[i].ELSID = v[i].ELSID;
        fillL_Date(vinfo[i].VehNotify, v[i].VehNotifyDT);
        fillL_Date(vinfo[i].VehArrive, v[i].VehArriveDT);
        fillL_Date(vinfo[i].VehDepart, v[i].VehDepartureDT);

        strncpy(vinfo[i].VehOffname, v[i].VehOfficerName, 50);
        vinfo[i].VehOffname[50] = '\0';

        strncpy(vinfo[i].VehIdTowed, v[i].VehIDTowed, 10);
        vinfo[i].VehIdTowed[10] = '\0';

        strncpy(vinfo[i].VehIdTowing, v[i].VehIDTowing, 10);
        vinfo[i].VehIdTowing[10] = '\0';

        vinfo[i].VehCatTowed = v[i].VehCatTowed;
        vinfo[i].VehCatTowing = v[i].VehCatTowing;

        //strncpy(vinfo[i].VehTowingCom,v[i].VehTowingCom,20);
        //vinfo[i].VehTowingCom[20]='\0';

        //strncpy(vinfo[i].VehEmasTCReport,v[i].VehEMASTCReport,10);
        //vinfo[i].VehEmasTCReport[10]='\0';

        //strncpy(vinfo[i].VehCPBLLOT,v[i].VehCPBLLOT,36);
        //vinfo[i].VehCPBLLOT[36]='\0';

        strncpy(vinfo[i].VehTowingCom, v[i].VehTowingCom, 30);
        vinfo[i].VehTowingCom[30] = '\0';

        strncpy(vinfo[i].VehEmasTCReport, v[i].VehEMASTCReport, 10);
        vinfo[i].VehEmasTCReport[10] = '\0';

        strncpy(vinfo[i].VehCPBLLOT, v[i].VehCPBLLOT, 100);
        vinfo[i].VehCPBLLOT[100] = '\0';

        vinfo[i].VehTowingType = v[i].VehTowingType;
        vinfo[i].Next = NULL;
        //then copy other elements
        for (i = 1; i < count; i++) {
            vinfo[i].ELSID = v[i].ELSID;
            fillL_Date(vinfo[i].VehNotify, v[i].VehNotifyDT);
            fillL_Date(vinfo[i].VehArrive, v[i].VehArriveDT);
            fillL_Date(vinfo[i].VehDepart, v[i].VehDepartureDT);

            strncpy(vinfo[i].VehOffname, v[i].VehOfficerName, 50);
            vinfo[i].VehOffname[50] = '\0';

            strncpy(vinfo[i].VehIdTowed, v[i].VehIDTowed, 10);
            vinfo[i].VehIdTowed[10] = '\0';

            strncpy(vinfo[i].VehIdTowing, v[i].VehIDTowing, 10);
            vinfo[i].VehIdTowing[10] = '\0';

            vinfo[i].VehCatTowed = v[i].VehCatTowed;
            vinfo[i].VehCatTowing = v[i].VehCatTowing;

            //strncpy(vinfo[i].VehTowingCom,v[i].VehTowingCom,20);
            //vinfo[i].VehTowingCom[20]='\0';

            //strncpy(vinfo[i].VehEmasTCReport,v[i].VehEMASTCReport,10);
            //vinfo[i].VehEmasTCReport[10]='\0';

            //strncpy(vinfo[i].VehCPBLLOT,v[i].VehCPBLLOT,36);
            //vinfo[i].VehCPBLLOT[36]='\0';

            strncpy(vinfo[i].VehTowingCom, v[i].VehTowingCom, 30);
            vinfo[i].VehTowingCom[30] = '\0';

            strncpy(vinfo[i].VehEmasTCReport, v[i].VehEMASTCReport, 10);
            vinfo[i].VehEmasTCReport[10] = '\0';

            strncpy(vinfo[i].VehCPBLLOT, v[i].VehCPBLLOT, 100);
            vinfo[i].VehCPBLLOT[100] = '\0';

            vinfo[i].VehTowingType = v[i].VehTowingType;
            vinfo[i - 1].Next = &vinfo[i];
        }
        //terminate the linked list
        vinfo[count - 1].Next = NULL;
    }

    void copyAcc(itransport::T_ELS_Accident& val, const T_ELS_Accident* acc) {
        val.ELSID = acc->ELSID;
        val.RoadState = acc->RoadState;
        val.AccType = acc->AccType;

        val.AccTypeOther = CORBA::string_dup(acc->AccTypeOther);


        val.NumKilled = acc->NumKilled;
        val.NumSeriousInjury = acc->NumSeriousInjury;
        val.NumSlightInjury = acc->NumSlightInjury;

        val.DamageGov = CORBA::string_dup(acc->DamageGov);
        val.AccDangerType = acc->AccDangerType;

        val.AccDangerOTher = CORBA::string_dup(acc->AccDangerOther);
        val.DTRemShd = L_DateToLong(acc->DTRemShd);
    }

    void copyAcc(T_ELS_Accident* acc, const itransport::T_ELS_Accident val) {
        acc->ELSID = val.ELSID;
        acc->RoadState = val.RoadState;
        acc->AccType = val.AccType;

        strncpy(acc->AccTypeOther, val.AccTypeOther, 20);
        acc->AccTypeOther[20] = '\0';

        acc->NumKilled = val.NumKilled;
        acc->NumSeriousInjury = val.NumSeriousInjury;
        acc->NumSlightInjury = val.NumSlightInjury;

        strncpy(acc->DamageGov, val.DamageGov, 50);
        acc->DamageGov[50] = '\0';

        acc->AccDangerType = val.AccDangerType;

        strncpy(acc->AccDangerOther, val.AccDangerOTher, 50);
        acc->AccDangerOther[50] = '\0';

        fillL_Date(acc->DTRemShd, val.DTRemShd);
    }

    T_ELS_Accident* getAcc(::CORBA::Any elstype) {
        itransport::T_ELS_Accident val;
        T_ELS_Accident* acc = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            acc = new T_ELS_Accident();
            copyAcc(acc, val);
        }
        return acc;
    }

    void copyRoadwork(itransport::T_ELS_Roadwork& val, const T_ELS_Roadwork* rw) {
        val.ELSID = rw->ELSID;
        val.Permit = CORBA::string_dup(rw->Permit);
        val.Contractor = CORBA::string_dup(rw->Contractor);
        val.Supervisor = CORBA::string_dup(rw->Supervisor);
        val.Handphone = CORBA::string_dup(rw->Handphone);

        val.RoadworkType = rw->RoadworkType;

        val.MaintComment = CORBA::string_dup(rw->MaintComment);
        val.RepairComment = CORBA::string_dup(rw->RepairComment);
        val.TypeOther = CORBA::string_dup(rw->TypeOther);
    }

    void copyRoadwork(T_ELS_Roadwork* rw, const itransport::T_ELS_Roadwork val) {
        rw->ELSID = val.ELSID;
        strncpy(rw->Permit, val.Permit, 20);
        rw->Permit[20] = '\0';
        strncpy(rw->Contractor, val.Contractor, 50);
        rw->Contractor[50] = '\0';
        strncpy(rw->Supervisor, val.Supervisor, 50);
        rw->Supervisor[50] = '\0';
        strncpy(rw->Handphone, val.Handphone, 10);
        rw->Handphone[10] = '\0';

        rw->RoadworkType = val.RoadworkType;

        strncpy(rw->MaintComment, val.MaintComment, 50);
        rw->MaintComment[50] = '\0';
        strncpy(rw->RepairComment, val.RepairComment, 50);
        rw->RepairComment[50] = '\0';
        strncpy(rw->TypeOther, val.TypeOther, 50);
        rw->TypeOther[50] = '\0';
    }

    T_ELS_Roadwork* getRoadwork(::CORBA::Any elstype) {
        itransport::T_ELS_Roadwork val;
        T_ELS_Roadwork* rw = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            rw = new T_ELS_Roadwork();
            copyRoadwork(rw, val);
        }
        return rw;
    }

    void copyBreakdown(itransport::T_ELS_VehicleBreakdown& val, const T_ELS_VehicleBreakdown* vb) {
        val.ELSID = vb->ELSID;
        val.BreakType = vb->BreakType;

        val.BreakTypeOther = CORBA::string_dup(vb->BreakTypeOther);

        val.DangerType = vb->DangerType;

        val.DangerTypeOther = CORBA::string_dup(vb->DangerTypeOther);
        val.DamageVeh = CORBA::string_dup(vb->DamageVeh);
        val.DTRemShd = L_DateToLong(vb->DTRemShd);
    }

    void copyBreakdown(T_ELS_VehicleBreakdown* vb, const itransport::T_ELS_VehicleBreakdown val) {
        vb->ELSID = val.ELSID;
        vb->BreakType = val.BreakType;

        strncpy(vb->BreakTypeOther, val.BreakTypeOther, 50);
        vb->BreakTypeOther[50] = '\0';

        vb->DangerType = val.DangerType;

        strncpy(vb->DangerTypeOther, val.DangerTypeOther, 50);
        vb->DangerTypeOther[50] = '\0';
        strncpy(vb->DamageVeh, val.DamageVeh, 50);
        vb->DamageVeh[50] = '\0';

        fillL_Date(vb->DTRemShd, val.DTRemShd);
    }

    T_ELS_VehicleBreakdown* getVBreakdown(::CORBA::Any elstype) {
        itransport::T_ELS_VehicleBreakdown val;
        T_ELS_VehicleBreakdown* vb = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            vb = new T_ELS_VehicleBreakdown();
            copyBreakdown(vb, val);
        }
        return vb;
    }

    void copyUVehicle(itransport::T_ELS_UnattendedVehicle& val, const T_ELS_UnattendedVehicle* uv) {
        val.ELSID = uv->ELSID;
        val.Valuables = CORBA::string_dup(uv->Valuables);

        val.Clearance = uv->Clearance;
        val.TPID = CORBA::string_dup(uv->TPID);

        val.DangerType = uv->DangerType;

        val.DangerTypeOther = CORBA::string_dup(uv->DangerTypeOther);
        val.Others = CORBA::string_dup(uv->Others);
        val.DamGov = CORBA::string_dup(uv->DamGov);

        val.DTRemShd = L_DateToLong(uv->DTRemShd);
    }

    void copyUVehicle(T_ELS_UnattendedVehicle* uv, const itransport::T_ELS_UnattendedVehicle val) {
        uv->ELSID = val.ELSID;
        strncpy(uv->Valuables, val.Valuables, 50);
        uv->Valuables[50] = '\0';

        uv->Clearance = val.Clearance;

        strncpy(uv->TPID, val.TPID, 50);
        uv->TPID[50] = '\0';

        uv->DangerType = val.DangerType;

        strncpy(uv->DangerTypeOther, val.DangerTypeOther, 50);
        uv->DangerTypeOther[50] = '\0';
        strncpy(uv->Others, val.Others, 50);
        uv->Others[50] = '\0';
        strncpy(uv->DamGov, val.DamGov, 50);
        uv->DamGov[50] = '\0';

        fillL_Date(uv->DTRemShd, val.DTRemShd);
    }

    T_ELS_UnattendedVehicle* getUVehicle(::CORBA::Any elstype) {
        itransport::T_ELS_UnattendedVehicle val;
        T_ELS_UnattendedVehicle* uv = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            uv = new T_ELS_UnattendedVehicle();
            copyUVehicle(uv, val);
        }
        return uv;
    }

    void copyWeather(itransport::T_ELS_Weather& val, const T_ELS_Weather* we) {
        val.ELSID = we->ELSID;
        val.Condition = we->Condition;
        val.Event = we->Event;
        val.Opinion = we->Opinion;
        val.Visibility = we->Visibility;
    }

    void copyWeather(T_ELS_Weather* we, const itransport::T_ELS_Weather val) {
        we->ELSID = val.ELSID;
        we->Condition = val.Condition;
        we->Event = val.Event;
        we->Opinion = val.Opinion;
        we->Visibility = val.Visibility;
    }

    T_ELS_Weather* getWeather(::CORBA::Any elstype) {
        itransport::T_ELS_Weather val;
        T_ELS_Weather* we = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            we = new T_ELS_Weather();
            copyWeather(we, val);
        }
        return we;
    }

    void copyObstacle(itransport::T_ELS_Obstacle& val, const T_ELS_Obstacle* ob) {
        val.ELSID = ob->ELSID;
        val.ObjectType = ob->ObjectType;
        val.RemovalDT = L_DateToLong(ob->RemovalDT);
        val.Other = CORBA::string_dup(ob->Other);
    }

    void copyObstacle(T_ELS_Obstacle* ob, const itransport::T_ELS_Obstacle val) {
        ob->ELSID = val.ELSID;
        ob->ObjectType = val.ObjectType;
        fillL_Date(ob->RemovalDT, val.RemovalDT);
        strncpy(ob->Other, val.Other, 50);
        ob->Other[50] = '\0';
    }

    T_ELS_Obstacle* getObstacle(::CORBA::Any elstype) {
        itransport::T_ELS_Obstacle val;
        T_ELS_Obstacle* ob = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            ob = new T_ELS_Obstacle();
            copyObstacle(ob, val);
        }
        return ob;
    }

    void copySlowTraffic(itransport::T_ELS_SlowTraffic& val, const T_ELS_SlowTraffic* st) {
        val.ELSID = st->ELSID;
        val.TrafficState = st->TrafficState;
        val.CongestionLength = st->CongestionLength;
    }

    void copySlowTraffic(T_ELS_SlowTraffic* st, const itransport::T_ELS_SlowTraffic val) {
        st->ELSID = val.ELSID;
        st->TrafficState = val.TrafficState;
        st->CongestionLength = val.CongestionLength;
    }

    T_ELS_SlowTraffic* getSlowTraffic(::CORBA::Any elstype) {
        itransport::T_ELS_SlowTraffic val;
        T_ELS_SlowTraffic* st = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            st = new T_ELS_SlowTraffic();
            copySlowTraffic(st, val);
        }
        return st;
    }

    T_ELS_Roadblock* getRoadblock(::CORBA::Any elstype) {
        itransport::T_ELS_Roadblock val;
        T_ELS_Roadblock* rb = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            rb = new T_ELS_Roadblock();
            rb->ELSID = val.ELSID;
        }
        return rb;
    }

    T_ELS_Misc* getMisc(::CORBA::Any elstype) {
        itransport::T_ELS_Misc val;
        T_ELS_Misc* mi = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            mi = new T_ELS_Misc();
            mi->ELSID = val.ELSID;
        }
        return mi;
    }

    T_ELS_Diversion* getDiversion(::CORBA::Any elstype) {
        itransport::T_ELS_Diversion val;
        T_ELS_Diversion* di = NULL;
        if (::itransport::_extract_from_any(elstype, val)) {
            di = new T_ELS_Diversion();
            di->ELSID = val.ELSID;
        }
        return di;
    }

    void* extractELSDetailFromAny(::CORBA::Any elstype, int type) {
        //to extract els detail from any
        switch (type) {
            case TYPE_Accident:
                return getAcc(elstype);
                break;
            case TYPE_RoadWork:
                return getRoadwork(elstype);
                break;
            case TYPE_VehicleBreakdown:
                return getVBreakdown(elstype);
                break;
            case TYPE_Weather:
                return getWeather(elstype);
                break;
            case TYPE_Obstacle:
                return getObstacle(elstype);
                break;
            case TYPE_RoadBlock:
                return getRoadblock(elstype);
                break;
            case TYPE_SlowTraffic:
                return getSlowTraffic(elstype);
                break;
            case TYPE_Miscellaneous:
                return getMisc(elstype);
                break;
            case TYPE_Diversion:
                return getDiversion(elstype);
                break;
            case TYPE_UnattendedVehicle:
                return getUVehicle(elstype);
                break;
            default:
                printf("Wrong els event type, type=%d, set els.Detail to be null", type);
                return NULL;
        }//switch
    }

    ::CORBA::Long OE_ELS_Creation(const itransport::T_ELS& _ELS) {
        T_ELS els;

        //copy main els
        copyELSMain(els, _ELS);

        //copy Partners field
        int nPartners = _ELS.Partners.length(); //the number of partners
        if (nPartners > 0) {
            els.Partners = new T_ELS_Partners[nPartners];
            copyELSPartners(els.Partners, _ELS.Partners, nPartners);
        } else
            els.Partners = NULL;

        //copy VehInfo field
        int nVehInfo = _ELS.Vehicles.length();
        if (nVehInfo > 0) {
            els.Vehicles = new T_ELS_VehInfo[nVehInfo];
            copyELSVehInfo(els.Vehicles, _ELS.Vehicles, nVehInfo);
        } else
            els.Vehicles = NULL;

        //to get els detail from any
        els.Detail = extractELSDetailFromAny(_ELS.els_type, _ELS.EventType);

        //we only pass one els at one time
        els.Next = NULL;

        int ret = InsertNewELS(&els);

        //free memory before return
        if (els.Partners != NULL)
            delete []els.Partners;
        if (els.Vehicles != NULL)
            delete []els.Vehicles;
        delete els.Detail;

        return (::CORBA::Long)ret;
    };

    /***************************************************************
     * PARAMETERS:
     * ELS_Number: -the number of the els to be deleted
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_ELS_Deletion(::CORBA::LongLong ELS_Number) {
        long els_id = ELS_Number;

        return DeleteELS(els_id);
    }

    /***************************************************************
     * PARAMETERS:
     * 	_beginning_date: 	- starting date/time of traffic measures data.
     * 	_Ending_date: 	- ending date/time of traffic measures data.
     *   _T_ELS_Sequence: 	- list of els between start date and end date
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    void insertELSDetailIntoAny(CORBA::Any& any, const void* detail, int type) {
        //according to EventType we got, different els types
        //need to be initialized.
        switch (type) {
            case TYPE_Accident:
            {
                itransport::T_ELS_Accident acc;
                copyAcc(acc, (T_ELS_Accident*) (detail));
                itransport::_insert_into_any(any, acc);
            }
                break;
            case TYPE_RoadWork:
            {
                itransport::T_ELS_Roadwork rw;
                copyRoadwork(rw, (T_ELS_Roadwork*) (detail));
                itransport::_insert_into_any(any, rw);
            }
                break;
            case TYPE_VehicleBreakdown:
            {
                itransport::T_ELS_VehicleBreakdown vb;
                copyBreakdown(vb, (T_ELS_VehicleBreakdown*) (detail));
                itransport::_insert_into_any(any, vb);
            }
                break;
            case TYPE_Weather:
            {
                itransport::T_ELS_Weather we;
                copyWeather(we, (T_ELS_Weather*) (detail));
                itransport::_insert_into_any(any, we);
            }
                break;
            case TYPE_Obstacle:
            {
                itransport::T_ELS_Obstacle ob;
                copyObstacle(ob, (T_ELS_Obstacle*) (detail));
                itransport::_insert_into_any(any, ob);
            }
                break;
            case TYPE_RoadBlock:
            {
                itransport::T_ELS_Roadblock rb;
                rb.ELSID = ((T_ELS_Roadblock*) detail)->ELSID;
                itransport::_insert_into_any(any, rb);
            }
                break;
            case TYPE_SlowTraffic:
            {
                itransport::T_ELS_SlowTraffic st;
                copySlowTraffic(st, (T_ELS_SlowTraffic*) (detail));
                itransport::_insert_into_any(any, st);
            }
                break;
            case TYPE_Miscellaneous:
            {
                itransport::T_ELS_Misc mi;
                mi.ELSID = ((T_ELS_Misc*) detail)->ELSID;
                itransport::_insert_into_any(any, mi);
            }
                break;
            case TYPE_Diversion:
            {
                itransport::T_ELS_Diversion di;
                di.ELSID = ((T_ELS_Diversion*) detail)->ELSID;
                itransport::_insert_into_any(any, di);
            }
                break;
            case TYPE_UnattendedVehicle:
            {
                itransport::T_ELS_UnattendedVehicle uv;
                copyUVehicle(uv, (T_ELS_UnattendedVehicle*) (detail));
                itransport::_insert_into_any(any, uv);
            }
                break;
            default:
                printf("Wrong els event type, type=%d", type);
        }//switch
    }

    ::CORBA::Long OE_GetPastAndCurrentELS(
            ::CORBA::LongLong StartDate, ::CORBA::LongLong EndDate,
            ::itransport::T_ELS_Seq_out _T_ELS_Sequence) {
        L_Date sDate;
        L_Date eDate;
        T_ELS* header = NULL;
        CORBA::ULong i = 0;
        //printf("before sync\n");
        //CGSynchronized z(&mutex);
        //printf("after sync, before sleep\n");
        //cgSleep(4000);
        //printf("after sleep\n");
        fillL_Date(sDate, StartDate);
        fillL_Date(eDate, EndDate);

        //to call oracle service
        int ret = GetPastAndCurrentELS(sDate, eDate, &header);

        itransport::T_ELS_Seq_var seqvar;
        seqvar = new itransport::T_ELS_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _T_ELS_Sequence = seqvar._retn();
            return ret; //failed
        }

        //success

        //to see how many items we got from database
        int count = getCount(header);
        seqvar->length(count); //set length of the sequence

        T_ELS* next = header;
        while (next) {
            copyELSMain(seqvar[i], *next);

            //see how many partners in the els structure
            int partnerNum = getCount(next->Partners);
            //allocate memory for partners
            //seqvar[i].Partners=new itransport::T_ELS_Partner_Seq;
            seqvar[i].Partners.length(partnerNum);
            copyELSPartners(seqvar[i].Partners, next->Partners);

            //see how many vehicles in the els structure
            int vehiclesNum = getCount(next->Vehicles);
            //allocate memory for vehicles
            //seqvar[i].Vehicles=new itransport::T_ELS_VehInfo_Seq;
            seqvar[i].Vehicles.length(vehiclesNum);
            copyELSVehInfo(seqvar[i].Vehicles, next->Vehicles);

            insertELSDetailIntoAny(seqvar[i].els_type, next->Detail, next->EventType);
            next = next->Next;
            i++;
        }
        //then we free memory from oracle service
        FreeELS(header);
        //and result pass back to client
        _T_ELS_Sequence = seqvar._retn(); //passback as out parameter
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *	_ELSID: - number of the els to be get
     *   T_ELS_Seq_out: 	- list of els
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetELS(::CORBA::Long _ELSID,
            ::itransport::T_ELS_out _ELS_result) {
        long els_id = _ELSID;
        T_ELS* header = NULL;

        //to call oracle service
        int ret = GetELS(els_id, &header);

        itransport::T_ELS_var elsvar;
        elsvar = new itransport::T_ELS;

        if (ret != SUCCESS) {
            elsvar->Partners.length(0);
            elsvar->Vehicles.length(0);
            _ELS_result = elsvar._retn();
            return ret;
        }

        //success

        int i = 0;
        //copy els main part
        copyELSMain(elsvar, *header);

        //see how many partners in the els structure
        int partnerNum = getCount(header->Partners);
        elsvar->Partners.length(partnerNum);
        copyELSPartners(elsvar->Partners, header->Partners);

        //see how many vehicles in the els structure
        int vehiclesNum = getCount(header->Vehicles);
        elsvar->Vehicles.length(vehiclesNum);
        copyELSVehInfo(elsvar->Vehicles, header->Vehicles);

        //get detail of this els
        insertELSDetailIntoAny(elsvar->els_type, header->Detail, header->EventType);

        //then we free memory from oracle service
        FreeELS(header);
        //and result pass back to client
        _ELS_result = elsvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *  ELS: -the els to be updated
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_UpdateELS(const itransport::T_ELS& ELS) {
        T_ELS els;

        //copy main els
        copyELSMain(els, ELS);

        //copy Partners field
        int nPartners = ELS.Partners.length(); //the number of partners
        if (nPartners > 0) {
            els.Partners = new T_ELS_Partners[nPartners];
            copyELSPartners(els.Partners, ELS.Partners, nPartners);
        } else
            els.Partners = NULL;

        //copy VehInfo field
        int nVehInfo = ELS.Vehicles.length();
        if (nVehInfo > 0) {
            els.Vehicles = new T_ELS_VehInfo[nVehInfo];
            copyELSVehInfo(els.Vehicles, ELS.Vehicles, nVehInfo);
        } else
            els.Vehicles = NULL;

        //to get els detail from any
        els.Detail = extractELSDetailFromAny(ELS.els_type, ELS.EventType);

        //we only pass one els at one time
        els.Next = NULL;

        int ret = UpdateELS(&els);

        //free memory before return
        if (els.Partners != NULL)
            delete []els.Partners;
        if (els.Vehicles != NULL)
            delete []els.Vehicles;
        delete els.Detail;

        return ret;
    }

    /***************************************************************
     * NOTE: Do NOT use this function.
     ***************************************************************/
    ::CORBA::Long OE_SetVMS(const char* _VMSType,
            ::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::ANYSeq& _vmsSeq) {
        printf("OE_SetVMS, please use OE_SetVMS_TID(),TED,TMD,TTD.\n");
        return 0;
    }

    /***************************************************************
     * PARAMETERS:
     *	_ExpresswayCode: -code of the express way
     *	_CategoryLabel: -category label
     *	_OperationMode: -operation mode, in Platform or Fullback mode
     *	vmsSeq: -the T_TID sequence to save to database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_SetVMS_TID(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TID_Seq& vmsSeq) {
        char* vmstype = "TID";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int TID_LEN = 18;
        T_TID* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_TID();

        T_TID* next = header;

        //fill tid structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->Inhibition = vmsSeq[i].Inhibition;
            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, TID_LEN);
            next->Line1[TID_LEN] = '\0';

            strncpy(next->Line2, (const char*) vmsSeq[i].Line2, TID_LEN);
            next->Line2[TID_LEN] = '\0';

            strncpy(next->Line1A, (const char*) vmsSeq[i].Line1A, TID_LEN);
            next->Line1A[TID_LEN] = '\0';

            strncpy(next->Line2A, (const char*) vmsSeq[i].Line2A, TID_LEN);
            next->Line2A[TID_LEN] = '\0';

            next->GraphicCode = vmsSeq[i].GraphicCode;
            next->Flashing = vmsSeq[i].Flashing;

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_TID();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            next = header->Next;
            delete header;
            header = next;
        }
        return ret;


    }

    /***************************************************************
     * PARAMETERS:
     *	_ExpresswayCode: -code of the express way
     *	_CategoryLabel: -category label
     *	_OperationMode: -operation mode, in Platform or Fullback mode
     *	vmsSeq: -the T_TMD sequence to save to database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_SetVMS_TMD(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TMD_Seq& vmsSeq) {
        char* vmstype = "TMD";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int TMD_LEN = 18;

        T_TMD* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_TMD();

        T_TMD* next = header;

        //fill tid structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->Inhibition = vmsSeq[i].Inhibition;

            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, TMD_LEN);
            next->Line1[TMD_LEN] = '\0';

            strncpy(next->Line2, (const char*) vmsSeq[i].Line2, TMD_LEN);
            next->Line2[TMD_LEN] = '\0';

            strncpy(next->Line1A, (const char*) vmsSeq[i].Line1A, TMD_LEN);
            next->Line1A[TMD_LEN] = '\0';

            strncpy(next->Line2A, (const char*) vmsSeq[i].Line2A, TMD_LEN);
            next->Line2A[TMD_LEN] = '\0';

            next->GraphicCode = vmsSeq[i].GraphicCode;
            next->Flashing = vmsSeq[i].Flashing;

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_TMD();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            T_TMD* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * PARAMETERS:
     *	_ExpresswayCode: -code of the express way
     *	_CategoryLabel: -category label
     *	_OperationMode: -operation mode, in Platform or Fullback mode
     *	vmsSeq: -the T_TED sequence to save to database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_SetVMS_TED(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TED_Seq& vmsSeq) {
        char* vmstype = "TED";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int TED_LEN = 6;

        T_TED* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_TED();

        T_TED* next = header;

        //fill tid structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->Inhibition = vmsSeq[i].Inhibition;
            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, TED_LEN);
            next->Line1[TED_LEN] = '\0';

            strncpy(next->Line2, (const char*) vmsSeq[i].Line2, TED_LEN);
            next->Line2[TED_LEN] = '\0';

            strncpy(next->Line3, (const char*) vmsSeq[i].Line3, TED_LEN);
            next->Line3[TED_LEN] = '\0';

            strncpy(next->Line1A, (const char*) vmsSeq[i].Line1A, TED_LEN);
            next->Line1A[TED_LEN] = '\0';

            strncpy(next->Line2A, (const char*) vmsSeq[i].Line2A, TED_LEN);
            next->Line2A[TED_LEN] = '\0';

            strncpy(next->Line3A, (const char*) vmsSeq[i].Line3A, TED_LEN);
            next->Line3A[TED_LEN] = '\0';

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_TED();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            T_TED* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * PARAMETERS:
     *	_ExpresswayCode: -code of the express way
     *	_CategoryLabel: -category label
     *	_OperationMode: -operation mode, in Platform or Fullback mode
     *	vmsSeq: -the T_TTD sequence to save to database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_SetVMS_TTD(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TTD_Seq& vmsSeq) {
        char* vmstype = "TTD";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int TTD_LEN = 15;

        T_TTD* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_TTD();

        T_TTD* next = header;

        //fill tid structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->Inhibition = vmsSeq[i].Inhibition;
            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, TTD_LEN);
            next->Line1[TTD_LEN] = '\0';

            strncpy(next->Line1A, (const char*) vmsSeq[i].Line1A, TTD_LEN);
            next->Line1A[TTD_LEN] = '\0';

            strncpy(next->Line1B, (const char*) vmsSeq[i].Line1B, TTD_LEN);
            next->Line1B[TTD_LEN] = '\0';

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_TTD();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            T_TTD* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * Do NOT use this function
     ***************************************************************/
    ::CORBA::Long OE_GetVMS(const char* _vmstype,
            ::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::ANYSeq_out _vms_result) {
        printf("Please do not use GetVMS(), use corresponding GetVMS<type>\n");
        return 0;
    }

    /***************************************************************
     * PARAMETERS:
     *	_ExCode: -code of the express way
     *	_LabelNo: -category label
     *	vmsSeq: -the T_TID sequence to get from database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TID(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TID_Seq_out _vms_result) {
        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_TID* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TID");
        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TID_Seq_var seqvar;
        seqvar = new ::itransport::T_TID_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //get data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_TID* next = header;
        while (next) {
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line2 = CORBA::string_dup(next->Line2);
            seqvar[i].Line1A = CORBA::string_dup(next->Line1A);
            seqvar[i].Line2A = CORBA::string_dup(next->Line2A);
            seqvar[i].GraphicCode = next->GraphicCode;
            seqvar[i].Flashing = next->Flashing;
            seqvar[i].expway_code = _ExCode;
            seqvar[i].category_label = _LabelNo;

            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeTID(header);

        //and pass result back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *	_ExCode: -code of the express way
     *	_LabelNo: -category label
     *	vmsSeq: -the T_TED sequence to get from database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TED(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TED_Seq_out _vms_result) {
        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_TED* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TED");
        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TED_Seq_var seqvar;
        seqvar = new ::itransport::T_TED_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //we got data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_TED* next = header;
        while (next) {
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line2 = CORBA::string_dup(next->Line2);
            seqvar[i].Line3 = CORBA::string_dup(next->Line3);
            seqvar[i].Line1A = CORBA::string_dup(next->Line1A);
            seqvar[i].Line2A = CORBA::string_dup(next->Line2A);
            seqvar[i].Line3A = CORBA::string_dup(next->Line3A);
            seqvar[i].expway_code = _ExCode;
            seqvar[i].category_label = _LabelNo;

            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeTED(header);

        //and pass result back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *	_ExCode: -code of the express way
     *	_LabelNo: -category label
     *	vmsSeq: -the T_TMD sequence to get from database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TMD(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TMD_Seq_out _vms_result) {
        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_TMD* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TMD");
        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TMD_Seq_var seqvar;
        seqvar = new ::itransport::T_TMD_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //we got data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_TMD* next = header;
        while (next) {
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line2 = CORBA::string_dup(next->Line2);
            seqvar[i].Line1A = CORBA::string_dup(next->Line1A);
            seqvar[i].Line2A = CORBA::string_dup(next->Line2A);
            seqvar[i].GraphicCode = next->GraphicCode;
            seqvar[i].Flashing = next->Flashing;
            seqvar[i].expway_code = _ExCode;
            seqvar[i].category_label = _LabelNo;

            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeTMD(header);

        //and result pass back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *	_ExCode: -code of the express way
     *	_LabelNo: -category label
     *	vmsSeq: -the T_TID sequence to get from database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TTD(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TTD_Seq_out _vms_result) {
        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_TTD* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TTD");

        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TTD_Seq_var seqvar;
        seqvar = new ::itransport::T_TTD_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //we got data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_TTD* next = header;
        while (next) {
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line1A = CORBA::string_dup(next->Line1A);
            seqvar[i].Line1B = CORBA::string_dup(next->Line1B);
            seqvar[i].expway_code = _ExCode;
            seqvar[i].category_label = _LabelNo;

            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeTTD(header);

        //and result pass back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     * 	CategoryLabel: 	- the category label of the library to insert
     * 	CategoryName: 	- Name of this category
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_InsertVMSCategory(
            ::CORBA::Long CategoryLabel,
            const char* CategoryName) {
        return InsertVMSCategory(CategoryLabel, (char*) CategoryName);
    }

    /***************************************************************
     * PARAMETERS:
     * 	CategoryLabel: 	- the category label of the library to update
     * 	CategoryName: 	- Name of this category
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_UpdateVMSCategory(
            ::CORBA::Long CategoryLabel,
            const char* CategoryName) {
        char label[128];
        strcpy(label, CategoryName);
        return UpdateVMSCategory(CategoryLabel, label);
    }

    /***************************************************************
     * PARAMETERS:
     * 	CategoryLabel: 	- the category label of the library to delete
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_DeleteVMSCategory(
            ::CORBA::Long CategoryLabel) {
        int catid = CategoryLabel;
        return DeleteVMSCategory(catid);
    }

    /***************************************************************
     * PARAMETERS:
     *
     * RETURN:
     * 	success:	Scenario ID.
     * 	failure:	ORACLE error code.
     ***************************************************************/
    T_CMD* copyCMD(const ::itransport::T_CMD_Seq& _cmdseq) {
        T_CMD* header = new T_CMD();
        //use our cmd sequence to fill cmd list
        int len = _cmdseq.length();
        T_CMD* next = header;
        for (::CORBA::ULong i = 0; i < len; i++) {
            //L_EQInst_LEN defined in file xdydi.h
            //#define L_EQInst_LEN	21	/* EQ Instance len */
            next->SCNID = _cmdseq[i].SCNID;
            strncpy(next->Instance, _cmdseq[i].equipmentid, L_EQInst_LEN);
            next->Instance[L_EQInst_LEN - 1] = '\0';

            strncpy(next->AttrCode, _cmdseq[i].AttrCode, 3); //AttrCode defined as char[3+1]
            next->AttrCode[3] = '\0';

            strncpy(next->AttrValue, _cmdseq[i].AttrValue, 100); //AttrValue defined as char[100+1]
            next->AttrValue[100] = '\0';

            next->Delay = _cmdseq[i].Delay;
            next->Confirm = _cmdseq[i].Confirm;
            if (i != _cmdseq.length() - 1) {
                next->Next = new T_CMD();
                next = next->Next;
            } else
                next->Next = NULL;
        }
        return header;
    }

    ::CORBA::Long OE_InsertScenario(
            ::CORBA::Long _FireMode,
            ::CORBA::Long _DeactivationFlag,
            ::CORBA::Long _InhibitionState,
            const char* _ScenarioName,
            const ::itransport::T_CMD_Seq& _cmdseq) {
        int scnType = _FireMode;
        int scnAct = _DeactivationFlag;
        int scnState = _InhibitionState;
        char scnDesc[128];
        T_CMD* header = NULL;

        strcpy(scnDesc, _ScenarioName);
        if (_cmdseq.length() > 0)
            header = copyCMD(_cmdseq);

        //to call oracle service
        int ret = InsertScenario(scnType, scnAct, scnState, scnDesc, header);

        //free memory before return
        while (header) {
            T_CMD* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * PARAMETERS:
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_UpdateScenario(
            ::CORBA::Long _scn_id,
            ::CORBA::Long _FireMode,
            ::CORBA::Long _DeactivationFlag,
            ::CORBA::Long _InhibitionState,
            const char* _ScenarioName,
            const ::itransport::T_CMD_Seq& _cmdseq) {
        int scnid = _scn_id;
        int scnType = _FireMode;
        int scnAct = _DeactivationFlag;
        int scnState = _InhibitionState;
        T_CMD* header; //=new T_CMD();
        char scnDesc[128];

        strcpy(scnDesc, _ScenarioName);

        //use our cmd sequence to fill cmd list
        if (_cmdseq.length() < 1)
            header = NULL;
        else {
            header = new T_CMD();
            header->Next = NULL;
        }

        T_CMD* next = header;
        for (::CORBA::ULong i = 0; i < _cmdseq.length(); i++) {
            //L_EQInst_LEN defined in file xdydi.h
            //#define L_EQInst_LEN	21	/* EQ Instance len */
            next->SCNID = _cmdseq[i].SCNID;
            strncpy(next->Instance, _cmdseq[i].equipmentid, L_EQInst_LEN);
            next->Instance[L_EQInst_LEN - 1] = '\0';

            strncpy(next->AttrCode, _cmdseq[i].AttrCode, 3); //AttrCode defined as char[3+1]
            next->AttrCode[3] = '\0';

            strncpy(next->AttrValue, _cmdseq[i].AttrValue, 100); //AttrValue defined as char[100+1]
            next->AttrValue[100] = '\0';

            next->Delay = _cmdseq[i].Delay;
            next->Confirm = _cmdseq[i].Confirm;

            if (i != _cmdseq.length() - 1) {
                next->Next = new T_CMD();
                next = next->Next;
            } else
                next->Next = NULL;
        }

        //to call oracle service
        int ret = UpdateScenario(scnid, scnType, scnAct,
                scnState, scnDesc, header);

        //free memory before return
        while (header) {
            T_CMD* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * PARAMETERS:
     * 	SCNID: 	- the id of the scnario to delete from database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_DeleteScenario(::CORBA::Long SCNID) {
        //to call oracle service
        return DeleteScenario(SCNID);
    }

    /***************************************************************
     * PARAMETERS:
     * 	_scntype: 	- scnario type
     * 	_scndeactivation: 	- activation of the scnario
     *   _scn_result: 	- return sequence get from database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    int getCount(T_CMD *Cmds) {
        int count = 0;
        while (Cmds) {
            count++;
            Cmds = Cmds->Next;
        }
        return count;
    }

    void copyCMDs(::itransport::T_CMD_Seq& cmd, T_CMD *Cmds, int count) {
        CORBA::LongLong i = 0;

        while (Cmds) {
            cmd[i].SCNID = Cmds->SCNID;
            cmd[i].equipmentid = CORBA::string_dup(Cmds->Instance);
            cmd[i].AttrCode = CORBA::string_dup(Cmds->AttrCode);
            cmd[i].AttrValue = CORBA::string_dup(Cmds->AttrValue);
            cmd[i].Delay = Cmds->Delay;
            cmd[i].Confirm = Cmds->Confirm;
            Cmds = Cmds->Next;
            i++;
        }
    }

    ::CORBA::Long OE_GetSenario(
            ::CORBA::Long _scntype,
            ::CORBA::Long _scndeactivation,
            ::itransport::T_SCN_Seq_out _scn_result) {
        int scntype = _scntype;
        int scnact = _scndeactivation;
        T_SCN* header = NULL;

        //to call oracle service
        int ret = GetScenario(scntype, scnact, &header);

        ::itransport::T_SCN_Seq_var seqvar;
        seqvar = new ::itransport::T_SCN_Seq();

        if (ret != SUCCESS) {
            seqvar->length(0);
            _scn_result = seqvar._retn();
            return ret;
        }

        //success, we retrieve data from T_SCN* header

        //first to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        //fill the data into our sequence
        T_SCN* next = header;
        CORBA::ULong i = 0;
        while (next) {
            seqvar[i].SCNID = next->SCNID;
            seqvar[i].Description = CORBA::string_dup(next->Description);
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].Fire = next->Fire;
            seqvar[i].Deactivation = next->Deactivation;
            count = getCount(next->Cmds);
            seqvar[i].CmdList.length(count);
            copyCMDs(seqvar[i].CmdList, next->Cmds, count);
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeScenario(header);

        //and result pass back to client
        _scn_result = seqvar._retn();
        return ret;
    }

    /***************************************************************
     * PARAMETERS:
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_SetScheduleScn(
            ::CORBA::Long ScheduleID,
            ::CORBA::Long ScenarioID,
            ::CORBA::LongLong ScheduleDate,
            ::CORBA::Long FrequencyType,
            ::CORBA::Long Frequency) {
        T_SCN_PROG scn;

        scn.PROGID = ScheduleID;
        scn.SCNID = ScenarioID;
        fillL_Date(scn.ScheduledDT, ScheduleDate);
        scn.FreqType = FrequencyType;
        scn.Freq = Frequency;
        scn.Next = NULL;

        //to call oracle service
        return SetScheduledScn(&scn);
    }

    /***************************************************************
     * PARAMETERS:
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_GetScheduledScenario(
            ::itransport::T_SCN_PROG_Seq_out _scn_prog) {
        T_SCN_PROG* header = NULL;

        //first we call oracle service to get data
        int ret = GetScheduledScenario(&header);

        itransport::T_SCN_PROG_Seq_var seqvar;
        seqvar = new itransport::T_SCN_PROG_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _scn_prog = seqvar._retn();
            return ret;
        }

        //success

        //to see how many items we get
        int count = getCount(header);
        seqvar->length(count); //set length of the sequence

        //then we fill the data in T_SCN_PROGSeq_var
        CORBA::ULong i = 0;
        T_SCN_PROG* next = header;
        while (next) {
            seqvar[i].PROGID = next->PROGID;
            seqvar[i].SCNID = next->SCNID;
            seqvar[i].ScheduleDT = L_DateToLong(next->ScheduledDT);
            seqvar[i].FreqType = next->FreqType;
            seqvar[i].Freq = next->Freq;
            next = next->Next;
            i++;
        }

        //free memory from oracle service
        FreeSchedule(header);
        //pass the sequence back to client
        _scn_prog = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_DeleteScheduledScn(::CORBA::Long ScheduleID) {
        //to call oracle service
        return DeleteScheduledScn(ScheduleID);
    }

    /***************************************************************
     * PARAMETERS:
     *	_label_type: the type of label
     *	_seq: the sequence to hold return data get from database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    int getCount(T_LABEL* header) {
        T_LABEL* next = header;
        int i = 0;

        while (next) {
            next = next->Next;
            i++;
        }
        return i;
    }

    ::CORBA::Long OE_GetConfig_IR_Label(::CORBA::Long _label_type,
            ::itransport::IR_Label_Struct_Seq_out _seq) {
        T_LABEL* header = NULL;
        CGSynchronized syn(&mutex_irlabel);

        //to read labels from database
        int ret = ReadLabels(_label_type, &header);

        ::itransport::IR_Label_Struct_Seq_var seqvar;
        seqvar = new ::itransport::IR_Label_Struct_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _seq = seqvar._retn();
            return ret;
        }

        //success, to retrieve data from linked list
        //prepare sequence to hold the data

        //see how many items we get
        int count = getCount(header);

        seqvar->length(count);

        //begin to fill data into sequence
        CORBA::ULong i = 0;
        T_LABEL* next = header;
        while (next) {
            seqvar[i].label_id = next->LabelID;
            seqvar[i].label_desc = CORBA::string_dup(next->Label);
            seqvar[i].label_pos = i + 1;
            i++;
            next = next->Next;
        }

        //free memory from oracle service
        FreeLabels(header);
        //pass the sequence back to client
        _seq = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * PARAMETERS:
     *	_label_type: the type of label
     *	_label_id: the id of the label
     *	_label: the label
     *	_label_position: label position
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_CreateNewLabel(::CORBA::Long _label_type,
            ::CORBA::Long _label_id,
            const char* _label,
            ::CORBA::Long _label_position) {
        char temp[256];
        CGSynchronized syn(&mutex_irlabel);

        strncpy(temp, _label, 255);
        temp[255] = '\0';

        return CreateNewLabel(_label_type, _label_id, temp, _label_position);
    }

    /***************************************************************
     * PARAMETERS:
     *	_label_type: the type of label
     *	_label_id: the id of the label
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/

    ::CORBA::Long OE_DeleteLabel(::CORBA::Long _label_type,
            ::CORBA::Long _label_id) {
        CGSynchronized syn(&mutex_irlabel);

        return DeleteLabel(_label_type, _label_id);
    }

    /***************************************************************
     * PARAMETERS:
     *	_label_type: the type of label
     *	_label_id: the id of the label
     *	_label: the label
     *	_label_position: label position
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_ModifyLabel(::CORBA::Long _label_type,
            ::CORBA::Long _label_id,
            const char* _label,
            ::CORBA::Long _label_position) {
        char temp[256];
        CGSynchronized syn(&mutex_irlabel);

        strncpy(temp, _label, 255);
        temp[255] = '\0';

        return ModifyLabel(_label_type, _label_id, temp, _label_position);
    }

    /***************************************************************
     * PARAMETERS:
     *	_seq: the output parameter of recipients got
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    int getCount(T_RECIPIENT *header) {
        int i = 0;
        while (header) {
            header = header->Next;
            i++;
        }
        return i;
    }

    ::CORBA::Long OE_ReadRecipients(::itransport::Recipient_Struct_Seq_out _seq) {
        T_RECIPIENT *header = NULL;

        int ret = ReadRecipients(&header);

        ::itransport::Recipient_Struct_Seq_var seqvar;
        seqvar = new ::itransport::Recipient_Struct_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _seq = seqvar._retn();
            return ret;
        }

        //success, to retrieve data from linked list
        //prepare sequence to hold the data

        //see how many items we get
        int count = getCount(header);

        seqvar->length(count);

        //begin to fill data into sequence
        CORBA::ULong i = 0;
        T_RECIPIENT* next = header;
        while (next) {
            seqvar[i].mr = next->MR;
            seqvar[i].name = CORBA::string_dup(next->Name);
            seqvar[i].fname = CORBA::string_dup(next->FName);
            seqvar[i].nbfax = CORBA::string_dup(next->NBFax);
            seqvar[i].nbpager = CORBA::string_dup(next->NBPager);
            seqvar[i].nbtel1 = CORBA::string_dup(next->NBTel1);
            seqvar[i].nbtel2 = CORBA::string_dup(next->NBTel2);
            seqvar[i].nbtel3 = CORBA::string_dup(next->NBTel3);
            seqvar[i].grplabel = CORBA::string_dup(next->GrpLabel);
            seqvar[i].diflabel = CORBA::string_dup(next->DifLabel);

            i++;
            next = next->Next;
        }

        //free memory from oracle service
        FreeRecipients(header);
        //pass the sequence back to client
        _seq = seqvar._retn();
        return SUCCESS;


    }

    /***************************************************************
     * PARAMETERS:
     *	_label_type: the type of label
     *	_seq: the sequence of ir label to update into database
     *
     * RETURN:
     * 	success:	1.
     * 	failure:	0 or ORACLE error code.
     ***************************************************************/
    ::CORBA::Long OE_UpdateList_IR_Label(::CORBA::Long _label_type,
            const ::itransport::IR_Label_Struct_Seq& _seq) {
        CORBA::ULong i;
        T_LABEL* labels = NULL;
        CGSynchronized sync(&mutex_irlabel);

        //for simple, to delete old labels and then insert new ones.
        int ret = ReadLabels(_label_type, &labels);
        if (ret != SUCCESS)
            return ret;

        T_LABEL* header = labels;
        while (header) {
            DeleteLabel(_label_type, header->LabelID);
            header = header->Next;
        }
        FreeLabels(labels);

        int count = _seq.length();
        for (i = 0; i < count; i++) {
            //DeleteLabel(_label_type,_seq[i].label_id);
            if (-1 != _seq[i].label_pos)
                ret = CreateNewLabel(_label_type, _seq[i].label_id, const_cast<char*> ((const char*) (_seq[i].label_desc)), _seq[i].label_pos);
        }
        return ret;
    }

    ::CORBA::Long OE_Ping() {
        LOG_INFO("OE_Ping()\n");
        return 0; //do nothing
    }

    ::CORBA::Long OE_SelfPing() {
        LOG_INFO("OE_SelfPing()\n");
        return 0; //do nothing
    }

    void OE_Shutdown() {
        LOG_INFO("OE_Shutdown()\n");
        gl_exit = true;
        gl_retval = 1;
    }

    ::CORBA::Long OE_GetTestData(::itransport::TestData_Seq_out _seq) {
        emp_info* data = NULL;
        emp_info* header = NULL;
        LOG_INFO("OE_GetTestData() Begin\n");
        int ret = readData(&data);
        if (ret > 0) {
            header = data;
            ::itransport::TestData_Seq_var seqvar;
            seqvar = new ::itransport::TestData_Seq();
            seqvar->length(ret);
            //copy Test Data from data to seq;
            CORBA::ULong i = 0;
            while (data) {
                seqvar[i].name = CORBA::strdup(data->emp_name);
                seqvar[i].salary = data->salary;
                data = data->next;
                i++;
            }
            freeData(header);
            _seq = seqvar._retn();
        }
        LOG_INFO("OE_GetTestData() End, Return=%d\n", ret);
        return ret;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_SetVMS_TTP(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TTP_Seq& vmsSeq) {
        char* vmstype = "TTP";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int VMS_LEN = 29;

        T_VMS_FG* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_VMS_FG();

        T_VMS_FG* next = header;

        //fill vms structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->ExCode = vmsSeq[i].eway_code;
            next->CategoryID = vmsSeq[i].category_label;
            next->Inhibition = vmsSeq[i].Inhibition;
            next->TemplateID = vmsSeq[i].templateId;
            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, VMS_LEN);
            next->Line1[VMS_LEN] = '\0';
            strncpy(next->Line2, (const char*) vmsSeq[i].Line2, VMS_LEN);
            next->Line2[VMS_LEN] = '\0';
            strncpy(next->Line3, (const char*) vmsSeq[i].Line3, VMS_LEN);
            next->Line3[VMS_LEN] = '\0';
            strncpy(next->Line4, (const char*) vmsSeq[i].Line4, VMS_LEN);
            next->Line4[VMS_LEN] = '\0';
            strncpy(next->Line5, (const char*) vmsSeq[i].Line5, VMS_LEN);
            next->Line5[VMS_LEN] = '\0';
            strncpy(next->Line6, (const char*) vmsSeq[i].Line6, VMS_LEN);
            next->Line6[VMS_LEN] = '\0';
            strncpy(next->Line1Color, (const char*) vmsSeq[i].LineColor1, VMS_LEN);
            next->Line1Color[VMS_LEN] = '\0';
            strncpy(next->Line2Color, (const char*) vmsSeq[i].LineColor2, VMS_LEN);
            next->Line2Color[VMS_LEN] = '\0';
            strncpy(next->Line3Color, (const char*) vmsSeq[i].LineColor3, VMS_LEN);
            next->Line3Color[VMS_LEN] = '\0';
            strncpy(next->Line4Color, (const char*) vmsSeq[i].LineColor4, VMS_LEN);
            next->Line4Color[VMS_LEN] = '\0';
            strncpy(next->Line5Color, (const char*) vmsSeq[i].LineColor5, VMS_LEN);
            next->Line5Color[VMS_LEN] = '\0';
            strncpy(next->Line6Color, (const char*) vmsSeq[i].LineColor6, VMS_LEN);
            next->Line6Color[VMS_LEN] = '\0';
            next->PictoCode1 = vmsSeq[i].PicCode1;
            next->PictoCode2 = vmsSeq[i].PicCode2;
            next->PictoCode3 = vmsSeq[i].PicCode3;
            next->PictoCode4 = vmsSeq[i].PicCode4;
            next->PictoCode5 = vmsSeq[i].PicCode5;
            next->Flashing = vmsSeq[i].Flashing;
            next->DisplayMode = vmsSeq[i].DisplayMode;
            next->ToggleMode = vmsSeq[i].ToggleMode;

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_VMS_FG();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            T_VMS_FG* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_SetVMS_TEP(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TEP_Seq& vmsSeq) {
        char* vmstype = "TEP";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int VMS_LEN = 29;

        T_VMS_FG* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_VMS_FG();

        T_VMS_FG* next = header;

        //fill vms structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->ExCode = vmsSeq[i].eway_code;
            next->CategoryID = vmsSeq[i].category_label;
            next->Inhibition = vmsSeq[i].Inhibition;
            next->TemplateID = vmsSeq[i].templateId;
            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, VMS_LEN);
            next->Line1[VMS_LEN] = '\0';
            strncpy(next->Line2, (const char*) vmsSeq[i].Line2, VMS_LEN);
            next->Line2[VMS_LEN] = '\0';
            strncpy(next->Line3, (const char*) vmsSeq[i].Line3, VMS_LEN);
            next->Line3[VMS_LEN] = '\0';
            strncpy(next->Line4, (const char*) vmsSeq[i].Line4, VMS_LEN);
            next->Line4[VMS_LEN] = '\0';
            strncpy(next->Line5, (const char*) vmsSeq[i].Line5, VMS_LEN);
            next->Line5[VMS_LEN] = '\0';
            strncpy(next->Line6, (const char*) vmsSeq[i].Line6, VMS_LEN);
            next->Line6[VMS_LEN] = '\0';
            strncpy(next->Line1Color, (const char*) vmsSeq[i].LineColor1, VMS_LEN);
            next->Line1Color[VMS_LEN] = '\0';
            strncpy(next->Line2Color, (const char*) vmsSeq[i].LineColor2, VMS_LEN);
            next->Line2Color[VMS_LEN] = '\0';
            strncpy(next->Line3Color, (const char*) vmsSeq[i].LineColor3, VMS_LEN);
            next->Line3Color[VMS_LEN] = '\0';
            strncpy(next->Line4Color, (const char*) vmsSeq[i].LineColor4, VMS_LEN);
            next->Line4Color[VMS_LEN] = '\0';
            strncpy(next->Line5Color, (const char*) vmsSeq[i].LineColor5, VMS_LEN);
            next->Line5Color[VMS_LEN] = '\0';
            strncpy(next->Line6Color, (const char*) vmsSeq[i].LineColor6, VMS_LEN);
            next->Line6Color[VMS_LEN] = '\0';
            next->PictoCode1 = vmsSeq[i].PicCode1;
            next->PictoCode2 = vmsSeq[i].PicCode2;
            next->PictoCode3 = vmsSeq[i].PicCode3;
            next->PictoCode4 = vmsSeq[i].PicCode4;
            next->PictoCode5 = vmsSeq[i].PicCode5;
            next->Flashing = vmsSeq[i].Flashing;
            next->DisplayMode = vmsSeq[i].DisplayMode;
            next->ToggleMode = vmsSeq[i].ToggleMode;

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_VMS_FG();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            T_VMS_FG* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_SetVMS_TSP(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TSP_Seq& vmsSeq) {
        char* vmstype = "TSP";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int VMS_LEN = 29;

        T_VMS_FG* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_VMS_FG();

        T_VMS_FG* next = header;

        //fill vms structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->ExCode = vmsSeq[i].eway_code;
            next->CategoryID = vmsSeq[i].category_label;
            next->Inhibition = vmsSeq[i].Inhibition;
            next->TemplateID = vmsSeq[i].templateId;
            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, VMS_LEN);
            next->Line1[VMS_LEN] = '\0';
            strncpy(next->Line2, (const char*) vmsSeq[i].Line2, VMS_LEN);
            next->Line2[VMS_LEN] = '\0';
            strncpy(next->Line3, (const char*) vmsSeq[i].Line3, VMS_LEN);
            next->Line3[VMS_LEN] = '\0';
            strncpy(next->Line4, (const char*) vmsSeq[i].Line4, VMS_LEN);
            next->Line4[VMS_LEN] = '\0';
            strncpy(next->Line5, (const char*) vmsSeq[i].Line5, VMS_LEN);
            next->Line5[VMS_LEN] = '\0';
            strncpy(next->Line6, (const char*) vmsSeq[i].Line6, VMS_LEN);
            next->Line6[VMS_LEN] = '\0';
            strncpy(next->Line1Color, (const char*) vmsSeq[i].LineColor1, VMS_LEN);
            next->Line1Color[VMS_LEN] = '\0';
            strncpy(next->Line2Color, (const char*) vmsSeq[i].LineColor2, VMS_LEN);
            next->Line2Color[VMS_LEN] = '\0';
            strncpy(next->Line3Color, (const char*) vmsSeq[i].LineColor3, VMS_LEN);
            next->Line3Color[VMS_LEN] = '\0';
            strncpy(next->Line4Color, (const char*) vmsSeq[i].LineColor4, VMS_LEN);
            next->Line4Color[VMS_LEN] = '\0';
            strncpy(next->Line5Color, (const char*) vmsSeq[i].LineColor5, VMS_LEN);
            next->Line5Color[VMS_LEN] = '\0';
            strncpy(next->Line6Color, (const char*) vmsSeq[i].LineColor6, VMS_LEN);
            next->Line6Color[VMS_LEN] = '\0';
            next->PictoCode1 = vmsSeq[i].PicCode1;
            next->PictoCode2 = vmsSeq[i].PicCode2;
            next->PictoCode3 = vmsSeq[i].PicCode3;
            next->PictoCode4 = vmsSeq[i].PicCode4;
            next->PictoCode5 = vmsSeq[i].PicCode5;
            next->Flashing = vmsSeq[i].Flashing;
            next->DisplayMode = vmsSeq[i].DisplayMode;
            next->ToggleMode = vmsSeq[i].ToggleMode;

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_VMS_FG();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            T_VMS_FG* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_SetVMS_TIP(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TIP_Seq& vmsSeq) {
        char* vmstype = "TIP";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int VMS_LEN = 29;

        T_VMS_FG* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_VMS_FG();

        T_VMS_FG* next = header;

        //fill vms structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->ExCode = vmsSeq[i].eway_code;
            next->CategoryID = vmsSeq[i].category_label;
            next->Inhibition = vmsSeq[i].Inhibition;
            next->TemplateID = vmsSeq[i].templateId;
            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, VMS_LEN);
            next->Line1[VMS_LEN] = '\0';
            strncpy(next->Line2, (const char*) vmsSeq[i].Line2, VMS_LEN);
            next->Line2[VMS_LEN] = '\0';
            strncpy(next->Line3, (const char*) vmsSeq[i].Line3, VMS_LEN);
            next->Line3[VMS_LEN] = '\0';
            strncpy(next->Line4, (const char*) vmsSeq[i].Line4, VMS_LEN);
            next->Line4[VMS_LEN] = '\0';
            strncpy(next->Line5, (const char*) vmsSeq[i].Line5, VMS_LEN);
            next->Line5[VMS_LEN] = '\0';
            strncpy(next->Line6, (const char*) vmsSeq[i].Line6, VMS_LEN);
            next->Line6[VMS_LEN] = '\0';
            strncpy(next->Line1Color, (const char*) vmsSeq[i].LineColor1, VMS_LEN);
            next->Line1Color[VMS_LEN] = '\0';
            strncpy(next->Line2Color, (const char*) vmsSeq[i].LineColor2, VMS_LEN);
            next->Line2Color[VMS_LEN] = '\0';
            strncpy(next->Line3Color, (const char*) vmsSeq[i].LineColor3, VMS_LEN);
            next->Line3Color[VMS_LEN] = '\0';
            strncpy(next->Line4Color, (const char*) vmsSeq[i].LineColor4, VMS_LEN);
            next->Line4Color[VMS_LEN] = '\0';
            strncpy(next->Line5Color, (const char*) vmsSeq[i].LineColor5, VMS_LEN);
            next->Line5Color[VMS_LEN] = '\0';
            strncpy(next->Line6Color, (const char*) vmsSeq[i].LineColor6, VMS_LEN);
            next->Line6Color[VMS_LEN] = '\0';
            next->PictoCode1 = vmsSeq[i].PicCode1;
            next->PictoCode2 = vmsSeq[i].PicCode2;
            next->PictoCode3 = vmsSeq[i].PicCode3;
            next->PictoCode4 = vmsSeq[i].PicCode4;
            next->PictoCode5 = vmsSeq[i].PicCode5;
            next->Flashing = vmsSeq[i].Flashing;
            next->DisplayMode = vmsSeq[i].DisplayMode;
            next->ToggleMode = vmsSeq[i].ToggleMode;

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_VMS_FG();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            T_VMS_FG* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * TT187
     ***************************************************************/

    ::CORBA::Long OE_SetVMS_TIC(::CORBA::Long _ExpresswayCode,
            ::CORBA::Long _CategoryLabel,
            ::CORBA::Long _OperationMode,
            const ::itransport::T_TIC_Seq& vmsSeq) {
        char* vmstype = "TIC";
        int expcode = _ExpresswayCode;
        int catid = _CategoryLabel;
        int mode = _OperationMode;
        int VMS_LEN = 29;

        T_VMS_FG* header = NULL;

        if (vmsSeq.length() > 0)
            header = new T_VMS_FG();

        T_VMS_FG* next = header;

        //fill vms structure and then to call oracle service
        for (::CORBA::ULong i = 0; i < vmsSeq.length(); i++) {
            strcpy(next->VMSType, vmstype);
            next->ExCode = vmsSeq[i].eway_code;
            next->CategoryID = vmsSeq[i].category_label;
            next->Inhibition = vmsSeq[i].Inhibition;
            next->TemplateID = vmsSeq[i].templateId;
            strncpy(next->Line1, (const char*) vmsSeq[i].Line1, VMS_LEN);
            next->Line1[VMS_LEN] = '\0';
            strncpy(next->Line2, (const char*) vmsSeq[i].Line2, VMS_LEN);
            next->Line2[VMS_LEN] = '\0';
            strncpy(next->Line3, (const char*) vmsSeq[i].Line3, VMS_LEN);
            next->Line3[VMS_LEN] = '\0';
            strncpy(next->Line4, (const char*) vmsSeq[i].Line4, VMS_LEN);
            next->Line4[VMS_LEN] = '\0';
            strncpy(next->Line5, (const char*) vmsSeq[i].Line5, VMS_LEN);
            next->Line5[VMS_LEN] = '\0';
            strncpy(next->Line6, (const char*) vmsSeq[i].Line6, VMS_LEN);
            next->Line6[VMS_LEN] = '\0';
            strncpy(next->Line1Color, (const char*) vmsSeq[i].LineColor1, VMS_LEN);
            next->Line1Color[VMS_LEN] = '\0';
            strncpy(next->Line2Color, (const char*) vmsSeq[i].LineColor2, VMS_LEN);
            next->Line2Color[VMS_LEN] = '\0';
            strncpy(next->Line3Color, (const char*) vmsSeq[i].LineColor3, VMS_LEN);
            next->Line3Color[VMS_LEN] = '\0';
            strncpy(next->Line4Color, (const char*) vmsSeq[i].LineColor4, VMS_LEN);
            next->Line4Color[VMS_LEN] = '\0';
            strncpy(next->Line5Color, (const char*) vmsSeq[i].LineColor5, VMS_LEN);
            next->Line5Color[VMS_LEN] = '\0';
            strncpy(next->Line6Color, (const char*) vmsSeq[i].LineColor6, VMS_LEN);
            next->Line6Color[VMS_LEN] = '\0';
            next->PictoCode1 = vmsSeq[i].PicCode1;
            next->PictoCode2 = vmsSeq[i].PicCode2;
            next->PictoCode3 = vmsSeq[i].PicCode3;
            next->PictoCode4 = vmsSeq[i].PicCode4;
            next->PictoCode5 = vmsSeq[i].PicCode5;
            next->Flashing = vmsSeq[i].Flashing;
            next->DisplayMode = vmsSeq[i].DisplayMode;
            next->ToggleMode = vmsSeq[i].ToggleMode;

            if (i == vmsSeq.length() - 1)
                next->Next = NULL;
            else {
                next->Next = new T_VMS_FG();
                next = next->Next;
            }
        }

        //now ready to call oracle service
        int ret = SetVMS(vmstype, expcode, catid, mode, header);

        //free memory before return
        while (header) {
            T_VMS_FG* next = header->Next;
            delete header;
            header = next;
        }
        return ret;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TTP(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TTP_Seq_out _vms_result) {

        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_VMS_FG* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TTP");
        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TTP_Seq_var seqvar;
        seqvar = new ::itransport::T_TTP_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //get data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_VMS_FG* next = header;
        while (next) {
            seqvar[i].eway_code = next->ExCode;
            seqvar[i].category_label = next->CategoryID;
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].templateId = next->TemplateID;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line2 = CORBA::string_dup(next->Line2);
            seqvar[i].Line3 = CORBA::string_dup(next->Line3);
            seqvar[i].Line4 = CORBA::string_dup(next->Line4);
            seqvar[i].Line5 = CORBA::string_dup(next->Line5);
            seqvar[i].Line6 = CORBA::string_dup(next->Line6);
            seqvar[i].LineColor1 = CORBA::string_dup(next->Line1Color);
            seqvar[i].LineColor2 = CORBA::string_dup(next->Line2Color);
            seqvar[i].LineColor3 = CORBA::string_dup(next->Line3Color);
            seqvar[i].LineColor4 = CORBA::string_dup(next->Line4Color);
            seqvar[i].LineColor5 = CORBA::string_dup(next->Line5Color);
            seqvar[i].LineColor6 = CORBA::string_dup(next->Line6Color);
            seqvar[i].PicCode1 = next->PictoCode1;
            seqvar[i].PicCode2 = next->PictoCode2;
            seqvar[i].PicCode3 = next->PictoCode3;
            seqvar[i].PicCode4 = next->PictoCode4;
            seqvar[i].PicCode5 = next->PictoCode5;
            seqvar[i].Flashing = next->Flashing;
            seqvar[i].DisplayMode = next->DisplayMode;
            seqvar[i].ToggleMode = next->ToggleMode;
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeFullGraphicVMS(header);

        //and pass result back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TIP(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TIP_Seq_out _vms_result) {

        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_VMS_FG* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TIP");
        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TIP_Seq_var seqvar;
        seqvar = new ::itransport::T_TIP_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //get data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_VMS_FG* next = header;
        while (next) {
            seqvar[i].eway_code = next->ExCode;
            seqvar[i].category_label = next->CategoryID;
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].templateId = next->TemplateID;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line2 = CORBA::string_dup(next->Line2);
            seqvar[i].Line3 = CORBA::string_dup(next->Line3);
            seqvar[i].Line4 = CORBA::string_dup(next->Line4);
            seqvar[i].Line5 = CORBA::string_dup(next->Line5);
            seqvar[i].Line6 = CORBA::string_dup(next->Line6);
            seqvar[i].LineColor1 = CORBA::string_dup(next->Line1Color);
            seqvar[i].LineColor2 = CORBA::string_dup(next->Line2Color);
            seqvar[i].LineColor3 = CORBA::string_dup(next->Line3Color);
            seqvar[i].LineColor4 = CORBA::string_dup(next->Line4Color);
            seqvar[i].LineColor5 = CORBA::string_dup(next->Line5Color);
            seqvar[i].LineColor6 = CORBA::string_dup(next->Line6Color);
            seqvar[i].PicCode1 = next->PictoCode1;
            seqvar[i].PicCode2 = next->PictoCode2;
            seqvar[i].PicCode3 = next->PictoCode3;
            seqvar[i].PicCode4 = next->PictoCode4;
            seqvar[i].PicCode5 = next->PictoCode5;
            seqvar[i].Flashing = next->Flashing;
            seqvar[i].DisplayMode = next->DisplayMode;
            seqvar[i].ToggleMode = next->ToggleMode;
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeFullGraphicVMS(header);

        //and pass result back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TEP(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TEP_Seq_out _vms_result) {

        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_VMS_FG* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TEP");
        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TEP_Seq_var seqvar;
        seqvar = new ::itransport::T_TEP_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //get data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_VMS_FG* next = header;
        while (next) {
            seqvar[i].eway_code = next->ExCode;
            seqvar[i].category_label = next->CategoryID;
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].templateId = next->TemplateID;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line2 = CORBA::string_dup(next->Line2);
            seqvar[i].Line3 = CORBA::string_dup(next->Line3);
            seqvar[i].Line4 = CORBA::string_dup(next->Line4);
            seqvar[i].Line5 = CORBA::string_dup(next->Line5);
            seqvar[i].Line6 = CORBA::string_dup(next->Line6);
            seqvar[i].LineColor1 = CORBA::string_dup(next->Line1Color);
            seqvar[i].LineColor2 = CORBA::string_dup(next->Line2Color);
            seqvar[i].LineColor3 = CORBA::string_dup(next->Line3Color);
            seqvar[i].LineColor4 = CORBA::string_dup(next->Line4Color);
            seqvar[i].LineColor5 = CORBA::string_dup(next->Line5Color);
            seqvar[i].LineColor6 = CORBA::string_dup(next->Line6Color);
            seqvar[i].PicCode1 = next->PictoCode1;
            seqvar[i].PicCode2 = next->PictoCode2;
            seqvar[i].PicCode3 = next->PictoCode3;
            seqvar[i].PicCode4 = next->PictoCode4;
            seqvar[i].PicCode5 = next->PictoCode5;
            seqvar[i].Flashing = next->Flashing;
            seqvar[i].DisplayMode = next->DisplayMode;
            seqvar[i].ToggleMode = next->ToggleMode;
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeFullGraphicVMS(header);

        //and pass result back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TSP(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TSP_Seq_out _vms_result) {

        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_VMS_FG* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TSP");
        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TSP_Seq_var seqvar;
        seqvar = new ::itransport::T_TSP_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //get data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_VMS_FG* next = header;
        while (next) {
            seqvar[i].eway_code = next->ExCode;
            seqvar[i].category_label = next->CategoryID;
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].templateId = next->TemplateID;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line2 = CORBA::string_dup(next->Line2);
            seqvar[i].Line3 = CORBA::string_dup(next->Line3);
            seqvar[i].Line4 = CORBA::string_dup(next->Line4);
            seqvar[i].Line5 = CORBA::string_dup(next->Line5);
            seqvar[i].Line6 = CORBA::string_dup(next->Line6);
            seqvar[i].LineColor1 = CORBA::string_dup(next->Line1Color);
            seqvar[i].LineColor2 = CORBA::string_dup(next->Line2Color);
            seqvar[i].LineColor3 = CORBA::string_dup(next->Line3Color);
            seqvar[i].LineColor4 = CORBA::string_dup(next->Line4Color);
            seqvar[i].LineColor5 = CORBA::string_dup(next->Line5Color);
            seqvar[i].LineColor6 = CORBA::string_dup(next->Line6Color);
            seqvar[i].PicCode1 = next->PictoCode1;
            seqvar[i].PicCode2 = next->PictoCode2;
            seqvar[i].PicCode3 = next->PictoCode3;
            seqvar[i].PicCode4 = next->PictoCode4;
            seqvar[i].PicCode5 = next->PictoCode5;
            seqvar[i].Flashing = next->Flashing;
            seqvar[i].DisplayMode = next->DisplayMode;
            seqvar[i].ToggleMode = next->ToggleMode;
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeFullGraphicVMS(header);

        //and pass result back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }

    /***************************************************************
     * TT187
     ***************************************************************/
    ::CORBA::Long OE_GetVMS_TIC(::CORBA::Long _ExCode,
            ::CORBA::Long _LabelNo,
            ::itransport::T_TIC_Seq_out _vms_result) {
        char vmstype[4];
        int excode = _ExCode;
        int catid = _LabelNo;
        T_VMS_FG* header = NULL;

        //to call oracle service
        strcpy(vmstype, "TIC");
        int ret = GetVMSLibrary(vmstype, excode, catid, (void**) &header);

        ::itransport::T_TIC_Seq_var seqvar;
        seqvar = new ::itransport::T_TIC_Seq;

        if (ret != SUCCESS) {
            seqvar->length(0);
            _vms_result = seqvar._retn();
            return ret;
        }

        //get data successfully, then to fill sequence

        //to see how many items we got
        int count = getCount(header);
        seqvar->length(count);

        ::CORBA::ULong i = 0;
        T_VMS_FG* next = header;
        while (next) {
            seqvar[i].eway_code = next->ExCode;
            seqvar[i].category_label = next->CategoryID;
            seqvar[i].Inhibition = next->Inhibition;
            seqvar[i].seq_No = i + 1;
            seqvar[i].templateId = next->TemplateID;
            seqvar[i].Line1 = CORBA::string_dup(next->Line1);
            seqvar[i].Line2 = CORBA::string_dup(next->Line2);
            seqvar[i].Line3 = CORBA::string_dup(next->Line3);
            seqvar[i].Line4 = CORBA::string_dup(next->Line4);
            seqvar[i].Line5 = CORBA::string_dup(next->Line5);
            seqvar[i].Line6 = CORBA::string_dup(next->Line6);
            seqvar[i].LineColor1 = CORBA::string_dup(next->Line1Color);
            seqvar[i].LineColor2 = CORBA::string_dup(next->Line2Color);
            seqvar[i].LineColor3 = CORBA::string_dup(next->Line3Color);
            seqvar[i].LineColor4 = CORBA::string_dup(next->Line4Color);
            seqvar[i].LineColor5 = CORBA::string_dup(next->Line5Color);
            seqvar[i].LineColor6 = CORBA::string_dup(next->Line6Color);
            seqvar[i].PicCode1 = next->PictoCode1;
            seqvar[i].PicCode2 = next->PictoCode2;
            seqvar[i].PicCode3 = next->PictoCode3;
            seqvar[i].PicCode4 = next->PictoCode4;
            seqvar[i].PicCode5 = next->PictoCode5;
            seqvar[i].Flashing = next->Flashing;
            seqvar[i].DisplayMode = next->DisplayMode;
            seqvar[i].ToggleMode = next->ToggleMode;
            next = next->Next;
            i++;
        }

        //then we free memory from oracle service
        FreeFullGraphicVMS(header);

        //and pass result back to client
        _vms_result = seqvar._retn();
        return SUCCESS;
    }
};
//end of class impl

/***************************************************************
 * End of the implementation
 ***************************************************************/

/***************************************************************
 * TestTimeTransfer is to test if the time transfer between long time
 * (in milliseconds as in java) to L_Date is correct.
 * Format of L_Date: "DD/MM/YYYY hh:mm", length=17 (include null terminator)
 ****************************************************************/
void TestTimeTransfer() {
    L_Date temp;
    L_Date other;
    CorbaServer impl;

    strcpy(temp, "11/01/2000 09:59");
    CORBA::LongLong ltemp = impl.L_DateToLong(temp);
    impl.fillL_Date(other, ltemp);

    strcpy(temp, "11/12/2004 12:31");
    ltemp = impl.L_DateToLong(temp);
    impl.fillL_Date(other, ltemp);

    strcpy(temp, "31/12/2000 09:59");
    ltemp = impl.L_DateToLong(temp);
    impl.fillL_Date(other, ltemp);

    strcpy(temp, "11/01/2000 09:59");
    ltemp = impl.L_DateToLong(temp);
    impl.fillL_Date(other, ltemp);

    strcpy(temp, "11/12/2004 12:31:60");
    ltemp = impl.L_DateToLong_Alert(temp);
    impl.fillL_Date_Alert(other, ltemp);

    strcpy(temp, "31/12/2000 09:59:23");
    ltemp = impl.L_DateToLong_Alert(temp);
    impl.fillL_Date_Alert(other, ltemp);

}
/***************************************************************
thread in both Win32 and Unix (POSIX) thread
 ****************************************************************/
#ifdef WIN32

DWORD WINAPI OrbRunFunc(LPVOID pvoid) {
#else

void* OrbRunFunc(void* pvoid) {
    pthread_detach(pthread_self());
#endif

    CORBA::ORB_ptr orb = (CORBA::ORB_ptr)pvoid;
    LOG_INFO("Run Orb\n");
    try {
        orb->run();
    } catch (const CORBA::Exception& e) {
        cout << e << endl;
    } catch (...) {
    }
    LOG_INFO("Run Orb Exit\n");
#ifdef WIN32
    return 0;
#else
    return NULL;
#endif
}

/***********************************************************
Because orb.run() will block, so we use a seperate thread
to call it.
 ************************************************************/
void startOrb(CORBA::ORB_ptr orb, bool &success) {
#ifdef WIN32
    DWORD dwThreadId;
    HANDLE hThread = CreateThread(
            NULL, // default security attributes
            0, // use default stack size
            OrbRunFunc, // thread function
            orb, // argument to thread function
            0, // use default creation flags
            &dwThreadId); // returns the thread identifier
    if (hThread != NULL)
        success = true;
    else
        success = false;
#else
    pthread_t thread;
    int status = pthread_create(&thread, NULL, OrbRunFunc, orb);
    if (status == 0)
        success = true;
    else
        success = false;
#endif
}
/***********************************************************
 ***********************************************************/
#ifdef WIN32

DWORD WINAPI TestFunc(LPVOID pvoid) {
    int id = GetCurrentThreadId();
#else

void* TestFunc(void* pvoid) {
    pthread_t id = pthread_self();
#endif
    T_TrafficMeasures* data = NULL;
    //L_Date format: "DD/MM/YYYY hh:mm"
    L_Date start;
    L_Date end;
    int ret;

    /*printf("TestFunc Run\n");
    strcpy(start,"24/03/2004 09:59");
    strcpy(end,"11/03/2004 09:59");*/
    for (int i = 0; i < 10; i++) {
        printf("to call syn()%d\n", id);
        CGSynchronized syn(&CorbaServer::mutex_date);
        printf("after call syn()%d\n", id);

        printf("to call notifyAll()%d\n", id);
        syn.notifyAll();
        printf("after call notifyAll()%d\n", id);

        printf("to call wait()%d\n", id);
        syn.wait();
        printf("after call wait()%d\n", id);
        cgSleep(1000);
    }
    try {
        //ret=GetPastTrafficMeasures(start,end,&data);
        //cout<<"return value="<<ret<<endl;
    } catch (const CORBA::Exception& e) {
        cout << e << endl;
    } catch (...) {
        cout << "unkown exception" << endl;
    }
    FreeTrafficMeasures(data);
    printf("TestFunc Exit\n");
#ifdef WIN32
    return 0;
#else
    return NULL;
#endif
}
/***********************************************************
 ************************************************************/
#ifdef WIN32

HANDLE StartTestFunc(bool &success) {
    DWORD dwThreadId;
    HANDLE hThread = CreateThread(
            NULL, // default security attributes
            0, // use default stack size
            TestFunc, // thread function
            0, // argument to thread function
            0, // use default creation flags
            &dwThreadId); // returns the thread identifier
    if (hThread != NULL)
        success = true;
    else
        success = false;
    return hThread;
}

void WaitToFinish(HANDLE hThread) {
    WaitForSingleObject(hThread, INFINITE);
    CloseHandle(hThread);
}

#else

pthread_t StartTestFunc(bool &success) {
    pthread_t thread_id;
    int status = pthread_create(&thread_id, NULL, TestFunc, 0);
    if (status == 0)
        success = true;
    else
        success = false;
    return thread_id;
}

void WaitToFinish(pthread_t thread_id) {
    int status = pthread_join(thread_id, NULL);
    if (status != 0)
        printf("joint thread failed\n");
}
#endif

/************************************************************
get naming service
return:
    Naming service if success
    it will always re-try until get naming service, if this is what you
    do not want, just comment while()
 ************************************************************/
CosNaming::NamingContext_ptr getNamingContext(const CORBA::ORB_ptr orb) {
    CosNaming::NamingContext_ptr ret = NULL;
    //comment next line if you want it return NULL when failed without re-try
    while (!gl_exit && CORBA::is_nil(ret)) {
        try {
            //CORBA::Object_ptr obj=orb->resolve_initial_references("NameService");
            //return CosNaming::NamingContext::_narrow(obj);
            ret = CosNaming::NamingContext::_narrow(
                    orb->resolve_initial_references("NameService"));
        } catch (const CORBA::Exception& e) {
            //cout<<e<<endl;
            LOG_WARN("Get Naming Service Failed, Try Again\n");
            ret = NULL;
        } catch (...) {
            LOG_WARN("Get Naming Service Failed, Try Again\n");
            ret = NULL;
        }
        if (CORBA::is_nil(ret))
            cgSleep(3000);
    }//while
    return ret;
}

/***********************************************************
create a naming context under the context specified by nc
 ***********************************************************/
void createContextPath(CosNaming::NamingContext& nc, CosNaming::Name& name) {
    CosNaming::NamingContext_ptr tempNC = &nc;
    for (int i = 0; i < name.length() - 1; i++) {
        CosNaming::Name temp;
        temp.length(1);
        temp[0].id = CORBA::string_dup(name[i].id);
        temp[0].kind = CORBA::string_dup(name[i].kind);

        try {
            //to bind new context
            tempNC = tempNC->bind_new_context(temp);
        } catch (const CosNaming::NamingContext::NotFound& e) {
            continue;
        } catch (const CosNaming::NamingContext::AlreadyBound& e) {
            //if already bound, get it
            tempNC = CosNaming::NamingContext::_narrow(tempNC->resolve(temp));
        } catch (const CosNaming::NamingContext::InvalidName& e) {
            throw e;
        } catch (const CosNaming::NamingContext::CannotProceed& e) {
            throw e;
        }
    }//for
}

/***********************************************************
bind an object under root context nc with specified name, which
consists of context and object name
 ***********************************************************/
void bindObject(CosNaming::NamingContext& nc,
        CosNaming::Name& name, CORBA::Object& obj) {
    try {
        //rebind the object, it will success if the context already exists
        nc.rebind(name, &obj);
    } catch (const CosNaming::NamingContext::NotFound& e) {
        //context not exists, so we create the context and then rebind it again
        createContextPath(nc, name);
        nc.rebind(name, &obj);
    } catch (const CORBA::Exception& e) {
        throw e;
    }
}

/****************************************************
 *****************************************************/
PortableServer::POA_ptr createPOA(const CORBA::ORB_ptr orb) {
    // get a reference to the root POA
    PortableServer::POA_var rootPOA = PortableServer::POA::_narrow(
            orb->resolve_initial_references("RootPOA"));

    CORBA::PolicyList policies;
    //policies.length(3);
    policies.length(2);

    policies[(CORBA::ULong)0] =
            rootPOA->create_lifespan_policy(PortableServer::TRANSIENT); //::PERSISTENT);
    policies[(CORBA::ULong)1] =
            rootPOA->create_id_assignment_policy(PortableServer::USER_ID);
    //temparaily init policy as single threaded, for the oracle library provided
    //by steria do not support multi-thread--Mar. 08, 2004
    //policies[(CORBA::ULong)2] =
    //	rootPOA->create_thread_policy(PortableServer::SINGLE_THREAD_MODEL);

    // get the POA Manager
    PortableServer::POAManager_var poa_manager = rootPOA->the_POAManager();

    // Create myPOA with the right policies
    return rootPOA->create_POA("OI_EMAS_interface2_poa", poa_manager, policies);
}

/**********************************************************
create a full name of an object
 **********************************************************/
CosNaming::Name createName(int argc, char* argv[]) {
    CosNaming::Name name;
    name.length(3);
    name[0].id = CORBA::string_dup(argv[argc - 3]); //("ITRANSPORT");
    name[0].kind = CORBA::string_dup("");
    name[1].id = CORBA::string_dup(argv[argc - 2]); //("EMAS");
    name[1].kind = CORBA::string_dup("");
    name[2].id = CORBA::string_dup(argv[argc - 1]); //("oi_emas2");
    name[2].kind = CORBA::string_dup("");
    return name;
}

/***********************************************************
Reset root context and my poa (not root poa) when name server
down, so servant can re-init and re-register.
 ***********************************************************/
void reset() {
    if (!CORBA::is_nil(gl_rootContext)) {
        try {
            gl_rootContext->destroy();
            gl_rootContext = NULL;
        } catch (const CORBA::Exception& e) {
            cout << e << endl;
        }
    }

    //my poa need destroy otherwise an exception raise when to create poa
    //with same name. it seems that if root poa being destroyed, it cannot
    //be re-created. (according to the test Mar. 09, 2004)
    if (!CORBA::is_nil(gl_POA)) {
        try {
            gl_POA->destroy(true, false); //->_release();
            gl_POA = NULL;
        } catch (const CORBA::Exception& e) {
            cout << e << endl;
        }
    }

}

/***********************************************************
destroy ORB so ORB.run() can exit.
 ***********************************************************/
void destroyOrb() {
    if (!CORBA::is_nil(gl_orb)) {
        try {
            gl_orb->shutdown(false);
        } catch (const CORBA::Exception& e) {
            cout << e << endl;
        } catch (...) {
        }
        try {
            gl_orb->destroy();
            gl_orb = NULL;
        } catch (const CORBA::Exception& e) {
            cout << e << endl;
        } catch (...) {
        }
    }
}

/***********************************************************
init corba server of emas2 interface
 ************************************************************/
bool initServer(int argc, char* argv[]) {
    //get a reference to the Naming Service root_context
    try {
        //important, we init servant as a pointer instead of a instance
        //though "CorbaServer servant;" will also work fine for outside corba clients,
        //but function pingNamingService will fail as only pointer can
        //be down casted as OI_EMAS_Interface2 .
        CorbaServer* servant = new CorbaServer();

        // Decide on the ID for the servant
        PortableServer::ObjectId_var id =
                PortableServer::string_to_ObjectId("cg"); //can be any id

        // Activate the servant with the ID on myPOA
        gl_POA->activate_object_with_id(id, servant);

        CORBA::Object_var reference =
                gl_POA->servant_to_reference(servant);

        CosNaming::Name name = createName(argc, argv);

        //bind the servant with the name specified by argc and argv
        bindObject(*gl_rootContext, name, *reference);

        // Activate the POA Manager
        gl_POA->the_POAManager()->activate();
        LOG_INFO("EMAS Interface2 Ready\n");
        return true;
    } catch (const CORBA::Exception& e) {
        return false;
    } catch (...) {
        return false;
    }
}

/*****************************************************************
keep ping emas interface2 itself so we know if the naming service down
 *****************************************************************/
bool pingNamingService(int argc, char* argv[]) {
    try {
        if (gl_orb != NULL) {
            //CosNaming::NamingContext_var rootContext= getNamingContext(gl_orb);
            CosNaming::Name name = createName(argc, argv);
            CORBA::Object_var obj = gl_rootContext->resolve(name);

            //here we narrow the servant object as emas2 instead of the real
            //class (derived) CorbaServer, corba knows this is a local call, so it will
            //directly cast servant to emasintf2. This will fail if we register
            //instance of CorbaServer instead of a pointer of CorbaServer
            itransport::oim::emasintf2::corba::OI_EMAS_Interface2_var emas2
                    = itransport::oim::emasintf2::corba::OI_EMAS_Interface2::_narrow(obj);
            emas2->OE_SelfPing();
            return true;
        } else
            return false;
    } catch (CORBA::Exception& e) {
        LOG_WARN("Ping Naming Service Failed\n");
        return false;
    } catch (...) {
        return false;
    }
}

//init static variable defined in class CGMutex (CGMutex.h)
CGMutex CorbaServer::mutex_date;
CGMutex CorbaServer::mutex_irlabel;

void testDIFunc() {
    LOG_DEBUG1("Test current alerts\n");
    T_CurrentAlerts* aheader = NULL;
    int ret = GetCurrentAlerts(&aheader);
    LOG_DEBUG1("Test current alerts done.\n");

    LOG_DEBUG1("Test current alarms\n");
    T_CurrentAlarms* bheader = NULL;
    ret = GetCurrentAlarms(&bheader);
    LOG_DEBUG1("Test current alarms done.\n");
}

int main(int argc, char* argv[]) {
    gl_exit = false;
    gl_orb = NULL;
    gl_POA = NULL;
    gl_rootContext = NULL;
    bool server_ready = false;
    bool thread_ready = false;

    //	TestTimeTransfer();
    /*bool ret;
    #ifdef WIN32
        HANDLE thread_id1=StartTestFunc(ret);
        HANDLE thread_id2=StartTestFunc(ret);
        HANDLE thread_id3=StartTestFunc(ret);
    #else
        pthread_t thread_id1=StartTestFunc(ret);
        pthread_t thread_id2=StartTestFunc(ret);
        pthread_t thread_id3=StartTestFunc(ret);
    #endif
        WaitToFinish(thread_id1);
        WaitToFinish(thread_id2);
        WaitToFinish(thread_id3);
        //TestTimeTransfer();
        return 0;*/
    if (argc < 3) {
        printf("Usage: ThisExeName -ORBInitRef NameService=iioploc://NameServer:port/NameService ProjectContext Context Interface\n");
        return 0;
    }

    // TT187 - Enable log file support
    char *emas2log = getenv("EMAS2LOG");
    if (emas2log != NULL && emas2log[0] != 0) {
        EnableLogFile(1);
        OpenTraceFile(emas2log);
    } else {
        EnableLogFile(0);
    }

    //testDIFunc();

    while (!gl_exit)//if not exit the program
    {
        LOG_INFO("main thread loop\n");
        try {
            if (!server_ready)//if corba server is not ready
            {
                if (gl_orb == NULL)//orb only need to init one time
                    gl_orb = CORBA::ORB_init(argc, argv);

                //now next function always try until success
                gl_rootContext = getNamingContext(gl_orb);
                gl_POA = createPOA(gl_orb);

                if (CORBA::is_nil(gl_rootContext)) {
                    LOG_WARN("Resolve Naming Service Failed, Try Again\n");
                    server_ready = false;
                } else {
                    server_ready = initServer(argc, argv);
                    if (server_ready && !thread_ready)//if server ready, start orb.run() in a separate thread
                        //thread only init to start one time
                        startOrb(gl_orb, thread_ready);
                }
            } else//server ready,
            {
                //keep resolving the interface so the main thread
                //know if the naming service is down
                server_ready = pingNamingService(argc, argv);
            }
        } catch (const CORBA::Exception& e) {
            cout << e << endl;
            server_ready = false;
        } catch (...) {
            server_ready = false;
        }
        if (!server_ready)//if server not ready, reset POA and name service
            reset();
        cgSleep(3000);
    }//while

    reset();
    destroyOrb();
    LOG_INFO("EMAS Interface2 End\n");
    CloseTraceFile();

    return gl_retval;
}
