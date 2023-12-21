package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_RoadWork
 * <li> <b>Repository Id</b> IDL:itransport/IR_RoadWork:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_RoadWork {
  ...
};
 * </pre>
 */
public final class IR_RoadWorkHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR_RoadWork read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IR_RoadWork _result = new itransport.IR_RoadWork();
    _result.IR_ID = _input.read_long();
    _result.START_TIME = _input.read_longlong();
    _result.WK_PERMIT_NO = _input.read_string();
    _result.CONTRACT_COMPANY = _input.read_string();
    _result.SITE_SUPER_NAME = _input.read_string();
    _result.SITE_SUPER_NO = _input.read_string();
    _result.RD_WK_TYPE = _input.read_octet();
    _result.RD_WK_TYPE_DESC = _input.read_string();
    _result.irtow = itransport.IR_Tow_SeqHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR_RoadWork _vis_value) {
    _output.write_long((int)_vis_value.IR_ID);
    _output.write_longlong((long)_vis_value.START_TIME);
    _output.write_string((java.lang.String)_vis_value.WK_PERMIT_NO);
    _output.write_string((java.lang.String)_vis_value.CONTRACT_COMPANY);
    _output.write_string((java.lang.String)_vis_value.SITE_SUPER_NAME);
    _output.write_string((java.lang.String)_vis_value.SITE_SUPER_NO);
    _output.write_octet((byte)_vis_value.RD_WK_TYPE);
    _output.write_string((java.lang.String)_vis_value.RD_WK_TYPE_DESC);
    itransport.IR_Tow_SeqHelper.write(_output, _vis_value.irtow);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR_RoadWork _vis_value) {
    any.insert_Streamable(new itransport.IR_RoadWorkHolder(_vis_value));
  }

  public static itransport.IR_RoadWork extract (final org.omg.CORBA.Any any) {
    itransport.IR_RoadWork _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IR_RoadWorkHolder _vis_holder = new itransport.IR_RoadWorkHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IR_RoadWorkHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[9];
          members[0] = new org.omg.CORBA.StructMember("IR_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("START_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[2] = new org.omg.CORBA.StructMember("WK_PERMIT_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("CONTRACT_COMPANY", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[4] = new org.omg.CORBA.StructMember("SITE_SUPER_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("SITE_SUPER_NO", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("RD_WK_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[7] = new org.omg.CORBA.StructMember("RD_WK_TYPE_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("irtow", itransport.IR_Tow_SeqHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "IR_RoadWork", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_RoadWork:1.0";
  }
}
