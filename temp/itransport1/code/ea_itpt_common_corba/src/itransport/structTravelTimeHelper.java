package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structTravelTime
 * <li> <b>Repository Id</b> IDL:itransport/structTravelTime:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structTravelTime {
  ...
};
 * </pre>
 */
public final class structTravelTimeHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structTravelTime read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structTravelTime _result = new itransport.structTravelTime();
    _result.entrance_name = _input.read_string();
    _result.exit_name = _input.read_string();
    _result.travel_time = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structTravelTime _vis_value) {
    _output.write_string((java.lang.String)_vis_value.entrance_name);
    _output.write_string((java.lang.String)_vis_value.exit_name);
    _output.write_long((int)_vis_value.travel_time);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structTravelTime _vis_value) {
    any.insert_Streamable(new itransport.structTravelTimeHolder(_vis_value));
  }

  public static itransport.structTravelTime extract (final org.omg.CORBA.Any any) {
    itransport.structTravelTime _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structTravelTimeHolder _vis_holder = new itransport.structTravelTimeHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structTravelTimeHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("entrance_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("exit_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("travel_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "structTravelTime", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structTravelTime:1.0";
  }
}
