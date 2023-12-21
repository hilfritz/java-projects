package itransport.sim.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/tem_simIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::sim::corba::TEM_SIM
 * <li> <b>Repository Id</b> IDL:itransport/sim/corba/TEM_SIM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface TEM_SIM {
  ...
};
 * </pre>
 */
public abstract class TEM_SIMPOA extends org.omg.PortableServer.Servant implements 
org.omg.CORBA.portable.InvokeHandler, itransport.sim.corba.TEM_SIMOperations {

  public itransport.sim.corba.TEM_SIM _this () {
   return itransport.sim.corba.TEM_SIMHelper.narrow(super._this_object());
  }

  public itransport.sim.corba.TEM_SIM _this (org.omg.CORBA.ORB orb) {
    return itransport.sim.corba.TEM_SIMHelper.narrow(super._this_object(orb));
  }

  public java.lang.String[] _all_interfaces (final org.omg.PortableServer.POA poa, final byte[] objectId) {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/sim/corba/TEM_SIM:1.0"
  };

  private static java.util.Dictionary _methods = new java.util.Hashtable();

  static {
  _methods.put("IS_SIMRequest", new int[] { 0, 0 });
  _methods.put("IS_MSIMRequest", new int[] { 0, 1 });
  _methods.put("IS_IP", new int[] { 0, 2 });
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
        return itransport.sim.corba.TEM_SIMPOA._invoke(this, method[1], _input, handler);
      }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }

  public static org.omg.CORBA.portable.OutputStream _invoke (itransport.sim.corba.TEM_SIMOperations _self,
                                                             int _method_id,
                                                             org.omg.CORBA.portable.InputStream _input,
                                                             org.omg.CORBA.portable.ResponseHandler _handler) {
  org.omg.CORBA.portable.OutputStream _output = null;
  {
    switch (_method_id) {
    case 0: {
      int req_id;
      req_id = _input.read_long();
      java.lang.String req_type;
      req_type = _input.read_string();
      long start_time;
      start_time = _input.read_longlong();
      int duration;
      duration = _input.read_long();
      int Range_length;
      Range_length = _input.read_long();
      java.lang.String linkid_list;
      linkid_list = _input.read_string();
      java.lang.String irlength_list;
      irlength_list = _input.read_string();
      java.lang.String disttoupnode_list;
      disttoupnode_list = _input.read_string();
      java.lang.String zoneid_list;
      zoneid_list = _input.read_string();
      itransport.structSIMIR inc;
      inc = itransport.structSIMIRHelper.read(_input);
      itransport.structIPCmd[] tem_ip;
      tem_ip = itransport.IPCmdListHelper.read(_input);
      boolean _result = _self.IS_SIMRequest(req_id, req_type, start_time, duration, 
                                            Range_length, linkid_list, irlength_list, 
                                            disttoupnode_list, zoneid_list, inc, 
                                            tem_ip);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 1: {
      int req_id;
      req_id = _input.read_long();
      java.lang.String req_type;
      req_type = _input.read_string();
      long start_time;
      start_time = _input.read_longlong();
      int duration;
      duration = _input.read_long();
      int Range_length;
      Range_length = _input.read_long();
      java.lang.String linkid_list;
      linkid_list = _input.read_string();
      java.lang.String irlength_list;
      irlength_list = _input.read_string();
      java.lang.String disttoupnode_list;
      disttoupnode_list = _input.read_string();
      java.lang.String zoneid_list;
      zoneid_list = _input.read_string();
      itransport.structSIMIR[] inc_list;
      inc_list = itransport.sim.SIMIRListHelper.read(_input);
      itransport.sim.structSIMIRIP[] tem_ip_list;
      tem_ip_list = itransport.sim.SIMIRIPListHelper.read(_input);
      boolean _result = _self.IS_MSIMRequest(req_id, req_type, start_time, duration, 
                                             Range_length, linkid_list, irlength_list, 
                                             disttoupnode_list, zoneid_list, inc_list, 
                                             tem_ip_list);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 2: {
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
      boolean _result = _self.IS_IP(ir_id, ip_id, gen_date, cmd_list, glideRelatedIPFlag);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }
  }
}
