package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GreenWindowReqStruct
 * <li> <b>Repository Id</b> IDL:itransport/GreenWindowReqStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GreenWindowReqStruct {
  ...
};
 * </pre>
 */
public final class GreenWindowReqStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GreenWindowReqStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.GreenWindowReqStruct _result = new itransport.GreenWindowReqStruct();
    _result.siteId = _input.read_ushort();
    _result.startTime = _input.read_ushort();
    _result.duration = _input.read_ushort();
    _result.phaseMask = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GreenWindowReqStruct _vis_value) {
    _output.write_ushort((short)_vis_value.siteId);
    _output.write_ushort((short)_vis_value.startTime);
    _output.write_ushort((short)_vis_value.duration);
    _output.write_ushort((short)_vis_value.phaseMask);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GreenWindowReqStruct _vis_value) {
    any.insert_Streamable(new itransport.GreenWindowReqStructHolder(_vis_value));
  }

  public static itransport.GreenWindowReqStruct extract (final org.omg.CORBA.Any any) {
    itransport.GreenWindowReqStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GreenWindowReqStructHolder _vis_holder = new itransport.GreenWindowReqStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.GreenWindowReqStructHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("siteId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("startTime", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("duration", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("phaseMask", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "GreenWindowReqStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GreenWindowReqStruct:1.0";
  }
}
