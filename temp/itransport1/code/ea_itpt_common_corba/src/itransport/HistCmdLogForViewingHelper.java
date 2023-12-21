package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistCmdLogForViewing
 * <li> <b>Repository Id</b> IDL:itransport/HistCmdLogForViewing:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistCmdLogForViewing {
  ...
};
 * </pre>
 */
public final class HistCmdLogForViewingHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.HistCmdLogForViewing read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.HistCmdLogForViewing _result = new itransport.HistCmdLogForViewing();
    _result.DATE_TIME = _input.read_longlong();
    _result.ACTION_TYPE = _input.read_string();
    _result.USER_ID = _input.read_string();
    _result.IW_ID = _input.read_string();
    _result.USER_PROF = _input.read_string();
    _result.DESCRIPTION = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.HistCmdLogForViewing _vis_value) {
    _output.write_longlong((long)_vis_value.DATE_TIME);
    _output.write_string((java.lang.String)_vis_value.ACTION_TYPE);
    _output.write_string((java.lang.String)_vis_value.USER_ID);
    _output.write_string((java.lang.String)_vis_value.IW_ID);
    _output.write_string((java.lang.String)_vis_value.USER_PROF);
    _output.write_string((java.lang.String)_vis_value.DESCRIPTION);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.HistCmdLogForViewing _vis_value) {
    any.insert_Streamable(new itransport.HistCmdLogForViewingHolder(_vis_value));
  }

  public static itransport.HistCmdLogForViewing extract (final org.omg.CORBA.Any any) {
    itransport.HistCmdLogForViewing _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.HistCmdLogForViewingHolder _vis_holder = new itransport.HistCmdLogForViewingHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.HistCmdLogForViewingHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[6];
          members[0] = new org.omg.CORBA.StructMember("DATE_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("ACTION_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("USER_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("IW_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("USER_PROF", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("DESCRIPTION", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "HistCmdLogForViewing", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/HistCmdLogForViewing:1.0";
  }
}
