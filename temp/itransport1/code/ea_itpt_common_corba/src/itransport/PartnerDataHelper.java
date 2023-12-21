package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PartnerData
 * <li> <b>Repository Id</b> IDL:itransport/PartnerData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PartnerData {
  ...
};
 * </pre>
 */
public final class PartnerDataHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.PartnerData read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.PartnerData _result = new itransport.PartnerData();
    _result.notifyDateTime = _input.read_longlong();
    _result.arrivalDateTime = _input.read_longlong();
    _result.departDateTime = _input.read_longlong();
    _result.officerName = _input.read_string();
    _result.vehicleNo = _input.read_string();
    _result.partnerType = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.PartnerData _vis_value) {
    _output.write_longlong((long)_vis_value.notifyDateTime);
    _output.write_longlong((long)_vis_value.arrivalDateTime);
    _output.write_longlong((long)_vis_value.departDateTime);
    _output.write_string((java.lang.String)_vis_value.officerName);
    _output.write_string((java.lang.String)_vis_value.vehicleNo);
    _output.write_octet((byte)_vis_value.partnerType);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.PartnerData _vis_value) {
    any.insert_Streamable(new itransport.PartnerDataHolder(_vis_value));
  }

  public static itransport.PartnerData extract (final org.omg.CORBA.Any any) {
    itransport.PartnerData _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.PartnerDataHolder _vis_holder = new itransport.PartnerDataHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.PartnerDataHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[6];
          members[0] = new org.omg.CORBA.StructMember("notifyDateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[1] = new org.omg.CORBA.StructMember("arrivalDateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("departDateTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("officerName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("vehicleNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("partnerType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "PartnerData", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/PartnerData:1.0";
  }
}
