package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ResponsePrdPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/ResponsePrdPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ResponsePrdPlanStruct {
  ...
};
 * </pre>
 */
public final class ResponsePrdPlanStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ResponsePrdPlanStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ResponsePrdPlanStruct _result = new itransport.ResponsePrdPlanStruct();
    _result.RES_ID = _input.read_long();
    _result.PP_ID = _input.read_long();
    _result.EQT_ID = _input.read_string();
    _result.ATTR_NAME = _input.read_string();
    _result.ATTR_VALUE = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ResponsePrdPlanStruct _vis_value) {
    _output.write_long((int)_vis_value.RES_ID);
    _output.write_long((int)_vis_value.PP_ID);
    _output.write_string((java.lang.String)_vis_value.EQT_ID);
    _output.write_string((java.lang.String)_vis_value.ATTR_NAME);
    _output.write_string((java.lang.String)_vis_value.ATTR_VALUE);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ResponsePrdPlanStruct _vis_value) {
    any.insert_Streamable(new itransport.ResponsePrdPlanStructHolder(_vis_value));
  }

  public static itransport.ResponsePrdPlanStruct extract (final org.omg.CORBA.Any any) {
    itransport.ResponsePrdPlanStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ResponsePrdPlanStructHolder _vis_holder = new itransport.ResponsePrdPlanStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ResponsePrdPlanStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("RES_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("PP_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("EQT_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("ATTR_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("ATTR_VALUE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "ResponsePrdPlanStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ResponsePrdPlanStruct:1.0";
  }
}
