package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Weather
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Weather:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Weather {
  ...
};
 * </pre>
 */
public final class T_ELS_WeatherHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_Weather read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS_Weather _result = new itransport.T_ELS_Weather();
    _result.ELSID = _input.read_long();
    _result.Condition = _input.read_long();
    _result.Event = _input.read_long();
    _result.Opinion = _input.read_long();
    _result.Visibility = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_Weather _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_long((int)_vis_value.Condition);
    _output.write_long((int)_vis_value.Event);
    _output.write_long((int)_vis_value.Opinion);
    _output.write_long((int)_vis_value.Visibility);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_Weather _vis_value) {
    any.insert_Streamable(new itransport.T_ELS_WeatherHolder(_vis_value));
  }

  public static itransport.T_ELS_Weather extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_Weather _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_WeatherHolder _vis_holder = new itransport.T_ELS_WeatherHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELS_WeatherHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[5];
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("Condition", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("Event", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("Opinion", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Visibility", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "T_ELS_Weather", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_Weather:1.0";
  }
}
