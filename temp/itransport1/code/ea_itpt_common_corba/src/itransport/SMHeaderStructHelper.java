package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMHeaderStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMHeaderStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMHeaderStruct {
  ...
};
 * </pre>
 */
public final class SMHeaderStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SMHeaderStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SMHeaderStruct _result = new itransport.SMHeaderStruct();
    _result.ssNo = _input.read_octet();
    _result.ds = _input.read_octet();
    _result.nomCL = _input.read_ushort();
    _result.actCL = _input.read_ushort();
    _result.rl = _input.read_ushort();
    _result.repSA = _input.read_ushort();
    _result.byte1 = _input.read_octet();
    _result.byte3 = _input.read_octet();
    _result.byte4 = _input.read_octet();
    _result.byte5 = _input.read_octet();
    _result.byte6 = _input.read_octet();
    _result.byte7 = _input.read_octet();
    _result.byte8 = _input.read_octet();
    _result.byte9 = _input.read_octet();
    _result.byte10 = _input.read_octet();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SMHeaderStruct _vis_value) {
    _output.write_octet((byte)_vis_value.ssNo);
    _output.write_octet((byte)_vis_value.ds);
    _output.write_ushort((short)_vis_value.nomCL);
    _output.write_ushort((short)_vis_value.actCL);
    _output.write_ushort((short)_vis_value.rl);
    _output.write_ushort((short)_vis_value.repSA);
    _output.write_octet((byte)_vis_value.byte1);
    _output.write_octet((byte)_vis_value.byte3);
    _output.write_octet((byte)_vis_value.byte4);
    _output.write_octet((byte)_vis_value.byte5);
    _output.write_octet((byte)_vis_value.byte6);
    _output.write_octet((byte)_vis_value.byte7);
    _output.write_octet((byte)_vis_value.byte8);
    _output.write_octet((byte)_vis_value.byte9);
    _output.write_octet((byte)_vis_value.byte10);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SMHeaderStruct _vis_value) {
    any.insert_Streamable(new itransport.SMHeaderStructHolder(_vis_value));
  }

  public static itransport.SMHeaderStruct extract (final org.omg.CORBA.Any any) {
    itransport.SMHeaderStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SMHeaderStructHolder _vis_holder = new itransport.SMHeaderStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SMHeaderStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[15];
          members[0] = new org.omg.CORBA.StructMember("ssNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[1] = new org.omg.CORBA.StructMember("ds", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[2] = new org.omg.CORBA.StructMember("nomCL", itransport.WordHelper.type(), null);
          members[3] = new org.omg.CORBA.StructMember("actCL", itransport.WordHelper.type(), null);
          members[4] = new org.omg.CORBA.StructMember("rl", itransport.WordHelper.type(), null);
          members[5] = new org.omg.CORBA.StructMember("repSA", itransport.WordHelper.type(), null);
          members[6] = new org.omg.CORBA.StructMember("byte1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[7] = new org.omg.CORBA.StructMember("byte3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[8] = new org.omg.CORBA.StructMember("byte4", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[9] = new org.omg.CORBA.StructMember("byte5", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[10] = new org.omg.CORBA.StructMember("byte6", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[11] = new org.omg.CORBA.StructMember("byte7", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[12] = new org.omg.CORBA.StructMember("byte8", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[13] = new org.omg.CORBA.StructMember("byte9", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[14] = new org.omg.CORBA.StructMember("byte10", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          _type = _orb().create_struct_tc(id(), "SMHeaderStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SMHeaderStruct:1.0";
  }
}
