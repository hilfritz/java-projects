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
public abstract class UMH_ITPTPOA extends org.omg.PortableServer.Servant implements 
org.omg.CORBA.portable.InvokeHandler, UMH.UMH_ITPTOperations {

  public UMH.UMH_ITPT _this () {
   return UMH.UMH_ITPTHelper.narrow(super._this_object());
  }

  public UMH.UMH_ITPT _this (org.omg.CORBA.ORB orb) {
    return UMH.UMH_ITPTHelper.narrow(super._this_object(orb));
  }

  public java.lang.String[] _all_interfaces (final org.omg.PortableServer.POA poa, final byte[] objectId) {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:UMH/UMH_ITPT:1.0"
  };

  private static java.util.Dictionary _methods = new java.util.Hashtable();

  static {
    _methods.put("UMH_ITPT_DUP_ALARM_LIST", new int[] { 0, 0 });
    _methods.put("UMH_ITPT_WO", new int[] { 0, 1 });
    _methods.put("UMH_ITPT_FTPRETRY", new int[] { 0, 2 });
    _methods.put("UMH_ITPT_SMS", new int[] { 0, 3 });
    _methods.put("UMH_ITPT_PING", new int[] { 0, 4 });
    _methods.put("UMH_ITPT_LOGIN", new int[] { 0, 5 });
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
        return UMH.UMH_ITPTPOA._invoke(this, method[1], _input, handler);
      }
    }
    throw new org.omg.CORBA.BAD_OPERATION();
  }

  public static org.omg.CORBA.portable.OutputStream _invoke (UMH.UMH_ITPTOperations _self,
                                                             int _method_id,
                                                             org.omg.CORBA.portable.InputStream _input,
                                                             org.omg.CORBA.portable.ResponseHandler _handler) {
  org.omg.CORBA.portable.OutputStream _output = null;
  {
    switch (_method_id) {
    case 0: {
      UMH.DupAlarmWOList[] DupAlarmWOListArray;
      DupAlarmWOListArray = UMH.Seq_DupAlarmWOListHelper.read(_input);
      boolean _result = _self.UMH_ITPT_DUP_ALARM_LIST(DupAlarmWOListArray);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 1: {
      UMH.WO[] WOArray;
      WOArray = UMH.Seq_WOHelper.read(_input);
      boolean _result = _self.UMH_ITPT_WO(WOArray);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 2: {
      UMH.FTPRetry[] FTPRetryArray;
      FTPRetryArray = UMH.Seq_FTPRetryHelper.read(_input);
      boolean _result = _self.UMH_ITPT_FTPRETRY(FTPRetryArray);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 3: {
      UMH.SMSSend[] SMSSendArray;
      SMSSendArray = UMH.Seq_SMSSendHelper.read(_input);
      boolean _result = _self.UMH_ITPT_SMS(SMSSendArray);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 4: {
      boolean _result = _self.UMH_ITPT_PING();
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 5: {
      java.lang.String UserID;
      UserID = _input.read_string();
      java.lang.String EncPwd;
      EncPwd = _input.read_string();
      boolean _result = _self.UMH_ITPT_LOGIN(UserID, EncPwd);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    }
    throw new org.omg.CORBA.BAD_OPERATION();
  }
  }
}
