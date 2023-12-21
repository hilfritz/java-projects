package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GEN_Status
 * <li> <b>Repository Id</b> IDL:itransport/GEN_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GEN_Status {
  ...
};
 * </pre>
 */
public final class GEN_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GEN_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.GEN_Status _result = new itransport.GEN_Status();
    _result.stat = _input.read_string();
    _result.Dst = _input.read_long();
    _result.Dsu = _input.read_long();
    _result.Dsg = _input.read_long();
    _result.Dsc = _input.read_long();
    _result.Cir_Brk = _input.read_long();
    _result.Gen_Mode = _input.read_long();
    _result.Gen_Running = _input.read_long();
    _result.Tagging = _input.read_short();
    _result.comments = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GEN_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.stat);
    _output.write_long((int)_vis_value.Dst);
    _output.write_long((int)_vis_value.Dsu);
    _output.write_long((int)_vis_value.Dsg);
    _output.write_long((int)_vis_value.Dsc);
    _output.write_long((int)_vis_value.Cir_Brk);
    _output.write_long((int)_vis_value.Gen_Mode);
    _output.write_long((int)_vis_value.Gen_Running);
    _output.write_short((short)_vis_value.Tagging);
    _output.write_string((java.lang.String)_vis_value.comments);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GEN_Status _vis_value) {
    any.insert_Streamable(new itransport.GEN_StatusHolder(_vis_value));
  }

  public static itransport.GEN_Status extract (final org.omg.CORBA.Any any) {
    itransport.GEN_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GEN_StatusHolder _vis_holder = new itransport.GEN_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.GEN_StatusHelper.read(any.create_input_stream());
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
          members[2] = new org.omg.CORBA.StructMember("Dsu", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("Dsg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Dsc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("Cir_Brk", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("Gen_Mode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("Gen_Running", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[8] = new org.omg.CORBA.StructMember("Tagging", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[9] = new org.omg.CORBA.StructMember("comments", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "GEN_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GEN_Status:1.0";
  }
}
