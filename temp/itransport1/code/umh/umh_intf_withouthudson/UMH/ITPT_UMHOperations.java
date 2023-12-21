package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::ITPT_UMH
 * <li> <b>Repository Id</b> IDL:UMH/ITPT_UMH:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface ITPT_UMH {
  ...
};
 * </pre>
 */
public interface ITPT_UMHOperations {
  /**
   * <pre>
   *   boolean ITPT_UMH_EMALARMOPEN (in UMH.Seq_EMASAlarmOpen EMAlarmOpenArray);
   * </pre>
   */
  public boolean ITPT_UMH_EMALARMOPEN (UMH.GenericAlarmOpen[] EMAlarmOpenArray);

  /**
   * <pre>
   *   boolean ITPT_UMH_GLALARMOPEN (in UMH.Seq_GLIDEAlarmOpen GLAlarmOpenArray);
   * </pre>
   */
  public boolean ITPT_UMH_GLALARMOPEN (UMH.GenericAlarmOpen[] GLAlarmOpenArray);

  /**
   * <pre>
   *   boolean ITPT_UMH_GLALARMCLOSE (in UMH.Seq_GLIDEAlarmClose GLAlarmCloseArray);
   * </pre>
   */
  public boolean ITPT_UMH_GLALARMCLOSE (UMH.GenericAlarmClose[] GLAlarmCloseArray);

  /**
   * <pre>
   *   boolean ITPT_UMH_FTPDONE (in UMH.Seq_FTPDone FTPDoneArray);
   * </pre>
   */
  public boolean ITPT_UMH_FTPDONE (UMH.FTPDone[] FTPDoneArray);

  /**
   * <pre>
   *   boolean ITPT_UMH_SMS (in UMH.Seq_SMSRecv SMSRecvArray);
   * </pre>
   */
  public boolean ITPT_UMH_SMS (UMH.SMSRecv[] SMSRecvArray);

  /**
   * <pre>
   *   boolean ITPT_UMH_SHUTDOWN (in UMH.Seq_ShutdownSignal ShutdownSignalArray);
   * </pre>
   */
  public boolean ITPT_UMH_SHUTDOWN (UMH.ShutdownSignal[] ShutdownSignalArray);

  /**
   * <pre>
   *   boolean ITPT_UMH_PING ();
   * </pre>
   */
  public boolean ITPT_UMH_PING ();

  /**
   * <pre>
   *   boolean ITPT_UMH_EQPSTATUS (in UMH.Seq_EqptStatus EqptStatusArray);
   * </pre>
   */
  public boolean ITPT_UMH_EQPSTATUS (UMH.EqptStatus[] EqptStatusArray);

  /**
   * <pre>
   *   boolean ITPT_UMH_LOGIN (in string UserID, in string EncPwd);
   * </pre>
   */
  public boolean ITPT_UMH_LOGIN (java.lang.String UserID, 
                                 java.lang.String EncPwd);

  /**
   * <pre>
   *   boolean ITPT_UMH_ALARMOPEN (in UMH.Seq_AlarmOpen AlarmOpenArray);
   * </pre>
   */
  public boolean ITPT_UMH_ALARMOPEN (UMH.GenericAlarmOpen[] AlarmOpenArray);

  /**
   * <pre>
   *   boolean ITPT_UMH_ALARMCLOSE (in UMH.Seq_AlarmClose AlarmCloseArray);
   * </pre>
   */
  public boolean ITPT_UMH_ALARMCLOSE (UMH.GenericAlarmClose[] AlarmCloseArray);

}
