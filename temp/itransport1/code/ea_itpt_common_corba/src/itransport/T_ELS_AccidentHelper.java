package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Accident
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Accident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Accident {
  ...
};
 * </pre>
 */
public final class T_ELS_AccidentHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_Accident read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS_Accident _result = new itransport.T_ELS_Accident();
    _result.ELSID = _input.read_long();
    _result.RoadState = _input.read_long();
    _result.AccType = _input.read_long();
    _result.AccTypeOther = _input.read_string();
    _result.NumKilled = _input.read_long();
    _result.NumSeriousInjury = _input.read_long();
    _result.NumSlightInjury = _input.read_long();
    _result.DamageGov = _input.read_string();
    _result.AccDangerType = _input.read_long();
    _result.AccDangerOTher = _input.read_string();
    _result.DTRemShd = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_Accident _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_long((int)_vis_value.RoadState);
    _output.write_long((int)_vis_value.AccType);
    _output.write_string((java.lang.String)_vis_value.AccTypeOther);
    _output.write_long((int)_vis_value.NumKilled);
    _output.write_long((int)_vis_value.NumSeriousInjury);
    _output.write_long((int)_vis_value.NumSlightInjury);
    _output.write_string((java.lang.String)_vis_value.DamageGov);
    _output.write_long((int)_vis_value.AccDangerType);
    _output.write_string((java.lang.String)_vis_value.AccDangerOTher);
    _output.write_longlong((long)_vis_value.DTRemShd);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_Accident _vis_value) {
    any.insert_Streamable(new itransport.T_ELS_AccidentHolder(_vis_value));
  }

  public static itransport.T_ELS_Accident extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_Accident _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_AccidentHolder _vis_holder = new itransport.T_ELS_AccidentHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELS_AccidentHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[11];
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("RoadState", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("AccType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("AccTypeOther", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("NumKilled", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("NumSeriousInjury", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("NumSlightInjury", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("DamageGov", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("AccDangerType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[9] = new org.omg.CORBA.StructMember("AccDangerOTher", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("DTRemShd", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "T_ELS_Accident", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_Accident:1.0";
  }
}
