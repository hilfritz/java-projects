package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Partner
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Partner:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Partner {
  ...
};
 * </pre>
 */
public final class T_ELS_PartnerHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS_Partner read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS_Partner _result = new itransport.T_ELS_Partner();
    _result.ELSID = _input.read_long();
    _result.Type = _input.read_long();
    _result.Vehicle = _input.read_string();
    _result.Name = _input.read_string();
    _result.NotifyDT = _input.read_longlong();
    _result.ArriveDT = _input.read_longlong();
    _result.DepartDT = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS_Partner _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_long((int)_vis_value.Type);
    _output.write_string((java.lang.String)_vis_value.Vehicle);
    _output.write_string((java.lang.String)_vis_value.Name);
    _output.write_longlong((long)_vis_value.NotifyDT);
    _output.write_longlong((long)_vis_value.ArriveDT);
    _output.write_longlong((long)_vis_value.DepartDT);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS_Partner _vis_value) {
    any.insert_Streamable(new itransport.T_ELS_PartnerHolder(_vis_value));
  }

  public static itransport.T_ELS_Partner extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS_Partner _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELS_PartnerHolder _vis_holder = new itransport.T_ELS_PartnerHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELS_PartnerHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("Type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("Vehicle", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("NotifyDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("ArriveDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[6] = new org.omg.CORBA.StructMember("DepartDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "T_ELS_Partner", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS_Partner:1.0";
  }
}
