package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RBBI_Message_Struct
 * <li> <b>Repository Id</b> IDL:itransport/RBBI_Message_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RBBI_Message_Struct {
  ...
};
 * </pre>
 */
public final class RBBI_Message_StructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RBBI_Message_Struct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.RBBI_Message_Struct _result = new itransport.RBBI_Message_Struct();
    _result.msg_id = _input.read_string();
    _result.msg_title = _input.read_string();
    _result.msg_text = _input.read_string();
    _result.msg_zone = _input.read_string();
    _result.msg_filename = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RBBI_Message_Struct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.msg_id);
    _output.write_string((java.lang.String)_vis_value.msg_title);
    _output.write_string((java.lang.String)_vis_value.msg_text);
    _output.write_string((java.lang.String)_vis_value.msg_zone);
    _output.write_string((java.lang.String)_vis_value.msg_filename);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RBBI_Message_Struct _vis_value) {
    any.insert_Streamable(new itransport.RBBI_Message_StructHolder(_vis_value));
  }

  public static itransport.RBBI_Message_Struct extract (final org.omg.CORBA.Any any) {
    itransport.RBBI_Message_Struct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RBBI_Message_StructHolder _vis_holder = new itransport.RBBI_Message_StructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.RBBI_Message_StructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("msg_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("msg_title", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("msg_text", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("msg_zone", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("msg_filename", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "RBBI_Message_Struct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RBBI_Message_Struct:1.0";
  }
}
