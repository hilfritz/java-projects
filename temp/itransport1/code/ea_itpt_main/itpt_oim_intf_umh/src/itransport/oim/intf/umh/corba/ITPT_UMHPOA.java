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
public abstract class ITPT_UMHPOA extends org.omg.PortableServer.Servant implements 
org.omg.CORBA.portable.InvokeHandler, itransport.oim.intf.umh.corba.ITPT_UMHOperations {

  public itransport.oim.intf.umh.corba.ITPT_UMH _this () {
   return itransport.oim.intf.umh.corba.ITPT_UMHHelper.narrow(super._this_object());
  }

  public itransport.oim.intf.umh.corba.ITPT_UMH _this (org.omg.CORBA.ORB orb) {
    return itransport.oim.intf.umh.corba.ITPT_UMHHelper.narrow(super._this_object(orb));
  }

  @Override
public java.lang.String[] _all_interfaces (final org.omg.PortableServer.POA poa, final byte[] objectId) {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:UMH/ITPT_UMH:1.0"
  };

  private static java.util.Dictionary _methods = new java.util.Hashtable();

  static {
  _methods.put("ITPT_UMH_EMALARMOPEN", new int[] { 0, 0 });
  _methods.put("ITPT_UMH_GLALARMOPEN", new int[] { 0, 1 });
  _methods.put("ITPT_UMH_GLALARMCLOSE", new int[] { 0, 2 });
  _methods.put("ITPT_UMH_FTPDONE", new int[] { 0, 3 });
  _methods.put("ITPT_UMH_SMS", new int[] { 0, 4 });
  _methods.put("ITPT_UMH_SHUTDOWN", new int[] { 0, 5 });
  _methods.put("ITPT_UMH_PING", new int[] { 0, 6 });
  _methods.put("ITPT_UMH_EQPSTATUS", new int[] { 0, 7 });
  _methods.put("ITPT_UMH_LOGIN", new int[] { 0, 8 });
  _methods.put("ITPT_UMH_ALARMOPEN", new int[] { 0, 9 });
  _methods.put("ITPT_UMH_ALARMCLOSE", new int[] { 0, 10 });
  }

@Override
public org.omg.CORBA.portable.OutputStream _invoke (java.lang.String opName,
                                                      org.omg.CORBA.portable.InputStream _input,
                                                      org.omg.CORBA.portable.ResponseHandler handler) {
    int[] method = (int[]) _methods.get(opName);
    if (method == null) {
      throw new org.omg.CORBA.BAD_OPERATION();
    }
    switch (method[0]) {
      case 0: {
        return itransport.oim.intf.umh.corba.ITPT_UMHPOA._invoke(this, method[1], _input, handler);
      }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }

  public static org.omg.CORBA.portable.OutputStream _invoke (itransport.oim.intf.umh.corba.ITPT_UMHOperations _self,
                                                             int _method_id,
                                                             org.omg.CORBA.portable.InputStream _input,
                                                             org.omg.CORBA.portable.ResponseHandler _handler) {
  org.omg.CORBA.portable.OutputStream _output = null;
  {
    switch (_method_id) {
    case 0: {
      itransport.oim.intf.umh.corba.GenericAlarmOpen[] EMAlarmOpenArray;
      EMAlarmOpenArray = itransport.oim.intf.umh.corba.Seq_EMASAlarmOpenHelper.read(_input);
      boolean _result = _self.ITPT_UMH_EMALARMOPEN(EMAlarmOpenArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 1: {
      itransport.oim.intf.umh.corba.GenericAlarmOpen[] GLAlarmOpenArray;
      GLAlarmOpenArray = itransport.oim.intf.umh.corba.Seq_GLIDEAlarmOpenHelper.read(_input);
      boolean _result = _self.ITPT_UMH_GLALARMOPEN(GLAlarmOpenArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 2: {
      itransport.oim.intf.umh.corba.GenericAlarmClose[] GLAlarmCloseArray;
      GLAlarmCloseArray = itransport.oim.intf.umh.corba.Seq_GLIDEAlarmCloseHelper.read(_input);
      boolean _result = _self.ITPT_UMH_GLALARMCLOSE(GLAlarmCloseArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 3: {
      itransport.oim.intf.umh.corba.FTPDone[] FTPDoneArray;
      FTPDoneArray = itransport.oim.intf.umh.corba.Seq_FTPDoneHelper.read(_input);
      boolean _result = _self.ITPT_UMH_FTPDONE(FTPDoneArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 4: {
      itransport.oim.intf.umh.corba.SMSRecv[] SMSRecvArray;
      SMSRecvArray = itransport.oim.intf.umh.corba.Seq_SMSRecvHelper.read(_input);
      boolean _result = _self.ITPT_UMH_SMS(SMSRecvArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 5: {
      itransport.oim.intf.umh.corba.ShutdownSignal[] ShutdownSignalArray;
      ShutdownSignalArray = itransport.oim.intf.umh.corba.Seq_ShutdownSignalHelper.read(_input);
      boolean _result = _self.ITPT_UMH_SHUTDOWN(ShutdownSignalArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 6: {
      boolean _result = _self.ITPT_UMH_PING();
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 7: {
      itransport.oim.intf.umh.corba.EqptStatus[] EqptStatusArray;
      EqptStatusArray = itransport.oim.intf.umh.corba.Seq_EqptStatusHelper.read(_input);
      boolean _result = _self.ITPT_UMH_EQPSTATUS(EqptStatusArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 8: {
      java.lang.String UserID;
      UserID = _input.read_string();
      java.lang.String EncPwd;
      EncPwd = _input.read_string();
      boolean _result = _self.ITPT_UMH_LOGIN(UserID, EncPwd);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 9: {
      itransport.oim.intf.umh.corba.GenericAlarmOpen[] AlarmOpenArray;
      AlarmOpenArray = itransport.oim.intf.umh.corba.Seq_AlarmOpenHelper.read(_input);
      boolean _result = _self.ITPT_UMH_ALARMOPEN(AlarmOpenArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    case 10: {
      itransport.oim.intf.umh.corba.GenericAlarmClose[] AlarmCloseArray;
      AlarmCloseArray = itransport.oim.intf.umh.corba.Seq_AlarmCloseHelper.read(_input);
      boolean _result = _self.ITPT_UMH_ALARMCLOSE(AlarmCloseArray);
      _output = _handler.createReply();
      _output.write_boolean(_result);
      return _output;
    }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }
  }
}
