package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UCDStruct
 * <li> <b>Repository Id</b> IDL:itransport/UCDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UCDStruct {
  ...
};
 * </pre>
 */
public final class UCDStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.UCDStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.UCDStruct _result = new itransport.UCDStruct();
    _result.ssNo = _input.read_octet();
    _result.saNo = _input.read_octet();
    _result.siteId = _input.read_ushort();
    _result.direction = _input.read_char();
    _result.duration = _input.read_octet();
    _result.minuteFlags = _input.read_ulong();
    _result.linkId = _input.read_ulong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.UCDStruct _vis_value) {
    _output.write_octet((byte)_vis_value.ssNo);
    _output.write_octet((byte)_vis_value.saNo);
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_char((char)_vis_value.direction);
    _output.write_octet((byte)_vis_value.duration);
    _output.write_ulong((int)_vis_value.minuteFlags);
    _output.write_ulong((int)_vis_value.linkId);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.UCDStruct _vis_value) {
    any.insert_Streamable(new itransport.UCDStructHolder(_vis_value));
  }

  public static itransport.UCDStruct extract (final org.omg.CORBA.Any any) {
    itransport.UCDStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.UCDStructHolder _vis_holder = new itransport.UCDStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.UCDStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ssNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[1] = new org.omg.CORBA.StructMember("saNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[2] = new org.omg.CORBA.StructMember("siteId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("direction", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          members[4] = new org.omg.CORBA.StructMember("duration", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[5] = new org.omg.CORBA.StructMember("minuteFlags", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          members[6] = new org.omg.CORBA.StructMember("linkId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          _type = _orb().create_struct_tc(id(), "UCDStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/UCDStruct:1.0";
  }
}
