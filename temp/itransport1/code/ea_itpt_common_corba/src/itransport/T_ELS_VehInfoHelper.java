package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_VehInfo
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_VehInfo:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_VehInfo {
  ...
};
 * </pre>
 */
public final class T_ELS_VehInfoHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_VehInfo read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS_VehInfo _result = new itransport.T_ELS_VehInfo();
    _result.ELSID = _input.read_long();
    _result.VehNotifyDT = _input.read_longlong();
    _result.VehArriveDT = _input.read_longlong();
    _result.VehDepartureDT = _input.read_longlong();
    _result.VehOfficerName = _input.read_string();
    _result.VehIDTowed = _input.read_string();
    _result.VehIDTowing = _input.read_string();
    _result.VehCatTowed = _input.read_long();
    _result.VehCatTowing = _input.read_long();
    _result.VehTowingCom = _input.read_string();
    _result.VehEMASTCReport = _input.read_string();
    _result.VehCPBLLOT = _input.read_string();
    _result.VehTowingType = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_VehInfo _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_longlong((long)_vis_value.VehNotifyDT);
    _output.write_longlong((long)_vis_value.VehArriveDT);
    _output.write_longlong((long)_vis_value.VehDepartureDT);
    _output.write_string((java.lang.String)_vis_value.VehOfficerName);
    _output.write_string((java.lang.String)_vis_value.VehIDTowed);
    _output.write_string((java.lang.String)_vis_value.VehIDTowing);
    _output.write_long((int)_vis_value.VehCatTowed);
    _output.write_long((int)_vis_value.VehCatTowing);
    _output.write_string((java.lang.String)_vis_value.VehTowingCom);
    _output.write_string((java.lang.String)_vis_value.VehEMASTCReport);
    _output.write_string((java.lang.String)_vis_value.VehCPBLLOT);
    _output.write_long((int)_vis_value.VehTowingType);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_VehInfo _vis_value) {
    any.insert_Streamable(new itransport.T_ELS_VehInfoHolder(_vis_value));
  }

  public static itransport.T_ELS_VehInfo extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_VehInfo _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_VehInfoHolder _vis_holder = new itransport.T_ELS_VehInfoHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELS_VehInfoHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[13];
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("VehNotifyDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("VehArriveDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("VehDepartureDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("VehOfficerName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("VehIDTowed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("VehIDTowing", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("VehCatTowed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[8] = new org.omg.CORBA.StructMember("VehCatTowing", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[9] = new org.omg.CORBA.StructMember("VehTowingCom", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("VehEMASTCReport", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("VehCPBLLOT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("VehTowingType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "T_ELS_VehInfo", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_VehInfo:1.0";
  }
}
