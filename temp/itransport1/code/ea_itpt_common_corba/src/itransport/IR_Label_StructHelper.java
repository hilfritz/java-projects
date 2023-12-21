package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Label_Struct
 * <li> <b>Repository Id</b> IDL:itransport/IR_Label_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Label_Struct {
  ...
};
 * </pre>
 */
public final class IR_Label_StructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR_Label_Struct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IR_Label_Struct _result = new itransport.IR_Label_Struct();
    _result.label_id = _input.read_short();
    _result.label_pos = _input.read_short();
    _result.label_desc = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR_Label_Struct _vis_value) {
    _output.write_short((short)_vis_value.label_id);
    _output.write_short((short)_vis_value.label_pos);
    _output.write_string((java.lang.String)_vis_value.label_desc);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR_Label_Struct _vis_value) {
    any.insert_Streamable(new itransport.IR_Label_StructHolder(_vis_value));
  }

  public static itransport.IR_Label_Struct extract (final org.omg.CORBA.Any any) {
    itransport.IR_Label_Struct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IR_Label_StructHolder _vis_holder = new itransport.IR_Label_StructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IR_Label_StructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("label_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("label_pos", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("label_desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "IR_Label_Struct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_Label_Struct:1.0";
  }
}
