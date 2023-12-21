package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Main
 * <li> <b>Repository Id</b> IDL:itransport/IR_Main:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Main {
  ...
};
 * </pre>
 */
public final class IR_MainHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.IR_Main read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.IR_Main _result = new itransport.IR_Main();
    _result.IR_ID = _input.read_long();
    _result.ELS_ID1 = _input.read_long();
    _result.ELS_ID2 = _input.read_long();
    _result.tunnel_x = _input.read_double();
    _result.tunnel_y = _input.read_double();
    _result.TEM_AP_STATUS = _input.read_octet();
    _result.ZONE_ID = _input.read_octet();
    _result.TYPE = _input.read_octet();
    _result.START_TIME = _input.read_longlong();
    _result.ROAD_NAME = _input.read_string();
    _result.UP_POINT = _input.read_float();
    _result.DN_POINT = _input.read_float();
    _result.UP_LINK_ID = _input.read_long();
    _result.DN_LINK_ID = _input.read_long();
    _result.DIST_TO_LINK_UPNODE = _input.read_float();
    _result.START_X_COOR = _input.read_double();
    _result.START_Y_COOR = _input.read_double();
    _result.END_X_COOR = _input.read_double();
    _result.END_Y_COOR = _input.read_double();
    _result.LOC_TYPE = _input.read_octet();
    _result.LOC_CODE = _input.read_octet();
    _result.VERI_STATE = _input.read_octet();
    _result.LANE_BLOCKAGE = _input.read_string();
    _result.CAM_ID = _input.read_string();
    _result.SOURCE = _input.read_octet();
    _result.SOURCE_OTH = _input.read_string();
    _result.COMMENTS = _input.read_string();
    _result.END_TIME = _input.read_longlong();
    _result.DIR = _input.read_octet();
    _result.CAUSE = _input.read_long();
    _result.LOC_DETAIL = _input.read_string();
    _result.UP_NODE_ID = _input.read_long();
    _result.DN_NODE_ID = _input.read_long();
    _result.UP_NODE_DESC = _input.read_string();
    _result.DN_NODE_DESC = _input.read_string();
    _result.UP_NODE_SITE_ID = _input.read_long();
    _result.DN_NODE_SITE_ID = _input.read_long();
    _result.DIST_TO_UPNODE = _input.read_long();
    _result.CONGT_STATUS = _input.read_octet();
    _result.CONGT_START_TIME = _input.read_longlong();
    _result.CONGT_END_TIME = _input.read_longlong();
    _result.Q_END_POINT = _input.read_float();
    _result.Q_END_X_COOR = _input.read_double();
    _result.Q_END_Y_COOR = _input.read_double();
    _result.simulated = _input.read_boolean();
    _result.Partner = itransport.IR_Partner_SeqHelper.read(_input);
    _result.manual = _input.read_boolean();
    _result.waiting_els = _input.read_boolean();
    _result.FAX_COMMENTS = _input.read_string();
    _result.DISPATCHED_VRS = _input.read_boolean();
    _result.DISPATCHED_LTM = _input.read_boolean();
    _result.DISPATCH_VRS_TIME = _input.read_longlong();
    _result.DISPATCH_LTM_TIME = _input.read_longlong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.IR_Main _vis_value) {
    _output.write_long((int)_vis_value.IR_ID);
    _output.write_long((int)_vis_value.ELS_ID1);
    _output.write_long((int)_vis_value.ELS_ID2);
    _output.write_double((double)_vis_value.tunnel_x);
    _output.write_double((double)_vis_value.tunnel_y);
    _output.write_octet((byte)_vis_value.TEM_AP_STATUS);
    _output.write_octet((byte)_vis_value.ZONE_ID);
    _output.write_octet((byte)_vis_value.TYPE);
    _output.write_longlong((long)_vis_value.START_TIME);
    _output.write_string((java.lang.String)_vis_value.ROAD_NAME);
    _output.write_float((float)_vis_value.UP_POINT);
    _output.write_float((float)_vis_value.DN_POINT);
    _output.write_long((int)_vis_value.UP_LINK_ID);
    _output.write_long((int)_vis_value.DN_LINK_ID);
    _output.write_float((float)_vis_value.DIST_TO_LINK_UPNODE);
    _output.write_double((double)_vis_value.START_X_COOR);
    _output.write_double((double)_vis_value.START_Y_COOR);
    _output.write_double((double)_vis_value.END_X_COOR);
    _output.write_double((double)_vis_value.END_Y_COOR);
    _output.write_octet((byte)_vis_value.LOC_TYPE);
    _output.write_octet((byte)_vis_value.LOC_CODE);
    _output.write_octet((byte)_vis_value.VERI_STATE);
    _output.write_string((java.lang.String)_vis_value.LANE_BLOCKAGE);
    _output.write_string((java.lang.String)_vis_value.CAM_ID);
    _output.write_octet((byte)_vis_value.SOURCE);
    _output.write_string((java.lang.String)_vis_value.SOURCE_OTH);
    _output.write_string((java.lang.String)_vis_value.COMMENTS);
    _output.write_longlong((long)_vis_value.END_TIME);
    _output.write_octet((byte)_vis_value.DIR);
    _output.write_long((int)_vis_value.CAUSE);
    _output.write_string((java.lang.String)_vis_value.LOC_DETAIL);
    _output.write_long((int)_vis_value.UP_NODE_ID);
    _output.write_long((int)_vis_value.DN_NODE_ID);
    _output.write_string((java.lang.String)_vis_value.UP_NODE_DESC);
    _output.write_string((java.lang.String)_vis_value.DN_NODE_DESC);
    _output.write_long((int)_vis_value.UP_NODE_SITE_ID);
    _output.write_long((int)_vis_value.DN_NODE_SITE_ID);
    _output.write_long((int)_vis_value.DIST_TO_UPNODE);
    _output.write_octet((byte)_vis_value.CONGT_STATUS);
    _output.write_longlong((long)_vis_value.CONGT_START_TIME);
    _output.write_longlong((long)_vis_value.CONGT_END_TIME);
    _output.write_float((float)_vis_value.Q_END_POINT);
    _output.write_double((double)_vis_value.Q_END_X_COOR);
    _output.write_double((double)_vis_value.Q_END_Y_COOR);
    _output.write_boolean((boolean)_vis_value.simulated);
    itransport.IR_Partner_SeqHelper.write(_output, _vis_value.Partner);
    _output.write_boolean((boolean)_vis_value.manual);
    _output.write_boolean((boolean)_vis_value.waiting_els);
    _output.write_string((java.lang.String)_vis_value.FAX_COMMENTS);
    _output.write_boolean((boolean)_vis_value.DISPATCHED_VRS);
    _output.write_boolean((boolean)_vis_value.DISPATCHED_LTM);
    _output.write_longlong((long)_vis_value.DISPATCH_VRS_TIME);
    _output.write_longlong((long)_vis_value.DISPATCH_LTM_TIME);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.IR_Main _vis_value) {
    any.insert_Streamable(new itransport.IR_MainHolder(_vis_value));
  }

  public static itransport.IR_Main extract (final org.omg.CORBA.Any any) {
    itransport.IR_Main _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.IR_MainHolder _vis_holder = new itransport.IR_MainHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.IR_MainHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[53];
          members[0] = new org.omg.CORBA.StructMember("IR_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("ELS_ID1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("ELS_ID2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("tunnel_x", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[4] = new org.omg.CORBA.StructMember("tunnel_y", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[5] = new org.omg.CORBA.StructMember("TEM_AP_STATUS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[6] = new org.omg.CORBA.StructMember("ZONE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[7] = new org.omg.CORBA.StructMember("TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[8] = new org.omg.CORBA.StructMember("START_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[9] = new org.omg.CORBA.StructMember("ROAD_NAME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[10] = new org.omg.CORBA.StructMember("UP_POINT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[11] = new org.omg.CORBA.StructMember("DN_POINT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[12] = new org.omg.CORBA.StructMember("UP_LINK_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[13] = new org.omg.CORBA.StructMember("DN_LINK_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[14] = new org.omg.CORBA.StructMember("DIST_TO_LINK_UPNODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[15] = new org.omg.CORBA.StructMember("START_X_COOR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[16] = new org.omg.CORBA.StructMember("START_Y_COOR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[17] = new org.omg.CORBA.StructMember("END_X_COOR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[18] = new org.omg.CORBA.StructMember("END_Y_COOR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[19] = new org.omg.CORBA.StructMember("LOC_TYPE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[20] = new org.omg.CORBA.StructMember("LOC_CODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[21] = new org.omg.CORBA.StructMember("VERI_STATE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[22] = new org.omg.CORBA.StructMember("LANE_BLOCKAGE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[23] = new org.omg.CORBA.StructMember("CAM_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[24] = new org.omg.CORBA.StructMember("SOURCE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[25] = new org.omg.CORBA.StructMember("SOURCE_OTH", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[26] = new org.omg.CORBA.StructMember("COMMENTS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[27] = new org.omg.CORBA.StructMember("END_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[28] = new org.omg.CORBA.StructMember("DIR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[29] = new org.omg.CORBA.StructMember("CAUSE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[30] = new org.omg.CORBA.StructMember("LOC_DETAIL", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[31] = new org.omg.CORBA.StructMember("UP_NODE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[32] = new org.omg.CORBA.StructMember("DN_NODE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[33] = new org.omg.CORBA.StructMember("UP_NODE_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[34] = new org.omg.CORBA.StructMember("DN_NODE_DESC", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[35] = new org.omg.CORBA.StructMember("UP_NODE_SITE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[36] = new org.omg.CORBA.StructMember("DN_NODE_SITE_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[37] = new org.omg.CORBA.StructMember("DIST_TO_UPNODE", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[38] = new org.omg.CORBA.StructMember("CONGT_STATUS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_octet), null);
          members[39] = new org.omg.CORBA.StructMember("CONGT_START_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[40] = new org.omg.CORBA.StructMember("CONGT_END_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[41] = new org.omg.CORBA.StructMember("Q_END_POINT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[42] = new org.omg.CORBA.StructMember("Q_END_X_COOR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[43] = new org.omg.CORBA.StructMember("Q_END_Y_COOR", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_double), null);
          members[44] = new org.omg.CORBA.StructMember("simulated", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[45] = new org.omg.CORBA.StructMember("Partner", itransport.IR_Partner_SeqHelper.type(), null);
          members[46] = new org.omg.CORBA.StructMember("manual", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[47] = new org.omg.CORBA.StructMember("waiting_els", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[48] = new org.omg.CORBA.StructMember("FAX_COMMENTS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[49] = new org.omg.CORBA.StructMember("DISPATCHED_VRS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[50] = new org.omg.CORBA.StructMember("DISPATCHED_LTM", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_boolean), null);
          members[51] = new org.omg.CORBA.StructMember("DISPATCH_VRS_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[52] = new org.omg.CORBA.StructMember("DISPATCH_LTM_TIME", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          _type = _orb().create_struct_tc(id(), "IR_Main", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/IR_Main:1.0";
  }
}
