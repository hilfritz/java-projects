package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_SlowTraffic
 * <li> <b>Repository Id</b> IDL:itransport/IR_SlowTraffic:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_SlowTraffic {
  ...
};
 * </pre>
 */
public final class IR_SlowTrafficHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR_SlowTraffic read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IR_SlowTraffic _result = new itransport.IR_SlowTraffic();
    _result.IR_ID = _input.read_long();
    _result.START_TIME = _input.read_longlong();
    _result.TRAFFIC_STATE = _input.read_octet();
    _result.CUMU_CONGT = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR_SlowTraffic _vis_value) {
    _output.write_long((int)_vis_value.IR_ID);
    _output.write_longlong((long)_vis_value.START_TIME);
    _output.write_octet((byte)_vis_value.TRAFFIC_STATE);
    _output.write_long((int)_vis_value.CUMU_CONGT);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR_SlowTraffic _vis_value) {
    any.insert_Streamable(new itransport.IR_SlowTrafficHolder(_vis_value));
  }

  public static itransport.IR_SlowTraffic extract (final org.omg.CORBA.Any any) {
    itransport.IR_SlowTraffic _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IR_SlowTrafficHolder _vis_holder = new itransport.IR_SlowTrafficHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IR_SlowTrafficHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[4];
          members[0] = new org.omg.CORBA.StructMember("IR_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("START_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("TRAFFIC_STATE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("CUMU_CONGT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "IR_SlowTraffic", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_SlowTraffic:1.0";
  }
}
