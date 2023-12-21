package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgData
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VMSMsgData {
  ...
};
 * </pre>
 */
public final class VMSMsgDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VMSMsgData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.VMSMsgData _result = new itransport.VMSMsgData();
    _result.categoryID = _input.read_short();
    _result.equipType = _input.read_string();
    _result.corridorCode = _input.read_string();
    _result.inhibition = _input.read_octet();
    _result.lastUpdateTime = _input.read_longlong();
    _result.page = _input.read_any();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VMSMsgData _vis_value) {
    _output.write_short((short)_vis_value.categoryID);
    _output.write_string((java.lang.String)_vis_value.equipType);
    _output.write_string((java.lang.String)_vis_value.corridorCode);
    _output.write_octet((byte)_vis_value.inhibition);
    _output.write_longlong((long)_vis_value.lastUpdateTime);
    _output.write_any((org.omg.CORBA.Any)_vis_value.page);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VMSMsgData _vis_value) {
    any.insert_Streamable(new itransport.VMSMsgDataHolder(_vis_value));
  }

  public static itransport.VMSMsgData extract (final org.omg.CORBA.Any any) {
    itransport.VMSMsgData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VMSMsgDataHolder _vis_holder = new itransport.VMSMsgDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.VMSMsgDataHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("categoryID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("equipType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("corridorCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("inhibition", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[4] = new org.omg.CORBA.StructMember("lastUpdateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("page", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_any), null);
          _type = _orb().create_struct_tc(id(), "VMSMsgData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VMSMsgData:1.0";
  }
}
