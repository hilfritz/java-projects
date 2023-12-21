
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
public class DEM_DISSPOATie extends DEM_DISSPOA {
  private itransport.tim.diss.corba.DEM_DISSOperations _delegate;
  private org.omg.PortableServer.POA _poa;

  public DEM_DISSPOATie (final itransport.tim.diss.corba.DEM_DISSOperations _delegate) {
    this._delegate = _delegate;
  }

  public DEM_DISSPOATie (final itransport.tim.diss.corba.DEM_DISSOperations _delegate, 
                              final org.omg.PortableServer.POA _poa) {
    this._delegate = _delegate;
    this._poa = _poa;
  }

  public itransport.tim.diss.corba.DEM_DISSOperations _delegate () {
    return this._delegate;
  }

  public void _delegate (final itransport.tim.diss.corba.DEM_DISSOperations the_delegate) {
    this._delegate = the_delegate;
  }

  public org.omg.PortableServer.POA _default_POA () {
    if (_poa != null) {
      return _poa;
    } 
    else {
      return super._default_POA();
    }
  }

  /**
   * <pre>
   *   void DD_IncidentList_Sync (in itransport.DisseIncidentList ir_list);
   * </pre>
   */
  public void DD_IncidentList_Sync (itransport.structDisseIncident[] ir_list) {
    this._delegate.DD_IncidentList_Sync(ir_list);
  }

  /**
   * <pre>
   *   boolean DD_GetDissemFullIRList (out itransport.StringList IRIDList);
   * </pre>
   */
  public boolean DD_GetDissemFullIRList (itransport.StringListHolder IRIDList) {
    return this._delegate.DD_GetDissemFullIRList(IRIDList);
  }

  /**
   * <pre>
   *   boolean DD_DeleteUMHInSMSData (in long long maxDate);
   * </pre>
   */
  public boolean DD_DeleteUMHInSMSData (long maxDate) {
    return this._delegate.DD_DeleteUMHInSMSData(maxDate);
  }

  /**
   * <pre>
   *   boolean DD_GetUMHInSMSData (out itransport.UMHSMSInDataList records,
                              in long long maxDate);
   * </pre>
   */
  public boolean DD_GetUMHInSMSData (itransport.UMHSMSInDataListHolder records, 
                                     long maxDate) {
    return this._delegate.DD_GetUMHInSMSData(records, maxDate);
  }

  /**
   * <pre>
   *   boolean DD_DeleteNEA4DaysOutlook (in long long maxDate);
   * </pre>
   */
  public boolean DD_DeleteNEA4DaysOutlook (long maxDate) {
    return this._delegate.DD_DeleteNEA4DaysOutlook(maxDate);
  }

  /**
   * <pre>
   *   boolean DD_DeleteNEA24HrForeCast (in long long maxDate);
   * </pre>
   */
  public boolean DD_DeleteNEA24HrForeCast (long maxDate) {
    return this._delegate.DD_DeleteNEA24HrForeCast(maxDate);
  }

  /**
   * <pre>
   *   boolean DD_DeleteNEA2HrNowCast (in long long maxDate);
   * </pre>
   */
  public boolean DD_DeleteNEA2HrNowCast (long maxDate) {
    return this._delegate.DD_DeleteNEA2HrNowCast(maxDate);
  }

  /**
   * <pre>
   *   boolean DD_DeleteNEAAmbientPSI (in long long maxDate);
   * </pre>
   */
  public boolean DD_DeleteNEAAmbientPSI (long maxDate) {
    return this._delegate.DD_DeleteNEAAmbientPSI(maxDate);
  }

  /**
   * <pre>
   *   boolean DD_DeleteNEAWeatherData (in long long maxDate);
   * </pre>
   */
  public boolean DD_DeleteNEAWeatherData (long maxDate) {
    return this._delegate.DD_DeleteNEAWeatherData(maxDate);
  }

  /**
   * <pre>
   *   boolean DD_GetPubCCTVInfo (out itransport.PubCCTVInfoList records);
   * </pre>
   */
  public boolean DD_GetPubCCTVInfo (itransport.PubCCTVInfoListHolder records) {
    return this._delegate.DD_GetPubCCTVInfo(records);
  }

