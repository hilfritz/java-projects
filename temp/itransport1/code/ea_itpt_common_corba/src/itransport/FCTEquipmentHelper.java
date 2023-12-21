package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FCTEquipment
 * <li> <b>Repository Id</b> IDL:itransport/FCTEquipment:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FCTEquipment {
  ...
};
 * </pre>
 */
public final class FCTEquipmentHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.FCTEquipment read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.FCTEquipment _result = new itransport.FCTEquipment();
    _result.eqt_code = _input.read_string();
    _result.eqt_type = _input.read_string();
    _result.desc = _input.read_string();
    _result.loc_code = _input.read_string();
    _result.loc_desc = _input.read_string();
    _result.failure_class = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.FCTEquipment _vis_value) {
    _output.write_string((java.lang.String)_vis_value.eqt_code);
    _output.write_string((java.lang.String)_vis_value.eqt_type);
    _output.write_string((java.lang.String)_vis_value.desc);
    _output.write_string((java.lang.String)_vis_value.loc_code);
    _output.write_string((java.lang.String)_vis_value.loc_desc);
    _output.write_string((java.lang.String)_vis_value.failure_class);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.FCTEquipment _vis_value) {
    any.insert_Streamable(new itransport.FCTEquipmentHolder(_vis_value));
  }

  public static itransport.FCTEquipment extract (final org.omg.CORBA.Any any) {
    itransport.FCTEquipment _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FCTEquipmentHolder _vis_holder = new itransport.FCTEquipmentHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.FCTEquipmentHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("eqt_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("eqt_type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("loc_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("loc_desc", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("failure_class", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "FCTEquipment", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FCTEquipment:1.0";
  }
}
