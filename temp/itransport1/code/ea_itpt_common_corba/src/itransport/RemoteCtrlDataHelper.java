package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RemoteCtrlData
 * <li> <b>Repository Id</b> IDL:itransport/RemoteCtrlData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RemoteCtrlData {
  ...
};
 * </pre>
 */
public final class RemoteCtrlDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RemoteCtrlData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.RemoteCtrlData _result = new itransport.RemoteCtrlData();
    _result.equipType = _input.read_string();
    _result.equipID = _input.read_string();
    _result.cmdCode = _input.read_string();
    _result.cmdvalue = _input.read_any();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RemoteCtrlData _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipType);
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_string((java.lang.String)_vis_value.cmdCode);
    _output.write_any((org.omg.CORBA.Any)_vis_value.cmdvalue);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RemoteCtrlData _vis_value) {
    any.insert_Streamable(new itransport.RemoteCtrlDataHolder(_vis_value));
  }

  public static itransport.RemoteCtrlData extract (final org.omg.CORBA.Any any) {
    itransport.RemoteCtrlData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RemoteCtrlDataHolder _vis_holder = new itransport.RemoteCtrlDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.RemoteCtrlDataHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[4];
          members[0] = new org.omg.CORBA.StructMember("equipType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("cmdCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("cmdvalue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_any), null);
          _type = _orb().create_struct_tc(id(), "RemoteCtrlData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RemoteCtrlData:1.0";
  }
}
