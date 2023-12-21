package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_Status
 * <li> <b>Repository Id</b> IDL:itransport/Equip_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Equip_Status {
  ...
};
 * </pre>
 */
public final class Equip_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Equip_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Equip_Status _result = new itransport.Equip_Status();
    _result.equipID = _input.read_string();
    _result.attrType = _input.read_string();
    _result.attrValue = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Equip_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipID);
    _output.write_string((java.lang.String)_vis_value.attrType);
    _output.write_string((java.lang.String)_vis_value.attrValue);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Equip_Status _vis_value) {
    any.insert_Streamable(new itransport.Equip_StatusHolder(_vis_value));
  }

  public static itransport.Equip_Status extract (final org.omg.CORBA.Any any) {
    itransport.Equip_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Equip_StatusHolder _vis_holder = new itransport.Equip_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Equip_StatusHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("attrType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("attrValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "Equip_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Equip_Status:1.0";
  }
}
