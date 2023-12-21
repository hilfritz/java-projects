package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutArmStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutArmStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutArmStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutArmStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutArmStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteLayoutArmStruct _result = new itransport.SiteLayoutArmStruct();
    _result.armNo = _input.read_ushort();
    _result.streetIdx = _input.read_ushort();
    _result.angle = _input.read_ushort();
    _result.offset = _input.read_ushort();
    _result.laneConfig = _input.read_ushort();
    _result.pedType = _input.read_ushort();
    _result.medianType = _input.read_char();
    _result._break = _input.read_char();
    _result.side1 = _input.read_ushort();
    _result.side2 = _input.read_ushort();
    _result.entry = _input.read_ushort();
    _result.exit = _input.read_ushort();
    _result.exitArm = _input.read_ushort();
    _result.slipPed = _input.read_ushort();
    _result.pedPos = _input.read_ushort();
    _result.laneArrows = _input.read_ushort();
    _result.nextSite = _input.read_ushort();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutArmStruct _vis_value) {
    _output.write_ushort((short)_vis_value.armNo);
    _output.write_ushort((short)_vis_value.streetIdx);
    _output.write_ushort((short)_vis_value.angle);
    _output.write_ushort((short)_vis_value.offset);
    _output.write_ushort((short)_vis_value.laneConfig);
    _output.write_ushort((short)_vis_value.pedType);
    _output.write_char((char)_vis_value.medianType);
    _output.write_char((char)_vis_value._break);
    _output.write_ushort((short)_vis_value.side1);
    _output.write_ushort((short)_vis_value.side2);
    _output.write_ushort((short)_vis_value.entry);
    _output.write_ushort((short)_vis_value.exit);
    _output.write_ushort((short)_vis_value.exitArm);
    _output.write_ushort((short)_vis_value.slipPed);
    _output.write_ushort((short)_vis_value.pedPos);
    _output.write_ushort((short)_vis_value.laneArrows);
    _output.write_ushort((short)_vis_value.nextSite);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutArmStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteLayoutArmStructHolder(_vis_value));
  }

  public static itransport.SiteLayoutArmStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutArmStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutArmStructHolder _vis_holder = new itransport.SiteLayoutArmStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteLayoutArmStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[17];
          members[0] = new org.omg.CORBA.StructMember("armNo", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("streetIdx", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("angle", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("offset", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("laneConfig", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[5] = new org.omg.CORBA.StructMember("pedType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[6] = new org.omg.CORBA.StructMember("medianType", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          members[7] = new org.omg.CORBA.StructMember("break", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_char), null);
          members[8] = new org.omg.CORBA.StructMember("side1", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[9] = new org.omg.CORBA.StructMember("side2", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[10] = new org.omg.CORBA.StructMember("entry", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[11] = new org.omg.CORBA.StructMember("exit", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[12] = new org.omg.CORBA.StructMember("exitArm", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[13] = new org.omg.CORBA.StructMember("slipPed", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[14] = new org.omg.CORBA.StructMember("pedPos", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[15] = new org.omg.CORBA.StructMember("laneArrows", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[16] = new org.omg.CORBA.StructMember("nextSite", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          _type = _orb().create_struct_tc(id(), "SiteLayoutArmStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutArmStruct:1.0";
  }
}
