package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VideoMonitorInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/VideoMonitorInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VideoMonitorInfoStruct {
  ...
};
 * </pre>
 */
public final class VideoMonitorInfoStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VideoMonitorInfoStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.VideoMonitorInfoStruct _result = new itransport.VideoMonitorInfoStruct();
    _result.EQT_ID = _input.read_string();
    _result.EQT_NAME = _input.read_string();
    _result.LOC_DESC = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VideoMonitorInfoStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.EQT_ID);
    _output.write_string((java.lang.String)_vis_value.EQT_NAME);
    _output.write_string((java.lang.String)_vis_value.LOC_DESC);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VideoMonitorInfoStruct _vis_value) {
    any.insert_Streamable(new itransport.VideoMonitorInfoStructHolder(_vis_value));
  }

  public static itransport.VideoMonitorInfoStruct extract (final org.omg.CORBA.Any any) {
    itransport.VideoMonitorInfoStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VideoMonitorInfoStructHolder _vis_holder = new itransport.VideoMonitorInfoStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.VideoMonitorInfoStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("EQT_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("EQT_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("LOC_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "VideoMonitorInfoStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VideoMonitorInfoStruct:1.0";
  }
}
