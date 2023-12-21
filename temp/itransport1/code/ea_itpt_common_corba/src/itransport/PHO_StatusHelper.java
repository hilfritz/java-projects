package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PHO_Status
 * <li> <b>Repository Id</b> IDL:itransport/PHO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PHO_Status {
  ...
};
 * </pre>
 */
public final class PHO_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PHO_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PHO_Status _result = new itransport.PHO_Status();
    _result.stat = _input.read_string();
    _result.Dsg = _input.read_long();
    _result.Dsl = _input.read_long();
    _result.WW_Indicator = _input.read_string();
    _result.Lighting_Status = _input.read_string();
    _result.Tagging = _input.read_short();
    _result.comments = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PHO_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.stat);
    _output.write_long((int)_vis_value.Dsg);
    _output.write_long((int)_vis_value.Dsl);
    _output.write_string((java.lang.String)_vis_value.WW_Indicator);
    _output.write_string((java.lang.String)_vis_value.Lighting_Status);
    _output.write_short((short)_vis_value.Tagging);
    _output.write_string((java.lang.String)_vis_value.comments);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PHO_Status _vis_value) {
    any.insert_Streamable(new itransport.PHO_StatusHolder(_vis_value));
  }

  public static itransport.PHO_Status extract (final org.omg.CORBA.Any any) {
    itransport.PHO_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PHO_StatusHolder _vis_holder = new itransport.PHO_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PHO_StatusHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("stat", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Dsg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("Dsl", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("WW_Indicator", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("Lighting_Status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("Tagging", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("comments", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "PHO_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PHO_Status:1.0";
  }
}
