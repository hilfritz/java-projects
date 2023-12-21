package itransport.tim.dem.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_demIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tim::dem::corba::TEM_DEM
 * <li> <b>Repository Id</b> IDL:itransport/tim/dem/corba/TEM_DEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface TEM_DEM {
  ...
};
 * </pre>
 */
public abstract class TEM_DEMPOA extends org.omg.PortableServer.Servant implements 
org.omg.CORBA.portable.InvokeHandler, itransport.tim.dem.corba.TEM_DEMOperations {

  public itransport.tim.dem.corba.TEM_DEM _this () {
   return itransport.tim.dem.corba.TEM_DEMHelper.narrow(super._this_object());
  }

  public itransport.tim.dem.corba.TEM_DEM _this (org.omg.CORBA.ORB orb) {
    return itransport.tim.dem.corba.TEM_DEMHelper.narrow(super._this_object(orb));
  }

  public java.lang.String[] _all_interfaces (final org.omg.PortableServer.POA poa, final byte[] objectId) {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/tim/dem/corba/TEM_DEM:1.0"
  };

  private static java.util.Dictionary _methods = new java.util.Hashtable();

  static {
  _methods.put("ID_IP", new int[] { 0, 0 });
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
        return itransport.tim.dem.corba.TEM_DEMPOA._invoke(this, method[1], _input, handler);
      }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }

  public static org.omg.CORBA.portable.OutputStream _invoke (itransport.tim.dem.corba.TEM_DEMOperations _self,
                                                             int _method_id,
                                                             org.omg.CORBA.portable.InputStream _input,
                                                             org.omg.CORBA.portable.ResponseHandler _handler) {
  org.omg.CORBA.portable.OutputStream _output = null;
  {
    switch (_method_id) {
    case 0: {
      int ir_id;
      ir_id = _input.read_long();
      int ip_id;
      ip_id = _input.read_long();
      long gen_date;
      gen_date = _input.read_longlong();
      itransport.structIPCmd[] cmd_list;
      cmd_list = itransport.IPCmdListHelper.read(_input);
      int glideRelatedIPFlag;
      glideRelatedIPFlag = _input.read_long();
      boolean _result = _self.ID_IP(ir_id, ip_id, gen_date, cmd_list, glideRelatedIPFlag);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }
  }
}
