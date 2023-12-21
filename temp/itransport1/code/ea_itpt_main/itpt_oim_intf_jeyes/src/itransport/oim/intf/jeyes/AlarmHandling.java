package itransport.oim.intf.jeyes;

import itransport.Tech_Alarm_JEYE;
import itransport.Tech_Alarm_JEYE_SeqHolder;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;

import JE_ITPT.JeEqtFaultStruct;

/**
 * <p>Title: </p>
 * <p>Description: The implementation of alarm handling logic</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: </p>
 * @author Chen Gang
 * @version 1.0
 */

public class AlarmHandling {

  private static AlarmBuffer _buffer=new AlarmBuffer();
  private static Logger log = Logger.getLogger(AlarmHandling.class);

  /**
   * statusChanged, when a status change comes from JEye, it can be either a new alarm
   * (alarm open) or a clearance of alarm (alarm close)
   * if send to OIE failed, save to buffer for next time to send
   * @param status JeEqtFaultStruct
   */
  public static void statusChanged(JeEqtFaultStruct status) {
    log.debug("AlarmHandling.statusChanged() Start, Status="+status.toString());
    try {
      AlarmItem alarm = new AlarmItem(status);
      if(alarm.sendToOIE()==GlobalVars.RETURN_FAILED)
        _buffer.add(alarm);
    }
    catch (Exception e) {
      log.error(e);
    }
    log.debug("AlarmHandling.statusChanged() End");
  }

  /**
   * statusInit, JEyes pass all current status (major of them is OK status, which means either a
   * alarm clear or no alarm at all (equipment ok without an open alarm before), so we need merge the
   * new comers (just come from JEys) with older ones (read back from OIE)
   * @param status JeEqtFaultStruct[]
   */
  public static void statusInit(JeEqtFaultStruct[] status) {
    log.debug("AlarmHandling.statusInit() Start, Data Len=" + status.length);
    //first put all alarms into buffer
    for(int i=0;i<status.length;i++){
      try {
        log.debug("AlarmHandling.statusInit(), Add Into Buffer="+status[i].toString());
        AlarmItem alarm = new AlarmItem(status[i]);
        _buffer.add(alarm);
      }
      catch (Exception e) {
    	  log.error(e);
      }
    }

    //then merge new alarms with old alarms and send to OIE
    mergeAndSend();
    log.debug("AlarmHandling.statusInit() End");
  }

  /**
   * 1) read current jeye alarms from OIE, 2) merge the alarms, 3) send to OIE
   * 4) remove every alarm which is successfully sent to OIE
   */
  public static void mergeAndSend(){
    try{
      //read current jeye alarms from OIE
      Tech_Alarm_JEYE_SeqHolder seq = new Tech_Alarm_JEYE_SeqHolder();
      if (GlobalVars.RETURN_SUCCESS !=
          CorbaClientOI.J3O_GetCurrentJeyeAlarms(seq)) {
        log.debug(
            "AlarmHandling.mergeAndSend() Call J3O_GetCurrentJeyeAlarms Failed");
        return;
      }

      if (seq.value == null) {
        log.debug(
            "AlarmHandling.mergeAndSend() Call J3O_GetCurrentJeyeAlarms Got Null Value");
        return;
      }

      Tech_Alarm_JEYE[] oldAlarms = seq.value;
      Set setID = new HashSet();

      //put all alarm ID from OIE into the Set
      for (int i = 0; i < oldAlarms.length; i++) {
        log.debug(
            "AlarmHandling.mergeAndSend() Old Alarm (From OIE), ID=" +
            oldAlarms[i].alarm_id);
        setID.add(oldAlarms[i].alarm_id);
      }

      //then we begin to merge the alarms
      AlarmItem[] newAlarms = _buffer.getAll();
      for (int i = 0; i < newAlarms.length; i++) {
        if (newAlarms[i].isOpen()) { //open alarm always send to OIE
          log.debug(
              "AlarmHandling.mergeAndSend() Send Open (New) Alarm ID=" +
              newAlarms[i].getID());
          if (newAlarms[i].sendToOIE() == GlobalVars.RETURN_SUCCESS) {
            log.debug(
                "AlarmHandling.mergeAndSend() Send Open (New) Alarm ID=" +
                newAlarms[i].getID() + ", Successed");
            _buffer.remove(newAlarms[i]); //after sending successed, remove the alarm from buffer
          }
          else {
            log.debug(
                "AlarmHandling.mergeAndSend() Send Open (New) Alarm ID=" +
                newAlarms[i].getID() + ", Failed");
          }
        }
        else { //an alarm close
          if (setID.contains(newAlarms[i].getID())) {
            log.debug(
                "AlarmHandling.mergeAndSend() Send Close Alarm ID=" +
                newAlarms[i].getID());
            //if found in old alarms (still in OIE buffer), send clear to OIE
            if (newAlarms[i].sendToOIE() == GlobalVars.RETURN_SUCCESS) {
              log.debug(
                  "AlarmHandling.mergeAndSend() Send Close Alarm ID=" +
                  newAlarms[i].getID() + ", Successed");
              _buffer.remove(newAlarms[i]);
            }
            else {
              log.debug(
                  "AlarmHandling.mergeAndSend() Send Close Alarm ID=" +
                  newAlarms[i].getID() + ", Failed");
            }
          }
          else { //not found in OIE buffer, means no alarm for this equipment, remove the new alarm
            log.debug(
                "AlarmHandling.mergeAndSend() Not Found In OIE, Alarm ID=" +
                newAlarms[i].getID());
            _buffer.remove(newAlarms[i]);
          }
        }
      } //for
    }
    catch(Exception e){
    	log.error(e);
    }
  }

  public static void sendJEyeLinkAlarmOpen(){
    JeEqtFaultStruct status=new JeEqtFaultStruct();
    status.detection_date=System.currentTimeMillis();
    status.eqt_attribute="1";//0--ok, 1--down
    status.equipment_code="JE_IT_CLNK";
    status.failure_class="JE_CLNK";
    status.problem_code="JE_LF";
    statusChanged(status);
  }

  public static void sendJEyeLinkAlarmClose(){
    JeEqtFaultStruct status=new JeEqtFaultStruct();
    status.detection_date=System.currentTimeMillis();
    status.eqt_attribute="0";//0--ok, 1--down
    status.equipment_code="JE_IT_CLNK";
    status.failure_class="JE_CLNK";
    status.problem_code="JE_LF";
    statusChanged(status);
  }

}
