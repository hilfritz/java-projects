package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PPCmdStruct
 * <li> <b>Repository Id</b> IDL:itransport/PPCmdStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PPCmdStruct {
  ...
};
 * </pre>
 */
public final class PPCmdStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PPCmdStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PPCmdStruct _result = new itransport.PPCmdStruct();
    _result.CMD_ID = _input.read_long();
    _result.SYS_ID = _input.read_string();
    _result.CTRL_TYPE = _input.read_string();
    _result.EQT_SITE_ID = _input.read_string();
    _result.CMD_PARA = _input.read_string();
    _result.CONFIRM = _input.read_short();
    _result.ack = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PPCmdStruct _vis_value) {
    _output.write_long((int)_vis_value.CMD_ID);
    _output.write_string((java.lang.String)_vis_value.SYS_ID);
    _output.write_string((java.lang.String)_vis_value.CTRL_TYPE);
    _output.write_string((java.lang.String)_vis_value.EQT_SITE_ID);
    _output.write_string((java.lang.String)_vis_value.CMD_PARA);
    _output.write_short((short)_vis_value.CONFIRM);
    _output.write_long((int)_vis_value.ack);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PPCmdStruct _vis_value) {
    any.insert_Streamable(new itransport.PPCmdStructHolder(_vis_value));
  }

  public static itransport.PPCmdStruct extract (final org.omg.CORBA.Any any) {
    itransport.PPCmdStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PPCmdStructHolder _vis_holder = new itransport.PPCmdStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PPCmdStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("CMD_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("SYS_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("CTRL_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("EQT_SITE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("CMD_PARA", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("CONFIRM", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[6] = new org.omg.CORBA.StructMember("ack", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "PPCmdStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PPCmdStruct:1.0";
  }
}
