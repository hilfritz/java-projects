
package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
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
public class ITPT_UMHPOATie extends ITPT_UMHPOA {
  private itransport.oim.intf.umh.corba.ITPT_UMHOperations _delegate;
  private org.omg.PortableServer.POA _poa;

  public ITPT_UMHPOATie (final itransport.oim.intf.umh.corba.ITPT_UMHOperations _delegate) {
    this._delegate = _delegate;
  }

  public ITPT_UMHPOATie (final itransport.oim.intf.umh.corba.ITPT_UMHOperations _delegate, 
                              final org.omg.PortableServer.POA _poa) {
    this._delegate = _delegate;
    this._poa = _poa;
  }

  public itransport.oim.intf.umh.corba.ITPT_UMHOperations _delegate () {
    return this._delegate;
  }

  public void _delegate (final itransport.oim.intf.umh.corba.ITPT_UMHOperations the_delegate) {
    this._delegate = the_delegate;
  }

  @Override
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
   *   boolean ITPT_UMH_ALARMCLOSE (in UMH.Seq_AlarmClose AlarmCloseArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_ALARMCLOSE (itransport.oim.intf.umh.corba.GenericAlarmClose[] AlarmCloseArray) {
    return this._delegate.ITPT_UMH_ALARMCLOSE(AlarmCloseArray);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_ALARMOPEN (in UMH.Seq_AlarmOpen AlarmOpenArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_ALARMOPEN (itransport.oim.intf.umh.corba.GenericAlarmOpen[] AlarmOpenArray) {
    return this._delegate.ITPT_UMH_ALARMOPEN(AlarmOpenArray);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_LOGIN (in string UserID, in string EncPwd);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_LOGIN (java.lang.String UserID, 
                                 java.lang.String EncPwd) {
    return this._delegate.ITPT_UMH_LOGIN(UserID, EncPwd);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_EQPSTATUS (in UMH.Seq_EqptStatus EqptStatusArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_EQPSTATUS (itransport.oim.intf.umh.corba.EqptStatus[] EqptStatusArray) {
    return this._delegate.ITPT_UMH_EQPSTATUS(EqptStatusArray);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_PING ();
   * </pre>
   */
  @Override
public boolean ITPT_UMH_PING () {
    return this._delegate.ITPT_UMH_PING();
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_SHUTDOWN (in UMH.Seq_ShutdownSignal ShutdownSignalArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_SHUTDOWN (itransport.oim.intf.umh.corba.ShutdownSignal[] ShutdownSignalArray) {
    return this._delegate.ITPT_UMH_SHUTDOWN(ShutdownSignalArray);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_SMS (in UMH.Seq_SMSRecv SMSRecvArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_SMS (itransport.oim.intf.umh.corba.SMSRecv[] SMSRecvArray) {
    return this._delegate.ITPT_UMH_SMS(SMSRecvArray);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_FTPDONE (in UMH.Seq_FTPDone FTPDoneArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_FTPDONE (itransport.oim.intf.umh.corba.FTPDone[] FTPDoneArray) {
    return this._delegate.ITPT_UMH_FTPDONE(FTPDoneArray);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_GLALARMCLOSE (in UMH.Seq_GLIDEAlarmClose GLAlarmCloseArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_GLALARMCLOSE (itransport.oim.intf.umh.corba.GenericAlarmClose[] GLAlarmCloseArray) {
    return this._delegate.ITPT_UMH_GLALARMCLOSE(GLAlarmCloseArray);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_GLALARMOPEN (in UMH.Seq_GLIDEAlarmOpen GLAlarmOpenArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_GLALARMOPEN (itransport.oim.intf.umh.corba.GenericAlarmOpen[] GLAlarmOpenArray) {
    return this._delegate.ITPT_UMH_GLALARMOPEN(GLAlarmOpenArray);
  }

  /**
   * <pre>
   *   boolean ITPT_UMH_EMALARMOPEN (in UMH.Seq_EMASAlarmOpen EMAlarmOpenArray);
   * </pre>
   */
  @Override
public boolean ITPT_UMH_EMALARMOPEN (itransport.oim.intf.umh.corba.GenericAlarmOpen[] EMAlarmOpenArray) {
    return this._delegate.ITPT_UMH_EMALARMOPEN(EMAlarmOpenArray);
  }

}
