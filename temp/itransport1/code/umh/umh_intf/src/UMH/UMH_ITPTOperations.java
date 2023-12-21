package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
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
   *   boolean UMH_ITPT_DUP_ALARM_LIST (in UMH.Seq_DupAlarmWOList DupAlarmWOListArray);
   * </pre>
   */
  public boolean UMH_ITPT_DUP_ALARM_LIST (UMH.DupAlarmWOList[] DupAlarmWOListArray);

  /**
   * <pre>
   *   boolean UMH_ITPT_WO (in UMH.Seq_WO WOArray);
   * </pre>
   */
  public boolean UMH_ITPT_WO (UMH.WO[] WOArray);

  /**
   * <pre>
   *   boolean UMH_ITPT_FTPRETRY (in UMH.Seq_FTPRetry FTPRetryArray);
   * </pre>
   */
  public boolean UMH_ITPT_FTPRETRY (UMH.FTPRetry[] FTPRetryArray);

  /**
   * <pre>
   *   boolean UMH_ITPT_SMS (in UMH.Seq_SMSSend SMSSendArray);
   * </pre>
   */
  public boolean UMH_ITPT_SMS (UMH.SMSSend[] SMSSendArray);

  /**
   * <pre>
   *   boolean UMH_ITPT_PING ();
   * </pre>
   */
  public boolean UMH_ITPT_PING ();

  /**
   * <pre>
   *   boolean UMH_ITPT_LOGIN (in string UserID, in string EncPwd);
   * </pre>
   */
  public boolean UMH_ITPT_LOGIN (java.lang.String UserID, 
                                 java.lang.String EncPwd);

}
