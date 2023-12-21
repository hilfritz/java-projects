package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMAS_NoRT_Struct
 * <li> <b>Repository Id</b> IDL:itransport/EMAS_NoRT_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMAS_NoRT_Struct {
  ...
};
 * </pre>
 */
public final class EMAS_NoRT_StructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EMAS_NoRT_Struct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.EMAS_NoRT_Struct _result = new itransport.EMAS_NoRT_Struct();
    _result.eqt_id = _input.read_string();
    _result.attr_code = _input.read_string();
    _result.iw_id = _input.read_string();
    _result.ctrl_code = _input.read_string();
    _result.ctrl_value = _input.read_string();
    _result.zone_id = _input.read_octet();
    _result.ack_time = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EMAS_NoRT_Struct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.eqt_id);
    _output.write_string((java.lang.String)_vis_value.attr_code);
    _output.write_string((java.lang.String)_vis_value.iw_id);
    _output.write_string((java.lang.String)_vis_value.ctrl_code);
    _output.write_string((java.lang.String)_vis_value.ctrl_value);
    _output.write_octet((byte)_vis_value.zone_id);
    _output.write_longlong((long)_vis_value.ack_time);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EMAS_NoRT_Struct _vis_value) {
    any.insert_Streamable(new itransport.EMAS_NoRT_StructHolder(_vis_value));
  }

  public static itransport.EMAS_NoRT_Struct extract (final org.omg.CORBA.Any any) {
    itransport.EMAS_NoRT_Struct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EMAS_NoRT_StructHolder _vis_holder = new itransport.EMAS_NoRT_StructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.EMAS_NoRT_StructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[7];
          members[0] = new org.omg.CORBA.StructMember("eqt_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("attr_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("iw_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("ctrl_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("ctrl_value", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("zone_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[6] = new org.omg.CORBA.StructMember("ack_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "EMAS_NoRT_Struct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EMAS_NoRT_Struct:1.0";
  }
}
