package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structSystemInfo
 * <li> <b>Repository Id</b> IDL:itransport/structSystemInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structSystemInfo {
  ...
};
 * </pre>
 */
public final class structSystemInfoHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structSystemInfo read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structSystemInfo _result = new itransport.structSystemInfo();
    _result.hostName = _input.read_string();
    _result.ipAddress = _input.read_string();
    _result.cpuUsage = _input.read_float();
    _result.totalSpace = _input.read_float();
    _result.spaceUsed = _input.read_float();
    _result.networkStatus = _input.read_string();
    _result.appStatus = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structSystemInfo _vis_value) {
    _output.write_string((java.lang.String)_vis_value.hostName);
    _output.write_string((java.lang.String)_vis_value.ipAddress);
    _output.write_float((float)_vis_value.cpuUsage);
    _output.write_float((float)_vis_value.totalSpace);
    _output.write_float((float)_vis_value.spaceUsed);
    _output.write_string((java.lang.String)_vis_value.networkStatus);
    _output.write_string((java.lang.String)_vis_value.appStatus);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structSystemInfo _vis_value) {
    any.insert_Streamable(new itransport.structSystemInfoHolder(_vis_value));
  }

  public static itransport.structSystemInfo extract (final org.omg.CORBA.Any any) {
    itransport.structSystemInfo _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structSystemInfoHolder _vis_holder = new itransport.structSystemInfoHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structSystemInfoHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[7];
          members[0] = new org.omg.CORBA.StructMember("hostName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("ipAddress", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("cpuUsage", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[3] = new org.omg.CORBA.StructMember("totalSpace", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[4] = new org.omg.CORBA.StructMember("spaceUsed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[5] = new org.omg.CORBA.StructMember("networkStatus", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("appStatus", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structSystemInfo", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structSystemInfo:1.0";
  }
}
