package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrEntranceStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrEntranceStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrEntranceStruct {
  ...
};
 * </pre>
 */
public final class IrEntranceStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IrEntranceStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IrEntranceStruct _result = new itransport.IrEntranceStruct();
    _result.ENTRANCE_CODE = _input.read_string();
    _result.ENTRANCE_NAME = _input.read_string();
    _result.EWAY_LAB = _input.read_string();
    _result.DIR = _input.read_short();
    _result.KM_MARK = _input.read_float();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IrEntranceStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.ENTRANCE_CODE);
    _output.write_string((java.lang.String)_vis_value.ENTRANCE_NAME);
    _output.write_string((java.lang.String)_vis_value.EWAY_LAB);
    _output.write_short((short)_vis_value.DIR);
    _output.write_float((float)_vis_value.KM_MARK);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IrEntranceStruct _vis_value) {
    any.insert_Streamable(new itransport.IrEntranceStructHolder(_vis_value));
  }

  public static itransport.IrEntranceStruct extract (final org.omg.CORBA.Any any) {
    itransport.IrEntranceStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IrEntranceStructHolder _vis_holder = new itransport.IrEntranceStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IrEntranceStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[5];
          members[0] = new org.omg.CORBA.StructMember("ENTRANCE_CODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("ENTRANCE_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("EWAY_LAB", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("DIR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          members[4] = new org.omg.CORBA.StructMember("KM_MARK", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          _type = _orb().create_struct_tc(id(), "IrEntranceStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IrEntranceStruct:1.0";
  }
}
