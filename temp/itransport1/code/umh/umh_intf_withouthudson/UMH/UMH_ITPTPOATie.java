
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
public class UMH_ITPTPOATie extends UMH_ITPTPOA {
  private UMH.UMH_ITPTOperations _delegate;
  private org.omg.PortableServer.POA _poa;

  public UMH_ITPTPOATie (final UMH.UMH_ITPTOperations _delegate) {
    this._delegate = _delegate;
  }

  public UMH_ITPTPOATie (final UMH.UMH_ITPTOperations _delegate, 
                              final org.omg.PortableServer.POA _poa) {
    this._delegate = _delegate;
    this._poa = _poa;
  }

  public UMH.UMH_ITPTOperations _delegate () {
    return this._delegate;
  }

  public void _delegate (final UMH.UMH_ITPTOperations delegate) {
    this._delegate = delegate;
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
   *   boolean UMH_ITPT_DUP_ALARM_LIST (in UMH.Seq_DupAlarmWOList DupAlarmWOListArray);
   * </pre>
   */
  public boolean UMH_ITPT_DUP_ALARM_LIST (UMH.DupAlarmWOList[] DupAlarmWOListArray) {
    return this._delegate.UMH_ITPT_DUP_ALARM_LIST(DupAlarmWOListArray);
  }

  /**
   * <pre>
   *   boolean UMH_ITPT_WO (in UMH.Seq_WO WOArray);
   * </pre>
   */
  public boolean UMH_ITPT_WO (UMH.WO[] WOArray) {
    return this._delegate.UMH_ITPT_WO(WOArray);
  }

  /**
   * <pre>
   *   boolean UMH_ITPT_FTPRETRY (in UMH.Seq_FTPRetry FTPRetryArray);
   * </pre>
   */
  public boolean UMH_ITPT_FTPRETRY (UMH.FTPRetry[] FTPRetryArray) {
    return this._delegate.UMH_ITPT_FTPRETRY(FTPRetryArray);
  }

  /**
   * <pre>
   *   boolean UMH_ITPT_SMS (in UMH.Seq_SMSSend SMSSendArray);
   * </pre>
   */
  public boolean UMH_ITPT_SMS (UMH.SMSSend[] SMSSendArray) {
    return this._delegate.UMH_ITPT_SMS(SMSSendArray);
  }

  /**
   * <pre>
   *   boolean UMH_ITPT_PING ();
   * </pre>
   */
  public boolean UMH_ITPT_PING () {
    return this._delegate.UMH_ITPT_PING();
  }

  /**
   * <pre>
   *   boolean UMH_ITPT_LOGIN (in string UserID, in string EncPwd);
   * </pre>
   */
  public boolean UMH_ITPT_LOGIN (java.lang.String UserID, 
                                 java.lang.String EncPwd) {
    return this._delegate.UMH_ITPT_LOGIN(UserID, EncPwd);
  }

}
