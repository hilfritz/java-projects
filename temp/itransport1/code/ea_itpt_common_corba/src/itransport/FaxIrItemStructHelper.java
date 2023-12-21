package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FaxIrItemStruct
 * <li> <b>Repository Id</b> IDL:itransport/FaxIrItemStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FaxIrItemStruct {
  ...
};
 * </pre>
 */
public final class FaxIrItemStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.FaxIrItemStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.FaxIrItemStruct _result = new itransport.FaxIrItemStruct();
    _result.IR_FIELD = _input.read_string();
    _result.DISP_SEQ = _input.read_short();
    _result.FIELD_DESC = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.FaxIrItemStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.IR_FIELD);
    _output.write_short((short)_vis_value.DISP_SEQ);
    _output.write_string((java.lang.String)_vis_value.FIELD_DESC);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.FaxIrItemStruct _vis_value) {
    any.insert_Streamable(new itransport.FaxIrItemStructHolder(_vis_value));
  }

  public static itransport.FaxIrItemStruct extract (final org.omg.CORBA.Any any) {
    itransport.FaxIrItemStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.FaxIrItemStructHolder _vis_holder = new itransport.FaxIrItemStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.FaxIrItemStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("IR_FIELD", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("DISP_SEQ", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[2] = new org.omg.CORBA.StructMember("FIELD_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "FaxIrItemStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/FaxIrItemStruct:1.0";
  }
}
