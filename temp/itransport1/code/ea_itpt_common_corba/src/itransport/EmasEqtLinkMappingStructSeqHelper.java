package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasEqtLinkMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EmasEqtLinkMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EmasEqtLinkMappingStruct&gt EmasEqtLinkMappingStructSeq;
 * </pre>
 */
public final class EmasEqtLinkMappingStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.EmasEqtLinkMappingStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.EmasEqtLinkMappingStruct[] result;
    final int $length69 = _input.read_long();
    if($length69 != 0) {
    result = new itransport.EmasEqtLinkMappingStruct[$length69];
    for (int $counter70 = 0; $counter70 < $length69; $counter70++) {
    result[$counter70] = itransport.EmasEqtLinkMappingStructHelper.read(_input);
    }
    }
    else {
    result = itransport.EmasEqtLinkMappingStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.EmasEqtLinkMappingStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter71 = 0;  $counter71 < _vis_value.length; $counter71++) {
    if (_vis_value[$counter71] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.EmasEqtLinkMappingStructHelper.write(_output, _vis_value[$counter71]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.EmasEqtLinkMappingStruct[] _vis_value) {
    any.type(itransport.EmasEqtLinkMappingStructSeqHelper.type());
    any.insert_Streamable(new itransport.EmasEqtLinkMappingStructSeqHolder(_vis_value));
  }

  public static itransport.EmasEqtLinkMappingStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.EmasEqtLinkMappingStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.EmasEqtLinkMappingStructSeqHolder _vis_holder = new itransport.EmasEqtLinkMappingStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.EmasEqtLinkMappingStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.EmasEqtLinkMappingStructHelper.type());
          _type = _orb().create_alias_tc(id(), "EmasEqtLinkMappingStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/EmasEqtLinkMappingStructSeq:1.0";
  }
  public final static itransport.EmasEqtLinkMappingStruct[] EMPTY_LIST = {};
}
