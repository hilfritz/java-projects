package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EWayConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/EWayConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EWayConfigStruct {
  ...
};
 * </pre>
 */
public final class EWayConfigStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EWayConfigStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.EWayConfigStruct _result = new itransport.EWayConfigStruct();
    _result.EWAY_CODE = _input.read_short();
    _result.EWAY_LAB = _input.read_string();
    _result.EWAY_SRP = _input.read_float();
    _result.EWAY_ERP = _input.read_float();
    _result.EWAY_DUP = _input.read_string();
    _result.EWAY_DDO = _input.read_string();
    _result.EWAY_IST = _input.read_short();
    _result.EWAY_NAME = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EWayConfigStruct _vis_value) {
    _output.write_short((short)_vis_value.EWAY_CODE);
    _output.write_string((java.lang.String)_vis_value.EWAY_LAB);
    _output.write_float((float)_vis_value.EWAY_SRP);
    _output.write_float((float)_vis_value.EWAY_ERP);
    _output.write_string((java.lang.String)_vis_value.EWAY_DUP);
    _output.write_string((java.lang.String)_vis_value.EWAY_DDO);
    _output.write_short((short)_vis_value.EWAY_IST);
    _output.write_string((java.lang.String)_vis_value.EWAY_NAME);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EWayConfigStruct _vis_value) {
    any.insert_Streamable(new itransport.EWayConfigStructHolder(_vis_value));
  }

  public static itransport.EWayConfigStruct extract (final org.omg.CORBA.Any any) {
    itransport.EWayConfigStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EWayConfigStructHolder _vis_holder = new itransport.EWayConfigStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.EWayConfigStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[8];
          members[0] = new org.omg.CORBA.StructMember("EWAY_CODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("EWAY_LAB", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("EWAY_SRP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[3] = new org.omg.CORBA.StructMember("EWAY_ERP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[4] = new org.omg.CORBA.StructMember("EWAY_DUP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("EWAY_DDO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("EWAY_IST", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[7] = new org.omg.CORBA.StructMember("EWAY_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "EWayConfigStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EWayConfigStruct:1.0";
  }
}
