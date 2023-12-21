package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SVMS_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/SVMS_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SVMS_Status_ST {
  ...
};
 * </pre>
 */
public final class SVMS_Status_STHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SVMS_Status_ST read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SVMS_Status_ST _result = new itransport.SVMS_Status_ST();
    _result.alarm = _input.read_string();
    _result.type = _input.read_string();
    _result.flash_mode = _input.read_string();
    _result.dim_level = _input.read_string();
    _result.dim_mode = _input.read_string();
    _result.page_flag = _input.read_string();
    _result.page_msg = _input.read_string();
    _result.tagging = _input.read_short();
    _result.comments = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SVMS_Status_ST _vis_value) {
    _output.write_string((java.lang.String)_vis_value.alarm);
    _output.write_string((java.lang.String)_vis_value.type);
    _output.write_string((java.lang.String)_vis_value.flash_mode);
    _output.write_string((java.lang.String)_vis_value.dim_level);
    _output.write_string((java.lang.String)_vis_value.dim_mode);
    _output.write_string((java.lang.String)_vis_value.page_flag);
    _output.write_string((java.lang.String)_vis_value.page_msg);
    _output.write_short((short)_vis_value.tagging);
    _output.write_string((java.lang.String)_vis_value.comments);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SVMS_Status_ST _vis_value) {
    any.insert_Streamable(new itransport.SVMS_Status_STHolder(_vis_value));
  }

  public static itransport.SVMS_Status_ST extract (final org.omg.CORBA.Any any) {
    itransport.SVMS_Status_ST _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SVMS_Status_STHolder _vis_holder = new itransport.SVMS_Status_STHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SVMS_Status_STHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("alarm", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("flash_mode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("dim_level", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("dim_mode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("page_flag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("page_msg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("tagging", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[8] = new org.omg.CORBA.StructMember("comments", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "SVMS_Status_ST", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SVMS_Status_ST:1.0";
  }
}
