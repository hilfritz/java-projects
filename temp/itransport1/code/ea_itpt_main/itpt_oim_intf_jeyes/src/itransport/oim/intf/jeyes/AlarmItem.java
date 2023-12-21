package itransport.oim.intf.jeyes;

import itransport.Tech_Alarm_JEYE;
import JE_ITPT.JeEqtFaultStruct;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author Chen Gang
 * @version 1.0
 */

public class AlarmItem {
  private static String STATUS_OPEN = "1";
  private static String STATUS_CLOSE = "0";

  Tech_Alarm_JEYE _data;

  public boolean isOpen(){
    return STATUS_OPEN.equals(_data.eqt_attribute);
  }

  public boolean isClose(){
    return STATUS_CLOSE.equals(_data.eqt_attribute);
  }

  public int sendToOIE(){
    if ( STATUS_OPEN.equals(_data.eqt_attribute)) {
      return CorbaClientOI.J3O_AlarmNew(_data);
    }
    else if (STATUS_CLOSE.equals(_data.eqt_attribute)) {
      return CorbaClientOI.J3O_AlarmClear(_data);
    }
    else
      return GlobalVars.RETURN_SUCCESS;
  }

  public String getID(){
    return _data.alarm_id;
  }

  public AlarmItem(JeEqtFaultStruct status) throws Exception {
    _data = new Tech_Alarm_JEYE();
    _data.ackDate = 0;
    _data.caller_contact_no = "";
    _data.caller_name = "";
    _data.caller_time = 0;
    _data.clearDate = 0;
    _data.cso_name = "";
    _data.desc = "";
    _data.detectDate = 0;
    _data.dup = false;
    _data.eqt_attribute = status.eqt_attribute;
    _data.equipment_code = status.equipment_code;
    _data.failure_class = status.failure_class;
    _data.problem_code = status.problem_code;
    _data.remarks = "";
    _data.report_time = 0;
    _data.reported_by = "";
    _data.reported_failure_class = status.failure_class;
    _data.status = "";
    _data.UMH_send_flag = "";
    _data.userId = "";
    _data.work_order_priority = 0;

    _data.alarm_id = "JE_" + _data.equipment_code + "_" + _data.problem_code;

    if (STATUS_OPEN.equals(status.eqt_attribute)) {
      //an open alarm, always send to OIE
      _data.detectDate = status.detection_date;
    }
    else if (STATUS_CLOSE.equals(status.eqt_attribute)) {
      _data.clearDate = status.detection_date;
    }
    else{
      throw new Exception("Wrong Alarm Status=" + status.eqt_attribute);
    }
  }
}
