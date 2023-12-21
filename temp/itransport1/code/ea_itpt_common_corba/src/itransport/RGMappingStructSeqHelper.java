package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RGMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RGMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RGMappingStruct&gt RGMappingStructSeq;
 * </pre>
 */
public final class RGMappingStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.RGMappingStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.RGMappingStruct[] result;
    final int $length28 = _input.read_long();
    if($length28 != 0) {
    result = new itransport.RGMappingStruct[$length28];
    for (int $counter29 = 0; $counter29 < $length28; $counter29++) {
    result[$counter29] = itransport.RGMappingStructHelper.read(_input);
    }
    }
    else {
    result = itransport.RGMappingStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.RGMappingStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter30 = 0;  $counter30 < _vis_value.length; $counter30++) {
    if (_vis_value[$counter30] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.RGMappingStructHelper.write(_output, _vis_value[$counter30]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.RGMappingStruct[] _vis_value) {
    any.type(itransport.RGMappingStructSeqHelper.type());
    any.insert_Streamable(new itransport.RGMappingStructSeqHolder(_vis_value));
  }

  public static itransport.RGMappingStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.RGMappingStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.RGMappingStructSeqHolder _vis_holder = new itransport.RGMappingStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.RGMappingStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.RGMappingStructHelper.type());
          _type = _orb().create_alias_tc(id(), "RGMappingStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/RGMappingStructSeq:1.0";
  }
  public final static itransport.RGMappingStruct[] EMPTY_LIST = {};
}
