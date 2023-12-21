package itransport.tim.diss.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/hzlim/Desktop/Project_Code/itransport1_code/ea_itpt_main/itpt_common_corba/idl/dem_dissIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tim::diss::corba::DEM_DISS
 * <li> <b>Repository Id</b> IDL:itransport/tim/diss/corba/DEM_DISS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface DEM_DISS {
  ...
};
 * </pre>
 */
public abstract class DEM_DISSPOA extends org.omg.PortableServer.Servant implements 
org.omg.CORBA.portable.InvokeHandler, itransport.tim.diss.corba.DEM_DISSOperations {

  public itransport.tim.diss.corba.DEM_DISS _this () {
   return itransport.tim.diss.corba.DEM_DISSHelper.narrow(super._this_object());
  }

  public itransport.tim.diss.corba.DEM_DISS _this (org.omg.CORBA.ORB orb) {
    return itransport.tim.diss.corba.DEM_DISSHelper.narrow(super._this_object(orb));
  }

  public java.lang.String[] _all_interfaces (final org.omg.PortableServer.POA poa, final byte[] objectId) {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/tim/diss/corba/DEM_DISS:1.0"
  };

  private static java.util.Dictionary _methods = new java.util.Hashtable();

  static {
  _methods.put("DD_CurrentTrafficInfo", new int[] { 0, 0 });
  _methods.put("DD_IncidentList", new int[] { 0, 1 });
  _methods.put("DD_RIMSRoadOpeningList", new int[] { 0, 2 });
  _methods.put("DD_RIMSRoadOpeningPlannedList", new int[] { 0, 3 });
  _methods.put("DD_RoadWorkRealTimeList", new int[] { 0, 4 });
  _methods.put("DD_GlideAlarmList", new int[] { 0, 5 });
  _methods.put("DD_System_Status", new int[] { 0, 6 });
  _methods.put("DD_Ping", new int[] { 0, 7 });
  _methods.put("DD_Delete_IR", new int[] { 0, 8 });
  _methods.put("DD_DispatchIncident", new int[] { 0, 9 });
  _methods.put("DD_VMS_MSG", new int[] { 0, 10 });
  _methods.put("DD_EA_Travel_Time", new int[] { 0, 11 });
  _methods.put("DD_PGS_Info", new int[] { 0, 12 });
  _methods.put("DD_SimIncidentList", new int[] { 0, 13 });
  _methods.put("DD_Reload_Property_File", new int[] { 0, 14 });
  _methods.put("DD_Get_PptyFile", new int[] { 0, 15 });
  _methods.put("DD_GetAllDissemAlarm", new int[] { 0, 16 });
  _methods.put("DD_ChangeDissemTechAlarmsStatus", new int[] { 0, 17 });
  _methods.put("DD_GetAllDissemIRs", new int[] { 0, 18 });
  _methods.put("DD_ChangeDissemIRStatus", new int[] { 0, 19 });
  _methods.put("DD_CreateDissemUser", new int[] { 0, 20 });
  _methods.put("DD_GetDissemPullUserConfigs", new int[] { 0, 21 });
  _methods.put("DD_GetDissemPushUserConfigs", new int[] { 0, 22 });
  _methods.put("DD_GetDissemTmcUserConfigs", new int[] { 0, 23 });
  _methods.put("DD_GetDissemTpegUserConfigs", new int[] { 0, 24 });
  _methods.put("DD_GetDissemUserAccountInfo", new int[] { 0, 25 });
  _methods.put("DD_UpdateDissemUser", new int[] { 0, 26 });
  _methods.put("DD_AppUpgrade", new int[] { 0, 27 });
  _methods.put("DD_FG_VMS_BITMAP", new int[] { 0, 28 });
  _methods.put("DD_GetNEAWeatherData", new int[] { 0, 29 });
  _methods.put("DD_GetNEAAmbientPSI", new int[] { 0, 30 });
  _methods.put("DD_GetNEA2HrNowCast", new int[] { 0, 31 });
  _methods.put("DD_GetNEA24HrForeCast", new int[] { 0, 32 });
  _methods.put("DD_GetNEA4DaysOutlook", new int[] { 0, 33 });
  _methods.put("DD_GetPubCCTVInfo", new int[] { 0, 34 });
  _methods.put("DD_DeleteNEAWeatherData", new int[] { 0, 35 });
  _methods.put("DD_DeleteNEAAmbientPSI", new int[] { 0, 36 });
  _methods.put("DD_DeleteNEA2HrNowCast", new int[] { 0, 37 });
  _methods.put("DD_DeleteNEA24HrForeCast", new int[] { 0, 38 });
  _methods.put("DD_DeleteNEA4DaysOutlook", new int[] { 0, 39 });
  _methods.put("DD_GetUMHInSMSData", new int[] { 0, 40 });
  _methods.put("DD_DeleteUMHInSMSData", new int[] { 0, 41 });
  _methods.put("DD_GetDissemFullIRList", new int[] { 0, 42 });
  _methods.put("DD_IncidentList_Sync", new int[] { 0, 43 });
  }

  public org.omg.CORBA.portable.OutputStream _invoke (java.lang.String opName,
                                                      org.omg.CORBA.portable.InputStream _input,
                                                      org.omg.CORBA.portable.ResponseHandler handler) {
    int[] method = (int[]) _methods.get(opName);
    if (method == null) {
      throw new org.omg.CORBA.BAD_OPERATION();
    }
    switch (method[0]) {
      case 0: {
        return itransport.tim.diss.corba.DEM_DISSPOA._invoke(this, method[1], _input, handler);
      }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }

  public static org.omg.CORBA.portable.OutputStream _invoke (itransport.tim.diss.corba.DEM_DISSOperations _self,
                                                             int _method_id,
                                                             org.omg.CORBA.portable.InputStream _input,
                                                             org.omg.CORBA.portable.ResponseHandler _handler) {
  org.omg.CORBA.portable.OutputStream _output = null;
  {
    switch (_method_id) {
    case 0: {
      int[] link_id;
      link_id = itransport.IntListHelper.read(_input);
      int[] speed;
      speed = itransport.IntListHelper.read(_input);
      int[] volume;
      volume = itransport.IntListHelper.read(_input);
      int[] linkType;
      linkType = itransport.IntListHelper.read(_input);
      _self.DD_CurrentTrafficInfo(link_id, speed, volume, linkType);
      _output = _handler.createReply();
      return _output;
    }
    case 1: {
      itransport.structDisseIncident[] ir_list;
      ir_list = itransport.DisseIncidentListHelper.read(_input);
      java.lang.String[] msg;
      msg = itransport.StringListHelper.read(_input);
      _self.DD_IncidentList(ir_list, msg);
      _output = _handler.createReply();
      return _output;
    }
    case 2: {
      itransport.structincident[] si;
      si = itransport.IncidentListHelper.read(_input);
      java.lang.String[] msg;
      msg = itransport.StringListHelper.read(_input);
      _self.DD_RIMSRoadOpeningList(si, msg);
      _output = _handler.createReply();
      return _output;
    }
    case 3: {
      itransport.structincident[] si;
      si = itransport.IncidentListHelper.read(_input);
      java.lang.String[] msg;
      msg = itransport.StringListHelper.read(_input);
      _self.DD_RIMSRoadOpeningPlannedList(si, msg);
      _output = _handler.createReply();
      return _output;
    }
    case 4: {
      itransport.structroadworkreal[] si;
      si = itransport.RoadWorkRealTimeListHelper.read(_input);
      java.lang.String[] msg;
      msg = itransport.StringListHelper.read(_input);
      _self.DD_RoadWorkRealTimeList(si, msg);
      _output = _handler.createReply();
      return _output;
    }
    case 5: {
      itransport.structGlideAlarmDissem[] alarm_list;
      alarm_list = itransport.GlideAlarmDissemListHelper.read(_input);
      java.lang.String[] msg;
      msg = itransport.StringListHelper.read(_input);
      _self.DD_GlideAlarmList(alarm_list, msg);
      _output = _handler.createReply();
      return _output;
    }
    case 6: {
      java.lang.String systemID;
      systemID = _input.read_string();
      boolean status;
      status = _input.read_boolean();
      _self.DD_System_Status(systemID, status);
      _output = _handler.createReply();
      return _output;
    }
    case 7: {
      _self.DD_Ping();
      _output = _handler.createReply();
      return _output;
    }
    case 8: {
      int ir_id;
      ir_id = _input.read_long();
      _self.DD_Delete_IR(ir_id);
      _output = _handler.createReply();
      return _output;
    }
    case 9: {
      itransport.structDisseIncident ir;
      ir = itransport.structDisseIncidentHelper.read(_input);
      java.lang.String msg;
      msg = _input.read_string();
      _self.DD_DispatchIncident(ir, msg);
      _output = _handler.createReply();
      return _output;
    }
    case 10: {
      long[] time;
      time = itransport.LongListHelper.read(_input);
      java.lang.String[] eqt_id;
      eqt_id = itransport.StringListHelper.read(_input);
      java.lang.String[] attr_type;
      attr_type = itransport.StringListHelper.read(_input);
      java.lang.String[] msg;
      msg = itransport.StringListHelper.read(_input);
      java.lang.String[] linkId;
      linkId = itransport.StringListHelper.read(_input);
      _self.DD_VMS_MSG(time, eqt_id, attr_type, msg, linkId);
      _output = _handler.createReply();
      return _output;
    }
    case 11: {
      itransport.ea.EATravelTimeData[] list;
      list = itransport.ea.EATravelTimeDataSeqHelper.read(_input);
      _self.DD_EA_Travel_Time(list);
      _output = _handler.createReply();
      return _output;
    }
    case 12: {
      itransport.ea.PGSInfoData[] list;
      list = itransport.ea.PGSInfoDataSeqHelper.read(_input);
      _self.DD_PGS_Info(list);
      _output = _handler.createReply();
      return _output;
    }
    case 13: {
      itransport.structDisseIncident[] ir_list;
      ir_list = itransport.DisseIncidentListHelper.read(_input);
      java.lang.String[] msg;
      msg = itransport.StringListHelper.read(_input);
      _self.DD_SimIncidentList(ir_list, msg);
      _output = _handler.createReply();
      return _output;
    }
    case 14: {
      java.lang.String fileName;
      fileName = _input.read_string();
      byte[] pptyFile;
      pptyFile = itransport.OctetListHelper.read(_input);
      boolean _result = _self.DD_Reload_Property_File(fileName, pptyFile);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 15: {
      java.lang.String fileName;
      fileName = _input.read_string();
      itransport.OctetListHolder pptyFile = new itransport.OctetListHolder();
      boolean _result = _self.DD_Get_PptyFile(fileName, pptyFile);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.OctetListHelper.write(_output, pptyFile.value);
      return _output;
    }
    case 16: {
      itransport.sysaw.corba.DissemAlarmSeqHolder dissemAlarmList = new itransport.sysaw.corba.DissemAlarmSeqHolder();
      boolean _result = _self.DD_GetAllDissemAlarm(dissemAlarmList);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.sysaw.corba.DissemAlarmSeqHelper.write(_output, dissemAlarmList.value);
      return _output;
    }
    case 17: {
      java.lang.String alrmID;
      alrmID = _input.read_string();
      boolean newStatus;
      newStatus = _input.read_boolean();
      boolean _result = _self.DD_ChangeDissemTechAlarmsStatus(alrmID, newStatus);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 18: {
      itransport.sysaw.corba.DissemIRSeqHolder dissemIRList = new itransport.sysaw.corba.DissemIRSeqHolder();
      boolean _result = _self.DD_GetAllDissemIRs(dissemIRList);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.sysaw.corba.DissemIRSeqHelper.write(_output, dissemIRList.value);
      return _output;
    }
    case 19: {
      int irID;
      irID = _input.read_long();
      boolean newStatus;
      newStatus = _input.read_boolean();
      boolean _result = _self.DD_ChangeDissemIRStatus(irID, newStatus);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 20: {
      java.lang.String service;
      service = _input.read_string();
      itransport.sysaw.corba.DissemUser newUser;
      newUser = itransport.sysaw.corba.DissemUserHelper.read(_input);
      int _result = _self.DD_CreateDissemUser(service, newUser);
      _output = _handler.createReply();
      _output.write_long((int)_result);
      return _output;
    }
    case 21: {
      itransport.StringListHolder dataType = new itransport.StringListHolder();
      itransport.StringListHolder cameraIds = new itransport.StringListHolder();
      itransport.StringListHolder staticFiles = new itransport.StringListHolder();
      boolean _result = _self.DD_GetDissemPullUserConfigs(dataType, cameraIds, 
                                                          staticFiles);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.StringListHelper.write(_output, dataType.value);
      itransport.StringListHelper.write(_output, cameraIds.value);
      itransport.StringListHelper.write(_output, staticFiles.value);
      return _output;
    }
    case 22: {
      itransport.StringListHolder dataType = new itransport.StringListHolder();
      itransport.StringListHolder cameraIds = new itransport.StringListHolder();
      itransport.StringListHolder staticFiles = new itransport.StringListHolder();
      boolean _result = _self.DD_GetDissemPushUserConfigs(dataType, cameraIds, 
                                                          staticFiles);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.StringListHelper.write(_output, dataType.value);
      itransport.StringListHelper.write(_output, cameraIds.value);
      itransport.StringListHelper.write(_output, staticFiles.value);
      return _output;
    }
    case 23: {
      itransport.StringListHolder dataType = new itransport.StringListHolder();
      boolean _result = _self.DD_GetDissemTmcUserConfigs(dataType);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.StringListHelper.write(_output, dataType.value);
      return _output;
    }
    case 24: {
      itransport.StringListHolder dataType = new itransport.StringListHolder();
      boolean _result = _self.DD_GetDissemTpegUserConfigs(dataType);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.StringListHelper.write(_output, dataType.value);
      return _output;
    }
    case 25: {
      java.lang.String userName;
      userName = _input.read_string();
      java.lang.String service;
      service = _input.read_string();
      itransport.sysaw.corba.DissemUserHolder user = new itransport.sysaw.corba.DissemUserHolder();
      int _result = _self.DD_GetDissemUserAccountInfo(userName, service, user);
      _output = _handler.createReply();
      _output.write_long((int)_result);
      if (user.value == null) {
        throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
      }
      itransport.sysaw.corba.DissemUserHelper.write(_output, user.value);
      return _output;
    }
    case 26: {
      java.lang.String service;
      service = _input.read_string();
      itransport.sysaw.corba.DissemUser updatedUser;
      updatedUser = itransport.sysaw.corba.DissemUserHelper.read(_input);
      int _result = _self.DD_UpdateDissemUser(service, updatedUser);
      _output = _handler.createReply();
      _output.write_long((int)_result);
      return _output;
    }
    case 27: {
      java.lang.String destination;
      destination = _input.read_string();
      byte[] appFile;
      appFile = itransport.OctetListHelper.read(_input);
      boolean _result = _self.DD_AppUpgrade(destination, appFile);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 28: {
      itransport.FgVmsBitmap[] images;
      images = itransport.FgVmsBitmapSeqHelper.read(_input);
      _self.DD_FG_VMS_BITMAP(images);
      _output = _handler.createReply();
      return _output;
    }
    case 29: {
      itransport.NEAWeatherDataListHolder records = new itransport.NEAWeatherDataListHolder();
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_GetNEAWeatherData(records, maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.NEAWeatherDataListHelper.write(_output, records.value);
      return _output;
    }
    case 30: {
      itransport.NEAAmbientPSIListHolder records = new itransport.NEAAmbientPSIListHolder();
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_GetNEAAmbientPSI(records, maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.NEAAmbientPSIListHelper.write(_output, records.value);
      return _output;
    }
    case 31: {
      itransport.NEA2HrNowCastListHolder records = new itransport.NEA2HrNowCastListHolder();
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_GetNEA2HrNowCast(records, maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.NEA2HrNowCastListHelper.write(_output, records.value);
      return _output;
    }
    case 32: {
      itransport.NEA24HrForeCastListHolder records = new itransport.NEA24HrForeCastListHolder();
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_GetNEA24HrForeCast(records, maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.NEA24HrForeCastListHelper.write(_output, records.value);
      return _output;
    }
    case 33: {
      itransport.NEA4DaysOutlookListHolder records = new itransport.NEA4DaysOutlookListHolder();
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_GetNEA4DaysOutlook(records, maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.NEA4DaysOutlookListHelper.write(_output, records.value);
      return _output;
    }
    case 34: {
      itransport.PubCCTVInfoListHolder records = new itransport.PubCCTVInfoListHolder();
      boolean _result = _self.DD_GetPubCCTVInfo(records);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.PubCCTVInfoListHelper.write(_output, records.value);
      return _output;
    }
    case 35: {
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_DeleteNEAWeatherData(maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 36: {
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_DeleteNEAAmbientPSI(maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 37: {
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_DeleteNEA2HrNowCast(maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 38: {
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_DeleteNEA24HrForeCast(maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 39: {
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_DeleteNEA4DaysOutlook(maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 40: {
      itransport.UMHSMSInDataListHolder records = new itransport.UMHSMSInDataListHolder();
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_GetUMHInSMSData(records, maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.UMHSMSInDataListHelper.write(_output, records.value);
      return _output;
    }
    case 41: {
      long maxDate;
      maxDate = _input.read_longlong();
      boolean _result = _self.DD_DeleteUMHInSMSData(maxDate);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 42: {
      itransport.StringListHolder IRIDList = new itransport.StringListHolder();
      boolean _result = _self.DD_GetDissemFullIRList(IRIDList);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.StringListHelper.write(_output, IRIDList.value);
      return _output;
    }
    case 43: {
      itransport.structDisseIncident[] ir_list;
      ir_list = itransport.DisseIncidentListHelper.read(_input);
      _self.DD_IncidentList_Sync(ir_list);
      _output = _handler.createReply();
      return _output;
    }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }
  }
}
