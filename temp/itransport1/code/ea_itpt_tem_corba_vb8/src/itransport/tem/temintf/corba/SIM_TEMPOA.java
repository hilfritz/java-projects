package itransport.tem.temintf.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/sim_temIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tem::temintf::corba::SIM_TEM
 * <li> <b>Repository Id</b> IDL:itransport/tem/temintf/corba/SIM_TEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface SIM_TEM {
  ...
};
 * </pre>
 */
public abstract class SIM_TEMPOA extends org.omg.PortableServer.Servant implements 
org.omg.CORBA.portable.InvokeHandler, itransport.tem.temintf.corba.SIM_TEMOperations {

  public itransport.tem.temintf.corba.SIM_TEM _this () {
   return itransport.tem.temintf.corba.SIM_TEMHelper.narrow(super._this_object());
  }

  public itransport.tem.temintf.corba.SIM_TEM _this (org.omg.CORBA.ORB orb) {
    return itransport.tem.temintf.corba.SIM_TEMHelper.narrow(super._this_object(orb));
  }

  public java.lang.String[] _all_interfaces (final org.omg.PortableServer.POA poa, final byte[] objectId) {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/tem/temintf/corba/SIM_TEM:1.0"
  };

  private static java.util.Dictionary _methods = new java.util.Hashtable();

  static {
  _methods.put("SI_EventImpact", new int[] { 0, 0 });
  _methods.put("SI_ActionPlanMOE", new int[] { 0, 1 });
  _methods.put("SI_IP_request", new int[] { 0, 2 });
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
        return itransport.tem.temintf.corba.SIM_TEMPOA._invoke(this, method[1], _input, handler);
      }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }

  public static org.omg.CORBA.portable.OutputStream _invoke (itransport.tem.temintf.corba.SIM_TEMOperations _self,
                                                             int _method_id,
                                                             org.omg.CORBA.portable.InputStream _input,
                                                             org.omg.CORBA.portable.ResponseHandler _handler) {
  org.omg.CORBA.portable.OutputStream _output = null;
  {
    switch (_method_id) {
    case 0: {
      int sim_id;
      sim_id = _input.read_long();
      long sim_end_time;
      sim_end_time = _input.read_longlong();
      float ave_speed;
      ave_speed = _input.read_float();
      int ave_delay;
      ave_delay = _input.read_long();
      int ave_density;
      ave_density = _input.read_long();
      java.lang.String[] Road_Name;
      Road_Name = itransport.StringListHelper.read(_input);
      float[] Q_Length;
      Q_Length = itransport.FloatListHelper.read(_input);
      boolean _result = _self.SI_EventImpact(sim_id, sim_end_time, ave_speed, ave_delay, 
                                             ave_density, Road_Name, Q_Length);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 1: {
      int sim_id;
      sim_id = _input.read_long();
      long sim_end_time;
      sim_end_time = _input.read_longlong();
      float ave_speed;
      ave_speed = _input.read_float();
      int ave_delay;
      ave_delay = _input.read_long();
      int ave_density;
      ave_density = _input.read_long();
      int time_restore_los;
      time_restore_los = _input.read_long();
      java.lang.String[] Road_Name;
      Road_Name = itransport.StringListHelper.read(_input);
      boolean _result = _self.SI_ActionPlanMOE(sim_id, sim_end_time, ave_speed, 
                                               ave_delay, ave_density, time_restore_los, 
                                               Road_Name);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 2: {
      itransport.structTEMIR inc;
      inc = itransport.structTEMIRHelper.read(_input);
      boolean _result = _self.SI_IP_request(inc);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }
  }
}
