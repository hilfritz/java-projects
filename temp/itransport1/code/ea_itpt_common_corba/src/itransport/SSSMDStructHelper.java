package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SSSMDStruct
 * <li> <b>Repository Id</b> IDL:itransport/SSSMDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SSSMDStruct {
  ...
};
 * </pre>
 */
public final class SSSMDStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SSSMDStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SSSMDStruct _result = new itransport.SSSMDStruct();
    _result.ssNo = _input.read_octet();
    _result.spNo = _input.read_octet();
    _result.lpNo = _input.read_octet();
    _result.cycleTime = _input.read_ushort();
    _result.sadsInfo = itransport.SADSSeqHelper.read(_input);
    _result.linksaInfo = itransport.LinkSAVSeqHelper.read(_input);
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SSSMDStruct _vis_value) {
    _output.write_octet((byte)_vis_value.ssNo);
    _output.write_octet((byte)_vis_value.spNo);
    _output.write_octet((byte)_vis_value.lpNo);
    _output.write_ushort((short)_vis_value.cycleTime);
    itransport.SADSSeqHelper.write(_output, _vis_value.sadsInfo);
    itransport.LinkSAVSeqHelper.write(_output, _vis_value.linksaInfo);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SSSMDStruct _vis_value) {
    any.insert_Streamable(new itransport.SSSMDStructHolder(_vis_value));
  }

  public static itransport.SSSMDStruct extract (final org.omg.CORBA.Any any) {
    itransport.SSSMDStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SSSMDStructHolder _vis_holder = new itransport.SSSMDStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SSSMDStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("ssNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[1] = new org.omg.CORBA.StructMember("spNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[2] = new org.omg.CORBA.StructMember("lpNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("cycleTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("sadsInfo", itransport.SADSSeqHelper.type(), null);
          members[5] = new org.omg.CORBA.StructMember("linksaInfo", itransport.LinkSAVSeqHelper.type(), null);
          _type = _orb().create_struct_tc(id(), "SSSMDStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SSSMDStruct:1.0";
  }
}
