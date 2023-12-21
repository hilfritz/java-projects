package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrVeriStateStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrVeriStateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrVeriStateStruct {
  ...
};
 * </pre>
 */
public final class IrVeriStateStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrVeriStateStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IrVeriStateStruct _result = new itransport.IrVeriStateStruct();
    _result.VERI_STATE_ID = _input.read_short();
    _result.VERI_STATE_DESC = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrVeriStateStruct _vis_value) {
    _output.write_short((short)_vis_value.VERI_STATE_ID);
    _output.write_string((java.lang.String)_vis_value.VERI_STATE_DESC);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrVeriStateStruct _vis_value) {
    any.insert_Streamable(new itransport.IrVeriStateStructHolder(_vis_value));
  }

  public static itransport.IrVeriStateStruct extract (final org.omg.CORBA.Any any) {
    itransport.IrVeriStateStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrVeriStateStructHolder _vis_holder = new itransport.IrVeriStateStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IrVeriStateStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("VERI_STATE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[1] = new org.omg.CORBA.StructMember("VERI_STATE_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "IrVeriStateStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrVeriStateStruct:1.0";
  }
}
