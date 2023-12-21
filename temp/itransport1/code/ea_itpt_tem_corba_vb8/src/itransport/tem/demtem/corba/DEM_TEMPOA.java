package itransport.tem.demtem.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/dem_temIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::tem::demtem::corba::DEM_TEM
 * <li> <b>Repository Id</b> IDL:itransport/tem/demtem/corba/DEM_TEM:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface DEM_TEM {
  ...
};
 * </pre>
 */
public abstract class DEM_TEMPOA extends org.omg.PortableServer.Servant implements 
org.omg.CORBA.portable.InvokeHandler, itransport.tem.demtem.corba.DEM_TEMOperations {

  public itransport.tem.demtem.corba.DEM_TEM _this () {
   return itransport.tem.demtem.corba.DEM_TEMHelper.narrow(super._this_object());
  }

  public itransport.tem.demtem.corba.DEM_TEM _this (org.omg.CORBA.ORB orb) {
    return itransport.tem.demtem.corba.DEM_TEMHelper.narrow(super._this_object(orb));
  }

  public java.lang.String[] _all_interfaces (final org.omg.PortableServer.POA poa, final byte[] objectId) {
    return __ids;
  }

  private static java.lang.String[] __ids = {
    "IDL:itransport/tem/demtem/corba/DEM_TEM:1.0"
  };

  private static java.util.Dictionary _methods = new java.util.Hashtable();

  static {
  _methods.put("DI_GLIDE_DS", new int[] { 0, 0 });
  _methods.put("DI_IR_New", new int[] { 0, 1 });
  _methods.put("DI_IR_Update", new int[] { 0, 2 });
  _methods.put("DI_IR_Finish", new int[] { 0, 3 });
  _methods.put("DI_IRList_New", new int[] { 0, 4 });
  _methods.put("DI_IRList_Update", new int[] { 0, 5 });
  _methods.put("DI_Activated_IP", new int[] { 0, 6 });
  _methods.put("DI_Ping", new int[] { 0, 7 });
  _methods.put("DI_IP_Manual", new int[] { 0, 8 });
  _methods.put("DI_Need_IP", new int[] { 0, 9 });
  _methods.put("DI_Reload_Property_File", new int[] { 0, 10 });
  _methods.put("DI_Get_System_Info", new int[] { 0, 11 });
  _methods.put("DI_Get_PptyFile", new int[] { 0, 12 });
  _methods.put("DI_AppUpgrade", new int[] { 0, 13 });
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
        return itransport.tem.demtem.corba.DEM_TEMPOA._invoke(this, method[1], _input, handler);
      }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }

  public static org.omg.CORBA.portable.OutputStream _invoke (itransport.tem.demtem.corba.DEM_TEMOperations _self,
                                                             int _method_id,
                                                             org.omg.CORBA.portable.InputStream _input,
                                                             org.omg.CORBA.portable.ResponseHandler _handler) {
  org.omg.CORBA.portable.OutputStream _output = null;
  {
    switch (_method_id) {
    case 0: {
      long time;
      time = _input.read_longlong();
      java.lang.String region_name;
      region_name = _input.read_string();
      int[] sa_no;
      sa_no = itransport.IntListHelper.read(_input);
      int[] ds;
      ds = itransport.IntListHelper.read(_input);
      boolean _result = _self.DI_GLIDE_DS(time, region_name, sa_no, ds);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 1: {
      itransport.structTEMIR inc;
      inc = itransport.structTEMIRHelper.read(_input);
      boolean _result = _self.DI_IR_New(inc);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 2: {
      itransport.structTEMIR inc;
      inc = itransport.structTEMIRHelper.read(_input);
      boolean _result = _self.DI_IR_Update(inc);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 3: {
      int ir_id;
      ir_id = _input.read_long();
      boolean _result = _self.DI_IR_Finish(ir_id);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 4: {
      itransport.structTEMIR[] inc;
      inc = itransport.TEMIRListHelper.read(_input);
      boolean _result = _self.DI_IRList_New(inc);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 5: {
      itransport.structTEMIR[] inc;
      inc = itransport.TEMIRListHelper.read(_input);
      boolean _result = _self.DI_IRList_Update(inc);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 6: {
      int ir_id;
      ir_id = _input.read_long();
      int ip_id;
      ip_id = _input.read_long();
      long activated_date;
      activated_date = _input.read_longlong();
      itransport.structIPCmd[] ap_list;
      ap_list = itransport.IPCmdListHelper.read(_input);
      boolean _result = _self.DI_Activated_IP(ir_id, ip_id, activated_date, ap_list);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 7: {
      boolean _result = _self.DI_Ping();
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 8: {
      boolean manaul;
      manaul = _input.read_boolean();
      int ir_id;
      ir_id = _input.read_long();
      int _result = _self.DI_IP_Manual(manaul, ir_id);
      _output = _handler.createReply();
      _output.write_long((int)_result);
      return _output;
    }
    case 9: {
      boolean flag;
      flag = _input.read_boolean();
      boolean _result = _self.DI_Need_IP(flag);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 10: {
      java.lang.String fileName;
      fileName = _input.read_string();
      byte[] pptyFile;
      pptyFile = itransport.OctetListHelper.read(_input);
      boolean _result = _self.DI_Reload_Property_File(fileName, pptyFile);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    case 11: {
      short interval;
      interval = _input.read_short();
      itransport.SysInfoHolder sysInfo = new itransport.SysInfoHolder();
      boolean _result = _self.DI_Get_System_Info(interval, sysInfo);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      if (sysInfo.value == null) {
        throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
      }
      itransport.SysInfoHelper.write(_output, sysInfo.value);
      return _output;
    }
    case 12: {
      java.lang.String fileName;
      fileName = _input.read_string();
      itransport.OctetListHolder pptyFile = new itransport.OctetListHolder();
      boolean _result = _self.DI_Get_PptyFile(fileName, pptyFile);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      itransport.OctetListHelper.write(_output, pptyFile.value);
      return _output;
    }
    case 13: {
      java.lang.String destination;
      destination = _input.read_string();
      byte[] appFile;
      appFile = itransport.OctetListHelper.read(_input);
      boolean _result = _self.DI_AppUpgrade(destination, appFile);
      _output = _handler.createReply();
      _output.write_boolean((boolean)_result);
      return _output;
    }
    }
    throw new org.omg.CORBA.BAD_OPERATION(2, org.omg.CORBA.CompletionStatus.COMPLETED_NO);
  }
  }
}
