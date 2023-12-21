package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SatusChange
 * <li> <b>Repository Id</b> IDL:itransport/SatusChange:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SatusChange {
  ...
};
 * </pre>
 */
public final class SatusChangeHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SatusChange read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SatusChange _result = new itransport.SatusChange();
    _result.equipmentId = _input.read_string();
    _result.Attr = _input.read_string();
    _result.ChangeDT = _input.read_longlong();
    _result.Description = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SatusChange _vis_value) {
    _output.write_string((java.lang.String)_vis_value.equipmentId);
    _output.write_string((java.lang.String)_vis_value.Attr);
    _output.write_longlong((long)_vis_value.ChangeDT);
    _output.write_string((java.lang.String)_vis_value.Description);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SatusChange _vis_value) {
    any.insert_Streamable(new itransport.SatusChangeHolder(_vis_value));
  }

  public static itransport.SatusChange extract (final org.omg.CORBA.Any any) {
    itransport.SatusChange _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SatusChangeHolder _vis_holder = new itransport.SatusChangeHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SatusChangeHelper.read(any.create_input_stream());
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
          members[0] = new org.omg.CORBA.StructMember("equipmentId", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Attr", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("ChangeDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("Description", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "SatusChange", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SatusChange:1.0";
  }
}
