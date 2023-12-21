// the purpose of this file is to provide CCM UMH Data structure,
// which is used when passing message from CorbaServer to MainFrame

#include "stdafx.h"

struct CCM_UMH_DUP_AlARM
{
		itransport::ITPT_UMH_ITSAlarmOpen alarm;
		itransport::String_Array wo_list;
};

//typedef CCM_UMH_DUP_ALARM ccm_dup_alarm;