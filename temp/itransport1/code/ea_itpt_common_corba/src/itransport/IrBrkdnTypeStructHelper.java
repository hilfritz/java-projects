package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrBrkdnTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrBrkdnTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrBrkdnTypeStruct {
  ...
};
 * </pre>
 */
public final class IrBrkdnTypeStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrBrkdnTypeStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IrBrkdnTypeStruct _result = new itransport.IrBrkdnTypeStruct();
    _result.BREAKDOWN_TYPE_ID = _input.read_short();
    _result.BREAKDOWN_TYPE_DESC = _input.read_string();
    _result.DISP_SEQ = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrBrkdnTypeStruct _vis_value) {
    _output.write_short((short)_vis_value.BREAKDOWN_TYPE_ID);
    _output.write_string((java.lang.String)_vis_value.BREAKDOWN_TYPE_DESC);
    _output.write_short((short)_vis_value.DISP_SEQ);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrBrkdnTypeStruct _vis_value) {
    any.insert_Streamable(new itransport.IrBrkdnTypeStructHolder(_vis_value));
  }

  public static itransport.IrBrkdnTypeStruct extract (final org.omg.CORBA.Any any) {
    itransport.IrBrkdnTypeStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrBrkdnTypeStructHolder _vis_holder = new itransport.IrBrkdnTypeStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IrBrkdnTypeStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("BREAKDOWN_TYPE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("BREAKDOWN_TYPE_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("DISP_SEQ", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "IrBrkdnTypeStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrBrkdnTypeStruct:1.0";
  }
}