  /**
   * <pre>
   *   boolean DD_GetNEA4DaysOutlook (out itransport.NEA4DaysOutlookList records,
                                 in long long maxDate);
   * </pre>
   */
  public boolean DD_GetNEA4DaysOutlook (itransport.NEA4DaysOutlookListHolder records, 
                                        long maxDate) {
    return this._delegate.DD_GetNEA4DaysOutlook(records, maxDate);
  }

  /**
   * <pre>
   *   boolean DD_GetNEA24HrForeCast (out itransport.NEA24HrForeCastList records,
                                 in long long maxDate);
   * </pre>
   */
  public boolean DD_GetNEA24HrForeCast (itransport.NEA24HrForeCastListHolder records, 
                                        long maxDate) {
    return this._delegate.DD_GetNEA24HrForeCast(records, maxDate);
  }

  /**
   * <pre>
   *   boolean DD_GetNEA2HrNowCast (out itransport.NEA2HrNowCastList records,
                               in long long maxDate);
   * </pre>
   */
  public boolean DD_GetNEA2HrNowCast (itransport.NEA2HrNowCastListHolder records, 
                                      long maxDate) {
    return this._delegate.DD_GetNEA2HrNowCast(records, maxDate);
  }

  /**
   * <pre>
   *   boolean DD_GetNEAAmbientPSI (out itransport.NEAAmbientPSIList records,
                               in long long maxDate);
   * </pre>
   */
  public boolean DD_GetNEAAmbientPSI (itransport.NEAAmbientPSIListHolder records, 
                                      long maxDate) {
    return this._delegate.DD_GetNEAAmbientPSI(records, maxDate);
  }

  /**
   * <pre>
   *   boolean DD_GetNEAWeatherData (out itransport.NEAWeatherDataList records,
                                in long long maxDate);
   * </pre>
   */
  public boolean DD_GetNEAWeatherData (itransport.NEAWeatherDataListHolder records, 
                                       long maxDate) {
    return this._delegate.DD_GetNEAWeatherData(records, maxDate);
  }

  /**
   * <pre>
   *   void DD_FG_VMS_BITMAP (in itransport.FgVmsBitmapSeq images);
   * </pre>
   */
  public void DD_FG_VMS_BITMAP (itransport.FgVmsBitmap[] images) {
    this._delegate.DD_FG_VMS_BITMAP(images);
  }

  /**
   * <pre>
   *   boolean DD_AppUpgrade (in string destination,
                         in itransport.OctetList appFile);
   * </pre>
   */
  public boolean DD_AppUpgrade (java.lang.String destination, 
                                byte[] appFile) {
    return this._delegate.DD_AppUpgrade(destination, appFile);
  }

  /**
   * <pre>
   *   long DD_UpdateDissemUser (in string service,
                            in itransport.sysaw.corba.DissemUser updatedUser);
   * </pre>
   */
  public int DD_UpdateDissemUser (java.lang.String service, 
                                  itransport.sysaw.corba.DissemUser updatedUser) {
    return this._delegate.DD_UpdateDissemUser(service, updatedUser);
  }

  /**
   * <pre>
   *   long DD_GetDissemUserAccountInfo (in string userName, in string service,
                                    out itransport.sysaw.corba.DissemUser user);
   * </pre>
   */
  public int DD_GetDissemUserAccountInfo (java.lang.String userName, 
                                          java.lang.String service, 
                                          itransport.sysaw.corba.DissemUserHolder user) {
    return this._delegate.DD_GetDissemUserAccountInfo(userName, service, user);
  }

  /**
   * <pre>
   *   boolean DD_GetDissemTpegUserConfigs (out itransport.StringList dataType);
   * </pre>
   */
  public boolean DD_GetDissemTpegUserConfigs (itransport.StringListHolder dataType) {
    return this._delegate.DD_GetDissemTpegUserConfigs(dataType);
  }

  /**
   * <pre>
   *   boolean DD_GetDissemTmcUserConfigs (out itransport.StringList dataType);
   * </pre>
   */
  public boolean DD_GetDissemTmcUserConfigs (itransport.StringListHolder dataType) {
    return this._delegate.DD_GetDissemTmcUserConfigs(dataType);
  }

