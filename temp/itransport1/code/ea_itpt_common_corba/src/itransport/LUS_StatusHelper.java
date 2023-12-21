package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LUS_Status
 * <li> <b>Repository Id</b> IDL:itransport/LUS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LUS_Status {
  ...
};
 * </pre>
 */
public final class LUS_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.LUS_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.LUS_Status _result = new itransport.LUS_Status();
    _result.stat = _input.read_string();
    _result.Graphic_Code = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.LUS_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.stat);
    _output.write_string((java.lang.String)_vis_value.Graphic_Code);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.LUS_Status _vis_value) {
    any.insert_Streamable(new itransport.LUS_StatusHolder(_vis_value));
  }

  public static itransport.LUS_Status extract (final org.omg.CORBA.Any any) {
    itransport.LUS_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.LUS_StatusHolder _vis_holder = new itransport.LUS_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.LUS_StatusHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("stat", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Graphic_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "LUS_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/LUS_Status:1.0";
  }
}
