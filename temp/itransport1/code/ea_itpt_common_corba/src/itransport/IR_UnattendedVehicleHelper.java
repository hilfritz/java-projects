package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_UnattendedVehicle
 * <li> <b>Repository Id</b> IDL:itransport/IR_UnattendedVehicle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_UnattendedVehicle {
  ...
};
 * </pre>
 */
public final class IR_UnattendedVehicleHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR_UnattendedVehicle read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IR_UnattendedVehicle _result = new itransport.IR_UnattendedVehicle();
    _result.IR_ID = _input.read_long();
    _result.START_TIME = _input.read_longlong();
    _result.TIME_OF_REMOVAL = _input.read_longlong();
    _result.DAMAGE = _input.read_string();
    _result.DANGER_TYPE = _input.read_octet();
    _result.DANGER_TYPE_OTH = _input.read_string();
    _result.VALUABLE = _input.read_string();
    _result.CL_BY_TP = _input.read_octet();
    _result.CL_TP_OFFICER = _input.read_string();
    _result.OTH = _input.read_string();
    _result.irtow = itransport.IR_Tow_SeqHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR_UnattendedVehicle _vis_value) {
    _output.write_long((int)_vis_value.IR_ID);
    _output.write_longlong((long)_vis_value.START_TIME);
    _output.write_longlong((long)_vis_value.TIME_OF_REMOVAL);
    _output.write_string((java.lang.String)_vis_value.DAMAGE);
    _output.write_octet((byte)_vis_value.DANGER_TYPE);
    _output.write_string((java.lang.String)_vis_value.DANGER_TYPE_OTH);
    _output.write_string((java.lang.String)_vis_value.VALUABLE);
    _output.write_octet((byte)_vis_value.CL_BY_TP);
    _output.write_string((java.lang.String)_vis_value.CL_TP_OFFICER);
    _output.write_string((java.lang.String)_vis_value.OTH);
    itransport.IR_Tow_SeqHelper.write(_output, _vis_value.irtow);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR_UnattendedVehicle _vis_value) {
    any.insert_Streamable(new itransport.IR_UnattendedVehicleHolder(_vis_value));
  }

  public static itransport.IR_UnattendedVehicle extract (final org.omg.CORBA.Any any) {
    itransport.IR_UnattendedVehicle _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IR_UnattendedVehicleHolder _vis_holder = new itransport.IR_UnattendedVehicleHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IR_UnattendedVehicleHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[11];
          members[0] = new org.omg.CORBA.StructMember("IR_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("START_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("TIME_OF_REMOVAL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("DAMAGE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("DANGER_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[5] = new org.omg.CORBA.StructMember("DANGER_TYPE_OTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("VALUABLE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("CL_BY_TP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[8] = new org.omg.CORBA.StructMember("CL_TP_OFFICER", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("OTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("irtow", itransport.IR_Tow_SeqHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "IR_UnattendedVehicle", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_UnattendedVehicle:1.0";
  }
}