  /**
   * <pre>
   *   boolean DD_GetDissemPushUserConfigs (out itransport.StringList dataType,
                                       out itransport.StringList cameraIds,
                                       out itransport.StringList staticFiles);
   * </pre>
   */
  public boolean DD_GetDissemPushUserConfigs (itransport.StringListHolder dataType, 
                                              itransport.StringListHolder cameraIds, 
                                              itransport.StringListHolder staticFiles) {
    return this._delegate.DD_GetDissemPushUserConfigs(dataType, cameraIds, staticFiles);
  }

  /**
   * <pre>
   *   boolean DD_GetDissemPullUserConfigs (out itransport.StringList dataType,
                                       out itransport.StringList cameraIds,
                                       out itransport.StringList staticFiles);
   * </pre>
   */
  public boolean DD_GetDissemPullUserConfigs (itransport.StringListHolder dataType, 
                                              itransport.StringListHolder cameraIds, 
                                              itransport.StringListHolder staticFiles) {
    return this._delegate.DD_GetDissemPullUserConfigs(dataType, cameraIds, staticFiles);
  }

  /**
   * <pre>
   *   long DD_CreateDissemUser (in string service,
                            in itransport.sysaw.corba.DissemUser newUser);
   * </pre>
   */
  public int DD_CreateDissemUser (java.lang.String service, 
                                  itransport.sysaw.corba.DissemUser newUser) {
    return this._delegate.DD_CreateDissemUser(service, newUser);
  }

  /**
   * <pre>
   *   boolean DD_ChangeDissemIRStatus (in long irID, in boolean newStatus);
   * </pre>
   */
  public boolean DD_ChangeDissemIRStatus (int irID, 
                                          boolean newStatus) {
    return this._delegate.DD_ChangeDissemIRStatus(irID, newStatus);
  }

  /**
   * <pre>
   *   boolean DD_GetAllDissemIRs (out itransport.sysaw.corba.DissemIRSeq dissemIRList);
   * </pre>
   */
  public boolean DD_GetAllDissemIRs (itransport.sysaw.corba.DissemIRSeqHolder dissemIRList) {
    return this._delegate.DD_GetAllDissemIRs(dissemIRList);
  }

  /**
   * <pre>
   *   boolean DD_ChangeDissemTechAlarmsStatus (in string alrmID,
                                           in boolean newStatus);
   * </pre>
   */
  public boolean DD_ChangeDissemTechAlarmsStatus (java.lang.String alrmID, 
                                                  boolean newStatus) {
    return this._delegate.DD_ChangeDissemTechAlarmsStatus(alrmID, newStatus);
  }

  /**
   * <pre>
   *   boolean DD_GetAllDissemAlarm (out itransport.sysaw.corba.DissemAlarmSeq dissemAlarmList);
   * </pre>
   */
  public boolean DD_GetAllDissemAlarm (itransport.sysaw.corba.DissemAlarmSeqHolder dissemAlarmList) {
    return this._delegate.DD_GetAllDissemAlarm(dissemAlarmList);
  }

  /**
   * <pre>
   *   boolean DD_Get_PptyFile (in string fileName,
                           out itransport.OctetList pptyFile);
   * </pre>
   */
  public boolean DD_Get_PptyFile (java.lang.String fileName, 
                                  itransport.OctetListHolder pptyFile) {
    return this._delegate.DD_Get_PptyFile(fileName, pptyFile);
  }

  /**
   * <pre>
   *   boolean DD_Reload_Property_File (in string fileName,
                                   in itransport.OctetList pptyFile);
   * </pre>
   */
  public boolean DD_Reload_Property_File (java.lang.String fileName, 
                                          byte[] pptyFile) {
    return this._delegate.DD_Reload_Property_File(fileName, pptyFile);
  }

  /**
   * <pre>
   *   void DD_SimIncidentList (in itransport.DisseIncidentList ir_list,
                           in itransport.StringList msg);
   * </pre>
   */
  public void DD_SimIncidentList (itransport.structDisseIncident[] ir_list, 
                                  java.lang.String[] msg) {
    this._delegate.DD_SimIncidentList(ir_list, msg);
  }

  /**
   * <pre>
   *   void DD_PGS_Info (in itransport.ea.PGSInfoDataSeq list);
   * </pre>
   */
  public void DD_PGS_Info (itransport.ea.PGSInfoData[] list) {
    this._delegate.DD_PGS_Info(list);
  }

