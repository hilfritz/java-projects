package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_Contractor
 * <li> <b>Repository Id</b> IDL:itransport/UMH_Contractor:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_Contractor {
  ...
};
 * </pre>
 */
public final class UMH_ContractorHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UMH_Contractor read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UMH_Contractor _result = new itransport.UMH_Contractor();
    _result.Contractor_ID = _input.read_string();
    _result.Company_Name = _input.read_string();
    _result.Tel_No = _input.read_string();
    _result.Fax_No = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UMH_Contractor _vis_value) {
    _output.write_string((java.lang.String)_vis_value.Contractor_ID);
    _output.write_string((java.lang.String)_vis_value.Company_Name);
    _output.write_string((java.lang.String)_vis_value.Tel_No);
    _output.write_string((java.lang.String)_vis_value.Fax_No);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UMH_Contractor _vis_value) {
    any.insert_Streamable(new itransport.UMH_ContractorHolder(_vis_value));
  }

  public static itransport.UMH_Contractor extract (final org.omg.CORBA.Any any) {
    itransport.UMH_Contractor _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UMH_ContractorHolder _vis_holder = new itransport.UMH_ContractorHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UMH_ContractorHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[4];
          members[0] = new org.omg.CORBA.StructMember("Contractor_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Company_Name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Tel_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("Fax_No", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "UMH_Contractor", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UMH_Contractor:1.0";
  }
}
