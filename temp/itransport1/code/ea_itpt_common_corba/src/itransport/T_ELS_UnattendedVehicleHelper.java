package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_UnattendedVehicle
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_UnattendedVehicle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_UnattendedVehicle {
  ...
};
 * </pre>
 */
public final class T_ELS_UnattendedVehicleHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_UnattendedVehicle read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS_UnattendedVehicle _result = new itransport.T_ELS_UnattendedVehicle();
    _result.ELSID = _input.read_long();
    _result.Valuables = _input.read_string();
    _result.Clearance = _input.read_long();
    _result.TPID = _input.read_string();
    _result.DangerType = _input.read_long();
    _result.DangerTypeOther = _input.read_string();
    _result.Others = _input.read_string();
    _result.DamGov = _input.read_string();
    _result.DTRemShd = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_UnattendedVehicle _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_string((java.lang.String)_vis_value.Valuables);
    _output.write_long((int)_vis_value.Clearance);
    _output.write_string((java.lang.String)_vis_value.TPID);
    _output.write_long((int)_vis_value.DangerType);
    _output.write_string((java.lang.String)_vis_value.DangerTypeOther);
    _output.write_string((java.lang.String)_vis_value.Others);
    _output.write_string((java.lang.String)_vis_value.DamGov);
    _output.write_longlong((long)_vis_value.DTRemShd);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_UnattendedVehicle _vis_value) {
    any.insert_Streamable(new itransport.T_ELS_UnattendedVehicleHolder(_vis_value));
  }

  public static itransport.T_ELS_UnattendedVehicle extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_UnattendedVehicle _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_UnattendedVehicleHolder _vis_holder = new itransport.T_ELS_UnattendedVehicleHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELS_UnattendedVehicleHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[9];
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("Valuables", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Clearance", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("TPID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("DangerType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("DangerTypeOther", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("Others", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("DamGov", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("DTRemShd", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "T_ELS_UnattendedVehicle", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_UnattendedVehicle:1.0";
  }
}
