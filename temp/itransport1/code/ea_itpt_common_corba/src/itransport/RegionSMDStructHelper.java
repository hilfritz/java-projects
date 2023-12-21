package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionSMDStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionSMDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionSMDStruct {
  ...
};
 * </pre>
 */
public final class RegionSMDStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RegionSMDStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.RegionSMDStruct _result = new itransport.RegionSMDStruct();
    _result.RegionName = _input.read_string();
    _result.SMDDate = _input.read_longlong();
    _result.SS_SMD_List = itransport.SSSMDSeqHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RegionSMDStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.RegionName);
    _output.write_longlong((long)_vis_value.SMDDate);
    itransport.SSSMDSeqHelper.write(_output, _vis_value.SS_SMD_List);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RegionSMDStruct _vis_value) {
    any.insert_Streamable(new itransport.RegionSMDStructHolder(_vis_value));
  }

  public static itransport.RegionSMDStruct extract (final org.omg.CORBA.Any any) {
    itransport.RegionSMDStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RegionSMDStructHolder _vis_holder = new itransport.RegionSMDStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.RegionSMDStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[3];
          members[0] = new org.omg.CORBA.StructMember("RegionName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("SMDDate", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("SS_SMD_List", itransport.SSSMDSeqHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "RegionSMDStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RegionSMDStruct:1.0";
  }
}