  /**
   * <pre>
   *   void DD_EA_Travel_Time (in itransport.ea.EATravelTimeDataSeq list);
   * </pre>
   */
  public void DD_EA_Travel_Time (itransport.ea.EATravelTimeData[] list) {
    this._delegate.DD_EA_Travel_Time(list);
  }

  /**
   * <pre>
   *   void DD_VMS_MSG (in itransport.LongList time,
                   in itransport.StringList eqt_id,
                   in itransport.StringList attr_type,
                   in itransport.StringList msg,
                   in itransport.StringList linkId);
   * </pre>
   */
  public void DD_VMS_MSG (long[] time, 
                          java.lang.String[] eqt_id, 
                          java.lang.String[] attr_type, 
                          java.lang.String[] msg, 
                          java.lang.String[] linkId) {
    this._delegate.DD_VMS_MSG(time, eqt_id, attr_type, msg, linkId);
  }

  /**
   * <pre>
   *   void DD_DispatchIncident (in itransport.structDisseIncident ir,
                            in string msg);
   * </pre>
   */
  public void DD_DispatchIncident (itransport.structDisseIncident ir, 
                                   java.lang.String msg) {
    this._delegate.DD_DispatchIncident(ir, msg);
  }

  /**
   * <pre>
   *   void DD_Delete_IR (in long ir_id);
   * </pre>
   */
  public void DD_Delete_IR (int ir_id) {
    this._delegate.DD_Delete_IR(ir_id);
  }

  /**
   * <pre>
   *   void DD_Ping ();
   * </pre>
   */
  public void DD_Ping () {
    this._delegate.DD_Ping();
  }

  /**
   * <pre>
   *   void DD_System_Status (in string systemID, in boolean status);
   * </pre>
   */
  public void DD_System_Status (java.lang.String systemID, 
                                boolean status) {
    this._delegate.DD_System_Status(systemID, status);
  }

  /**
   * <pre>
   *   void DD_GlideAlarmList (in itransport.GlideAlarmDissemList alarm_list,
                          in itransport.StringList msg);
   * </pre>
   */
  public void DD_GlideAlarmList (itransport.structGlideAlarmDissem[] alarm_list, 
                                 java.lang.String[] msg) {
    this._delegate.DD_GlideAlarmList(alarm_list, msg);
  }

  /**
   * <pre>
   *   void DD_RoadWorkRealTimeList (in itransport.RoadWorkRealTimeList si,
                                in itransport.StringList msg);
   * </pre>
   */
  public void DD_RoadWorkRealTimeList (itransport.structroadworkreal[] si, 
                                       java.lang.String[] msg) {
    this._delegate.DD_RoadWorkRealTimeList(si, msg);
  }

  /**
   * <pre>
   *   void DD_RIMSRoadOpeningPlannedList (in itransport.IncidentList si,
                                      in itransport.StringList msg);
   * </pre>
   */
  public void DD_RIMSRoadOpeningPlannedList (itransport.structincident[] si, 
                                             java.lang.String[] msg) {
    this._delegate.DD_RIMSRoadOpeningPlannedList(si, msg);
  }

  /**
   * <pre>
   *   void DD_RIMSRoadOpeningList (in itransport.IncidentList si,
                               in itransport.StringList msg);
   * </pre>
   */
  public void DD_RIMSRoadOpeningList (itransport.structincident[] si, 
                                      java.lang.String[] msg) {
    this._delegate.DD_RIMSRoadOpeningList(si, msg);
  }

  /**
   * <pre>
   *   void DD_IncidentList (in itransport.DisseIncidentList ir_list,
                        in itransport.StringList msg);
   * </pre>
   */
  public void DD_IncidentList (itransport.structDisseIncident[] ir_list, 
                               java.lang.String[] msg) {
    this._delegate.DD_IncidentList(ir_list, msg);
  }

  /**
   * <pre>
   *   void DD_CurrentTrafficInfo (in itransport.IntList link_id,
                              in itransport.IntList speed,
                              in itransport.IntList volume,
                              in itransport.IntList linkType);
   * </pre>
   */
  public void DD_CurrentTrafficInfo (int[] link_id, 
                                     int[] speed, 
                                     int[] volume, 
                                     int[] linkType) {
    this._delegate.DD_CurrentTrafficInfo(link_id, speed, volume, linkType);
  }

}
