package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistIRCommentsStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistIRCommentsStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistIRCommentsStruct {
  ...
};
 * </pre>
 */
public final class HistIRCommentsStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.HistIRCommentsStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.HistIRCommentsStruct _result = new itransport.HistIRCommentsStruct();
    _result.ir_id = _input.read_long();
    _result.comments = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.HistIRCommentsStruct _vis_value) {
    _output.write_long((int)_vis_value.ir_id);
    _output.write_string((java.lang.String)_vis_value.comments);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.HistIRCommentsStruct _vis_value) {
    any.insert_Streamable(new itransport.HistIRCommentsStructHolder(_vis_value));
  }

  public static itransport.HistIRCommentsStruct extract (final org.omg.CORBA.Any any) {
    itransport.HistIRCommentsStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.HistIRCommentsStructHolder _vis_holder = new itransport.HistIRCommentsStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.HistIRCommentsStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ir_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("comments", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "HistIRCommentsStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/HistIRCommentsStruct:1.0";
  }
}
