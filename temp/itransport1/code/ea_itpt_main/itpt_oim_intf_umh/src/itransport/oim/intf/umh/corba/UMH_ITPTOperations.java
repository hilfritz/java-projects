package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::UMH_ITPT
 * <li> <b>Repository Id</b> IDL:UMH/UMH_ITPT:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface UMH_ITPT {
  ...
};
 * </pre>
 */
public interface UMH_ITPTOperations {
  /**
   * <pre>
   *   boolean UMH_ITPT_LOGIN (in string UserID, in string EncPwd);
   * </pre>
   */
  public boolean UMH_ITPT_LOGIN (java.lang.String UserID, 
                                 java.lang.String EncPwd);

  /**
   * <pre>
   *   boolean UMH_ITPT_PING ();
   * </pre>
   */
  public boolean UMH_ITPT_PING ();

  /**
   * <pre>
   *   boolean UMH_ITPT_SMS (in UMH.Seq_SMSSend SMSSendArray);
   * </pre>
   */
  public boolean UMH_ITPT_SMS (itransport.oim.intf.umh.corba.SMSSend[] SMSSendArray);

  /**
   * <pre>
   *   boolean UMH_ITPT_FTPRETRY (in UMH.Seq_FTPRetry FTPRetryArray);
   * </pre>
   */
  public boolean UMH_ITPT_FTPRETRY (itransport.oim.intf.umh.corba.FTPRetry[] FTPRetryArray);

  /**
   * <pre>
   *   boolean UMH_ITPT_WO (in UMH.Seq_WO WOArray);
   * </pre>
   */
  public boolean UMH_ITPT_WO (itransport.oim.intf.umh.corba.WO[] WOArray);

  /**
   * <pre>
   *   boolean UMH_ITPT_DUP_ALARM_LIST (in UMH.Seq_DupAlarmWOList DupAlarmWOListArray);
   * </pre>
   */
  public boolean UMH_ITPT_DUP_ALARM_LIST (itransport.oim.intf.umh.corba.DupAlarmWOList[] DupAlarmWOListArray);

}
