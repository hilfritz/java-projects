package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Partner
 * <li> <b>Repository Id</b> IDL:itransport/IR_Partner:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Partner {
  ...
};
 * </pre>
 */
public final class IR_PartnerHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR_Partner read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IR_Partner _result = new itransport.IR_Partner();
    _result.IR_ID = _input.read_long();
    _result.NOTIFY_DATE = _input.read_longlong();
    _result.ARRI_DATE = _input.read_longlong();
    _result.DEPART_DATE = _input.read_longlong();
    _result.OFFICER_NAME = _input.read_string();
    _result.VEH_NUM = _input.read_string();
    _result.TYPE = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR_Partner _vis_value) {
    _output.write_long((int)_vis_value.IR_ID);
    _output.write_longlong((long)_vis_value.NOTIFY_DATE);
    _output.write_longlong((long)_vis_value.ARRI_DATE);
    _output.write_longlong((long)_vis_value.DEPART_DATE);
    _output.write_string((java.lang.String)_vis_value.OFFICER_NAME);
    _output.write_string((java.lang.String)_vis_value.VEH_NUM);
    _output.write_octet((byte)_vis_value.TYPE);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR_Partner _vis_value) {
    any.insert_Streamable(new itransport.IR_PartnerHolder(_vis_value));
  }

  public static itransport.IR_Partner extract (final org.omg.CORBA.Any any) {
    itransport.IR_Partner _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IR_PartnerHolder _vis_holder = new itransport.IR_PartnerHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IR_PartnerHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("IR_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("NOTIFY_DATE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("ARRI_DATE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("DEPART_DATE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("OFFICER_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("VEH_NUM", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "IR_Partner", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_Partner:1.0";
  }
}
