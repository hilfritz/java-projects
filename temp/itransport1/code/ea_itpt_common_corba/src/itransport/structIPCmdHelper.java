package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structIPCmd
 * <li> <b>Repository Id</b> IDL:itransport/structIPCmd:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structIPCmd {
  ...
};
 * </pre>
 */
public final class structIPCmdHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structIPCmd read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structIPCmd _result = new itransport.structIPCmd();
    _result.cmd_id = _input.read_long();
    _result.sys_id = _input.read_string();
    _result.eqt_ctrl_type = _input.read_string();
    _result.eqt_site_id = _input.read_string();
    _result.cmd_parameter_list = _input.read_string();
    _result.eqt_ope_status = _input.read_string();
    _result.eqt_tagging_status = _input.read_string();
    _result.cmd_status = _input.read_string();
    _result.ack = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structIPCmd _vis_value) {
    _output.write_long((int)_vis_value.cmd_id);
    _output.write_string((java.lang.String)_vis_value.sys_id);
    _output.write_string((java.lang.String)_vis_value.eqt_ctrl_type);
    _output.write_string((java.lang.String)_vis_value.eqt_site_id);
    _output.write_string((java.lang.String)_vis_value.cmd_parameter_list);
    _output.write_string((java.lang.String)_vis_value.eqt_ope_status);
    _output.write_string((java.lang.String)_vis_value.eqt_tagging_status);
    _output.write_string((java.lang.String)_vis_value.cmd_status);
    _output.write_long((int)_vis_value.ack);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structIPCmd _vis_value) {
    any.insert_Streamable(new itransport.structIPCmdHolder(_vis_value));
  }

  public static itransport.structIPCmd extract (final org.omg.CORBA.Any any) {
    itransport.structIPCmd _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structIPCmdHolder _vis_holder = new itransport.structIPCmdHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structIPCmdHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("cmd_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("sys_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("eqt_ctrl_type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("eqt_site_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("cmd_parameter_list", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("eqt_ope_status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("eqt_tagging_status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("cmd_status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("ack", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "structIPCmd", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structIPCmd:1.0";
  }
}
