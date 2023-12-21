package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TTD_Status
 * <li> <b>Repository Id</b> IDL:itransport/TTD_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TTD_Status {
  ...
};
 * </pre>
 */
public final class TTD_StatusHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.TTD_Status read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.TTD_Status _result = new itransport.TTD_Status();
    _result.stat = _input.read_string();
    _result.Type = _input.read_string();
    _result.Flashing_Mode = _input.read_long();
    _result.Brightness = _input.read_long();
    _result.Dsp = _input.read_long();
    _result.Ds1 = _input.read_long();
    _result.Ds2 = _input.read_long();
    _result.Ds3 = _input.read_long();
    _result.Ds4 = _input.read_long();
    _result.Line1 = _input.read_string();
    _result.Line1a = _input.read_string();
    _result.Line1b = _input.read_string();
    _result.Dest1 = _input.read_string();
    _result.Dest1a = _input.read_string();
    _result.Dest2 = _input.read_string();
    _result.Dest2a = _input.read_string();
    _result.Dest3 = _input.read_string();
    _result.Dest3a = _input.read_string();
    _result.Time1 = _input.read_string();
    _result.Time1a = _input.read_string();
    _result.Time2 = _input.read_string();
    _result.Time2a = _input.read_string();
    _result.Time3 = _input.read_string();
    _result.Time3a = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.TTD_Status _vis_value) {
    _output.write_string((java.lang.String)_vis_value.stat);
    _output.write_string((java.lang.String)_vis_value.Type);
    _output.write_long((int)_vis_value.Flashing_Mode);
    _output.write_long((int)_vis_value.Brightness);
    _output.write_long((int)_vis_value.Dsp);
    _output.write_long((int)_vis_value.Ds1);
    _output.write_long((int)_vis_value.Ds2);
    _output.write_long((int)_vis_value.Ds3);
    _output.write_long((int)_vis_value.Ds4);
    _output.write_string((java.lang.String)_vis_value.Line1);
    _output.write_string((java.lang.String)_vis_value.Line1a);
    _output.write_string((java.lang.String)_vis_value.Line1b);
    _output.write_string((java.lang.String)_vis_value.Dest1);
    _output.write_string((java.lang.String)_vis_value.Dest1a);
    _output.write_string((java.lang.String)_vis_value.Dest2);
    _output.write_string((java.lang.String)_vis_value.Dest2a);
    _output.write_string((java.lang.String)_vis_value.Dest3);
    _output.write_string((java.lang.String)_vis_value.Dest3a);
    _output.write_string((java.lang.String)_vis_value.Time1);
    _output.write_string((java.lang.String)_vis_value.Time1a);
    _output.write_string((java.lang.String)_vis_value.Time2);
    _output.write_string((java.lang.String)_vis_value.Time2a);
    _output.write_string((java.lang.String)_vis_value.Time3);
    _output.write_string((java.lang.String)_vis_value.Time3a);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.TTD_Status _vis_value) {
    any.insert_Streamable(new itransport.TTD_StatusHolder(_vis_value));
  }

  public static itransport.TTD_Status extract (final org.omg.CORBA.Any any) {
    itransport.TTD_Status _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.TTD_StatusHolder _vis_holder = new itransport.TTD_StatusHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.TTD_StatusHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[24];
          members[0] = new org.omg.CORBA.StructMember("stat", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("Type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("Flashing_Mode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("Brightness", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("Dsp", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("Ds1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("Ds2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[7] = new org.omg.CORBA.StructMember("Ds3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[8] = new org.omg.CORBA.StructMember("Ds4", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[9] = new org.omg.CORBA.StructMember("Line1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("Line1a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("Line1b", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[12] = new org.omg.CORBA.StructMember("Dest1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[13] = new org.omg.CORBA.StructMember("Dest1a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("Dest2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[15] = new org.omg.CORBA.StructMember("Dest2a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("Dest3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[17] = new org.omg.CORBA.StructMember("Dest3a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[18] = new org.omg.CORBA.StructMember("Time1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[19] = new org.omg.CORBA.StructMember("Time1a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[20] = new org.omg.CORBA.StructMember("Time2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[21] = new org.omg.CORBA.StructMember("Time2a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[22] = new org.omg.CORBA.StructMember("Time3", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[23] = new org.omg.CORBA.StructMember("Time3a", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "TTD_Status", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/TTD_Status:1.0";
  }
}
