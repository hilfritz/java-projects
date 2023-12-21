package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWUserConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/IWUserConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IWUserConfigStruct {
  ...
};
 * </pre>
 */
public final class IWUserConfigStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IWUserConfigStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IWUserConfigStruct _result = new itransport.IWUserConfigStruct();
    _result.USER_ID = _input.read_string();
    _result.USER_NAME = _input.read_string();
    _result.PASSWORD = _input.read_string();
    _result.USER_DESC = _input.read_string();
    _result.PROFILE_ID = _input.read_string();
    _result.LAST_PWD_DATE = _input.read_longlong();
    _result.blocked = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IWUserConfigStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.USER_ID);
    _output.write_string((java.lang.String)_vis_value.USER_NAME);
    _output.write_string((java.lang.String)_vis_value.PASSWORD);
    _output.write_string((java.lang.String)_vis_value.USER_DESC);
    _output.write_string((java.lang.String)_vis_value.PROFILE_ID);
    _output.write_longlong((long)_vis_value.LAST_PWD_DATE);
    _output.write_short((short)_vis_value.blocked);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IWUserConfigStruct _vis_value) {
    any.insert_Streamable(new itransport.IWUserConfigStructHolder(_vis_value));
  }

  public static itransport.IWUserConfigStruct extract (final org.omg.CORBA.Any any) {
    itransport.IWUserConfigStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IWUserConfigStructHolder _vis_holder = new itransport.IWUserConfigStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IWUserConfigStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("USER_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("USER_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("PASSWORD", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("USER_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("PROFILE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("LAST_PWD_DATE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[6] = new org.omg.CORBA.StructMember("blocked", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "IWUserConfigStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IWUserConfigStruct:1.0";
  }
}
