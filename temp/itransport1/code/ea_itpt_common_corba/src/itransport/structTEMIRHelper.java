package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structTEMIR
 * <li> <b>Repository Id</b> IDL:itransport/structTEMIR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structTEMIR {
  ...
};
 * </pre>
 */
public final class structTEMIRHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structTEMIR read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structTEMIR _result = new itransport.structTEMIR();
    _result.id = _input.read_long();
    _result.type = _input.read_octet();
    _result.sdt_date = _input.read_longlong();
    _result.edt_date = _input.read_longlong();
    _result.dir = _input.read_octet();
    _result.road_name = _input.read_string();
    _result.up_point = _input.read_float();
    _result.dn_point = _input.read_float();
    _result.up_node_id = _input.read_long();
    _result.dn_node_id = _input.read_long();
    _result.up_site_id = _input.read_long();
    _result.dn_site_id = _input.read_long();
    _result.loc_type = _input.read_octet();
    _result.loc_code = _input.read_octet();
    _result.loc_detail = _input.read_string();
    _result.veri_state = _input.read_octet();
    _result.lane_blockage = _input.read_string();
    _result.cause = _input.read_long();
    _result.congt_status = _input.read_boolean();
    _result.congt_sdt_date = _input.read_longlong();
    _result.congt_edt_date = _input.read_longlong();
    _result.q_end_point = _input.read_float();
    _result.time_of_removal = _input.read_longlong();
    _result.type_detail = _input.read_octet();
    _result.display_link_id = _input.read_long();
    _result.nb_of_veh = _input.read_long();
    _result.important = _input.read_long();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structTEMIR _vis_value) {
    _output.write_long((int)_vis_value.id);
    _output.write_octet((byte)_vis_value.type);
    _output.write_longlong((long)_vis_value.sdt_date);
    _output.write_longlong((long)_vis_value.edt_date);
    _output.write_octet((byte)_vis_value.dir);
    _output.write_string((java.lang.String)_vis_value.road_name);
    _output.write_float((float)_vis_value.up_point);
    _output.write_float((float)_vis_value.dn_point);
    _output.write_long((int)_vis_value.up_node_id);
    _output.write_long((int)_vis_value.dn_node_id);
    _output.write_long((int)_vis_value.up_site_id);
    _output.write_long((int)_vis_value.dn_site_id);
    _output.write_octet((byte)_vis_value.loc_type);
    _output.write_octet((byte)_vis_value.loc_code);
    _output.write_string((java.lang.String)_vis_value.loc_detail);
    _output.write_octet((byte)_vis_value.veri_state);
    _output.write_string((java.lang.String)_vis_value.lane_blockage);
    _output.write_long((int)_vis_value.cause);
    _output.write_boolean((boolean)_vis_value.congt_status);
    _output.write_longlong((long)_vis_value.congt_sdt_date);
    _output.write_longlong((long)_vis_value.congt_edt_date);
    _output.write_float((float)_vis_value.q_end_point);
    _output.write_longlong((long)_vis_value.time_of_removal);
    _output.write_octet((byte)_vis_value.type_detail);
    _output.write_long((int)_vis_value.display_link_id);
    _output.write_long((int)_vis_value.nb_of_veh);
    _output.write_long((int)_vis_value.important);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structTEMIR _vis_value) {
    any.insert_Streamable(new itransport.structTEMIRHolder(_vis_value));
  }

  public static itransport.structTEMIR extract (final org.omg.CORBA.Any any) {
    itransport.structTEMIR _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structTEMIRHolder _vis_holder = new itransport.structTEMIRHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structTEMIRHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[27];
          members[0] = new org.omg.CORBA.StructMember("id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[2] = new org.omg.CORBA.StructMember("sdt_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[3] = new org.omg.CORBA.StructMember("edt_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[4] = new org.omg.CORBA.StructMember("dir", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[5] = new org.omg.CORBA.StructMember("road_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[6] = new org.omg.CORBA.StructMember("up_point", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[7] = new org.omg.CORBA.StructMember("dn_point", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("up_node_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[9] = new org.omg.CORBA.StructMember("dn_node_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[10] = new org.omg.CORBA.StructMember("up_site_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[11] = new org.omg.CORBA.StructMember("dn_site_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[12] = new org.omg.CORBA.StructMember("loc_type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[13] = new org.omg.CORBA.StructMember("loc_code", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[14] = new org.omg.CORBA.StructMember("loc_detail", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[15] = new org.omg.CORBA.StructMember("veri_state", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[16] = new org.omg.CORBA.StructMember("lane_blockage", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[17] = new org.omg.CORBA.StructMember("cause", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[18] = new org.omg.CORBA.StructMember("congt_status", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[19] = new org.omg.CORBA.StructMember("congt_sdt_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[20] = new org.omg.CORBA.StructMember("congt_edt_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[21] = new org.omg.CORBA.StructMember("q_end_point", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[22] = new org.omg.CORBA.StructMember("time_of_removal", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[23] = new org.omg.CORBA.StructMember("type_detail", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[24] = new org.omg.CORBA.StructMember("display_link_id", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[25] = new org.omg.CORBA.StructMember("nb_of_veh", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[26] = new org.omg.CORBA.StructMember("important", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          _type = _orb().create_struct_tc(id(), "structTEMIR", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structTEMIR:1.0";
  }
}
