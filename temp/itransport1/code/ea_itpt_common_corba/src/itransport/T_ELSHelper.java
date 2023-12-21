package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS {
  ...
};
 * </pre>
 */
public final class T_ELSHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.T_ELS read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.T_ELS _result = new itransport.T_ELS();
    _result.ELSID = _input.read_long();
    _result.Detector = _input.read_long();
    _result.OtherDetector = _input.read_string();
    _result.Direction = _input.read_long();
    _result.StartDT = _input.read_longlong();
    _result.EndDT = _input.read_longlong();
    _result.UpstreamRP = _input.read_float();
    _result.DownstreamRP = _input.read_float();
    _result.KBUpstreamRP = _input.read_float();
    _result.KBDownstreamRP = _input.read_float();
    _result.Comment = _input.read_string();
    _result.SHDir1 = _input.read_long();
    _result.Lane1Dir1 = _input.read_long();
    _result.Lane2Dir1 = _input.read_long();
    _result.Lane3Dir1 = _input.read_long();
    _result.Lane4Dir1 = _input.read_long();
    _result.Lane5Dir1 = _input.read_long();
    _result.SHDir2 = _input.read_long();
    _result.Lane1Dir2 = _input.read_long();
    _result.Lane2Dir2 = _input.read_long();
    _result.Lane3Dir2 = _input.read_long();
    _result.Lane4Dir2 = _input.read_long();
    _result.Lane5Dir2 = _input.read_long();
    _result.EventType = _input.read_long();
    _result.EventQualif = _input.read_long();
    _result.ExCode = _input.read_longlong();
    _result.CauseELS = _input.read_longlong();
    _result.LocType = _input.read_long();
    _result.LocEquip = _input.read_string();
    _result.LocCode = _input.read_string();
    _result.Simulated = _input.read_long();
    _result.CaptureImage = _input.read_string();
    _result.PTZ = _input.read_string();
    _result.Zone_ID = _input.read_long();
    _result.IR_ID = _input.read_long();
    _result.St_Pt_X = _input.read_float();
    _result.St_Pt_Y = _input.read_float();
    _result.End_Pt_X = _input.read_float();
    _result.End_Pt_Y = _input.read_float();
    _result.Partners = itransport.T_ELS_Partner_SeqHelper.read(_input);
    _result.Vehicles = itransport.T_ELS_VehInfo_SeqHelper.read(_input);
    _result.els_type = _input.read_any();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.T_ELS _vis_value) {
    _output.write_long((int)_vis_value.ELSID);
    _output.write_long((int)_vis_value.Detector);
    _output.write_string((java.lang.String)_vis_value.OtherDetector);
    _output.write_long((int)_vis_value.Direction);
    _output.write_longlong((long)_vis_value.StartDT);
    _output.write_longlong((long)_vis_value.EndDT);
    _output.write_float((float)_vis_value.UpstreamRP);
    _output.write_float((float)_vis_value.DownstreamRP);
    _output.write_float((float)_vis_value.KBUpstreamRP);
    _output.write_float((float)_vis_value.KBDownstreamRP);
    _output.write_string((java.lang.String)_vis_value.Comment);
    _output.write_long((int)_vis_value.SHDir1);
    _output.write_long((int)_vis_value.Lane1Dir1);
    _output.write_long((int)_vis_value.Lane2Dir1);
    _output.write_long((int)_vis_value.Lane3Dir1);
    _output.write_long((int)_vis_value.Lane4Dir1);
    _output.write_long((int)_vis_value.Lane5Dir1);
    _output.write_long((int)_vis_value.SHDir2);
    _output.write_long((int)_vis_value.Lane1Dir2);
    _output.write_long((int)_vis_value.Lane2Dir2);
    _output.write_long((int)_vis_value.Lane3Dir2);
    _output.write_long((int)_vis_value.Lane4Dir2);
    _output.write_long((int)_vis_value.Lane5Dir2);
    _output.write_long((int)_vis_value.EventType);
    _output.write_long((int)_vis_value.EventQualif);
    _output.write_longlong((long)_vis_value.ExCode);
    _output.write_longlong((long)_vis_value.CauseELS);
    _output.write_long((int)_vis_value.LocType);
    _output.write_string((java.lang.String)_vis_value.LocEquip);
    _output.write_string((java.lang.String)_vis_value.LocCode);
    _output.write_long((int)_vis_value.Simulated);
    _output.write_string((java.lang.String)_vis_value.CaptureImage);
    _output.write_string((java.lang.String)_vis_value.PTZ);
    _output.write_long((int)_vis_value.Zone_ID);
    _output.write_long((int)_vis_value.IR_ID);
    _output.write_float((float)_vis_value.St_Pt_X);
    _output.write_float((float)_vis_value.St_Pt_Y);
    _output.write_float((float)_vis_value.End_Pt_X);
    _output.write_float((float)_vis_value.End_Pt_Y);
    itransport.T_ELS_Partner_SeqHelper.write(_output, _vis_value.Partners);
    itransport.T_ELS_VehInfo_SeqHelper.write(_output, _vis_value.Vehicles);
    _output.write_any((org.omg.CORBA.Any)_vis_value.els_type);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.T_ELS _vis_value) {
    any.insert_Streamable(new itransport.T_ELSHolder(_vis_value));
  }

  public static itransport.T_ELS extract (final org.omg.CORBA.Any any) {
    itransport.T_ELS _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.T_ELSHolder _vis_holder = new itransport.T_ELSHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.T_ELSHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[42];
          members[0] = new org.omg.CORBA.StructMember("ELSID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[1] = new org.omg.CORBA.StructMember("Detector", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[2] = new org.omg.CORBA.StructMember("OtherDetector", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[3] = new org.omg.CORBA.StructMember("Direction", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("StartDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[5] = new org.omg.CORBA.StructMember("EndDT", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[6] = new org.omg.CORBA.StructMember("UpstreamRP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[7] = new org.omg.CORBA.StructMember("DownstreamRP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[8] = new org.omg.CORBA.StructMember("KBUpstreamRP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[9] = new org.omg.CORBA.StructMember("KBDownstreamRP", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[10] = new org.omg.CORBA.StructMember("Comment", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[11] = new org.omg.CORBA.StructMember("SHDir1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[12] = new org.omg.CORBA.StructMember("Lane1Dir1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[13] = new org.omg.CORBA.StructMember("Lane2Dir1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[14] = new org.omg.CORBA.StructMember("Lane3Dir1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[15] = new org.omg.CORBA.StructMember("Lane4Dir1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[16] = new org.omg.CORBA.StructMember("Lane5Dir1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[17] = new org.omg.CORBA.StructMember("SHDir2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[18] = new org.omg.CORBA.StructMember("Lane1Dir2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[19] = new org.omg.CORBA.StructMember("Lane2Dir2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[20] = new org.omg.CORBA.StructMember("Lane3Dir2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[21] = new org.omg.CORBA.StructMember("Lane4Dir2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[22] = new org.omg.CORBA.StructMember("Lane5Dir2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[23] = new org.omg.CORBA.StructMember("EventType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[24] = new org.omg.CORBA.StructMember("EventQualif", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[25] = new org.omg.CORBA.StructMember("ExCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[26] = new org.omg.CORBA.StructMember("CauseELS", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_longlong), null);
          members[27] = new org.omg.CORBA.StructMember("LocType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[28] = new org.omg.CORBA.StructMember("LocEquip", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[29] = new org.omg.CORBA.StructMember("LocCode", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[30] = new org.omg.CORBA.StructMember("Simulated", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[31] = new org.omg.CORBA.StructMember("CaptureImage", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[32] = new org.omg.CORBA.StructMember("PTZ", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[33] = new org.omg.CORBA.StructMember("Zone_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[34] = new org.omg.CORBA.StructMember("IR_ID", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[35] = new org.omg.CORBA.StructMember("St_Pt_X", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[36] = new org.omg.CORBA.StructMember("St_Pt_Y", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[37] = new org.omg.CORBA.StructMember("End_Pt_X", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[38] = new org.omg.CORBA.StructMember("End_Pt_Y", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_float), null);
          members[39] = new org.omg.CORBA.StructMember("Partners", itransport.T_ELS_Partner_SeqHelper.type(), null);
          members[40] = new org.omg.CORBA.StructMember("Vehicles", itransport.T_ELS_VehInfo_SeqHelper.type(), null);
          members[41] = new org.omg.CORBA.StructMember("els_type", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_any), null);
          _type = _orb().create_struct_tc(id(), "T_ELS", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/T_ELS:1.0";
  }
}
