package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::His_Equip_Status
 * <li> <b>Repository Id</b> IDL:itransport/His_Equip_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct His_Equip_Status {
  ...
};
 * </pre>
 */
public final class His_Equip_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.His_Equip_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.His_Equip_Status _result = new itransport.His_Equip_Status();
    _result.equipID = _input.read_string();
    _result.attrType = _input.read_string();
    _result.attrValue = _input.read_string();
    _result.dateTime = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.His_Equip_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_string((java.lang.String)_vis_value.attrType);
    _output.write_string((java.lang.String)_vis_value.attrValue);
    _output.write_longlong((long)_vis_value.dateTime);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.His_Equip_Status _vis_value) {
    any.insert_Streamable(new itransport.His_Equip_StatusHolder(_vis_value));
  }

  public static itransport.His_Equip_Status extract (final org.omg.CORBA.Any any) {
    itransport.His_Equip_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.His_Equip_StatusHolder _vis_holder = new itransport.His_Equip_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.His_Equip_StatusHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("attrType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("attrValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("dateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "His_Equip_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/His_Equip_Status:1.0";
  }
}
