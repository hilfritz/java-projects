package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_VehicleBreakdown
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_VehicleBreakdown:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_VehicleBreakdown {
  ...
};
 * </pre>
 */
public final class T_ELS_VehicleBreakdownHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_VehicleBreakdown read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS_VehicleBreakdown _result = new itransport.T_ELS_VehicleBreakdown();
    _result.ELSID = _input.read_long();
    _result.BreakType = _input.read_long();
    _result.BreakTypeOther = _input.read_string();
    _result.DangerType = _input.read_long();
    _result.DangerTypeOther = _input.read_string();
    _result.DamageVeh = _input.read_string();
    _result.DTRemShd = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_VehicleBreakdown _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_long((int)_vis_value.BreakType);
    _output.write_string((java.lang.String)_vis_value.BreakTypeOther);
    _output.write_long((int)_vis_value.DangerType);
    _output.write_string((java.lang.String)_vis_value.DangerTypeOther);
    _output.write_string((java.lang.String)_vis_value.DamageVeh);
    _output.write_longlong((long)_vis_value.DTRemShd);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_VehicleBreakdown _vis_value) {
    any.insert_Streamable(new itransport.T_ELS_VehicleBreakdownHolder(_vis_value));
  }

  public static itransport.T_ELS_VehicleBreakdown extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_VehicleBreakdown _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_VehicleBreakdownHolder _vis_holder = new itransport.T_ELS_VehicleBreakdownHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELS_VehicleBreakdownHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("BreakType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("BreakTypeOther", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("DangerType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("DangerTypeOther", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("DamageVeh", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("DTRemShd", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "T_ELS_VehicleBreakdown", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_VehicleBreakdown:1.0";
  }
}
