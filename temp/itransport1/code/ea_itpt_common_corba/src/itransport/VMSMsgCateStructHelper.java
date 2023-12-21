package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgCateStruct
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgCateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VMSMsgCateStruct {
  ...
};
 * </pre>
 */
public final class VMSMsgCateStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.VMSMsgCateStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.VMSMsgCateStruct _result = new itransport.VMSMsgCateStruct();
    _result.CATEGORY_LABEL = _input.read_long();
    _result.CATEGORY_NAME = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.VMSMsgCateStruct _vis_value) {
    _output.write_long((int)_vis_value.CATEGORY_LABEL);
    _output.write_string((java.lang.String)_vis_value.CATEGORY_NAME);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.VMSMsgCateStruct _vis_value) {
    any.insert_Streamable(new itransport.VMSMsgCateStructHolder(_vis_value));
  }

  public static itransport.VMSMsgCateStruct extract (final org.omg.CORBA.Any any) {
    itransport.VMSMsgCateStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.VMSMsgCateStructHolder _vis_holder = new itransport.VMSMsgCateStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.VMSMsgCateStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("CATEGORY_LABEL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("CATEGORY_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "VMSMsgCateStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/VMSMsgCateStruct:1.0";
  }
}
