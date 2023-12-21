package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistIrCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistIrCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistIrCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistIrCmdLogStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.HistIrCmdLogStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.HistIrCmdLogStruct _result = new itransport.HistIrCmdLogStruct();
    _result.DATE_TIME = _input.read_longlong();
    _result.USER_ID = _input.read_string();
    _result.IW_ID = _input.read_string();
    _result.USER_PROF = _input.read_string();
    _result.CMD_TYPE = _input.read_string();
    _result.IR_ID = _input.read_string();
    _result.ELS_ID = _input.read_string();
    _result.IR_LOC_TYPE = _input.read_string();
    _result.IP_ID = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.HistIrCmdLogStruct _vis_value) {
    _output.write_longlong((long)_vis_value.DATE_TIME);
    _output.write_string((java.lang.String)_vis_value.USER_ID);
    _output.write_string((java.lang.String)_vis_value.IW_ID);
    _output.write_string((java.lang.String)_vis_value.USER_PROF);
    _output.write_string((java.lang.String)_vis_value.CMD_TYPE);
    _output.write_string((java.lang.String)_vis_value.IR_ID);
    _output.write_string((java.lang.String)_vis_value.ELS_ID);
    _output.write_string((java.lang.String)_vis_value.IR_LOC_TYPE);
    _output.write_string((java.lang.String)_vis_value.IP_ID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.HistIrCmdLogStruct _vis_value) {
    any.insert_Streamable(new itransport.HistIrCmdLogStructHolder(_vis_value));
  }

  public static itransport.HistIrCmdLogStruct extract (final org.omg.CORBA.Any any) {
    itransport.HistIrCmdLogStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.HistIrCmdLogStructHolder _vis_holder = new itransport.HistIrCmdLogStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.HistIrCmdLogStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("DATE_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("USER_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("IW_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("USER_PROF", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("CMD_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("IR_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("ELS_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("IR_LOC_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("IP_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "HistIrCmdLogStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/HistIrCmdLogStruct:1.0";
  }
}
