package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JFA_Status
 * <li> <b>Repository Id</b> IDL:itransport/JFA_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JFA_Status {
  ...
};
 * </pre>
 */
public final class JFA_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.JFA_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.JFA_Status _result = new itransport.JFA_Status();
    _result.stat = _input.read_string();
    _result.Dst = _input.read_long();
    _result.Dso = _input.read_long();
    _result.Dsc = _input.read_long();
    _result.Dsb = _input.read_long();
    _result.Dsr = _input.read_long();
    _result.Eqt_On = _input.read_long();
    _result.Stn = _input.read_long();
    _result.Tagging = _input.read_short();
    _result.comments = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.JFA_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.stat);
    _output.write_long((int)_vis_value.Dst);
    _output.write_long((int)_vis_value.Dso);
    _output.write_long((int)_vis_value.Dsc);
    _output.write_long((int)_vis_value.Dsb);
    _output.write_long((int)_vis_value.Dsr);
    _output.write_long((int)_vis_value.Eqt_On);
    _output.write_long((int)_vis_value.Stn);
    _output.write_short((short)_vis_value.Tagging);
    _output.write_string((java.lang.String)_vis_value.comments);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.JFA_Status _vis_value) {
    any.insert_Streamable(new itransport.JFA_StatusHolder(_vis_value));
  }

  public static itransport.JFA_Status extract (final org.omg.CORBA.Any any) {
    itransport.JFA_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.JFA_StatusHolder _vis_holder = new itransport.JFA_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.JFA_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[10];
          members[0] = new org.omg.CORBA.StructMember("stat", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Dst", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("Dso", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("Dsc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Dsb", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("Dsr", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("Eqt_On", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("Stn", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[8] = new org.omg.CORBA.StructMember("Tagging", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[9] = new org.omg.CORBA.StructMember("comments", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "JFA_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/JFA_Status:1.0";
  }
}
