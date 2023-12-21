package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::SysInfo
 * <li> <b>Repository Id</b> IDL:itransport/SysInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SysInfo {
  ...
};
 * </pre>
 */
public final class SysInfoHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SysInfo read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SysInfo _result = new itransport.SysInfo();
    _result.serverName = _input.read_string();
    _result.serverIP = _input.read_string();
    _result.cpuUsage = _input.read_float();
    _result.physicalMemoryTotal = _input.read_longlong();
    _result.physicalMemoryInUse = _input.read_longlong();
    _result.virtualMemoryTotal = _input.read_longlong();
    _result.virtualMemoryInUse = _input.read_longlong();
    _result.localDiskSpaceTotal = _input.read_longlong();
    _result.localDiskSpaceInUse = _input.read_longlong();
    _result.sanDiskSpaceTotal = _input.read_longlong();
    _result.sanDiskSpaceInUse = _input.read_longlong();
    _result.applicationStatus = _input.read_boolean();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SysInfo _vis_value) {
    _output.write_string((java.lang.String)_vis_value.serverName);
    _output.write_string((java.lang.String)_vis_value.serverIP);
    _output.write_float((float)_vis_value.cpuUsage);
    _output.write_longlong((long)_vis_value.physicalMemoryTotal);
    _output.write_longlong((long)_vis_value.physicalMemoryInUse);
    _output.write_longlong((long)_vis_value.virtualMemoryTotal);
    _output.write_longlong((long)_vis_value.virtualMemoryInUse);
    _output.write_longlong((long)_vis_value.localDiskSpaceTotal);
    _output.write_longlong((long)_vis_value.localDiskSpaceInUse);
    _output.write_longlong((long)_vis_value.sanDiskSpaceTotal);
    _output.write_longlong((long)_vis_value.sanDiskSpaceInUse);
    _output.write_boolean((boolean)_vis_value.applicationStatus);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SysInfo _vis_value) {
    any.insert_Streamable(new itransport.SysInfoHolder(_vis_value));
  }

  public static itransport.SysInfo extract (final org.omg.CORBA.Any any) {
    itransport.SysInfo _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SysInfoHolder _vis_holder = new itransport.SysInfoHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SysInfoHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          if (_initializing) {
            return _orb().create_recursive_tc(id());
          }
          _initializing = true;
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[12];
          members[0] = new org.omg.CORBA.StructMember("serverName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("serverIP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("cpuUsage", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[3] = new org.omg.CORBA.StructMember("physicalMemoryTotal", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("physicalMemoryInUse", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("virtualMemoryTotal", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[6] = new org.omg.CORBA.StructMember("virtualMemoryInUse", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[7] = new org.omg.CORBA.StructMember("localDiskSpaceTotal", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[8] = new org.omg.CORBA.StructMember("localDiskSpaceInUse", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[9] = new org.omg.CORBA.StructMember("sanDiskSpaceTotal", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[10] = new org.omg.CORBA.StructMember("sanDiskSpaceInUse", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[11] = new org.omg.CORBA.StructMember("applicationStatus", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          _type = _orb().create_struct_tc(id(), "SysInfo", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SysInfo:1.0";
  }
}
