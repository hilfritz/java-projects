package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structincident
 * <li> <b>Repository Id</b> IDL:itransport/structincident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structincident {
  ...
};
 * </pre>
 */
public final class structincidentHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.structincident read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.structincident _result = new itransport.structincident();
    _result.num = _input.read_string();
    _result.typ = _input.read_string();
    _result.sdt_date = _input.read_long();
    _result.sdt_time = _input.read_long();
    _result.edt_date = _input.read_long();
    _result.edt_time = _input.read_long();
    _result.ori = _input.read_string();
    _result.ver = _input.read_string();
    _result.road_name = _input.read_string();
    _result.upid1 = _input.read_long();
    _result.dnid1 = _input.read_long();
    _result.upid2 = _input.read_long();
    _result.dnid2 = _input.read_long();
    _result.ptz = _input.read_string();
    _result.ptzpos = _input.read_string();
    _result.ld1 = _input.read_string();
    _result.ld2 = _input.read_string();
    _result.comm = _input.read_string();
    _result.cnum = _input.read_long();
    _result.others = _input.read_string();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.structincident _vis_value) {
    _output.write_string((java.lang.String)_vis_value.num);
    _output.write_string((java.lang.String)_vis_value.typ);
    _output.write_long((int)_vis_value.sdt_date);
    _output.write_long((int)_vis_value.sdt_time);
    _output.write_long((int)_vis_value.edt_date);
    _output.write_long((int)_vis_value.edt_time);
    _output.write_string((java.lang.String)_vis_value.ori);
    _output.write_string((java.lang.String)_vis_value.ver);
    _output.write_string((java.lang.String)_vis_value.road_name);
    _output.write_long((int)_vis_value.upid1);
    _output.write_long((int)_vis_value.dnid1);
    _output.write_long((int)_vis_value.upid2);
    _output.write_long((int)_vis_value.dnid2);
    _output.write_string((java.lang.String)_vis_value.ptz);
    _output.write_string((java.lang.String)_vis_value.ptzpos);
    _output.write_string((java.lang.String)_vis_value.ld1);
    _output.write_string((java.lang.String)_vis_value.ld2);
    _output.write_string((java.lang.String)_vis_value.comm);
    _output.write_long((int)_vis_value.cnum);
    _output.write_string((java.lang.String)_vis_value.others);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.structincident _vis_value) {
    any.insert_Streamable(new itransport.structincidentHolder(_vis_value));
  }

  public static itransport.structincident extract (final org.omg.CORBA.Any any) {
    itransport.structincident _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.structincidentHolder _vis_holder = new itransport.structincidentHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.structincidentHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[20];
          members[0] = new org.omg.CORBA.StructMember("num", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("typ", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[2] = new org.omg.CORBA.StructMember("sdt_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[3] = new org.omg.CORBA.StructMember("sdt_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[4] = new org.omg.CORBA.StructMember("edt_date", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[5] = new org.omg.CORBA.StructMember("edt_time", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[6] = new org.omg.CORBA.StructMember("ori", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[7] = new org.omg.CORBA.StructMember("ver", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[8] = new org.omg.CORBA.StructMember("road_name", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[9] = new org.omg.CORBA.StructMember("upid1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[10] = new org.omg.CORBA.StructMember("dnid1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[11] = new org.omg.CORBA.StructMember("upid2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[12] = new org.omg.CORBA.StructMember("dnid2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[13] = new org.omg.CORBA.StructMember("ptz", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[14] = new org.omg.CORBA.StructMember("ptzpos", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[15] = new org.omg.CORBA.StructMember("ld1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[16] = new org.omg.CORBA.StructMember("ld2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[17] = new org.omg.CORBA.StructMember("comm", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[18] = new org.omg.CORBA.StructMember("cnum", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_long), null);
          members[19] = new org.omg.CORBA.StructMember("others", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          _type = _orb().create_struct_tc(id(), "structincident", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/structincident:1.0";
  }
}
