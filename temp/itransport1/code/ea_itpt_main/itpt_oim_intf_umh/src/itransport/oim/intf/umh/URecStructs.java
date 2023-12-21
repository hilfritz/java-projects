package itransport.oim.intf.umh;

/**
 * <p>Title: UMH Interface</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Tok Meng Yong
 * @version 3.2
 */

//////////////////////Structures for storing received messages//////////////////
class URecInDupAlarmList {
    long report_Time = 0;
    long alarm_Start_Time = 0;
    String asset_Code = "";
    String reported_Failure_Class = "";
    String reported_Problem_Code = "";
    String alarm_ID = "";
    String wo_Desc = "";
    String remarks = "";
    String reported_By = "";
    short origin = 0;
    String caller_Name = "";
    String caller_Contact_No = "";
    long caller_Time = 0;
    String cso_Name = "";
    boolean confirm_Flag = false;
    short work_Order_Priority = 0;
    String[] work_Order_ID_List = null;
}

class URecInWO {
    String work_Order_ID = "";
    String parent_Work_Order_ID = "";
    short work_Order_Hierachy = 0;
    String status = "";
    long status_Time = 0;
    String equipment_Code = "";
    String location_Code = "";
    String reported_Failure_Class = "";
    String reported_Problem_Code = "";
    String failure_Class = "";
    String problem_Code = "";
    String wo_Description = "";
    String alarm_ID = "";
    String remarks = "";
    long problem_Occurred_Time = 0;
    String contractor_ID = "";
    short work_Order_Priority = 0;
    int fault_Onsite_Indicator = -1;
    String caller_Name = "";
    String caller_Contact_No = "";
    long caller_Time = 0;
    String cso_Name = "";
    long alarm_Close_Time = 0;
}

class URecInFTPRetry {
    String[] filenames = null;
}

class URecInSMS {
    String message = "";
    String[] phone_No = null;
}
////////////////////////////////////////////////////////////////////////////////

/////////////////////Structures for storing messages to be sent/////////////////
class URecOutAlarmOpen {
    long report_Time = 0;
    long alarm_Start_Time = 0;
    String asset_Code = "";
    String reported_Failure_Class = "";
    String reported_Problem_Code = "";
    String alarm_ID = "";
    String wo_Desc = "";
    String remarks = "";
    String reported_By = "";
    short origin = 0;
    String caller_Name = "";
    String caller_Contact_No = "";
    long caller_Time = 0;
    String cso_Name = "";
    boolean confirm_Flag = false;
    short work_Order_Priority = 0;
}

class URecOutAlarmClose {
    String[] work_Order_IDs = null;
    long alarm_Close_Time = 0;
}

class URecOutFTPDone {
    String[] filenames = null;
    long sent_Time = 0;
}

class URecOutSMS {
    long receive_Time = 0;
    String msg = "";
}

class URecOutEqpStatus {
    long detected_Time = 0;
    String equipment_Code = "";
    boolean status = false;
}

class UDBRecOutFTPDone extends URecOutFTPDone {
    int id = 0;
}

class UDBRecOutSMS extends URecOutSMS {
    int id = 0;
}

class UDBRecOutEqpStatus extends URecOutEqpStatus {
    int id = 0;
}
////////////////////////////////////////////////////////////////////////////////