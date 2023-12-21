package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneIwUserInfoStruct
 * <li> <b>Repository Id</b> IDL:itransport/ZoneIwUserInfoStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ZoneIwUserInfoStruct {
  ...
};
 * </pre>
 */
public final class ZoneIwUserInfoStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.ZoneIwUserInfoStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.ZoneIwUserInfoStruct _result = new itransport.ZoneIwUserInfoStruct();
    final int $length255 = _input.read_long();
    if($length255 != 0) {
    _result.ZONE_ID = new byte[$length255];
    _input.read_octet_array(_result.ZONE_ID, 0, $length255);
    }
    else {
    _result.ZONE_ID = itransport.byteSeqHelper.EMPTY_LIST;
    }
    _result.IW_ID = _input.read_string();
    _result.USER_ID = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.ZoneIwUserInfoStruct _vis_value) {
    if(_vis_value.ZONE_ID == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.ZONE_ID.length);
    _output.write_octet_array(_vis_value.ZONE_ID, 0, _vis_value.ZONE_ID.length);
    _output.write_string((java.lang.String)_vis_value.IW_ID);
    _output.write_string((java.lang.String)_vis_value.USER_ID);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.ZoneIwUserInfoStruct _vis_value) {
    any.insert_Streamable(new itransport.ZoneIwUserInfoStructHolder(_vis_value));
  }

  public static itransport.ZoneIwUserInfoStruct extract (final org.omg.CORBA.Any any) {
    itransport.ZoneIwUserInfoStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.ZoneIwUserInfoStructHolder _vis_holder = new itransport.ZoneIwUserInfoStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.ZoneIwUserInfoStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ZONE_ID", _orb().create_sequence_tc(0, _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet)), null);
          members[1] = new org.omg.CORBA.StructMember("IW_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("USER_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "ZoneIwUserInfoStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/ZoneIwUserInfoStruct:1.0";
  }
}
