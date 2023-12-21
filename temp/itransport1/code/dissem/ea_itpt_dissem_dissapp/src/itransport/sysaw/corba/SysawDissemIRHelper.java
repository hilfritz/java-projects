package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::SysawDissemIR
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/SysawDissemIR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SysawDissemIR {
  ...
};
 * </pre>
 */
public final class SysawDissemIRHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.sysaw.corba.SysawDissemIR read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.sysaw.corba.SysawDissemIR _result = new itransport.sysaw.corba.SysawDissemIR();
    _result.id = _input.read_long();
    _result.msg = _input.read_string();
    _result.type = _input.read_octet();
    _result.isHidden = _input.read_boolean();
    _result.s_dt = _input.read_longlong();
    _result.e_dt = _input.read_longlong();
    _result.road_name = _input.read_string();
    _result.up_point = _input.read_float();
    _result.dn_point = _input.read_float();
    _result.source = _input.read_octet();
    _result.loc_type = _input.read_octet();
    _result.loc_code = _input.read_octet();
    _result.lane_blockage = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.sysaw.corba.SysawDissemIR _vis_value) {
    _output.write_long((int)_vis_value.id);
    _output.write_string((java.lang.String)_vis_value.msg);
    _output.write_octet((byte)_vis_value.type);
    _output.write_boolean((boolean)_vis_value.isHidden);
    _output.write_longlong((long)_vis_value.s_dt);
    _output.write_longlong((long)_vis_value.e_dt);
    _output.write_string((java.lang.String)_vis_value.road_name);
    _output.write_float((float)_vis_value.up_point);
    _output.write_float((float)_vis_value.dn_point);
    _output.write_octet((byte)_vis_value.source);
    _output.write_octet((byte)_vis_value.loc_type);
    _output.write_octet((byte)_vis_value.loc_code);
    _output.write_string((java.lang.String)_vis_value.lane_blockage);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.sysaw.corba.SysawDissemIR _vis_value) {
    any.insert_Streamable(new itransport.sysaw.corba.SysawDissemIRHolder(_vis_value));
  }

  public static itransport.sysaw.corba.SysawDissemIR extract (final org.omg.CORBA.Any any) {
    itransport.sysaw.corba.SysawDissemIR _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.sysaw.corba.SysawDissemIRHolder _vis_holder = new itransport.sysaw.corba.SysawDissemIRHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.sysaw.corba.SysawDissemIRHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[13];
          members[0] = new org.omg.CORBA.StructMember("id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("msg", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[3] = new org.omg.CORBA.StructMember("isHidden", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[4] = new org.omg.CORBA.StructMember("s_dt", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("e_dt", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[6] = new org.omg.CORBA.StructMember("road_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("up_point", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("dn_point", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("source", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[10] = new org.omg.CORBA.StructMember("loc_type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[11] = new org.omg.CORBA.StructMember("loc_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[12] = new org.omg.CORBA.StructMember("lane_blockage", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "SysawDissemIR", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/sysaw/corba/SysawDissemIR:1.0";
  }
}
