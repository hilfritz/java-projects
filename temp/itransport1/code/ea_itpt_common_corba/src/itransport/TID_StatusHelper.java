package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TID_Status
 * <li> <b>Repository Id</b> IDL:itransport/TID_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TID_Status {
  ...
};
 * </pre>
 */
public final class TID_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TID_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TID_Status _result = new itransport.TID_Status();
    _result.stat = _input.read_string();
    _result.Graphic_Code = _input.read_string();
    _result.Brightness = _input.read_long();
    _result.Flashing_Mode = _input.read_long();
    _result.Type = _input.read_string();
    _result.Dsp = _input.read_long();
    _result.Ds1 = _input.read_long();
    _result.Ds2 = _input.read_long();
    _result.Line1 = _input.read_string();
    _result.Line1a = _input.read_string();
    _result.Line2 = _input.read_string();
    _result.Line2a = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TID_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.stat);
    _output.write_string((java.lang.String)_vis_value.Graphic_Code);
    _output.write_long((int)_vis_value.Brightness);
    _output.write_long((int)_vis_value.Flashing_Mode);
    _output.write_string((java.lang.String)_vis_value.Type);
    _output.write_long((int)_vis_value.Dsp);
    _output.write_long((int)_vis_value.Ds1);
    _output.write_long((int)_vis_value.Ds2);
    _output.write_string((java.lang.String)_vis_value.Line1);
    _output.write_string((java.lang.String)_vis_value.Line1a);
    _output.write_string((java.lang.String)_vis_value.Line2);
    _output.write_string((java.lang.String)_vis_value.Line2a);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TID_Status _vis_value) {
    any.insert_Streamable(new itransport.TID_StatusHolder(_vis_value));
  }

  public static itransport.TID_Status extract (final org.omg.CORBA.Any any) {
    itransport.TID_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TID_StatusHolder _vis_holder = new itransport.TID_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TID_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[12];
          members[0] = new org.omg.CORBA.StructMember("stat", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Graphic_Code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Brightness", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("Flashing_Mode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[5] = new org.omg.CORBA.StructMember("Dsp", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("Ds1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("Ds2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[8] = new org.omg.CORBA.StructMember("Line1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("Line1a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("Line2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("Line2a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "TID_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TID_Status:1.0";
  }
}
