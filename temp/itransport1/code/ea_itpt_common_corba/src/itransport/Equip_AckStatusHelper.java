package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_AckStatus
 * <li> <b>Repository Id</b> IDL:itransport/Equip_AckStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Equip_AckStatus {
  ...
};
 * </pre>
 */
public final class Equip_AckStatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.Equip_AckStatus read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.Equip_AckStatus _result = new itransport.Equip_AckStatus();
    _result.ctrlType = _input.read_string();
    _result.ctrlValue = _input.read_string();
    _result.iw_id = _input.read_string();
    _result.ackTime = _input.read_longlong();
    _result.ackStatus = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.Equip_AckStatus _vis_value) {
    _output.write_string((java.lang.String)_vis_value.ctrlType);
    _output.write_string((java.lang.String)_vis_value.ctrlValue);
    _output.write_string((java.lang.String)_vis_value.iw_id);
    _output.write_longlong((long)_vis_value.ackTime);
    _output.write_long((int)_vis_value.ackStatus);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.Equip_AckStatus _vis_value) {
    any.insert_Streamable(new itransport.Equip_AckStatusHolder(_vis_value));
  }

  public static itransport.Equip_AckStatus extract (final org.omg.CORBA.Any any) {
    itransport.Equip_AckStatus _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.Equip_AckStatusHolder _vis_holder = new itransport.Equip_AckStatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.Equip_AckStatusHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ctrlType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("ctrlValue", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("iw_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("ackTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("ackStatus", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "Equip_AckStatus", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/Equip_AckStatus:1.0";
  }
}
