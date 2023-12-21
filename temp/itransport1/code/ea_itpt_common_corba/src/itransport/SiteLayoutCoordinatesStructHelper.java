package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutCoordinatesStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutCoordinatesStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutCoordinatesStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutCoordinatesStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.SiteLayoutCoordinatesStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.SiteLayoutCoordinatesStruct _result = new itransport.SiteLayoutCoordinatesStruct();
    _result.scale = _input.read_ushort();
    _result.centreX = _input.read_ushort();
    _result.centreY = _input.read_ushort();
    _result.sg1X = _input.read_ushort();
    _result.sg1Y = _input.read_ushort();
    _result.sg2X = _input.read_ushort();
    _result.sg2Y = _input.read_ushort();
    _result.coordX = _input.read_ulong();
    _result.coordY = _input.read_ulong();
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.SiteLayoutCoordinatesStruct _vis_value) {
    _output.write_ushort((short)_vis_value.scale);
    _output.write_ushort((short)_vis_value.centreX);
    _output.write_ushort((short)_vis_value.centreY);
    _output.write_ushort((short)_vis_value.sg1X);
    _output.write_ushort((short)_vis_value.sg1Y);
    _output.write_ushort((short)_vis_value.sg2X);
    _output.write_ushort((short)_vis_value.sg2Y);
    _output.write_ulong((int)_vis_value.coordX);
    _output.write_ulong((int)_vis_value.coordY);
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.SiteLayoutCoordinatesStruct _vis_value) {
    any.insert_Streamable(new itransport.SiteLayoutCoordinatesStructHolder(_vis_value));
  }

  public static itransport.SiteLayoutCoordinatesStruct extract (final org.omg.CORBA.Any any) {
    itransport.SiteLayoutCoordinatesStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.SiteLayoutCoordinatesStructHolder _vis_holder = new itransport.SiteLayoutCoordinatesStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.SiteLayoutCoordinatesStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[9];
          members[0] = new org.omg.CORBA.StructMember("scale", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[1] = new org.omg.CORBA.StructMember("centreX", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[2] = new org.omg.CORBA.StructMember("centreY", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[3] = new org.omg.CORBA.StructMember("sg1X", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[4] = new org.omg.CORBA.StructMember("sg1Y", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[5] = new org.omg.CORBA.StructMember("sg2X", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[6] = new org.omg.CORBA.StructMember("sg2Y", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ushort), null);
          members[7] = new org.omg.CORBA.StructMember("coordX", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          members[8] = new org.omg.CORBA.StructMember("coordY", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_ulong), null);
          _type = _orb().create_struct_tc(id(), "SiteLayoutCoordinatesStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/SiteLayoutCoordinatesStruct:1.0";
  }
}
