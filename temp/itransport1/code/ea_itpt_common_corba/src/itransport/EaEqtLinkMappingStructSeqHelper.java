package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EaEqtLinkMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EaEqtLinkMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EaEqtLinkMappingStruct&gt EaEqtLinkMappingStructSeq;
 * </pre>
 */
public final class EaEqtLinkMappingStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EaEqtLinkMappingStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.EaEqtLinkMappingStruct[] result;
    final int $length300 = _input.read_long();
    if($length300 != 0) {
    result = new itransport.EaEqtLinkMappingStruct[$length300];
    for (int $counter301 = 0; $counter301 < $length300; $counter301++) {
    result[$counter301] = itransport.EaEqtLinkMappingStructHelper.read(_input);
    }
    }
    else {
    result = itransport.EaEqtLinkMappingStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EaEqtLinkMappingStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter302 = 0;  $counter302 < _vis_value.length; $counter302++) {
    if (_vis_value[$counter302] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.EaEqtLinkMappingStructHelper.write(_output, _vis_value[$counter302]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EaEqtLinkMappingStruct[] _vis_value) {
    any.type(itransport.EaEqtLinkMappingStructSeqHelper.type());
    any.insert_Streamable(new itransport.EaEqtLinkMappingStructSeqHolder(_vis_value));
  }

  public static itransport.EaEqtLinkMappingStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.EaEqtLinkMappingStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EaEqtLinkMappingStructSeqHolder _vis_holder = new itransport.EaEqtLinkMappingStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.EaEqtLinkMappingStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.EaEqtLinkMappingStructHelper.type());
          _type = _orb().create_alias_tc(id(), "EaEqtLinkMappingStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EaEqtLinkMappingStructSeq:1.0";
  }
  public final static itransport.EaEqtLinkMappingStruct[] EMPTY_LIST = {};
}
