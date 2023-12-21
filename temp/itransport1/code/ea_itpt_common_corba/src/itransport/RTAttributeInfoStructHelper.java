package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RTAttributeInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/RTAttributeInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RTAttributeInfoStruct {
  ...
};
 * </pre>
 */
public final class RTAttributeInfoStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RTAttributeInfoStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.RTAttributeInfoStruct _result = new itransport.RTAttributeInfoStruct();
    _result.equipId = _input.read_string();
    _result.attrType = _input.read_string();
    _result.attrValue = _input.read_string();
    _result.detDate = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RTAttributeInfoStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipId);
    _output.write_string((java.lang.String)_vis_value.attrType);
    _output.write_string((java.lang.String)_vis_value.attrValue);
    _output.write_longlong((long)_vis_value.detDate);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RTAttributeInfoStruct _vis_value) {
    any.insert_Streamable(new itransport.RTAttributeInfoStructHolder(_vis_value));
  }

  public static itransport.RTAttributeInfoStruct extract (final org.omg.CORBA.Any any) {
    itransport.RTAttributeInfoStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RTAttributeInfoStructHolder _vis_holder = new itransport.RTAttributeInfoStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.RTAttributeInfoStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("attrType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("attrValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("detDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "RTAttributeInfoStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RTAttributeInfoStruct:1.0";
  }
}
