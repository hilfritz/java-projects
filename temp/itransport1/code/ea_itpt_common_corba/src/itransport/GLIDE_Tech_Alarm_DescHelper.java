package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDE_Tech_Alarm_Desc
 * <li> <b>Repository Id</b> IDL:itransport/GLIDE_Tech_Alarm_Desc:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GLIDE_Tech_Alarm_Desc {
  ...
};
 * </pre>
 */
public final class GLIDE_Tech_Alarm_DescHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GLIDE_Tech_Alarm_Desc read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.GLIDE_Tech_Alarm_Desc _result = new itransport.GLIDE_Tech_Alarm_Desc();
    _result.alarm_code = _input.read_long();
    _result.alarm_memonic = _input.read_string();
    _result.alarm_desc = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GLIDE_Tech_Alarm_Desc _vis_value) {
    _output.write_long((int)_vis_value.alarm_code);
    _output.write_string((java.lang.String)_vis_value.alarm_memonic);
    _output.write_string((java.lang.String)_vis_value.alarm_desc);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GLIDE_Tech_Alarm_Desc _vis_value) {
    any.insert_Streamable(new itransport.GLIDE_Tech_Alarm_DescHolder(_vis_value));
  }

  public static itransport.GLIDE_Tech_Alarm_Desc extract (final org.omg.CORBA.Any any) {
    itransport.GLIDE_Tech_Alarm_Desc _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GLIDE_Tech_Alarm_DescHolder _vis_holder = new itransport.GLIDE_Tech_Alarm_DescHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.GLIDE_Tech_Alarm_DescHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("alarm_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("alarm_memonic", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("alarm_desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "GLIDE_Tech_Alarm_Desc", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GLIDE_Tech_Alarm_Desc:1.0";
  }
}
