package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TED
 * <li> <b>Repository Id</b> IDL:itransport/T_TED:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_TED {
  ...
};
 * </pre>
 */
public final class T_TEDHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_TED read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_TED _result = new itransport.T_TED();
    _result.expway_code = _input.read_long();
    _result.category_label = _input.read_long();
    _result.Inhibition = _input.read_long();
    _result.seq_No = _input.read_long();
    _result.Line1 = _input.read_string();
    _result.Line2 = _input.read_string();
    _result.Line3 = _input.read_string();
    _result.Line1A = _input.read_string();
    _result.Line2A = _input.read_string();
    _result.Line3A = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_TED _vis_value) {
    _output.write_long((int)_vis_value.expway_code);
    _output.write_long((int)_vis_value.category_label);
    _output.write_long((int)_vis_value.Inhibition);
    _output.write_long((int)_vis_value.seq_No);
    _output.write_string((java.lang.String)_vis_value.Line1);
    _output.write_string((java.lang.String)_vis_value.Line2);
    _output.write_string((java.lang.String)_vis_value.Line3);
    _output.write_string((java.lang.String)_vis_value.Line1A);
    _output.write_string((java.lang.String)_vis_value.Line2A);
    _output.write_string((java.lang.String)_vis_value.Line3A);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_TED _vis_value) {
    any.insert_Streamable(new itransport.T_TEDHolder(_vis_value));
  }

  public static itransport.T_TED extract (final org.omg.CORBA.Any any) {
    itransport.T_TED _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_TEDHolder _vis_holder = new itransport.T_TEDHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_TEDHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("expway_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("category_label", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("Inhibition", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("seq_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Line1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("Line2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("Line3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("Line1A", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("Line2A", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("Line3A", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "T_TED", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_TED:1.0";
  }
}
