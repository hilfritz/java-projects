package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideSaDetMappingStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/GlideSaDetMappingStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.GlideSaDetMappingStruct&gt GlideSaDetMappingStructSeq;
 * </pre>
 */
public final class GlideSaDetMappingStructSeqHelper {
  private static org.omg.CORBA.TypeCode _type;
  private static boolean _initializing;

  private static org.omg.CORBA.ORB _orb () {
    return org.omg.CORBA.ORB.init();
  }

  public static itransport.GlideSaDetMappingStruct[] read (final org.omg.CORBA.portable.InputStream _input) {
    itransport.GlideSaDetMappingStruct[] result;
    final int $length72 = _input.read_long();
    if($length72 != 0) {
    result = new itransport.GlideSaDetMappingStruct[$length72];
    for (int $counter73 = 0; $counter73 < $length72; $counter73++) {
    result[$counter73] = itransport.GlideSaDetMappingStructHelper.read(_input);
    }
    }
    else {
    result = itransport.GlideSaDetMappingStructSeqHelper.EMPTY_LIST;
    }
    return result;
  }

  public static void write (final org.omg.CORBA.portable.OutputStream _output, final itransport.GlideSaDetMappingStruct[] _vis_value) {
    if(_vis_value == null){
      throw new org.omg.CORBA.BAD_PARAM("Null parameter");
    }
    _output.write_long(_vis_value.length);
    for (int $counter74 = 0;  $counter74 < _vis_value.length; $counter74++) {
    if (_vis_value[$counter74] == null) {
      throw new org.omg.CORBA.BAD_PARAM("Invalid array length");
    }
    itransport.GlideSaDetMappingStructHelper.write(_output, _vis_value[$counter74]);
    }
  }

  public static void insert (final org.omg.CORBA.Any any, final itransport.GlideSaDetMappingStruct[] _vis_value) {
    any.type(itransport.GlideSaDetMappingStructSeqHelper.type());
    any.insert_Streamable(new itransport.GlideSaDetMappingStructSeqHolder(_vis_value));
  }

  public static itransport.GlideSaDetMappingStruct[] extract (final org.omg.CORBA.Any any) {
    itransport.GlideSaDetMappingStruct[] _vis_value;
    if (any instanceof com.inprise.vbroker.CORBA.Any) {
      itransport.GlideSaDetMappingStructSeqHolder _vis_holder = new itransport.GlideSaDetMappingStructSeqHolder();
      ((com.inprise.vbroker.CORBA.Any)any).extract_Streamable(_vis_holder);
      _vis_value = _vis_holder.value;
    } else {
      _vis_value = itransport.GlideSaDetMappingStructSeqHelper.read(any.create_input_stream());
    }
    return _vis_value;
  }

  public static org.omg.CORBA.TypeCode type () {
    if (_type == null) {
      synchronized (org.omg.CORBA.TypeCode.class) {
        if (_type == null) {
          org.omg.CORBA.TypeCode originalType = _orb().create_sequence_tc(0, itransport.GlideSaDetMappingStructHelper.type());
          _type = _orb().create_alias_tc(id(), "GlideSaDetMappingStructSeq", originalType);
        }
      }
    }
    return _type;
  }

  public static java.lang.String id () {
    return "IDL:itransport/GlideSaDetMappingStructSeq:1.0";
  }
  public final static itransport.GlideSaDetMappingStruct[] EMPTY_LIST = {};
}
