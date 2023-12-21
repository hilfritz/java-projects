package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSLibGeneralStruct
 * <li> <b>Repository Id</b> IDL:itransport/VMSLibGeneralStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VMSLibGeneralStruct {
  ...
};
 * </pre>
 */
public final class VMSLibGeneralStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VMSLibGeneralStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.VMSLibGeneralStruct _result = new itransport.VMSLibGeneralStruct();
    _result.VMS_TYPE = _input.read_string();
    _result.EWAY_CODE = _input.read_short();
    _result.CATEGORY_LABEL = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VMSLibGeneralStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.VMS_TYPE);
    _output.write_short((short)_vis_value.EWAY_CODE);
    _output.write_long((int)_vis_value.CATEGORY_LABEL);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VMSLibGeneralStruct _vis_value) {
    any.insert_Streamable(new itransport.VMSLibGeneralStructHolder(_vis_value));
  }

  public static itransport.VMSLibGeneralStruct extract (final org.omg.CORBA.Any any) {
    itransport.VMSLibGeneralStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VMSLibGeneralStructHolder _vis_holder = new itransport.VMSLibGeneralStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.VMSLibGeneralStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("VMS_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("EWAY_CODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("CATEGORY_LABEL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "VMSLibGeneralStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VMSLibGeneralStruct:1.0";
  }
}
