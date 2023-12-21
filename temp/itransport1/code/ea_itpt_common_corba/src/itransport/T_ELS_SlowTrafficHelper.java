package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_SlowTraffic
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_SlowTraffic:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_SlowTraffic {
  ...
};
 * </pre>
 */
public final class T_ELS_SlowTrafficHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_SlowTraffic read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS_SlowTraffic _result = new itransport.T_ELS_SlowTraffic();
    _result.ELSID = _input.read_long();
    _result.TrafficState = _input.read_long();
    _result.CongestionLength = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_SlowTraffic _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_long((int)_vis_value.TrafficState);
    _output.write_long((int)_vis_value.CongestionLength);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_SlowTraffic _vis_value) {
    any.insert_Streamable(new itransport.T_ELS_SlowTrafficHolder(_vis_value));
  }

  public static itransport.T_ELS_SlowTraffic extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_SlowTraffic _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_SlowTrafficHolder _vis_holder = new itransport.T_ELS_SlowTrafficHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELS_SlowTrafficHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[3];
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("TrafficState", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("CongestionLength", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "T_ELS_SlowTraffic", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_SlowTraffic:1.0";
  }
}
