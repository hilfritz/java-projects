package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutDetectorStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutDetectorStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutDetectorStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutDetectorStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutDetectorStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteLayoutDetectorStruct _result = new itransport.SiteLayoutDetectorStruct();
    _result.detNo = _input.read_ushort();
    _result.armNo = _input.read_ushort();
    _result.laneNo = _input.read_ushort();
    _result.detPos = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutDetectorStruct _vis_value) {
    _output.write_ushort((short)_vis_value.detNo);
    _output.write_ushort((short)_vis_value.armNo);
    _output.write_ushort((short)_vis_value.laneNo);
    _output.write_ushort((short)_vis_value.detPos);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutDetectorStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteLayoutDetectorStructHolder(_vis_value));
  }

  public static itransport.SiteLayoutDetectorStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutDetectorStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutDetectorStructHolder _vis_holder = new itransport.SiteLayoutDetectorStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteLayoutDetectorStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("detNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("armNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("laneNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("detPos", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "SiteLayoutDetectorStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutDetectorStruct:1.0";
  }
}
