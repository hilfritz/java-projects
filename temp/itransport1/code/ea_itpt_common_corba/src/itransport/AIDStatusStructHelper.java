package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AIDStatusStruct
 * <li> <b>Repository Id</b> IDL:itransport/AIDStatusStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AIDStatusStruct {
  ...
};
 * </pre>
 */
public final class AIDStatusStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.AIDStatusStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.AIDStatusStruct _result = new itransport.AIDStatusStruct();
    _result.ewayFlag = _input.read_boolean();
    _result.status = _input.read_short();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.AIDStatusStruct _vis_value) {
    _output.write_boolean((boolean)_vis_value.ewayFlag);
    _output.write_short((short)_vis_value.status);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.AIDStatusStruct _vis_value) {
    any.insert_Streamable(new itransport.AIDStatusStructHolder(_vis_value));
  }

  public static itransport.AIDStatusStruct extract (final org.omg.CORBA.Any any) {
    itransport.AIDStatusStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.AIDStatusStructHolder _vis_holder = new itransport.AIDStatusStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.AIDStatusStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("ewayFlag", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[1] = new org.omg.CORBA.StructMember("status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_short), null);
          _type = _orb().create_struct_tc(id(), "AIDStatusStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/AIDStatusStruct:1.0";
  }
}
