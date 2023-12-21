package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionUCDStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionUCDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionUCDStruct {
  ...
};
 * </pre>
 */
public final class RegionUCDStructHelper {
  private static boolean _inited = false;
  private static boolean _initing = false;
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RegionUCDStruct read (final org.omg.CORBA.portable.InputStream _input) {
    final itransport.RegionUCDStruct _result = new itransport.RegionUCDStruct();
    _result.regionName = _input.read_string();
    final int $length108 = _input.read_long();
    if($length108 != 0) {
    _result.ucdData = new itransport.UCDStruct[$length108];
    for (int $counter109 = 0; $counter109 < $length108; $counter109++) {
    _result.ucdData[$counter109] = itransport.UCDStructHelper.read(_input);
    }
    }
    else {
    _result.ucdData = itransport.UCDStructSeqHelper.EMPTY_LIST;
    }
    return _result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RegionUCDStruct _vis_value) {
    _output.write_string((java.lang.String)_vis_value.regionName);
    if(_vis_value.ucdData == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.ucdData.length);
    for (int $counter110 = 0;  $counter110 < _vis_value.ucdData.length; $counter110++) {
    if (_vis_value.ucdData[$counter110] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.UCDStructHelper.write(_output, _vis_value.ucdData[$counter110]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RegionUCDStruct _vis_value) {
    any.insert_Streamable(new itransport.RegionUCDStructHolder(_vis_value));
  }

  public static itransport.RegionUCDStruct extract (final org.omg.CORBA.Any any) {
    itransport.RegionUCDStruct _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RegionUCDStructHolder _vis_holder = new itransport.RegionUCDStructHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    }
    else {
      _vis_value = itransport.RegionUCDStructHelper.read(any.create_input_stream());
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
          final org.omg.CORBA.StructMember[] members = new org.omg.CORBA.StructMember[2];
          members[0] = new org.omg.CORBA.StructMember("regionName", _orb().get_primitive_tc(org.omg.CORBA.TCKind.tk_string), null);
          members[1] = new org.omg.CORBA.StructMember("ucdData", _orb().create_sequence_tc(0, itransport.UCDStructHelper.type()), null);
          _type = _orb().create_struct_tc(id(), "RegionUCDStruct", members);
          _initializing = false;
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RegionUCDStruct:1.0";
  }
}
