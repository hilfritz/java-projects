package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PPCmdData
 * <li> <b>Repository Id</b> IDL:itransport/PPCmdData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PPCmdData {
  ...
};
 * </pre>
 */
public final class PPCmdDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PPCmdData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PPCmdData _result = new itransport.PPCmdData();
    _result.cmdID = _input.read_long();
    _result.sysID = _input.read_string();
    _result.ctrl = itransport.RemoteCtrlDataHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PPCmdData _vis_value) {
    _output.write_long((int)_vis_value.cmdID);
    _output.write_string((java.lang.String)_vis_value.sysID);
    if (_vis_value.ctrl == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.RemoteCtrlDataHelper.write(_output, _vis_value.ctrl);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PPCmdData _vis_value) {
    any.insert_Streamable(new itransport.PPCmdDataHolder(_vis_value));
  }

  public static itransport.PPCmdData extract (final org.omg.CORBA.Any any) {
    itransport.PPCmdData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PPCmdDataHolder _vis_holder = new itransport.PPCmdDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PPCmdDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("cmdID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("sysID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("ctrl", itransport.RemoteCtrlDataHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "PPCmdData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PPCmdData:1.0";
  }
}
